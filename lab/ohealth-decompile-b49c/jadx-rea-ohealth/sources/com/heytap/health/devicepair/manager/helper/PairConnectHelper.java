package com.heytap.health.devicepair.manager.helper;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.ArraySet;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicepair.manager.PairContext;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.yx1;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003*\u0017\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper;", "Landroid/content/BroadcastReceiver;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "", "reason", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$b;", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/devicepair/manager/PairContext;", "b", "Ljava/lang/String;", "TAG", "", "c", "D", "MAX_TIME", "", "d", "I", "MAX_RETRY_COUNT", "", "e", "J", "startPairTime", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a;", "f", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a;", "btState", "ConnectIllegalStateException", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPairConnectHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairConnectHelper.kt\ncom/heytap/health/devicepair/manager/helper/PairConnectHelper\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,216:1\n351#2,11:217\n*S KotlinDebug\n*F\n+ 1 PairConnectHelper.kt\ncom/heytap/health/devicepair/manager/helper/PairConnectHelper\n*L\n101#1:217,11\n*E\n"})
/* loaded from: classes10.dex */
public final class PairConnectHelper extends BroadcastReceiver {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PairContext pairContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: c, reason: from kotlin metadata */
    public final double MAX_TIME;

    /* renamed from: d, reason: from kotlin metadata */
    public final int MAX_RETRY_COUNT;

