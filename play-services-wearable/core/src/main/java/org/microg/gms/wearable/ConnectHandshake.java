package org.microg.gms.wearable;

import android.text.TextUtils;
import android.util.Log;

import com.google.android.gms.wearable.Wearable;

import org.microg.gms.profile.Build;
import org.microg.gms.wearable.diag.WearHandshakeDiagnostics;
import org.microg.gms.wearable.diag.WearHandshakeFrameLog;
import org.microg.gms.wearable.diag.WearRfcommTiming;
import org.microg.gms.wearable.proto.Connect;
import org.microg.gms.wearable.proto.RootMessage;

import java.io.IOException;

public class ConnectHandshake {
    private static final String TAG = "WearConnectHandshake";

    /** Wear OS 5 / OPW3 advertises peerVersion=2 (#3204 baseline; was 1). */
    public static final int PEER_VERSION = 2;
    public static final int PEER_MIN_VERSION = 0;

    private ConnectHandshake() {}

    public static final class LocalIdentity {
        public final String nodeId;
        public final String nodeName;
        public final long androidId;
        public final String networkId;
        public final String packageName;
        public final boolean migrating;
        public final String migratingFromNodeId;

        public LocalIdentity(String nodeId, String nodeName, long androidId, String networkId,
                             String packageName, boolean migrating, String migratingFromNodeId) {
            this.nodeId = nodeId;
            this.nodeName = nodeName;
            this.androidId = androidId;
            this.networkId = networkId;
            this.packageName = packageName;
            this.migrating = migrating;
            this.migratingFromNodeId = migratingFromNodeId;
        }
    }

    public static Connect perform(WearableConnection connection, LocalIdentity local)
            throws IOException {
        return perform(connection, local, 0, 0);
    }

    public static Connect perform(WearableConnection connection, LocalIdentity local,
            int peerPreambleBytes) throws IOException {
        return perform(connection, local, peerPreambleBytes, 0);
    }

    /**
     * @param peerPreambleBytes bytes already queued from peer before Connect (from RFCOMM peek).
     *                          If &gt; 0, read peer {@code Connect} before writing local (OPW3 OOBE).
     * @param oobeWaitPeerMs when preamble empty, wait up to this long for watch-originated Connect
     *                       before writing local (OOBE WatchConnectionStep).
     */
    public static Connect perform(WearableConnection connection, LocalIdentity local,
            int peerPreambleBytes, int oobeWaitPeerMs) throws IOException {
        String address = connection.getRemoteAddress();
        int preamble = peerPreambleBytes;
        if (preamble <= 0 && oobeWaitPeerMs > 0) {
            WearHandshakeDiagnostics.stage(address, "oobe_wait_peer_connect",
                    "max_ms=" + oobeWaitPeerMs);
            Connect early = connection.tryReadPeerConnectWithin(oobeWaitPeerMs);
            if (early != null) {
                preamble = 1;
                WearHandshakeDiagnostics.stage(address, "oobe_wait_peer_connect",
                        "peer_connect_received_before_local_write");
                writeLocalConnect(connection, local, address);
                return early;
            }
            WearHandshakeDiagnostics.stage(address, "oobe_wait_peer_connect",
                    "timeout local_write_next");
        }
        final boolean peerFirst = preamble > 0;
        if (peerFirst) {
            WearHandshakeDiagnostics.stage(address, "peer_first_connect",
                    "preamble_bytes=" + preamble + " local_node=" + local.nodeId);
            long readStart = System.currentTimeMillis();
            try {
                Connect peer = readAndValidatePeerConnect(connection, local);
                writeLocalConnect(connection, local, address);
                return peer;
            } catch (IOException e) {
                long elapsed = System.currentTimeMillis() - readStart;
                connection.logInboundBytesBeforeFailure(address, "peer_first_read");
                WearRfcommTiming.logSocketEnd(address, "peer_first_read",
                        "read_elapsed_ms=" + elapsed + " err=" + e.getMessage());
                WearHandshakeDiagnostics.stage(address, "failed",
                        "during_peer_first_read elapsed_ms=" + elapsed + " err=" + e.getMessage());
                throw e;
            }
        }
        writeLocalConnect(connection, local, address);

        WearHandshakeDiagnostics.stage(address, "read_peer_connect", null);
        long readStart = System.currentTimeMillis();
        try {
            return readAndValidatePeerConnect(connection, local);
        } catch (IOException e) {
            long elapsed = System.currentTimeMillis() - readStart;
            connection.logInboundBytesBeforeFailure(address, "read_peer_connect");
            WearRfcommTiming.logSocketEnd(address, "read_peer_connect",
                    "read_elapsed_ms=" + elapsed + " err=" + e.getMessage());
            WearHandshakeDiagnostics.stage(address, "failed",
                    "during_read_peer_connect elapsed_ms=" + elapsed + " err=" + e.getMessage());
            throw e;
        }
    }

    private static void writeLocalConnect(WearableConnection connection, LocalIdentity local,
            String address) throws IOException {
        WearHandshakeDiagnostics.stage(address, "write_local_connect",
                "local_node=" + local.nodeId + " peer_version=" + PEER_VERSION
                        + " package=" + local.packageName);
        try {
            Connect outbound = build(local);
            RootMessage root = new RootMessage.Builder().connect(outbound).build();
            WearHandshakeFrameLog.logConnectOutbound(address, root);
            connection.writeMessage(root);
        } catch (IOException e) {
            connection.logInboundBytesBeforeFailure(address, "write_local_connect");
            WearRfcommTiming.logSocketEnd(address, "write_local_connect",
                    "err=" + e.getMessage());
            WearHandshakeDiagnostics.stage(address, "failed",
                    "during_write_local_connect err=" + e.getMessage());
            throw e;
        }
    }

