package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.ArraySet;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.gms.wearable.Wearable;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.protocol.dm.DMProto$ActionData;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.s4c;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001b\u0010!\u001a\u0004\u0018\u00010\u00162\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b!\u0010\"J:\u0010'\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00060#H\u0002¢\u0006\u0004\b'\u0010(J:\u0010+\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110)¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00060#H\u0002¢\u0006\u0004\b+\u0010(R\u0014\u0010.\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001c\u00105\u001a\n 2*\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/x5p;", "Lcom/google/android/gms/wearable/NodeClient$NodeListener;", "Lcom/oplus/aiunit/vision/huc$b;", "Lcom/oplus/aiunit/vision/s4c$a;", "<init>", "()V", "", "x", "Lcom/google/android/gms/wearable/Node;", "node", "onPeerConnected", "(Lcom/google/android/gms/wearable/Node;)V", "onPeerDisconnected", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "configName", "t", "(Ljava/lang/String;)V", "r", "nodeId", "y", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "callback", "v", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "isConnected", "o", "j", "Ljava/lang/String;", "TAG", "k", "processName", "Landroid/content/Context;", "kotlin.jvm.PlatformType", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "context", "Lcom/google/android/gms/wearable/NodeClient;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/google/android/gms/wearable/NodeClient;", "nodeClient", "Lcom/google/android/gms/wearable/ConnectionClient;", "n", "Lcom/google/android/gms/wearable/ConnectionClient;", "connectionClient", "lib_wearos_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nWearOsStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearOsStateObserver.kt\ncom/heytap/health/wearos/WearOsStateObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,230:1\n1#2:231\n1869#3,2:232\n1869#3,2:234\n1491#3:236\n1516#3,3:237\n1519#3,3:247\n1869#3,2:250\n382#4,7:240\n*S KotlinDebug\n*F\n+ 1 WearOsStateObserver.kt\ncom/heytap/health/wearos/WearOsStateObserver\n*L\n53#1:232,2\n77#1:234,2\n139#1:236\n139#1:237,3\n139#1:247,3\n141#1:250,2\n139#1:240,7\n*E\n"})
/* loaded from: classes2.dex */
public final class x5p implements NodeClient.NodeListener, huc.b, s4c.a {

    @NotNull
    public static final x5p i = new x5p();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "WatchObser";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final String processName = c0f.a();

    /* renamed from: l, reason: from kotlin metadata */
    public static final Context context = jf8.a();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final NodeClient nodeClient;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final ConnectionClient connectionClient;

    static {
        NodeClient nodeClient2 = Wearable.getNodeClient(jf8.a());
        Intrinsics.checkNotNullExpressionValue(nodeClient2, "getNodeClient(...)");
        nodeClient = nodeClient2;
        ConnectionClient connectionClient2 = Wearable.getConnectionClient(jf8.a());
        Intrinsics.checkNotNullExpressionValue(connectionClient2, "getConnectionClient(...)");
        connectionClient = connectionClient2;
    }

