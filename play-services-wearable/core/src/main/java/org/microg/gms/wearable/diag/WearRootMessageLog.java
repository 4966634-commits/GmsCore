/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable.diag;

import org.microg.gms.wearable.proto.RootMessage;
import org.microg.gms.wearable.proto.SetDataItem;

/** Logs Wear RFCOMM {@link RootMessage} types for hardware sessions. */
public final class WearRootMessageLog {
    private WearRootMessageLog() {}

    public static void logInbound(String peerNodeId, RootMessage message) {
        log("in", peerNodeId, message);
    }

    public static void logOutbound(String peerNodeId, RootMessage message) {
        log("out", peerNodeId, message);
    }

    private static void log(String direction, String peerNodeId, RootMessage message) {
        if (message == null) return;
        String kind = describe(message);
        String extra = extra(message);
        WearDiagnostics.info("wear_msg_" + direction + " peer=" + peerNodeId
                + " kind=" + kind + extra);
    }

    private static String describe(RootMessage m) {
        if (m.connect != null) return "connect";
        if (m.syncStart != null) return "syncStart";
        if (m.setDataItem != null) return "setDataItem";
        if (m.ackAsset != null) return "ackAsset";
        if (m.setAsset != null) return "setAsset";
        if (m.fetchAsset != null) return "fetchAsset";
        if (m.heartbeat != null) return "heartbeat";
        if (m.controlMessage != null) return "control type=" + m.controlMessage.type;
        if (m.rpcRequest != null) return "rpcRequest";
        if (m.rpcServiceRequest != null) return "rpcServiceRequest";
        if (m.e2eHandshake != null) return "e2eHandshake";
        if (m.channelRequest != null) return "channelRequest";
        if (m.filePiece != null) return "filePiece";
        return "unknown";
    }

    private static String extra(RootMessage m) {
        if (m.setDataItem != null) {
            SetDataItem s = m.setDataItem;
            String path = s.uri != null ? s.uri : "";
            return " path=" + path + " seq=" + s.seqId;
        }
        if (m.syncStart != null) {
            return " version=" + m.syncStart.version + " receivedSeqId="
                    + m.syncStart.receivedSeqId;
        }
        if (m.controlMessage != null && m.controlMessage.accountMatching != null) {
            return " acct_match_type=" + m.controlMessage.accountMatching.type;
        }
        return "";
    }
}