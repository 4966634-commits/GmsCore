package com.heytap.health.connect.rawapi.impl.listener;

import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.impl.listener.LM2Node;
import com.heytap.health.connect.rawapi.util.LockedHashMap;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001C\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0017¢\u0006\u0004\b \u0010\u0003J\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\"J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b$\u0010\u0013J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0013J\u000f\u0010&\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u0004\u0018\u00010(¢\u0006\u0004\b,\u0010*J\u0017\u0010.\u001a\u0004\u0018\u00010(2\u0006\u0010-\u001a\u00020\f¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b0\u0010'R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u00102R&\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0015048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b;\u0010<R0\u0010B\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0>j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b`?8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/heytap/health/connect/rawapi/impl/listener/LM2Node;", "Lcom/heytap/health/connect/rawapi/impl/listener/LM1RunMode;", "<init>", "()V", "", "i0", "Lcom/oplus/aiunit/vision/mvc;", "status", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "r0", "(Lcom/oplus/aiunit/vision/mvc;Lcom/oplus/wearable/linkservice/sdk/Node;)V", "", "reason", "q0", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Lcom/oplus/aiunit/vision/huc$a;", "listener", "f0", "(Lcom/oplus/aiunit/vision/huc$a;)V", "Lcom/oplus/aiunit/vision/huc$b;", "Landroid/util/ArraySet;", "interests", "a0", "(Lcom/oplus/aiunit/vision/huc$b;Landroid/util/ArraySet;)V", "Ljava/io/PrintWriter;", "writer", "", "param", "dumpWithParam", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, "n", "o0", "(Lcom/oplus/aiunit/vision/huc$b;)V", "y0", ExifInterface.LONGITUDE_WEST, "x0", "Z", "()Ljava/lang/String;", "", "l0", "()Ljava/lang/Boolean;", "n0", "m0", IDeviceEvent.FLAG_MAC, "k0", "(Ljava/lang/String;)Ljava/lang/Boolean;", "X", "o", "Landroid/util/ArraySet;", "mPeerListenerHolder", "Lcom/heytap/health/connect/rawapi/util/LockedHashMap;", TtmlNode.TAG_P, "Lcom/heytap/health/connect/rawapi/util/LockedHashMap;", "mNodeStatusCallbackHolder", "q", "Ljava/lang/String;", "mCurrentConnectNodeId", "r", "Lcom/oplus/wearable/linkservice/sdk/Node;", "mBondConnectNode", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/HashMap;", "mConnectedNodes", "com/heytap/health/connect/rawapi/impl/listener/LM2Node$mNodeStatusCallback$1", "t", "Lcom/heytap/health/connect/rawapi/impl/listener/LM2Node$mNodeStatusCallback$1;", "mNodeStatusCallback", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM2Node.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM2Node.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM2Node\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,473:1\n216#2,2:474\n216#2,2:476\n216#2,2:487\n1869#3,2:478\n1869#3,2:489\n1869#3,2:498\n1869#3,2:500\n536#4:480\n521#4,6:481\n536#4:491\n521#4,6:492\n*S KotlinDebug\n*F\n+ 1 LM2Node.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM2Node\n*L\n53#1:474,2\n58#1:476,2\n264#1:487,2\n63#1:478,2\n93#1:489,2\n118#1:498,2\n124#1:500,2\n258#1:480\n258#1:481,6\n102#1:491\n102#1:492,6\n*E\n"})
/* loaded from: classes8.dex */
public abstract class LM2Node extends LM1RunMode {

    /* renamed from: q, reason: from kotlin metadata */
    @GuardedBy("mNodeStatusCallbackHolder")
    @Nullable
    public String mCurrentConnectNodeId;

    /* renamed from: r, reason: from kotlin metadata */
    @GuardedBy("mNodeStatusCallbackHolder")
    @Nullable
    public Node mBondConnectNode;

    /* renamed from: o, reason: from kotlin metadata */
    @GuardedBy("mNodeStatusCallbackHolder")
    @NotNull
    public final ArraySet<huc.a> mPeerListenerHolder = new ArraySet<>();

