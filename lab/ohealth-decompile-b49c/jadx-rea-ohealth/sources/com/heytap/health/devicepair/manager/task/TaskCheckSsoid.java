package com.heytap.health.devicepair.manager.task;

import android.text.TextUtils;
import android.util.ArraySet;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.task.TaskCheckSsoid;
import com.heytap.health.protocol.dm.DMProto$ResetResult;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.b6e;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.p53;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.x5e;
import com.oplus.aiunit.vision.yx1;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u001f\u0010\u000bJ\u0010\u0010 \u001a\u00020\tH\u0082@¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\u0014J\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010,\u001a\u00020'8\u0016X\u0096D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00103\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010.¨\u00064"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskCheckSsoid;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/oplus/aiunit/vision/up4$b;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "Lcom/oplus/aiunit/vision/p53;", "checkSsoidCallback", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;Lcom/oplus/aiunit/vision/p53;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "resetType", "Lkotlin/Function1;", "", "resetResultCallback", "w", "(ILkotlin/jvm/functions/Function1;)V", "k", "()V", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "t", "v", "y", "z", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/p53;", "getCheckSsoidCallback", "()Lcom/oplus/aiunit/vision/p53;", "", "n", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "o", "I", "MSG_DEVICE_NOT_EXIST", TtmlNode.TAG_P, "MSG_BLUETOOTH_OFF", "q", "MSG_SSOID_NOT_EQUALS", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskCheckSsoid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskCheckSsoid.kt\ncom/heytap/health/devicepair/manager/task/TaskCheckSsoid\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,233:1\n31#2,5:234\n351#3,11:239\n351#3,11:250\n*S KotlinDebug\n*F\n+ 1 TaskCheckSsoid.kt\ncom/heytap/health/devicepair/manager/task/TaskCheckSsoid\n*L\n80#1:234,5\n130#1:239,11\n140#1:250,11\n*E\n"})
/* loaded from: classes10.dex */
public final class TaskCheckSsoid extends com.heytap.health.devicepair.manager.a implements up4.b {

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public final p53 checkSsoidCallback;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: o, reason: from kotlin metadata */
    public final int MSG_DEVICE_NOT_EXIST;

    /* renamed from: p, reason: from kotlin metadata */
    public final int MSG_BLUETOOTH_OFF;

    /* renamed from: q, reason: from kotlin metadata */
    public final int MSG_SSOID_NOT_EQUALS;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<ResultData, Unit> {
        public final /* synthetic */ CancellableContinuation<ResultData> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super ResultData> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(ResultData resultData) {
            Intrinsics.checkNotNullParameter(resultData, "resultData");
            this.i.resumeWith(Result.m4889constructorimpl(resultData));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ResultData resultData) {
            a(resultData);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicepair/manager/task/TaskCheckSsoid$b", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kp4 {
        public final /* synthetic */ Function1<ResultData, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super ResultData, Unit> function1) {
            this.b = function1;
        }

        public static final Unit e(Function1 function1, TaskCheckSsoid taskCheckSsoid, DMCallException dMCallException) {
            function1.invoke(com.heytap.health.devicepair.manager.a.c(taskCheckSsoid, 0, ResultData.PairFailType.PB, "reset send message error:" + dMCallException.getMessage(), 1, null));
            return Unit.INSTANCE;
        }

        public static final Unit f(Function1 function1, ResultData resultData) {
            function1.invoke(resultData);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            final ResultData resultDataC;
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                DMProto$ResetResult from = DMProto$ResetResult.parseFrom(response.getData());
                if (from.getResultCode() == 100000) {
                    ip4 ip4Var = lo4.managerApi;
                    Node nodeByMac = ip4Var.getNodeByMac(mac);
                    if (nodeByMac != null) {
                        ip4Var.a("MigrateConn", nodeByMac, mvc.d.e);
                    }
                    resultDataC = ResultData.Companion.d(ResultData.INSTANCE, 0, "reset success", 1, null);
                } else {
                    resultDataC = com.heytap.health.devicepair.manager.a.c(TaskCheckSsoid.this, 0, ResultData.PairFailType.PB, "reset rsp resultCode is faile!!!resultCode:" + from.getResultCode(), 1, null);
                }
            } catch (InvalidProtocolBufferException e) {
                resultDataC = com.heytap.health.devicepair.manager.a.c(TaskCheckSsoid.this, 0, ResultData.PairFailType.PB, "reset rsp parse error:" + e.getMessage(), 1, null);
            }
            PairContext pairContext = TaskCheckSsoid.this.getPairContext();
            final Function1<ResultData, Unit> function1 = this.b;
            pairContext.p(new Function0() { // from class: com.oplus.aiunit.vision.flm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckSsoid.b.f(function1, resultDataC);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(final DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            PairContext pairContext = TaskCheckSsoid.this.getPairContext();
            final Function1<ResultData, Unit> function1 = this.b;
            final TaskCheckSsoid taskCheckSsoid = TaskCheckSsoid.this;
            pairContext.p(new Function0() { // from class: com.oplus.aiunit.vision.glm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TaskCheckSsoid.b.e(function1, taskCheckSsoid, throwable);
                }
            });
        }
    }