    /* renamed from: e, reason: from kotlin metadata */
    public long startPairTime;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public a btState;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$ConnectIllegalStateException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "node", "Lcom/oplus/wearable/linkservice/sdk/Node;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "getNode", "()Lcom/oplus/wearable/linkservice/sdk/Node;", "retryCount", "", "getRetryCount", "()J", "setRetryCount", "(J)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConnectIllegalStateException extends IllegalStateException {

        @NotNull
        private final Node node;
        private long retryCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectIllegalStateException(@NotNull Node node, @NotNull String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.node = node;
        }

        @NotNull
        public final Node getNode() {
            return this.node;
        }

        public final long getRetryCount() {
            return this.retryCount;
        }

        public final void setRetryCount(long j) {
            this.retryCount = j;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a;", "", "<init>", "()V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a$a;", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a$b;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a$a;", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.devicepair.manager.helper.PairConnectHelper$a$a, reason: collision with other inner class name */
        public static final class C0349a extends a {

            @NotNull
            public static final C0349a a = new C0349a();

            public C0349a() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "CancelState";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a$b;", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b extends a {

            @NotNull
            public static final b a = new b();

            public b() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "InitState";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$b;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "isConnect", "<init>", "(Lcom/oplus/wearable/linkservice/sdk/Node;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/wearable/linkservice/sdk/Node;", "()Lcom/oplus/wearable/linkservice/sdk/Node;", "b", "Z", "()Z", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Node node;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isConnect;

        public b(@NotNull Node node, boolean z) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.node = node;
            this.isConnect = z;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Node getNode() {
            return this.node;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getIsConnect() {
            return this.isConnect;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(this.node, bVar.node) && this.isConnect == bVar.isConnect;
        }

        public int hashCode() {
            return (this.node.hashCode() * 31) + Boolean.hashCode(this.isConnect);
        }

        @NotNull
        public String toString() {
            return "mac=" + d7b.a(this.node.getNodeId()) + ", isConnect=" + this.isConnect;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Function1<Throwable, Unit> {
        public final /* synthetic */ d j;

        public c(d dVar) {
            this.j = dVar;
        }

        public final void a(Throwable th) {
            gp4.d(PairConnectHelper.this.TAG, "connectDevice continuation cancel " + (th != null ? th.getMessage() : null));
            lo4.deviceMultiple.nodeApi.d(this.j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/devicepair/manager/helper/PairConnectHelper$d", "Lcom/oplus/aiunit/vision/wp4$b;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "nodeStatus", "", "onNodeStatusChanged", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/util/ArraySet;", "interests", "Lcom/oplus/aiunit/vision/tq5;", "getInterestingStatus", "(Landroid/util/ArraySet;)Lcom/oplus/aiunit/vision/tq5;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements wp4.b {
        public final /* synthetic */ CancellableContinuation<b> j;

        /* JADX WARN: Multi-variable type inference failed */
        public d(CancellableContinuation<? super b> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public tq5 getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.g.e);
            interests.add(mvc.h.e);
            return tq5.a.c;
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public void onNodeStatusChanged(tq5.c role, Node node, mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            super.onNodeStatusChanged(role, node, nodeStatus);
            String nodeId = node.getNodeId();
            String strA = d7b.a(nodeId);
            if (!TextUtils.equals(nodeId, PairConnectHelper.this.pairContext.getPairParams().getId())) {
                gp4.b(PairConnectHelper.this.TAG, "onNodeStatusChanged,other device " + strA + ",status:" + nodeStatus + ",filter");
                return;
            }
            if (Intrinsics.areEqual(nodeStatus, mvc.g.e)) {
                lo4.deviceMultiple.nodeApi.d(this);
                CancellableContinuation<b> cancellableContinuation = this.j;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(new b(node, true)));
                return;
            }
            if (Intrinsics.areEqual(nodeStatus, mvc.h.e)) {
                lo4.deviceMultiple.nodeApi.d(this);
                ConnectIllegalStateException connectIllegalStateException = new ConnectIllegalStateException(node, strA + " dis");
                CancellableContinuation<b> cancellableContinuation2 = this.j;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(connectIllegalStateException)));
            }
        }
    }

    public PairConnectHelper(@NotNull PairContext pairContext) {
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.pairContext = pairContext;
        this.TAG = "PairConnectHelper";
        this.MAX_TIME = 90000.0d;
        this.MAX_RETRY_COUNT = 1;
        this.btState = a.b.a;
    }

    public final Object h(String str, Continuation<? super b> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ip4 ip4Var = lo4.managerApi;
        ip4Var.setInterceptDevice(this.pairContext.getPairParams().getId(), false, str);
        d dVar = new d(cancellableContinuationImpl);
        lo4.deviceMultiple.nodeApi.f(dVar);
        this.btState = a.b.a;
        DMPairParams dMPairParams = new DMPairParams(this.pairContext.getPairParams().getId(), this.pairContext.getPairParams().getModel(), str, (this.pairContext.getPairParams().isSecond() ? tq5.c.C0566c.d : tq5.c.b.d).getValue(), this.pairContext.k(), this.pairContext.getPairParams().getKey(), this.pairContext.getPairParams().getR1());
        gp4.a(this.TAG, "connect params:" + dMPairParams);
        ip4Var.connectDeviceByPair(dMPairParams);
        cancellableContinuationImpl.invokeOnCancellation(new c(dVar));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void i() {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.pairContext.getContext().unregisterReceiver(this);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(this.TAG, "release error:" + thM4892exceptionOrNullimpl.getMessage());
        }
    }

    @Nullable
    public final Object j(@NotNull String str, @NotNull Continuation<? super b> continuation) {
        gp4.d(this.TAG, "startPair reason:" + str);
        this.startPairTime = System.currentTimeMillis();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        orf.a(this.pairContext.getContext(), this, intentFilter, 2);
        return FlowKt.first(FlowKt.m6396catch(FlowKt.retryWhen(FlowKt.flow(new PairConnectHelper$startPair$2(this, str, null)), new PairConnectHelper$startPair$3(this, null)), new PairConnectHelper$startPair$4(this, null)), continuation);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual("android.bluetooth.device.action.BOND_STATE_CHANGED", intent.getAction())) {
            int intExtra = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1);
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.REASON", -1);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice == null) {
                gp4.b(this.TAG, "device is null");
                return;
            }
            gp4.d(this.TAG, "BTEnableReceiver address:" + d7b.a(bluetoothDevice.getAddress()) + ", state:" + intExtra + ",reason:" + intExtra2);
            if (10 == intExtra && intExtra2 == 9) {
                if (yx1.a.l()) {
                    this.btState = a.C0349a.a;
                } else {
                    f2b.g(this.TAG, "BluetoothDevice.ACTION_BOND_STATE_CHANGED checkOS12BluetoothPermission false");
                }
            }
        }
    }
}
