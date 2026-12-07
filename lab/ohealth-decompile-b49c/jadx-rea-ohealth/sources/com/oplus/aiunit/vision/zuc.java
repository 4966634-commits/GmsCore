package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.IResult;
import com.oplus.aiunit.vision.huc;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040$H\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040$H\u0016¢\u0006\u0004\b'\u0010&J\u0019\u0010(\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00103J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u00103J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u00103R\u0017\u0010=\u001a\u0002098\u0006¢\u0006\f\n\u0004\b\"\u0010:\u001a\u0004\b;\u0010<R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u00040>j\b\u0012\u0004\u0012\u00020\u0004`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010@¨\u0006B"}, d2 = {"Lcom/oplus/aiunit/vision/zuc;", "Lcom/oplus/aiunit/vision/huc;", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "auto", "", "reason", "", "connectNode", "(Lcom/oplus/wearable/linkservice/sdk/Node;ZLjava/lang/String;)V", "disconnectNode", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "", "key", "createBond", "(Lcom/oplus/wearable/linkservice/sdk/Node;[BLjava/lang/String;)V", "Lcom/heytap/health/connect/rawapi/IResult;", "result", "removeBond", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;Lcom/heytap/health/connect/rawapi/IResult;)V", "Lcom/oplus/aiunit/vision/huc$a;", "listener", "d", "(Lcom/oplus/aiunit/vision/huc$a;)V", "e", "Lcom/oplus/aiunit/vision/huc$b;", "b", "(Lcom/oplus/aiunit/vision/huc$b;)V", "c", "Lcom/oplus/aiunit/vision/mvc;", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", "getBondNodes", "()Ljava/util/List;", "getConnectedNodes", "getConnectedNodesOfWearOS", "(Lcom/heytap/health/connect/rawapi/IResult;)V", IDeviceEvent.FLAG_MAC, "getWearOSNodeIdByMac", "(Ljava/lang/String;)Ljava/lang/String;", "getNodeByMac", "(Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/Node;", "getActiveNodeId", "()Ljava/lang/String;", "getCurrentConnectId", "isCurrentConnected", "()Z", "isConnected", "(Ljava/lang/String;)Z", "isStubModule", "isMainModule", "isOafEnabled", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "EMPTY_LIST", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zuc implements huc {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<Node> EMPTY_LIST = new ArrayList<>();

    public static final Unit A(IResult iResult, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.getConnectedNodesOfWearOS(iResult);
        return Unit.INSTANCE;
    }

    public static final String B(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getCurrentConnectId();
    }

    public static final Node C(String str, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getNodeByMac(str);
    }

    public static final String D(String str, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getWearOSNodeIdByMac(str);
    }

    public static final boolean E(String str, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.isConnected(str);
    }

    public static final boolean F(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.isCurrentConnected();
    }

    public static final boolean G(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.isMainModule();
    }

    public static final boolean H(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.isOafEnabled();
    }

    public static final boolean I(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.isStubModule();
    }

    public static final Unit J(String str, Node node, mvc mvcVar, IHeytap it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.notifyNodeStatus(str, node, mvcVar.getStatus());
        return Unit.INSTANCE;
    }

    public static final Unit K(Node node, String str, IResult iResult, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.removeBond(node, str, iResult);
        return Unit.INSTANCE;
    }

    public static final Unit v(Node node, boolean z, String str, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.connectNode(node, z, str);
        return Unit.INSTANCE;
    }

    public static final Unit w(Node node, byte[] bArr, String str, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.createBond(node, bArr, str);
        return Unit.INSTANCE;
    }

    public static final Unit x(Node node, String str, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.disconnectNode(node, str);
        return Unit.INSTANCE;
    }

    public static final List y(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getBondNodes();
    }

    public static final List z(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getConnectedNodes();
    }

    @Override // com.oplus.aiunit.vision.huc
    public void a(@NotNull final String reason, @NotNull final Node node, @NotNull final mvc status) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(status, "status");
        this.lCbManager.k("notifyNodeStatus", Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.luc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.J(reason, node, status, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    public void b(@NotNull huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.o0(listener);
    }

    @Override // com.oplus.aiunit.vision.huc
    public void c(@NotNull huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.y0(listener);
    }

    @Override // com.oplus.aiunit.vision.huc
    public void connectNode(@NotNull final Node node, final boolean auto, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lCbManager.l("connectNode", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.xuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.v(node, auto, reason, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    public void createBond(@NotNull final Node node, @NotNull final byte[] key, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lCbManager.l("createBond", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.juc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.w(node, key, reason, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    public void d(@NotNull huc.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.W(listener);
    }

    @Override // com.oplus.aiunit.vision.huc
    public void disconnectNode(@NotNull final Node node, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lCbManager.l("disconnectNode", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.puc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.x(node, reason, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    public void e(@NotNull huc.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.x0(listener);
    }

    @Override // com.oplus.aiunit.vision.huc
    @Nullable
    public String getActiveNodeId() {
        return this.lCbManager.X();
    }

    @Override // com.oplus.aiunit.vision.huc
    @NotNull
    public List<Node> getBondNodes() {
        Object objL = this.lCbManager.l("getBondNodes", true, this.EMPTY_LIST, new Function1() { // from class: com.oplus.aiunit.vision.iuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.y((IHeytap) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objL, "invokeIHeytap(...)");
        return (List) objL;
    }

    @Override // com.oplus.aiunit.vision.huc
    @NotNull
    public List<Node> getConnectedNodes() {
        Object objK = this.lCbManager.k("getConnectedNodes", this.EMPTY_LIST, new Function1() { // from class: com.oplus.aiunit.vision.vuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.z((IHeytap) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objK, "invokeIHeytap(...)");
        return (List) objK;
    }

    @Override // com.oplus.aiunit.vision.huc
    public void getConnectedNodesOfWearOS(@Nullable final IResult result) {
        this.lCbManager.l("getConnectedNodesOfWearOS", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.ouc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.A(result, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    @Nullable
    public String getCurrentConnectId() {
        String strZ = this.lCbManager.Z();
        return strZ != null ? strZ : (String) this.lCbManager.k("getCurrentConnectId", null, new Function1() { // from class: com.oplus.aiunit.vision.quc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.B((IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    @Nullable
    public Node getNodeByMac(@Nullable final String mac) {
        if (mac == null) {
            return null;
        }
        return (Node) this.lCbManager.l("getNodeByMac", true, null, new Function1() { // from class: com.oplus.aiunit.vision.tuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.C(mac, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    @Nullable
    public String getWearOSNodeIdByMac(@Nullable final String mac) {
        return (String) this.lCbManager.l("getWearOSNodeIdByMac", true, null, new Function1() { // from class: com.oplus.aiunit.vision.muc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.D(mac, (IHeytap) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.huc
    public boolean isConnected(@Nullable final String mac) {
        if (mac == null) {
            return false;
        }
        Boolean boolK0 = this.lCbManager.k0(mac);
        return boolK0 != null ? boolK0.booleanValue() : ((Boolean) this.lCbManager.k("isConnected", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.uuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(zuc.E(mac, (IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.huc
    public boolean isCurrentConnected() {
        Boolean boolL0 = this.lCbManager.l0();
        return boolL0 != null ? boolL0.booleanValue() : ((Boolean) this.lCbManager.k("isCurrentConnected", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.ruc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(zuc.F((IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.huc
    public boolean isMainModule() {
        Boolean boolM0 = this.lCbManager.m0();
        return boolM0 != null ? boolM0.booleanValue() : ((Boolean) this.lCbManager.k("isMainModule", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.kuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(zuc.G((IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.huc
    public boolean isOafEnabled() {
        return ((Boolean) this.lCbManager.l("isOafEnabled", true, Boolean.TRUE, new Function1() { // from class: com.oplus.aiunit.vision.nuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(zuc.H((IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.huc
    public boolean isStubModule() {
        Boolean boolN0 = this.lCbManager.n0();
        return boolN0 != null ? boolN0.booleanValue() : ((Boolean) this.lCbManager.k("isStubModule", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.suc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(zuc.I((IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.huc
    public void removeBond(@NotNull final Node node, @NotNull final String reason, @Nullable final IResult result) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lCbManager.l("removeBond", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.wuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zuc.K(node, reason, result, (IHeytap) obj);
            }
        });
    }
}
