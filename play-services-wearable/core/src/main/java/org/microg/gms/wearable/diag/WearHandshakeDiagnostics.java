/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.PushbackInputStream;
import java.util.Locale;

/** Logs RFCOMM handshake stages for Wear hardware sessions. */
public final class WearHandshakeDiagnostics {
    private static final int QUICK_PEEK_MS = 100;
    private static final int MAX_PREAMBLE_BYTES = 32;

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
     * Non-blocking peek (≤100 ms); any bytes read are pushed back so Connect can be sent immediately.
     */
  /** @return bytes read from peer during peek (re-pushed to stream). */
    public static int quickPeekPushback(PushbackInputStream pushback, String address,
            String rfcommMethod) throws IOException {
        return quickPeekPushback(pushback, address, rfcommMethod, QUICK_PEEK_MS);
    }

    public static int quickPeekPushback(PushbackInputStream pushback, String address,
            String rfcommMethod, int peekMs) throws IOException {
        long deadline = System.currentTimeMillis() + Math.max(10, peekMs);
        int total = 0;
        byte[] buf = new byte[MAX_PREAMBLE_BYTES];
        while (total < MAX_PREAMBLE_BYTES && System.currentTimeMillis() < deadline) {
            int avail = pushback.available();
            if (avail > 0) {
                int read = pushback.read(buf, total, Math.min(avail, MAX_PREAMBLE_BYTES - total));
                if (read < 0) break;
                total += read;
            } else {
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        for (int i = total - 1; i >= 0; i--) {
            pushback.unread(buf[i] & 0xff);
        }
        if (total == 0) {
            WearDiagnostics.info("handshake_preamble address=" + address + " rfcomm=" + rfcommMethod
                    + " peer_sent=0 (immediate_connect) peek_ms=" + peekMs);
            return 0;
        }
        WearDiagnostics.info("handshake_preamble address=" + address + " rfcomm=" + rfcommMethod
                + " peer_sent=" + total + " hex=" + bytesToHex(buf, total) + " peek_ms=" + peekMs);
        return total;
    }

    public static void logOutboundFrame(String address, String kind, byte[] bytes) {
        logFrame("handshake_outbound", address, kind, bytes);
    }

    public static void logInboundFrame(String address, String kind, byte[] bytes) {
        logFrame("handshake_inbound", address, kind, bytes);
    }

    private static void logFrame(String prefix, String address, String kind, byte[] bytes) {
        int len = bytes == null ? 0 : bytes.length;
        int hexLen = Math.min(len, WearHandshakeFrameLog.MAX_HEX);
        String hex = bytes == null ? "" : bytesToHex(bytes, hexLen);
        String trunc = len > hexLen ? " trunc=true" : "";
        WearDiagnostics.info(prefix + " address=" + address + " kind=" + kind
                + " bytes=" + len + " hex=" + hex + trunc);
    }

    public static void logInboundBeforeEof(String address, String phase, byte[] bytes) {
        int len = bytes == null ? 0 : bytes.length;
        if (len == 0) {
            WearDiagnostics.info("handshake_inbound_eof address=" + address + " phase=" + phase
                    + " bytes=0");
            return;
        }
        int hexLen = Math.min(len, WearHandshakeFrameLog.MAX_HEX);
        WearDiagnostics.info("handshake_inbound_eof address=" + address + " phase=" + phase
                + " bytes=" + len + " hex=" + bytesToHex(bytes, hexLen)
                + (len > hexLen ? " trunc=true" : ""));
    }

    public static void stage(String address, String stage, String detail) {
        String line = "handshake_stage address=" + address + " stage=" + stage;
        if (detail != null && !detail.isEmpty()) {
            line += " " + detail;
        }
        WearDiagnostics.info(line);
    }

    public static IOException wrapReadFailure(String address, long startMs, EOFException e) {
        long elapsed = System.currentTimeMillis() - startMs;
        WearDiagnostics.info("handshake_read_eof address=" + address + " elapsed_ms=" + elapsed);
        return new IOException("EOF waiting for peer Connect (" + elapsed + "ms)", e);
    }
}