    public static final Unit A(String str, boolean z) {
        if (z) {
            r6p.d(TAG, processName + " onMessageReceived device control wearos disableConnection but wearos already connected");
        } else {
            i.r(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit B(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        i.t(it);
        return Unit.INSTANCE;
    }

    public static final Unit C(Node node, final String configName) {
        Intrinsics.checkNotNullParameter(configName, "configName");
        if (node.isStubModule()) {
            r6p.d(TAG, processName + " onNodeStatusChanged OAF connected in stub mode, so disable wearos connection");
            i.r(configName);
        } else {
            x5p x5pVar = i;
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            x5pVar.o(nodeId, new Function1() { // from class: com.oplus.aiunit.vision.u5p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x5p.D(configName, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit D(String str, boolean z) {
        if (z) {
            r6p.d(TAG, processName + " onNodeStatusChanged OAF connected wearOs is also connected");
        } else if (z) {
            r6p.d(TAG, processName + " onNodeStatusChanged OAF disConnected wearOs is also disConnected");
        } else {
            r6p.d(TAG, processName + " onNodeStatusChanged OAF connected but wearOs is disConnected, enable wearos connection");
            i.t(str);
        }
        return Unit.INSTANCE;
    }

    public static final void E(nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            List<com.google.android.gms.wearable.Node> list = (List) it.l();
            if (list != null) {
                for (com.google.android.gms.wearable.Node node : list) {
                    r6p.a(TAG, processName + " onPeerConnected->connectedNodes " + node);
                }
            }
        } catch (Exception e) {
            r6p.d(TAG, processName + " onPeerConnected error " + e.getMessage() + "}");
        }
    }

    public static final void F(com.google.android.gms.wearable.Node node) {
        String strY = i.y(node.getId());
        if (strY != null) {
            huc hucVar = yc9.NodeApi;
            String activeNodeId = hucVar.getActiveNodeId();
            if (hucVar.isCurrentConnected() || !Intrinsics.areEqual(strY, activeNodeId)) {
                return;
            }
            Node nodeA = dvc.a(6, activeNodeId);
            Intrinsics.checkNotNull(nodeA);
            hucVar.connectNode(nodeA, true, "connect from wearOs connected");
        }
    }

    public static final void G(nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Object objL = it.l();
            Intrinsics.checkNotNullExpressionValue(objL, "getResult(...)");
            for (com.google.android.gms.wearable.Node node : (Iterable) objL) {
                r6p.a(TAG, processName + " onPeerDisconnected->connectedNodes " + node);
            }
        } catch (Exception e) {
            r6p.d(TAG, processName + " onPeerDisconnected error " + e.getMessage() + "}");
        }
    }

    public static final void p(final Function1 function1, nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.p()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        final String str = (String) it.l();
        r6p.d(TAG, processName + " getNodeId result isSuccessful:" + it.p() + " " + str);
        nodeClient.getConnectedNodes().b(new lfd() { // from class: com.oplus.aiunit.vision.n5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.q(function1, str, nkmVar);
            }
        });
    }

    public static final void q(Function1 function1, String str, nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object objL = it.l();
        Intrinsics.checkNotNullExpressionValue(objL, "getResult(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : (Iterable) objL) {
            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(str, ((com.google.android.gms.wearable.Node) obj).getId()));
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        List<com.google.android.gms.wearable.Node> list = (List) linkedHashMap.get(Boolean.FALSE);
        if (list != null) {
            for (com.google.android.gms.wearable.Node node : list) {
                r6p.d(TAG, processName + " connectedNodes result not target node,to disconnect " + node.getDisplayName());
                connectionClient.disableConnection(node.getDisplayName());
            }
        }
        List list2 = (List) linkedHashMap.get(Boolean.TRUE);
        com.google.android.gms.wearable.Node node2 = list2 != null ? (com.google.android.gms.wearable.Node) CollectionsKt.first(list2) : null;
        String str2 = TAG;
        String str3 = processName;
        r6p.d(str2, str3 + " connectedNodes result isSuccessful:" + it.p() + " " + node2 + " [null为没连接]");
        if (node2 == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (!node2.isNearby()) {
            r6p.d(str2, str3 + " connectedNodes result " + node2.getDisplayName() + " isNearby：" + node2.isNearby() + " CLOUD");
        }
        function1.invoke(Boolean.valueOf(node2.isNearby()));
    }

    public static final void s(nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        r6p.d(TAG, processName + " companion to disableConnection result isSuccessful:" + it.p() + " " + it.n() + " " + it.o());
    }

    public static final void u(nkm it) {
        Intrinsics.checkNotNullParameter(it, "it");
        r6p.d(TAG, processName + " companion to enableConnection result isSuccessful:" + it.p() + " " + it.n() + " " + it.o());
    }

    public static final void w(String str, Function1 function1, nkm task) {
        ConnectionConfiguration connectionConfiguration;
        String name;
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) task.l();
            if (connectionConfigurationArr != null) {
                int length = connectionConfigurationArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        connectionConfiguration = null;
                        break;
                    }
                    connectionConfiguration = connectionConfigurationArr[i2];
                    r6p.d(TAG, processName + " , wearOs all configs: " + d7b.a(connectionConfiguration.getName()) + "【" + d7b.a(connectionConfiguration.getAddress()) + "】:" + connectionConfiguration.getPackageName());
                    if (Intrinsics.areEqual(connectionConfiguration.getAddress(), str)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (connectionConfiguration != null && (name = connectionConfiguration.getName()) != null) {
                    function1.invoke(name);
                    return;
                }
            }
            r6p.d(TAG, processName + " findConfigName is null, wearOs not paired ");
        } catch (Exception e) {
            r6p.d(TAG, processName + " findConfigName error " + e.getMessage() + " ");
        }
    }

    public static final Unit z(String str, final String configName) {
        Intrinsics.checkNotNullParameter(configName, "configName");
        i.o(str, new Function1() { // from class: com.oplus.aiunit.vision.v5p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return x5p.A(configName, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.huc.b
    public void J(@NotNull final Node node, @NotNull mvc nodeStatus) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        r6p.d(TAG, processName + " OAF onNodeStatusChanged " + node + " " + nodeStatus);
        if (Intrinsics.areEqual(nodeStatus, mvc.e.e)) {
            String nodeId = node.getNodeId();
            Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
            v(nodeId, new Function1() { // from class: com.oplus.aiunit.vision.o5p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x5p.C(node, (String) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.huc.b
    public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.e.e);
        interests.add(mvc.f.e);
    }

    public final void o(String mac, final Function1<? super Boolean, Unit> callback) {
        nodeClient.getNodeId(mac).b(new lfd() { // from class: com.oplus.aiunit.vision.l5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.p(callback, nkmVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.s4c.a
    public void onMessageReceived(@NotNull final String mac, @NotNull MessageEvent event) throws InvalidProtocolBufferException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        DMProto$ActionData from = DMProto$ActionData.parseFrom(event.getData());
        r6p.d(TAG, processName + " onMessageReceived device control wearos action:" + from.getAction());
        if (from.getAction() == 1) {
            v(mac, new Function1() { // from class: com.oplus.aiunit.vision.r5p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x5p.z(mac, (String) obj);
                }
            });
        } else if (from.getAction() == 2) {
            v(mac, new Function1() { // from class: com.oplus.aiunit.vision.s5p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x5p.B((String) obj);
                }
            });
        }
    }

    @Override // com.google.android.gms.wearable.NodeClient.NodeListener, com.google.android.gms.wearable.zzt
    public void onPeerConnected(@NotNull final com.google.android.gms.wearable.Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        r6p.d(TAG, processName + " wearos onPeerConnected " + node);
        nodeClient.getConnectedNodes().b(new lfd() { // from class: com.oplus.aiunit.vision.p5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.E(nkmVar);
            }
        });
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.q5p
            @Override // java.lang.Runnable
            public final void run() {
                x5p.F(node);
            }
        });
    }

    @Override // com.google.android.gms.wearable.NodeClient.NodeListener, com.google.android.gms.wearable.zzt
    public void onPeerDisconnected(@NotNull com.google.android.gms.wearable.Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        r6p.d(TAG, processName + " wearos onPeerDisconnected " + node + " ");
        nodeClient.getConnectedNodes().b(new lfd() { // from class: com.oplus.aiunit.vision.k5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.G(nkmVar);
            }
        });
    }

    public final void r(String configName) {
        r6p.d(TAG, processName + " companion to disableConnection " + configName + " ");
        connectionClient.disableConnection(configName).b(new lfd() { // from class: com.oplus.aiunit.vision.w5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.s(nkmVar);
            }
        });
    }

    public final void t(String configName) {
        r6p.d(TAG, processName + " companion to enableConnection " + d7b.a(configName) + " , waiting to connect");
        connectionClient.enableConnection(configName).b(new lfd() { // from class: com.oplus.aiunit.vision.m5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.u(nkmVar);
            }
        });
    }

    public final void v(final String mac, final Function1<? super String, Unit> callback) {
        connectionClient.getConfigs().b(new lfd() { // from class: com.oplus.aiunit.vision.t5p
            @Override // com.oplus.aiunit.vision.lfd
            public final void onComplete(nkm nkmVar) {
                x5p.w(mac, callback, nkmVar);
            }
        });
    }

    public final void x() {
        Context context2 = context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        if (c0f.h(context2)) {
            nodeClient.addListener(this);
            yc9.NodeApi.b(this);
            yc9.MessageApi.c(1, 126, this);
        }
    }

    public final String y(String nodeId) {
        ConnectionConfiguration connectionConfiguration;
        ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) mmm.a(connectionClient.getConfigs());
        Intrinsics.checkNotNull(connectionConfigurationArr);
        int length = connectionConfigurationArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                connectionConfiguration = null;
                break;
            }
            connectionConfiguration = connectionConfigurationArr[i2];
            if (Intrinsics.areEqual(connectionConfiguration.getNodeId(), nodeId)) {
                break;
            }
            i2++;
        }
        if (connectionConfiguration != null) {
            return connectionConfiguration.getAddress();
        }
        return null;
    }
}
