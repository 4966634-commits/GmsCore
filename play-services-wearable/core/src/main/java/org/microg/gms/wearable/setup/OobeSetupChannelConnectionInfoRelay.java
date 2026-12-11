package org.microg.gms.wearable.setup;

import android.content.Context;
import android.content.pm.PackageManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

import org.microg.gms.wearable.channel.ChannelManager;
import org.microg.gms.wearable.channel.ChannelStateMachine;
import org.microg.gms.wearable.diag.WearDiagnostics;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * When OHealth {@code zzgfs.zza()} returns null (no telephony / malformed operator), the companion
 * never sends CONNECTION_INFO — OP3 waits on {@code RemoteConnectionInfoAdapter}. microG injects a
 * stock-shaped non-null CONNECTION_INFO on {@code /setup/channel}.
 */
public final class OobeSetupChannelConnectionInfoRelay {

    private static final long PROACTIVE_DELAY_MS = 400L;

    private final ChannelManager channelManager;
    private final ConcurrentHashMap<String, AtomicBoolean> sentForPeer = new ConcurrentHashMap<>();

    public OobeSetupChannelConnectionInfoRelay(ChannelManager channelManager) {
        this.channelManager = channelManager;
    }

    public void onSetupChannelOpened(ChannelStateMachine channel) {
        if (channel == null) return;
        String peer = channel.token.nodeId;
        sentForPeer.remove(peer);
        channelManager.getHandler().postDelayed(
                () -> maybeSendConnectionInfo(channel, peer, "proactive_open"),
                PROACTIVE_DELAY_MS);
    }

    public void onSetupChannelInbound(ChannelStateMachine channel, String peer, byte[] payload) {
        if (channel == null || peer == null || payload == null) return;
        if (OobeSetupChannelProtobuf.payloadLooksLikeGetConnectionInfo(payload)) {
            maybeSendConnectionInfo(channel, peer, "get_connection_info", true);
        }
    }

    void maybeSendConnectionInfo(ChannelStateMachine channel, String peer, String reason) {
        maybeSendConnectionInfo(channel, peer, reason, false);
    }

    void maybeSendConnectionInfo(ChannelStateMachine channel, String peer, String reason,
                                 boolean allowRepeat) {
        if (channel.connectionState != ChannelStateMachine.CONNECTION_STATE_ESTABLISHED
                && channel.connectionState != ChannelStateMachine.CONNECTION_STATE_OPEN_SENT) {
            return;
        }
        AtomicBoolean flag = sentForPeer.computeIfAbsent(peer, k -> new AtomicBoolean(false));
        if (!allowRepeat && !flag.compareAndSet(false, true)) {
            return;
        }
        if (allowRepeat) {
            flag.set(true);
        }
        ConnectionSnapshot snap = ConnectionSnapshot.fromContext(
                channelManager.getWearable().getContext());
        try {
            byte[] message = OobeSetupChannelProtobuf.encodeConnectionInfoMessage(
                    snap.mnc, snap.mcc, snap.operatorName);
            long requestId = channel.sequenceNumber++;
            boolean ok = channelManager.sendData(channel, message, true, requestId);
            if (!ok) {
                flag.set(false);
            }
            WearDiagnostics.info("oobe_connection_info_sent peer=" + peer
                    + " reason=" + reason
                    + " ok=" + ok
                    + " mcc=" + snap.mcc
                    + " mnc=" + snap.mnc
                    + " operatorLen=" + (snap.operatorName != null ? snap.operatorName.length() : 0));
        } catch (IOException e) {
            flag.set(false);
            WearDiagnostics.info("oobe_connection_info_sent peer=" + peer
                    + " reason=" + reason + " ok=false error=" + e.getMessage());
        }
    }

    void resetForTests() {
        sentForPeer.clear();
    }

    static final class ConnectionSnapshot {
        final int mnc;
        final int mcc;
        final String operatorName;

        ConnectionSnapshot(int mnc, int mcc, String operatorName) {
            this.mnc = mnc;
            this.mcc = mcc;
            this.operatorName = operatorName != null ? operatorName : "";
        }

        static ConnectionSnapshot fromContext(Context context) {
            if (context == null) {
                return placeholder();
            }
            PackageManager pm = context.getPackageManager();
            if (pm == null || !pm.hasSystemFeature(PackageManager.FEATURE_TELEPHONY)) {
                return placeholder();
            }
            TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            if (tm == null) {
                return placeholder();
            }
            String networkOperator = tm.getNetworkOperator();
            int mnc = 0;
            int mcc = 0;
            String operator = "";
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                try {
                    mcc = Integer.parseInt(networkOperator.substring(0, 3));
                    mnc = Integer.parseInt(networkOperator.substring(3));
                    if (!TextUtils.isEmpty(tm.getNetworkOperatorName())) {
                        operator = tm.getNetworkOperatorName();
                    }
                } catch (RuntimeException ignored) {
                    return placeholder();
                }
            }
            return new ConnectionSnapshot(mnc, mcc, operator);
        }

        static ConnectionSnapshot placeholder() {
            return new ConnectionSnapshot(0, 0, "");
        }
    }
}