    public static Connect perform(
            WearableConnection connection,
            String localNodeId, String localNodeName,
            long androidId, boolean isMigrating,
            String migratingFrom
    ) throws IOException {
        return perform(connection, new LocalIdentity(localNodeId, localNodeName, androidId,
                null, null, isMigrating, migratingFrom));
    }

    public static Connect perform(
            WearableConnection connection,
            String localNodeId, String localNodeName,
            long androidId
    ) throws IOException {
        return perform(connection, localNodeId, localNodeName,
                androidId, false, null);
    }

    public static Connect build(LocalIdentity local) {
        Connect.Builder cb = new Connect.Builder()
                .id(local.nodeId)
                .name(local.nodeName != null ? local.nodeName : local.nodeId)
                .peerAndroidId(local.androidId)
                .unknown4(3)
                .peerVersion(PEER_VERSION)
                .peerMinimumVersion(PEER_MIN_VERSION)
                .androidSdkVersion(Build.VERSION.SDK_INT);

        if (!TextUtils.isEmpty(local.networkId)) {
            cb.networkId(local.networkId);
        }

        if (!TextUtils.isEmpty(local.packageName)) {
            cb.packageName(local.packageName);
        }

        if (local.migrating) {
            cb.migrating(true);
            if (!TextUtils.isEmpty(local.migratingFromNodeId)) {
                cb.migratingFromNodeId(local.migratingFromNodeId);
            }
        }

        return cb.build();
    }

    public static Connect readValidatedPeerConnect(WearableConnection connection,
            LocalIdentity local) throws IOException {
        return readAndValidatePeerConnect(connection, local);
    }

    private static Connect readAndValidatePeerConnect(
            WearableConnection connection, LocalIdentity local
    ) throws IOException {
        RootMessage incoming = connection.readMessage();
        Log.d(TAG, "readAndValidatePeerConnect: received=" + incoming);
        if (incoming == null) {
            throw new IOException("Null message during Connect handshake");
        }
        if (incoming.connect == null) {
            String detail = "incoming_fields="
                    + (incoming.e2eHandshake != null ? "e2eHandshake " : "")
                    + (incoming.rpcRequest != null ? "rpcRequest " : "")
                    + (incoming.controlMessage != null ? "controlMessage " : "")
                    + (incoming.setDataItem != null ? "setDataItem " : "");
            throw new IOException("Peer did not start with Connect message, got: " + incoming
                    + " " + detail);
        }

        Connect peer = incoming.connect;
        WearHandshakeFrameLog.logConnectInbound(connection.getRemoteAddress(), incoming);

        if (peer.id == null || peer.id.isEmpty()) {
            throw new IOException("Peer sent an empty node id in Connect message");
        }

        checkVersionCompatibility(peer);
        checkMigrationParity(peer, local.migrating);
        checkNetworkId(peer, local);
        checkMigrationSource(peer, local);

        connection.setPeerConnect(peer);

        Log.d(TAG, "readAndValidatePeerConnect: handshake complete, peerNodeId=" + peer.id +
                " peerName=" + peer.name + " peerVersion=" + peer.peerVersion + "/" + peer.peerMinimumVersion);
        WearHandshakeDiagnostics.stage(connection.getRemoteAddress(), "complete",
                "peer_node=" + peer.id + " peer_ver=" + peer.peerVersion + "/"
                        + peer.peerMinimumVersion);
        return peer;
    }

    private static void checkVersionCompatibility(Connect peer) throws IOException {
        int peerVer = peer.peerVersion != null ? peer.peerVersion : 0;
        int peerMinVer = peer.peerMinimumVersion != null ? peer.peerMinimumVersion : 0;

        boolean incompatible = (peerVer <= 0) ? (peerVer < 0) : (peerMinVer > PEER_VERSION);

        if (incompatible) {
            throw new IOException("Protocol version mismatch - version=" + PEER_VERSION
                    + "min=" + PEER_MIN_VERSION + "; peer version=" + peerVer + " min=" + peerMinVer);
        }
    }

    private static void checkMigrationParity(Connect peer, boolean migrating) throws IOException {
        boolean peerMigrating = Boolean.TRUE.equals(peer.migrating);
        if (migrating != peerMigrating) {
            throw new IOException("isMigrating state mismatch: local=" + migrating
                    + " peer=" + peerMigrating);
        }
    }

    private static void checkNetworkId(Connect peer, LocalIdentity local) throws IOException {
        if (local.migrating) return;
        String peerNetworkId = peer.networkId;
        if (TextUtils.isEmpty(peerNetworkId) || TextUtils.isEmpty(local.networkId)) return;
        if (!local.networkId.equals(peerNetworkId)) {
            throw new IOException("networkId mismatch - expected " + local.networkId
                    + " but peer advertised " + peerNetworkId);
        }
    }

    private static void checkMigrationSource(Connect peer, LocalIdentity local) throws IOException {
        if (!local.migrating) return;
        if (!TextUtils.isEmpty(local.migratingFromNodeId)) return;
        if (TextUtils.isEmpty(peer.migratingFromNodeId)) {
            throw new IOException("Peer is migrating but Connect is missing migratingFromNodeId");
        }
    }
}
