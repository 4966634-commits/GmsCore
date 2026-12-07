package com.heytap.health.devicemanager.client.impl.multiple;

import android.util.ArraySet;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.impl.multiple.DMNodeMultipleImpl;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.util.DuplicationLiveData;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.iz5;
import com.oplus.aiunit.vision.kn4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.s26;
import com.oplus.aiunit.vision.t26;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.uq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.yc9;
import com.oplus.aiunit.vision.z82;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0015,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u001fR\u00020\u00000\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020#\u0012\b\u0012\u00060#R\u00020\u00000\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R&\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110%0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!R!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl;", "Lcom/oplus/aiunit/vision/wp4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tq5;", "role", "Lcom/oplus/aiunit/vision/wp4$a;", "listener", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/aiunit/vision/wp4$a;)V", "g", "Lcom/oplus/aiunit/vision/wp4$b;", "f", "(Lcom/oplus/aiunit/vision/wp4$b;)V", "d", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/devicemanager/processor/bean/OobeStatusBean;", "j", "(Lcom/oplus/aiunit/vision/tq5;)Landroidx/lifecycle/LiveData;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/z82;", "b", "Lkotlin/Lazy;", "n", "()Lcom/oplus/aiunit/vision/z82;", "dmManager", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "Lcom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl$NodeListenerWrapper;", "c", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "nodeRoleListeners", "", "oobeEventRoleListeners", "Lcom/heytap/health/devicemanager/util/DuplicationLiveData;", "e", "oobeLiveRoleListeners", "Landroidx/lifecycle/Observer;", TtmlNode.TAG_P, "()Landroidx/lifecycle/Observer;", "oobeStatusObserve", "NodeListenerWrapper", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDMNodeMultipleImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DMNodeMultipleImpl.kt\ncom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,235:1\n17#2,9:236\n28#2,5:245\n34#2,3:252\n216#3,2:250\n*S KotlinDebug\n*F\n+ 1 DMNodeMultipleImpl.kt\ncom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl\n*L\n87#1:236,9\n51#1:245,5\n51#1:252,3\n52#1:250,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DMNodeMultipleImpl implements wp4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DMNodeMultipleImpl";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy dmManager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xp4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DMNodeMultipleImpl.m();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<wp4.a, NodeListenerWrapper> nodeRoleListeners = new LockDMHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<Object, Object> oobeEventRoleListeners = new LockDMHashMap<>();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<tq5, DuplicationLiveData<OobeStatusBean>> oobeLiveRoleListeners = new LockDMHashMap<>();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy oobeStatusObserve = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yp4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DMNodeMultipleImpl.q(this.i);
        }
    });

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl$NodeListenerWrapper;", "Lcom/oplus/aiunit/vision/s26;", "Lcom/oplus/aiunit/vision/huc$a;", "", "role", "Lcom/oplus/aiunit/vision/wp4$a;", "listener", "<init>", "(Lcom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl;ILcom/oplus/aiunit/vision/wp4$a;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "reason", "Lkotlin/Function2;", "Lcom/oplus/aiunit/vision/tq5$c;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;ILkotlin/jvm/functions/Function2;)V", "j", "Lcom/oplus/aiunit/vision/wp4$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class NodeListenerWrapper extends s26 implements huc.a {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final wp4.a listener;
        public final /* synthetic */ DMNodeMultipleImpl k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NodeListenerWrapper(DMNodeMultipleImpl dMNodeMultipleImpl, @NotNull int i, wp4.a listener) {
            super(i);
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.k = dMNodeMultipleImpl;
            this.listener = listener;
        }

        public static final Unit j(NodeListenerWrapper nodeListenerWrapper, Node node) {
            nodeListenerWrapper.i("onPeerConnected", node, nodeListenerWrapper.getRole(), new DMNodeMultipleImpl$NodeListenerWrapper$onPeerConnected$1$1(nodeListenerWrapper.listener));
            return Unit.INSTANCE;
        }

        public static final Unit k(NodeListenerWrapper nodeListenerWrapper, Node node) {
            nodeListenerWrapper.i("onPeerDisconnected", node, nodeListenerWrapper.getRole(), new DMNodeMultipleImpl$NodeListenerWrapper$onPeerDisconnected$1$1(nodeListenerWrapper.listener));
            return Unit.INSTANCE;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(NodeListenerWrapper.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.multiple.DMNodeMultipleImpl.NodeListenerWrapper");
            return Intrinsics.areEqual(this.listener, ((NodeListenerWrapper) other).listener);
        }

        public int hashCode() {
            return this.listener.hashCode();
        }

        public final void i(String reason, Node node, int role, Function2<? super tq5.c, ? super Node, Unit> block) {
            tq5.c cVarC = lo4.managerApi.c(node.getNodeId());
            gp4.a(this.k.TAG, "NodeListener dispatch,reason:" + reason + ",mac:" + d7b.a(node.getNodeId()) + ",deviceRole:" + cVarC + ",role:" + role + ",listener:" + this.listener);
            if (uq5.a(role, cVarC)) {
                block.invoke(cVarC, node);
            }
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerConnected(@NotNull final Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            kn4.a("onPeerConnected", this.listener, new Function0() { // from class: com.oplus.aiunit.vision.dq4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMNodeMultipleImpl.NodeListenerWrapper.j(this.i, node);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerDisconnected(@NotNull final Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            kn4.a("onPeerDisconnected", this.listener, new Function0() { // from class: com.oplus.aiunit.vision.cq4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DMNodeMultipleImpl.NodeListenerWrapper.k(this.i, node);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl$a;", "Lcom/oplus/aiunit/vision/huc$b;", "Lcom/oplus/aiunit/vision/wp4$b;", "listener", "<init>", "(Lcom/heytap/health/devicemanager/client/impl/multiple/DMNodeMultipleImpl;Lcom/oplus/aiunit/vision/wp4$b;)V", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/wp4$b;", "j", "I", "role", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a implements huc.b {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final wp4.b listener;

        /* renamed from: j, reason: from kotlin metadata */
        public int role;
        public final /* synthetic */ DMNodeMultipleImpl k;

        public a(@NotNull DMNodeMultipleImpl dMNodeMultipleImpl, wp4.b listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.k = dMNodeMultipleImpl;
            this.listener = listener;
        }

        public static final Unit b(a aVar, tq5.c cVar, Node node, mvc mvcVar) {
            aVar.listener.onNodeStatusChanged(cVar, node, mvcVar);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.huc.b
        public void J(@NotNull final Node node, @NotNull final mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            super.J(node, nodeStatus);
            final tq5.c cVarC = lo4.managerApi.c(node.getNodeId());
            gp4.a(this.k.TAG, "NodeStatus dispatch,mac:" + d7b.a(node.getNodeId()) + ",deviceRole:" + cVarC + ",role:" + this.role + ",status:" + nodeStatus + ",listener:" + this.listener);
            if (uq5.a(this.role, cVarC)) {
                kn4.a("NodeStatus dispatch " + nodeStatus, this.listener, new Function0() { // from class: com.oplus.aiunit.vision.eq4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DMNodeMultipleImpl.a.b(this.i, cVarC, node, nodeStatus);
                    }
                });
            }
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.multiple.DMNodeMultipleImpl.NodeStatusChangedWrapper");
            return Intrinsics.areEqual(this.listener, ((a) other).listener);
        }

        @Override // com.oplus.aiunit.vision.huc.b
        public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            this.role = this.listener.getInterestingStatus(interests).getValue();
        }

        public int hashCode() {
            return this.listener.hashCode();
        }
    }

    public static final NodeListenerWrapper l(DMNodeMultipleImpl dMNodeMultipleImpl, tq5 tq5Var, wp4.a aVar) {
        return new NodeListenerWrapper(dMNodeMultipleImpl, tq5Var.getValue(), aVar);
    }

    public static final z82 m() {
        return iz5.a.a();
    }

    public static final void o(DMNodeMultipleImpl dMNodeMultipleImpl) {
        dMNodeMultipleImpl.n().z2().observeForever(dMNodeMultipleImpl.p());
    }

    public static final Observer q(final DMNodeMultipleImpl dMNodeMultipleImpl) {
        return new Observer() { // from class: com.oplus.aiunit.vision.bq4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DMNodeMultipleImpl.r(this.i, (OobeStatusBean) obj);
            }
        };
    }

    public static final void r(DMNodeMultipleImpl dMNodeMultipleImpl, OobeStatusBean value) {
        Intrinsics.checkNotNullParameter(value, "value");
        tq5.c cVarC = lo4.managerApi.c(value.getMac());
        LockDMHashMap<tq5, DuplicationLiveData<OobeStatusBean>> lockDMHashMap = dMNodeMultipleImpl.oobeLiveRoleListeners;
        try {
            lockDMHashMap.readLock();
            for (Map.Entry<tq5, DuplicationLiveData<OobeStatusBean>> entry : lockDMHashMap.entrySet()) {
                tq5 key = entry.getKey();
                DuplicationLiveData<OobeStatusBean> value2 = entry.getValue();
                gp4.d(dMNodeMultipleImpl.TAG, "oobe status change,deviceRole:" + cVarC + ",role:" + key + ",value:" + value);
                if (key.b(cVarC)) {
                    value2.postValue(value);
                }
            }
            Unit unit = Unit.INSTANCE;
            lockDMHashMap.readUnLock();
        } catch (Throwable th) {
            lockDMHashMap.readUnLock();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void d(@NotNull wp4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.NodeApi.c(new a(this, listener));
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void f(@NotNull wp4.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.NodeApi.b(new a(this, listener));
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void g(@NotNull tq5 role, @NotNull wp4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        NodeListenerWrapper nodeListenerWrapper = (NodeListenerWrapper) t26.b(this.nodeRoleListeners, role, listener);
        if (nodeListenerWrapper != null) {
            yc9.NodeApi.e(nodeListenerWrapper);
        }
    }

    @Override // com.oplus.aiunit.vision.wp4
    public void i(@NotNull final tq5 role, @NotNull final wp4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.NodeApi.d((NodeListenerWrapper) t26.a(this.nodeRoleListeners, role, listener, new Function0() { // from class: com.oplus.aiunit.vision.aq4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DMNodeMultipleImpl.l(this.i, role, listener);
            }
        }));
    }

    @Override // com.oplus.aiunit.vision.wp4
    @NotNull
    public LiveData<OobeStatusBean> j(@NotNull tq5 role) {
        Intrinsics.checkNotNullParameter(role, "role");
        LockDMHashMap<tq5, DuplicationLiveData<OobeStatusBean>> lockDMHashMap = this.oobeLiveRoleListeners;
        try {
            lockDMHashMap.writeLock();
            DuplicationLiveData<OobeStatusBean> duplicationLiveData = lockDMHashMap.get(role);
            if (duplicationLiveData == null) {
                duplicationLiveData = new DuplicationLiveData<>();
                lockDMHashMap.put(role, duplicationLiveData);
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zp4
                    @Override // java.lang.Runnable
                    public final void run() {
                        DMNodeMultipleImpl.o(this.i);
                    }
                });
            }
            return duplicationLiveData;
        } finally {
            lockDMHashMap.writeUnLock();
        }
    }

    public final z82 n() {
        return (z82) this.dmManager.getValue();
    }

    public final Observer<OobeStatusBean> p() {
        return (Observer) this.oobeStatusObserve.getValue();
    }
}