    /* renamed from: p, reason: from kotlin metadata */
    @GuardedBy("mNodeStatusCallbackHolder")
    @NotNull
    public final LockedHashMap<huc.b, ArraySet<mvc>> mNodeStatusCallbackHolder = new LockedHashMap<>();

    /* renamed from: s, reason: from kotlin metadata */
    @GuardedBy("mNodeStatusCallbackHolder")
    @NotNull
    public final HashMap<String, Node> mConnectedNodes = new HashMap<>();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final LM2Node$mNodeStatusCallback$1 mNodeStatusCallback = new LM2Node$mNodeStatusCallback$1(this);

    public static final String Y(IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.getActiveNodeId();
    }

    public static final void b0(final huc.b bVar, final Node node) {
        LM0Heytap.q("handListenerAdded: NodeConn", bVar, new Function0() { // from class: com.oplus.aiunit.vision.xna
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LM2Node.c0(bVar, node);
            }
        });
    }

    public static final Unit c0(huc.b bVar, Node node) {
        bVar.J(node, mvc.e.e);
        return Unit.INSTANCE;
    }

    public static final void d0(final huc.b bVar, final Node node) {
        LM0Heytap.q("handListenerAdded: BondConn", bVar, new Function0() { // from class: com.oplus.aiunit.vision.wna
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LM2Node.e0(bVar, node);
            }
        });
    }

    public static final Unit e0(huc.b bVar, Node node) {
        bVar.J(node, mvc.e.e);
        return Unit.INSTANCE;
    }

    public static final void g0(final huc.a aVar, final Node node) {
        LM0Heytap.q("handPeerConnected: NodeConn", aVar, new Function0() { // from class: com.oplus.aiunit.vision.una
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LM2Node.h0(aVar, node);
            }
        });
    }

    public static final Unit h0(huc.a aVar, Node node) {
        aVar.onPeerConnected(node);
        return Unit.INSTANCE;
    }

    public static final void j0(LM2Node lM2Node) {
        try {
            lM2Node.mNodeStatusCallbackHolder.writeLock();
            Iterator<Map.Entry<String, Node>> it = lM2Node.mConnectedNodes.entrySet().iterator();
            while (it.hasNext()) {
                Node value = it.next().getValue();
                Module mainModule = value.getMainModule();
                if (mainModule != null) {
                    mainModule.setState(3);
                }
                Module stubModule = value.getStubModule();
                if (stubModule != null) {
                    stubModule.setState(3);
                }
                it.remove();
                lM2Node.q0("remote died", value, mvc.f.e);
            }
            lM2Node.mNodeStatusCallbackHolder.writeUnLock();
        } catch (Throwable th) {
            lM2Node.mNodeStatusCallbackHolder.writeUnLock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit p0(huc.b bVar, Ref.ObjectRef objectRef) {
        bVar.getInterestingStatus((ArraySet) objectRef.element);
        return Unit.INSTANCE;
    }

    public static final Unit s0(huc.b bVar, Node node, mvc mvcVar) {
        r6p.a("ListenerManager", "onStatusChange, dispatch onNodeStatusChanged to -> " + bVar);
        bVar.J(node, mvcVar);
        return Unit.INSTANCE;
    }

    public static final void t0(final LM2Node lM2Node) {
        r6p.d("ListenerManager", "onConnect: monitorStatus once " + c0f.a());
        lM2Node.l("monitorStatus0", true, Unit.INSTANCE, new Function1() { // from class: com.oplus.aiunit.vision.mna
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM2Node.u0(this.i, (IHeytap) obj);
            }
        });
        List<Node> list = (List) lM2Node.l("connectedNodes", true, null, new Function1() { // from class: com.oplus.aiunit.vision.nna
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM2Node.v0((IHeytap) obj);
            }
        });
        String str = (String) lM2Node.l("activeNodeId", true, null, new Function1() { // from class: com.oplus.aiunit.vision.ona
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM2Node.w0((IHeytap) obj);
            }
        });
        try {
            lM2Node.mNodeStatusCallbackHolder.readLock();
            lM2Node.mCurrentConnectNodeId = str;
            r6p.d("ListenerManager", "onConnect: activeNodeId: " + d7b.a(str));
            if (list != null) {
                for (Node node : list) {
                    lM2Node.mConnectedNodes.put(node.getNodeId(), node);
                    r6p.d("ListenerManager", "onConnect: mConnectedNodes: " + d7b.a(node.getNodeId()));
                }
            }
            new LinkedHashSet();
            ArraySet<huc.a> arraySet = new ArraySet();
            try {
                lM2Node.mNodeStatusCallbackHolder.readLock();
                LockedHashMap<huc.b, ArraySet<mvc>> lockedHashMap = lM2Node.mNodeStatusCallbackHolder;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<huc.b, ArraySet<mvc>> entry : lockedHashMap.entrySet()) {
                    if (entry.getValue().contains(mvc.e.e)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set<huc.b> setKeySet = linkedHashMap.keySet();
                arraySet.addAll((ArraySet) lM2Node.mPeerListenerHolder);
                lM2Node.mNodeStatusCallbackHolder.readUnLock();
                Boolean boolL0 = lM2Node.l0();
                if (!Intrinsics.areEqual(boolL0, Boolean.TRUE) || lM2Node.mConnectedNodes.isEmpty()) {
                    r6p.d("ListenerManager", "onConnect: no dispatch state , isConnected:" + boolL0);
                } else {
                    Collection<Node> collectionValues = lM2Node.mConnectedNodes.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    Object objFirst = CollectionsKt.first(collectionValues);
                    Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                    Node node2 = (Node) objFirst;
                    String strA = d7b.a(node2.getNodeId());
                    if (!setKeySet.isEmpty()) {
                        for (huc.b bVar : setKeySet) {
                            r6p.d("ListenerManager", "onConnect: dispatch onNodeStatusChanged: " + strA + " to " + bVar);
                            bVar.J(node2, mvc.e.e);
                        }
                    }
                    if (!arraySet.isEmpty()) {
                        for (huc.a aVar : arraySet) {
                            r6p.d("ListenerManager", "onConnect: dispatch onPeerConnected: " + strA + " to " + aVar);
                            aVar.onPeerConnected(node2);
                        }
                    }
                }
            } finally {
                lM2Node.mNodeStatusCallbackHolder.readUnLock();
            }
        } catch (Throwable th) {
            lM2Node.mNodeStatusCallbackHolder.readUnLock();
            throw th;
        }
    }

    public static final Unit u0(LM2Node lM2Node, IHeytap iHeytap) throws RemoteException {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        iHeytap.monitorStatus(lM2Node.mNodeStatusCallback);
        return Unit.INSTANCE;
    }

    public static final List v0(IHeytap heytap2) {
        Intrinsics.checkNotNullParameter(heytap2, "heytap");
        return heytap2.getConnectedNodes();
    }

    public static final String w0(IHeytap heytap2) {
        Intrinsics.checkNotNullParameter(heytap2, "heytap");
        return heytap2.getActiveNodeId();
    }

    public final void W(@NotNull huc.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mNodeStatusCallbackHolder.writeLock();
            this.mPeerListenerHolder.add(listener);
            f0(listener);
        } finally {
            this.mNodeStatusCallbackHolder.writeUnLock();
        }
    }

    @Nullable
    public final String X() {
        return (String) k("getActiveNodeId", null, new Function1() { // from class: com.oplus.aiunit.vision.pna
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LM2Node.Y((IHeytap) obj);
            }
        });
    }

    @Nullable
    public final String Z() {
        if (this.mCurrentConnectNodeId == null) {
            return null;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return null;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            if (!TextUtils.equals(this.mCurrentConnectNodeId, node.getNodeId()) || !node.isConnected()) {
                return null;
            }
            r6p.d("ListenerManager", "getCurrentConnectId: ");
            return node.getNodeId();
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    public final void a0(final huc.b listener, ArraySet<mvc> interests) {
        r6p.d("ListenerManager", "handListenerAdded: id:" + d7b.a(this.mCurrentConnectNodeId));
        if (this.mCurrentConnectNodeId == null) {
            return;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            final Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            r6p.d("ListenerManager", "handListenerAdded: isConnected:" + node.isConnected());
            if ((interests.contains(mvc.e.e) || interests.contains(mvc.g.e)) && TextUtils.equals(this.mCurrentConnectNodeId, node.getNodeId()) && node.isConnected()) {
                r6p.d("ListenerManager", "handListenerAdded: NodeConn to " + listener);
                getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.rna
                    @Override // java.lang.Runnable
                    public final void run() {
                        LM2Node.b0(listener, node);
                    }
                });
            }
            final Node node2 = this.mBondConnectNode;
            if (node2 != null && interests.contains(mvc.a.e) && TextUtils.equals(this.mCurrentConnectNodeId, node2.getNodeId()) && node2.isConnected()) {
                r6p.d("ListenerManager", "handListenerAdded: BondConn to " + listener);
                getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.sna
                    @Override // java.lang.Runnable
                    public final void run() {
                        LM2Node.d0(listener, node2);
                    }
                });
            }
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap, com.oplus.health.apiprovider.ClientManager.b
    public void dumpWithParam(@NotNull PrintWriter writer, @Nullable String[] param) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.dumpWithParam(writer, param);
        try {
            writer.println("mCurrentConnectNodeId: " + d7b.a(this.mCurrentConnectNodeId));
            this.mNodeStatusCallbackHolder.readLock();
            writer.println("mConnectedNodes size: " + this.mConnectedNodes.size());
            for (Map.Entry<String, Node> entry : this.mConnectedNodes.entrySet()) {
                writer.append("    ").append((CharSequence) ("connectedNode: " + d7b.a(entry.getKey()))).append('\n');
            }
            writer.println("mNodeStatusCallbackHolder: " + this.mNodeStatusCallbackHolder.size());
            for (Map.Entry<huc.b, ArraySet<mvc>> entry2 : this.mNodeStatusCallbackHolder.entrySet()) {
                writer.append("    ").append((CharSequence) entry2.getKey().toString()).append(" interest:").append((CharSequence) entry2.getValue().toString()).append('\n');
            }
            writer.println("mPeerListenerHolder: " + this.mPeerListenerHolder.size());
            Iterator<T> it = this.mPeerListenerHolder.iterator();
            while (it.hasNext()) {
                writer.append("    ").append((CharSequence) ((huc.a) it.next()).toString()).append('\n');
            }
            this.mNodeStatusCallbackHolder.readUnLock();
        } catch (Throwable th) {
            this.mNodeStatusCallbackHolder.readUnLock();
            throw th;
        }
    }

    public final void f0(final huc.a listener) {
        r6p.d("ListenerManager", "handPeerListenerAdded: id:" + d7b.a(this.mCurrentConnectNodeId));
        if (this.mCurrentConnectNodeId == null) {
            return;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            final Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            r6p.d("ListenerManager", "handPeerListenerAdded: isConnected:" + node.isConnected());
            if (node.isConnected()) {
                r6p.d("ListenerManager", "handPeerConnected: NodeConn to " + listener);
                getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.qna
                    @Override // java.lang.Runnable
                    public final void run() {
                        LM2Node.g0(listener, node);
                    }
                });
            }
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    @GuardedBy("mNodeStatusCallbackHolder")
    public final void i0() {
        getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.vna
            @Override // java.lang.Runnable
            public final void run() {
                LM2Node.j0(this.i);
            }
        });
    }

    @Nullable
    public final Boolean k0(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (this.mCurrentConnectNodeId == null) {
            return null;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return null;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            if (TextUtils.equals(mac, node.getNodeId())) {
                return Boolean.valueOf(node.isConnected());
            }
            return null;
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    @Nullable
    public final Boolean l0() {
        if (this.mCurrentConnectNodeId == null) {
            return null;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return null;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            if (TextUtils.equals(this.mCurrentConnectNodeId, node.getNodeId())) {
                return Boolean.valueOf(node.isConnected());
            }
            return null;
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM1RunMode, com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void m() {
        super.m();
        getMClientExecutor().g(new Runnable() { // from class: com.oplus.aiunit.vision.lna
            @Override // java.lang.Runnable
            public final void run() {
                LM2Node.t0(this.i);
            }
        });
    }

    @Nullable
    public final Boolean m0() {
        if (this.mCurrentConnectNodeId == null) {
            return null;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return null;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            if (TextUtils.equals(this.mCurrentConnectNodeId, node.getNodeId())) {
                return Boolean.valueOf(node.isMainModule());
            }
            return null;
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    @Override // com.heytap.health.connect.rawapi.impl.listener.LM0Heytap
    @CallSuper
    public void n() {
        super.n();
        try {
            this.mNodeStatusCallbackHolder.writeLock();
            this.mCurrentConnectNodeId = null;
            i0();
        } finally {
            this.mNodeStatusCallbackHolder.writeUnLock();
        }
    }

    @Nullable
    public final Boolean n0() {
        if (this.mCurrentConnectNodeId == null) {
            return null;
        }
        try {
            this.mNodeStatusCallbackHolder.readLock();
            Node node = this.mConnectedNodes.get(this.mCurrentConnectNodeId);
            if (node == null) {
                return null;
            }
            this.mNodeStatusCallbackHolder.readUnLock();
            if (TextUtils.equals(this.mCurrentConnectNodeId, node.getNodeId())) {
                return Boolean.valueOf(node.isStubModule());
            }
            return null;
        } finally {
            this.mNodeStatusCallbackHolder.readUnLock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, android.util.ArraySet, java.lang.Object] */
    public final void o0(@NotNull final huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mNodeStatusCallbackHolder.writeLock();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r1 = this.mNodeStatusCallbackHolder.get(listener);
            objectRef.element = r1;
            if (r1 == 0) {
                ?? arraySet = new ArraySet();
                objectRef.element = arraySet;
                this.mNodeStatusCallbackHolder.put(listener, arraySet);
            }
            LM0Heytap.q("getInterestingStatus", listener, new Function0() { // from class: com.oplus.aiunit.vision.kna
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LM2Node.p0(listener, objectRef);
                }
            });
            a0(listener, (ArraySet) objectRef.element);
            this.mNodeStatusCallbackHolder.writeUnLock();
        } catch (Throwable th) {
            this.mNodeStatusCallbackHolder.writeUnLock();
            throw th;
        }
    }

    public final void q0(String reason, Node node, mvc status) {
        r6p.d("ListenerManager", reason + ": post Status " + mvc.a.e + " " + node);
        this.mNodeStatusCallback.onStatusChange(node, status.getStatus());
    }

    public final void r0(final mvc status, final Node node) {
        try {
            this.mNodeStatusCallbackHolder.readLock();
            LockedHashMap<huc.b, ArraySet<mvc>> lockedHashMap = this.mNodeStatusCallbackHolder;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<huc.b, ArraySet<mvc>> entry : lockedHashMap.entrySet()) {
                if (entry.getValue().contains(status)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map mutableMap = MapsKt.toMutableMap(linkedHashMap);
            this.mNodeStatusCallbackHolder.readUnLock();
            Iterator it = mutableMap.entrySet().iterator();
            while (it.hasNext()) {
                final huc.b bVar = (huc.b) ((Map.Entry) it.next()).getKey();
                LM0Heytap.q("onNodeStatusChanged", bVar, new Function0() { // from class: com.oplus.aiunit.vision.tna
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LM2Node.s0(bVar, node, status);
                    }
                });
            }
        } catch (Throwable th) {
            this.mNodeStatusCallbackHolder.readUnLock();
            throw th;
        }
    }

    public final void x0(@NotNull huc.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mNodeStatusCallbackHolder.writeLock();
            this.mPeerListenerHolder.remove(listener);
        } finally {
            this.mNodeStatusCallbackHolder.writeUnLock();
        }
    }

    public final void y0(@NotNull huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            this.mNodeStatusCallbackHolder.writeLock();
            ArraySet<mvc> arraySet = this.mNodeStatusCallbackHolder.get(listener);
            if (arraySet != null) {
                arraySet.clear();
            }
            if (arraySet != null && arraySet.isEmpty()) {
                this.mNodeStatusCallbackHolder.remove(listener);
            }
            this.mNodeStatusCallbackHolder.writeUnLock();
        } catch (Throwable th) {
            this.mNodeStatusCallbackHolder.writeUnLock();
            throw th;
        }
    }
}
