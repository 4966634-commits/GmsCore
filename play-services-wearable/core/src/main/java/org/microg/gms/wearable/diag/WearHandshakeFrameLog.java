/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import org.microg.gms.wearable.WearableConnection;
import org.microg.gms.wearable.proto.MessagePiece;
import org.microg.gms.wearable.proto.RootMessage;

import okio.ByteString;

/** Logs on-wire Wear RFCOMM frames for hardware handshake debugging. */
public final class WearHandshakeFrameLog {
    static final int MAX_HEX = 512;

    private WearHandshakeFrameLog() {}

    /** First {@link RootMessage} Connect piece: 4-byte BE length + Wire {@link MessagePiece}. */
    public static void logConnectInbound(String address, RootMessage root) {
        try {
            byte[] rootBytes = RootMessage.ADAPTER.encode(root);
            WearHandshakeDiagnostics.logInboundFrame(address, "connect_inbound_root_protobuf",
                    rootBytes);
        } catch (Exception e) {
            WearDiagnostics.info("handshake_inbound_log_failed address=" + address
                    + " err=" + e.getMessage());
        }
    }

    public static void logConnectOutbound(String address, RootMessage root) {
        try {
            byte[] rootBytes = RootMessage.ADAPTER.encode(root);
            MessagePiece piece = new MessagePiece.Builder()
                    .data(ByteString.of(rootBytes))
                    .digest(WearableConnection.calculateDigest(rootBytes))
                    .thisPiece(1)
                    .totalPieces(1)
                    .queueId(0)
                    .build();
            byte[] pieceBytes = MessagePiece.ADAPTER.encode(piece);
            byte[] wire = lengthPrefixed(pieceBytes);
            WearHandshakeDiagnostics.logOutboundFrame(address, "connect_messagepiece", wire);
            WearHandshakeDiagnostics.logOutboundFrame(address, "connect_root_protobuf", rootBytes);
        } catch (Exception e) {
            WearDiagnostics.info("handshake_outbound_log_failed address=" + address
                    + " kind=connect err=" + e.getMessage());
        }
    }

    public static void logUkey2Selector(String address, byte selectorByte) {
        WearHandshakeDiagnostics.logOutboundFrame(address, "ukey2_selector",
                new byte[] { selectorByte });
    }

    /** UKEY2 {@code Ukey2Message} frame as sent on RFCOMM: BE int32 length + payload. */
    public static void logUkey2LengthPrefixed(String address, String kind, byte[] payload) {
        WearHandshakeDiagnostics.logOutboundFrame(address, kind, lengthPrefixed(payload));
    }

    static byte[] lengthPrefixed(byte[] payload) {
        byte[] wire = new byte[4 + payload.length];
        wire[0] = (byte) ((payload.length >> 24) & 0xff);
        wire[1] = (byte) ((payload.length >> 16) & 0xff);
        wire[2] = (byte) ((payload.length >> 8) & 0xff);
        wire[3] = (byte) (payload.length & 0xff);
        System.arraycopy(payload, 0, wire, 4, payload.length);
        return wire;
    }
}