    public /* synthetic */ TaskCheckSsoid(PairContext pairContext, p53 p53Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pairContext, (i & 2) != 0 ? null : p53Var);
    }

    public static final Unit u(TaskCheckSsoid taskCheckSsoid, ResultData resultData) {
        p53 p53Var = taskCheckSsoid.checkSsoidCallback;
        if (p53Var != null) {
            p53Var.b(resultData);
        }
        return Unit.INSTANCE;
    }

    public static final Unit x(TaskCheckSsoid taskCheckSsoid, ResultData resultData) {
        p53 p53Var = taskCheckSsoid.checkSsoidCallback;
        if (p53Var != null) {
            p53Var.a(resultData);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void J(@NotNull Node node, @NotNull mvc nodeStatus) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        super.J(node, nodeStatus);
        if (Intrinsics.areEqual(nodeStatus, mvc.f.e) && TextUtils.equals(getPairContext().getPairParams().getId(), node.getNodeId())) {
            z();
            if (getPairContext().o()) {
                boolean zO = yx1.a.o();
                final ResultData resultDataB = b(zO ? 0 : this.MSG_BLUETOOTH_OFF, ResultData.PairFailType.BT_CONNECT_FAIL, zO ? "connect dis" : "bt off");
                if (!zO) {
                    getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.elm
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TaskCheckSsoid.x(this.i, resultDataB);
                        }
                    });
                }
                getPairContext().s(resultDataB);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskCheckSsoid$execute$1 taskCheckSsoid$execute$1;
        ResultData resultDataD;
        if (continuation instanceof TaskCheckSsoid$execute$1) {
            taskCheckSsoid$execute$1 = (TaskCheckSsoid$execute$1) continuation;
            int i = taskCheckSsoid$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckSsoid$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckSsoid$execute$1 = new TaskCheckSsoid$execute$1(this, continuation);
            }
        }
        Object objT = taskCheckSsoid$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckSsoid$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objT);
            if (getPairContext().getPairParams().isSecond()) {
                return ResultData.Companion.d(ResultData.INSTANCE, 0, "pair second not check ssoid", 1, null);
            }
            x5e x5eVarB = b6e.b(getPairContext().getPairParams().getId());
            if (!x5eVarB.j1()) {
                resultDataD = ResultData.Companion.d(ResultData.INSTANCE, 0, getPairContext().getPairParams().getModel() + " not support check ssoid", 1, null);
                return o(resultDataD);
            }
            y();
            if (!(x5eVarB instanceof DeviceModel)) {
                throw new RuntimeException(x5eVarB + " not is " + DeviceModel.class.getCanonicalName());
            }
            taskCheckSsoid$execute$1.L$0 = SpillingKt.nullOutSpilledVariable(x5eVarB);
            taskCheckSsoid$execute$1.L$1 = SpillingKt.nullOutSpilledVariable(x5eVarB);
            taskCheckSsoid$execute$1.L$2 = SpillingKt.nullOutSpilledVariable((DeviceModel) x5eVarB);
            taskCheckSsoid$execute$1.I$0 = 0;
            taskCheckSsoid$execute$1.I$1 = 0;
            taskCheckSsoid$execute$1.label = 1;
            objT = t(taskCheckSsoid$execute$1);
            if (objT == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objT);
        }
        resultDataD = (ResultData) objT;
        if (resultDataD.b()) {
            z();
        }
        return o(resultDataD);
    }

    @Override // com.oplus.aiunit.vision.up4.b
    public void getInterestingStatus(@NotNull ArraySet<mvc> interests) {
        Intrinsics.checkNotNullParameter(interests, "interests");
        interests.add(mvc.f.e);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.heytap.health.devicepair.manager.a
    public void k() {
        super.k();
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(Continuation<? super ResultData> continuation) {
        TaskCheckSsoid$checkRots$1 taskCheckSsoid$checkRots$1;
        if (continuation instanceof TaskCheckSsoid$checkRots$1) {
            taskCheckSsoid$checkRots$1 = (TaskCheckSsoid$checkRots$1) continuation;
            int i = taskCheckSsoid$checkRots$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskCheckSsoid$checkRots$1.label = i - Integer.MIN_VALUE;
            } else {
                taskCheckSsoid$checkRots$1 = new TaskCheckSsoid$checkRots$1(this, continuation);
            }
        }
        Object objV = taskCheckSsoid$checkRots$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskCheckSsoid$checkRots$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objV);
            gp4.a(getTAG(), "checkRots");
            if (getPairContext().getDeviceSsoid().length() == 0) {
                return ResultData.Companion.d(ResultData.INSTANCE, 0, getPairContext().getPairParams().getModel() + " device ssoid is null,continue", 1, null);
            }
            if (!f4l.a(getPairContext().getDeviceSsoid())) {
                gp4.d(getTAG(), "checkRots not equals");
                final ResultData resultDataB = b(this.MSG_SSOID_NOT_EQUALS, ResultData.PairFailType.NORMAL, "checkRots not equals");
                resultDataB.j(getPairContext().getDeviceSsoid());
                resultDataB.h(true);
                getPairContext().p(new Function0() { // from class: com.oplus.aiunit.vision.dlm
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TaskCheckSsoid.u(this.i, resultDataB);
                    }
                });
                return resultDataB;
            }
            taskCheckSsoid$checkRots$1.label = 1;
            objV = v(taskCheckSsoid$checkRots$1);
            if (objV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objV);
        }
        return (ResultData) objV;
    }

    public final Object v(Continuation<? super ResultData> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        w(2, new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void w(int resetType, @NotNull Function1<? super ResultData, Unit> resetResultCallback) {
        Intrinsics.checkNotNullParameter(resetResultCallback, "resetResultCallback");
        MessageEvent messageEventV = d5c.V(resetType);
        nn4 nn4Var = lo4.devicePrimary.callApi;
        String id = getPairContext().getPairParams().getId();
        Intrinsics.checkNotNull(id);
        Intrinsics.checkNotNull(messageEventV);
        nn4.m(nn4Var, id, messageEventV, new b(resetResultCallback), null, 0L, 0, 56, null);
    }

    public final void y() {
        lo4.devicePrimary.nodeApi.b(this);
    }

    public final void z() {
        lo4.devicePrimary.nodeApi.a(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckSsoid(@NotNull PairContext pairContext, @Nullable p53 p53Var) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.checkSsoidCallback = p53Var;
        this.TAG = "TaskCheckSsoid";
        this.MSG_DEVICE_NOT_EXIST = 142;
        this.MSG_BLUETOOTH_OFF = NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE;
        this.MSG_SSOID_NOT_EQUALS = Opcodes.LCMP;
    }
}
