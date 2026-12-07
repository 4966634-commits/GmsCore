package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import android.os.RemoteException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.ConnectManager;
import com.heytap.health.connect.rawapi.ExtsKt;
import com.heytap.health.connect.rawapi.IHNodeStatusChanged;
import com.heytap.health.connect.rawapi.IResult;
import com.heytap.health.oaf.OAF;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.hp2;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.z9d;
import com.oplus.wearable.linkservice.WearableApiManager;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0014\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J \u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J \u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!H\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100#H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100#H\u0016J\u0012\u0010%\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010&\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0014\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016J\u0014\u0010)\u001a\u0004\u0018\u00010\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010*\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010+\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010,\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010-\u001a\u00020\u0019H\u0016J\u0012\u0010.\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010/\u001a\u00020\u0019H\u0016J\b\u00100\u001a\u00020\u0019H\u0016J\b\u00101\u001a\u00020\u0019H\u0016J\u0010\u00102\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0016J\u0018\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u00020\u0019H\u0016R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/heytap/health/connect/rawapi/host/H2Node;", "Lcom/heytap/health/connect/rawapi/host/H1RunMode;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "TAG", "createBond", "", "node", "Lcom/oplus/wearable/linkservice/sdk/Node;", "key", "", "reason", "removeBond", "callback", "Lcom/heytap/health/connect/rawapi/IResult;", "connectNode", "auto", "", "disconnectNode", "monitorStatus", "nodeStatusChanged", "Lcom/heytap/health/connect/rawapi/IHNodeStatusChanged;", "unMonitorStatus", "notifyNodeStatus", "status", "", "getBondNodes", "", "getConnectedNodes", "getConnectedNodesOfWearOS", "getBondNodesOfWearOS", "getWearOSNodeIdByMac", IDeviceEvent.FLAG_MAC, "getNodeByMac", "setActiveDevice", "getActiveNodeId", "getCurrentConnectId", "isCurrentConnected", "isConnected", "isOafEnabled", "isStubModule", "isMainModule", "getDeviceSerect", "associateWearOSNodeId", "nodeId", "wearosId", "isSupportDynamicRegisterAgent", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class H2Node extends H1RunMode {

    @NotNull
    private final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H2Node(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        super(mContext, mPkgName, mOlink, mOaf);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
        this.TAG = "NodeHost";
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void associateWearOSNodeId(@NotNull String nodeId, @NotNull String wearosId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(wearosId, "wearosId");
        getMOaf().h(nodeId, wearosId);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void connectNode(@NotNull Node node, boolean auto, @NotNull String reason) throws RemoteException {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        r6p.d(this.TAG, "connectNode: " + reason);
        setActiveDevice(node.getNodeId());
        if (ConnectManager.a.F(node)) {
            getMOlink().u().connect(getMPkgName(), node, auto);
        } else {
            getMOaf().k.connectNode(node, true, false, null, reason);
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void createBond(@NotNull Node node, @NotNull byte[] key, @Nullable String reason) throws RemoteException {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(key, "key");
        r6p.d(this.TAG, "createBond: " + reason);
        setActiveDevice(node.getNodeId());
        ConnectManager connectManager = ConnectManager.a;
        connectManager.k(node);
        if (connectManager.F(node)) {
            getMOlink().u().createBond(getMPkgName(), node, key);
        } else {
            getMOaf().k.connectNode(node, false, true, key, reason);
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void disconnectNode(@NotNull Node node, @NotNull String reason) throws RemoteException {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        r6p.d(this.TAG, "disconnectNode: " + reason);
        if (ConnectManager.a.F(node)) {
            getMOlink().u().disconnect(getMPkgName(), node);
        } else {
            getMOaf().k.disconnectNode(node, false, reason);
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @Nullable
    public String getActiveNodeId() {
        return ConnectManager.a.m();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @NotNull
    public List<Node> getBondNodes() {
        return ConnectManager.a.n();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void getBondNodesOfWearOS(@Nullable IResult callback) throws RemoteException {
        getMOlink().u().getBondNodesOfWearOS(getMPkgName(), ExtsKt.d(callback));
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @NotNull
    public List<Node> getConnectedNodes() {
        return ConnectManager.a.o();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void getConnectedNodesOfWearOS(@Nullable IResult callback) throws RemoteException {
        getMOlink().u().getConnectedNodesOfWearOS(getMPkgName(), ExtsKt.d(callback));
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @Nullable
    public String getCurrentConnectId() {
        ConnectManager connectManager = ConnectManager.a;
        if (isConnected(connectManager.m())) {
            return connectManager.m();
        }
        return null;
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @NotNull
    public String getDeviceSerect(@NotNull String mac) {
        String strL;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Node nodeByMac = getNodeByMac(mac);
        return (nodeByMac == null || (strL = hp2.m().l(nodeByMac)) == null) ? "" : strL;
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @Nullable
    public Node getNodeByMac(@Nullable String mac) {
        return ConnectManager.a.q(mac);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    @Nullable
    public String getWearOSNodeIdByMac(@Nullable String mac) {
        return getMOlink().u().getWearOSNodeIdByMac(getMPkgName(), mac);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean isConnected(@Nullable String mac) {
        return ConnectManager.a.C(mac);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean isCurrentConnected() {
        return ConnectManager.a.D();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean isMainModule() {
        Node nodeByMac = getNodeByMac(getActiveNodeId());
        if (nodeByMac == null) {
            return false;
        }
        return nodeByMac.isMainModule();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean isOafEnabled() {
        return z9d.INSTANCE.a().i();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean isStubModule() {
        Node nodeByMac = getNodeByMac(getActiveNodeId());
        if (nodeByMac == null) {
            return false;
        }
        return nodeByMac.isStubModule();
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean isSupportDynamicRegisterAgent() {
        if (OAF.isUseSystemOaf(jf8.a())) {
            return getMOaf().j().isSupportDynamicRegisterAgent();
        }
        return true;
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void monitorStatus(@NotNull IHNodeStatusChanged nodeStatusChanged) {
        Intrinsics.checkNotNullParameter(nodeStatusChanged, "nodeStatusChanged");
        k13.i.j(nodeStatusChanged);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void notifyNodeStatus(@NotNull String reason, @NotNull Node node, int status) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(node, "node");
        k13.i.o(reason, node, mvc.INSTANCE.a(status));
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void removeBond(@NotNull Node node, @NotNull String reason, @Nullable IResult callback) throws RemoteException {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        r6p.d(this.TAG, "removeBond: " + reason);
        ConnectManager connectManager = ConnectManager.a;
        connectManager.G(node);
        if (connectManager.F(node)) {
            getMOlink().u().removeBond(getMPkgName(), node, ExtsKt.a(callback));
        } else {
            getMOaf().k.disconnectNode(node, true, reason);
        }
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void setActiveDevice(@Nullable String mac) {
        ConnectManager.a.J(mac);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void unMonitorStatus(@NotNull IHNodeStatusChanged nodeStatusChanged) {
        Intrinsics.checkNotNullParameter(nodeStatusChanged, "nodeStatusChanged");
        k13.i.t(nodeStatusChanged);
    }
}
