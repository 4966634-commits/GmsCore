/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 *
 * Experimental UKEY2 pre-Connect negotiation for Wear RFCOMM.
 * Based on microg/GmsCore smartdevice UKEY2 (#4068 / #4071; mar-v-in attribution, Nov 2025)
 * and Wear companion handshake research (Tallis #4012).
 *
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.bluetooth

import android.content.Context
import com.google.security.cryptauth.lib.securegcm.Ukey2HandshakeCipher
import com.google.security.cryptauth.lib.securegcm.Ukey2Message
import okio.ByteString.Companion.toByteString
import org.microg.gms.wearable.WearDebugPreferences
import android.util.Log
import org.microg.gms.wearable.diag.WearDiagnostics
import org.microg.gms.wearable.diag.WearHandshakeDiagnostics
import org.microg.gms.wearable.diag.WearHandshakeFrameLog
import org.microg.gms.wearable.diag.WearRfcommTiming
import java.io.DataOutputStream
import java.io.IOException
import java.io.PushbackInputStream
import java.security.MessageDigest
import java.security.SecureRandom

/** Optional UKEY2 round before Wear {@code Connect} (debug toggle). */
object WearUkey2BeforeConnect {
    private const val TAG = "Ukey2"
    private const val UKEY2_VERSION = 1
    private const val UKEY2_NEXT_PROTOCOL = "AES_256_CBC-HMAC_SHA256"
    private const val ENCRYPTION_UKEY2: Byte = 8

    /** Stock GMS uses BT auth/encryption; Wear Connect is plaintext protobuf on SDP RFCOMM. */
    @JvmStatic
    fun shouldSkipForRfcommMethod(rfcommOpenMethod: String?): Boolean {
        if (rfcommOpenMethod == null) return false
        val m = rfcommOpenMethod.lowercase()
        return m.contains("secure") || m.contains("sdp") || m.contains("channel_fallback")
    }

    @JvmStatic
    @Throws(IOException::class)
    fun runIfEnabled(
        context: Context,
        address: String,
        pushback: PushbackInputStream,
        out: DataOutputStream,
        rfcommOpenMethod: String?
    ) {
        if (shouldSkipForRfcommMethod(rfcommOpenMethod)) {
            WearDiagnostics.info(
                "ukey2_skipped address=$address reason=bonded_wear_rfcomm rfcomm=$rfcommOpenMethod"
            )
            return
        }
        if (!WearDebugPreferences.isUkey2BeforeConnect(context)) return
        Log.i(TAG, "ukey2_before_connect_begin address=$address")
        WearDiagnostics.info("ukey2_before_connect_begin address=$address")
        WearHandshakeFrameLog.logUkey2Selector(address, ENCRYPTION_UKEY2)
        try {
            out.write(ENCRYPTION_UKEY2.toInt())
            out.flush()
        } catch (e: IOException) {
            WearRfcommTiming.logSocketEnd(address, "ukey2_selector_write", "err=${e.message}")
            throw e
        }
        WearDiagnostics.info("ukey2_selector_sent address=$address byte=08")
        val afterSelector = pollAndLogAvailable(pushback, address, "after_selector", 400)
        if (afterSelector != null && !looksLikeUkey2Framing(afterSelector)) {
            pushbackUnread(pushback, afterSelector)
            WearDiagnostics.info(
                "ukey2_aborted address=$address reason=peer_sent_wear_bytes not_ukey2"
            )
            return
        }

        val random = ByteArray(32).also { SecureRandom().nextBytes(it) }
        val clientInitPayload = com.google.security.cryptauth.lib.securegcm.Ukey2ClientInit(
            version = UKEY2_VERSION,
            random = random.toByteString(),
            cipher_commitments = emptyList(),
            next_protocol = UKEY2_NEXT_PROTOCOL
        ).encode()
        val clientInit = Ukey2Message(
            message_type = Ukey2Message.Type.CLIENT_INIT,
            message_data = clientInitPayload.toByteString()
        ).encode()
        WearHandshakeFrameLog.logUkey2LengthPrefixed(address, "ukey2_client_init_message", clientInit)
        out.writeInt(clientInit.size)
        out.write(clientInit)
        out.flush()
        Log.i(TAG, "ukey2_client_init_sent address=$address len=${clientInit.size}")
        WearDiagnostics.info("ukey2_client_init_sent address=$address len=${clientInit.size}")
        val afterInit = pollAndLogAvailable(pushback, address, "after_client_init", 800)
        if (afterInit != null && !looksLikeUkey2Framing(afterInit)) {
            pushbackUnread(pushback, afterInit)
            WearDiagnostics.info(
                "ukey2_aborted address=$address reason=peer_wear_response_after_client_init"
            )
            return
        }
        WearDiagnostics.info("ukey2_before_connect_end address=$address")
    }

    private fun pushbackUnread(pushback: PushbackInputStream, buf: ByteArray) {
        for (i in buf.indices.reversed()) {
            pushback.unread(buf[i].toInt() and 0xff)
        }
    }

    /** Length-prefixed {@code MessagePiece} / Connect framing vs single-byte UKEY2 selector. */
    private fun looksLikeUkey2Framing(buf: ByteArray): Boolean {
        if (buf.isEmpty()) return true
        if (buf.size == 1 && buf[0] == ENCRYPTION_UKEY2) return true
        if (buf.size < 4) return false
        val len = ((buf[0].toInt() and 0xff) shl 24) or ((buf[1].toInt() and 0xff) shl 16) or
            ((buf[2].toInt() and 0xff) shl 8) or (buf[3].toInt() and 0xff)
        if (len in 8..65536 && len <= buf.size - 4) {
            val payload = buf.copyOfRange(4, 4 + minOf(len, 64))
            val text = try {
                String(payload, Charsets.UTF_8)
            } catch (_: Exception) {
                ""
            }
            if (text.contains("Watch") || text.contains("OnePlus")) return false
        }
        return try {
            val framed = if (buf.size >= 8) {
                val l = ((buf[0].toInt() and 0xff) shl 24) or ((buf[1].toInt() and 0xff) shl 16) or
                    ((buf[2].toInt() and 0xff) shl 8) or (buf[3].toInt() and 0xff)
                if (l in 1..buf.size - 4) buf.copyOfRange(4, 4 + l) else buf
            } else buf
            val msg = Ukey2Message.ADAPTER.decode(framed)
            msg.message_type == Ukey2Message.Type.CLIENT_INIT ||
                msg.message_type == Ukey2Message.Type.SERVER_INIT
        } catch (_: Exception) {
            false
        }
    }

    private fun pollAndLogAvailable(
        pushback: PushbackInputStream,
        address: String,
        phase: String,
        waitMs: Int
    ): ByteArray? {
        val deadline = System.currentTimeMillis() + waitMs
        val buf = ByteArray(128)
        var total = 0
        while (System.currentTimeMillis() < deadline && total < buf.size) {
            val avail = pushback.available()
            if (avail > 0) {
                val read = pushback.read(buf, total, minOf(avail, buf.size - total))
                if (read < 0) break
                total += read
            } else {
                try {
                    Thread.sleep(20)
                } catch (e: InterruptedException) {
                    Thread.currentThread().interrupt()
                    break
                }
            }
        }
        if (total == 0) {
            WearDiagnostics.info("ukey2_poll address=$address phase=$phase bytes=0")
            return null
        }
        WearDiagnostics.info(
            "ukey2_poll address=$address phase=$phase bytes=$total hex=" +
                WearHandshakeDiagnostics.bytesToHex(buf, total)
        )
        maybeLogUkey2Message(buf, total, address, phase)
        return buf.copyOf(total)
    }

    private fun maybeLogUkey2Message(buf: ByteArray, length: Int, address: String, phase: String) {
        if (length < 4) return
        try {
            val framed = if (length >= 8) {
                val len = ((buf[0].toInt() and 0xff) shl 24) or ((buf[1].toInt() and 0xff) shl 16) or
                    ((buf[2].toInt() and 0xff) shl 8) or (buf[3].toInt() and 0xff)
                if (len in 1..length - 4) buf.copyOfRange(4, 4 + len) else buf.copyOf(length)
            } else {
                buf.copyOf(length)
            }
            val msg = Ukey2Message.ADAPTER.decode(framed)
            WearDiagnostics.info(
                "ukey2_message address=$address phase=$phase type=${msg.message_type}"
            )
        } catch (_: Exception) {
            val digest = MessageDigest.getInstance("SHA-256").digest(buf.copyOf(length))
            WearDiagnostics.info(
                "ukey2_unparsed address=$address phase=$phase sha256=" +
                    digest.joinToString("") { "%02x".format(it) }
            )
        }
    }
}