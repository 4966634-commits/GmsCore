/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import android.bluetooth.BluetoothSocket;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Locale;

/** Logs RFCOMM post-connect preamble bytes and handshake stages for hardware sessions. */
public final class WearHandshakeDiagnostics {
    private static final int PREAMBLE_TIMEOUT_MS = 2000;
    private static final int MAX_PREAMBLE_BYTES = 64;

    private WearHandshakeDiagnostics() {}

    public static String bytesToHex(byte[] data, int length) {
        if (data == null || length <= 0) return "";
        int n = Math.min(length, data.length);
        StringBuilder sb = new StringBuilder(n * 2);
        for (int i = 0; i < n; i++) {
            sb.append(String.format(Locale.ROOT, "%02x", data[i]));
        }
        return sb.toString();
    }

    /**
     * Peek whether the peer sent bytes before our Connect message (2s timeout).
     * Returns a pushback stream that must replace the socket input if non-null.
     */
    public static PushbackInputStream probePeerPreamble(BluetoothSocket socket, String address,
            String rfcommMethod) throws IOException {
        InputStream raw = socket.getInputStream();
        PushbackInputStream pushback = new PushbackInputStream(raw, MAX_PREAMBLE_BYTES + 8);
        byte[] buf = new byte[MAX_PREAMBLE_BYTES];
        int total = 0;
        long deadline = System.currentTimeMillis() + PREAMBLE_TIMEOUT_MS;
        while (total < MAX_PREAMBLE_BYTES && System.currentTimeMillis() < deadline) {
            int avail = pushback.available();
            if (avail > 0) {
                int read = pushback.read(buf, total, Math.min(avail, MAX_PREAMBLE_BYTES - total));
                if (read < 0) break;
                total += read;
            } else {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        if (total == 0) {
            WearDiagnostics.info("handshake_preamble address=" + address + " rfcomm=" + rfcommMethod
                    + " peer_sent=0 (phone writes Connect first)");
            return pushback;
        }
        for (int i = total - 1; i >= 0; i--) {
            pushback.unread(buf[i] & 0xff);
        }
        String hint = classifyPreamble(buf, total);
        WearDiagnostics.info("handshake_preamble address=" + address + " rfcomm=" + rfcommMethod
                + " peer_sent=" + total + " hex=" + bytesToHex(buf, total) + " hint=" + hint);
        return pushback;
    }

    private static String classifyPreamble(byte[] buf, int len) {
        if (len >= 4) {
            int framed = ((buf[0] & 0xff) << 24) | ((buf[1] & 0xff) << 16) | ((buf[2] & 0xff) << 8)
                    | (buf[3] & 0xff);
            if (framed > 0 && framed < 65536) {
                return "length_prefixed_len=" + framed;
            }
        }
        if (len == 1 && buf[0] == 8) {
            return "maybe_ukey2_selector_byte_8";
        }
        if (len >= 6 && buf[0] == 'C' && buf[1] == 'L') {
            return "maybe_a2a_ascii";
        }
        return "unknown";
    }

    public static void stage(String address, String stage, String detail) {
        String line = "handshake_stage address=" + address + " stage=" + stage;
        if (detail != null && !detail.isEmpty()) {
            line += " " + detail;
        }
        WearDiagnostics.info(line);
    }
}