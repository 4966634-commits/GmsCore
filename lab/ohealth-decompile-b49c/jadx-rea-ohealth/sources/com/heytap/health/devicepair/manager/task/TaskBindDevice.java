package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.task.TaskBindDevice;
import com.heytap.health.protocol.iwatch.IWatch$IWatchResetResult;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.oplus.aiunit.vision.al1;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mr5;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.p1f;
import com.oplus.aiunit.vision.tp5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskBindDevice;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "", "j", "()Z", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "", "n", "I", "MSG_REPORT_DEVICE_BIND_INFO_LIMIT_EXCEEDED", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskBindDevice extends com.heytap.health.devicepair.manager.a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: n, reason: from kotlin metadata */
    public final int MSG_REPORT_DEVICE_BIND_INFO_LIMIT_EXCEEDED;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicepair/manager/task/TaskBindDevice$a", "Lcom/oplus/aiunit/vision/mr5;", "", "object", "", "c", "(Ljava/lang/Object;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends mr5<Object> {
        public final /* synthetic */ Continuation<ResultData> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super ResultData> continuation) {
            this.b = continuation;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            gp4.a(TaskBindDevice.this.getTAG(), "bindDevice onFailure errMsg =" + errMsg);
            Continuation<ResultData> continuation = this.b;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(TaskBindDevice.this, 0, ResultData.PairFailType.CLOUND, "bind device by clound faile,msg:" + errMsg, 1, null)));
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object object) {
            if (object == null) {
                Continuation<ResultData> continuation = this.b;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(TaskBindDevice.this, 0, ResultData.PairFailType.CLOUND, "bindDevice parse error", 1, null)));
                return;
            }
            gp4.a(TaskBindDevice.this.getTAG(), "bindDevice onSuccess =" + object);
            if (object instanceof al1) {
                Continuation<ResultData> continuation2 = this.b;
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m4889constructorimpl(ResultData.Companion.d(ResultData.INSTANCE, 0, "bindDevice success", 1, null)));
            } else {
                Continuation<ResultData> continuation3 = this.b;
                Result.Companion companion3 = Result.INSTANCE;
                continuation3.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(TaskBindDevice.this, 0, ResultData.PairFailType.CLOUND, "bindDevice parse error", 1, null)));
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicepair/manager/task/TaskBindDevice$b", "Lcom/heytap/health/watchpair/manager/OobeHelper$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", "e", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "throwable", "g", "(Ljava/lang/Throwable;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends OobeHelper.a {
        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            if (p1f.h(response.getData()) == 0) {
                OobeHelper.a.m(13, true);
            } else {
                OobeHelper.a.m(14, false);
            }
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            OobeHelper.a.m(14, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskBindDevice(@NotNull PairContext pairContext) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.TAG = "TaskBindDevice";
        this.MSG_REPORT_DEVICE_BIND_INFO_LIMIT_EXCEEDED = 11601;
    }

    public static final boolean r(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.M();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) throws Throwable {
        TaskBindDevice$execute$1 taskBindDevice$execute$1;
        ResultData resultData;
        ResultData resultData2;
        Object objE;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof TaskBindDevice$execute$1) {
            taskBindDevice$execute$1 = (TaskBindDevice$execute$1) continuation;
            int i = taskBindDevice$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskBindDevice$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskBindDevice$execute$1 = new TaskBindDevice$execute$1(this, continuation);
            }
        }
        TaskBindDevice$execute$1 taskBindDevice$execute$12 = taskBindDevice$execute$1;
        Object objQ = taskBindDevice$execute$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskBindDevice$execute$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQ);
            gp4.a(getTAG(), "executor->bind device");
            taskBindDevice$execute$12.label = 1;
            objQ = q(taskBindDevice$execute$12);
            if (objQ != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            resultData2 = (ResultData) taskBindDevice$execute$12.L$0;
            try {
                ResultKt.throwOnFailure(objQ);
                gp4.d(getTAG(), "result:" + ((IWatch$IWatchResetResult) objQ).getResultCode());
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                Result.m4888boximpl(objM4889constructorimpl);
                resultData = resultData2;
                return o(resultData);
            }
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b(getTAG(), "sendFail " + thM4892exceptionOrNullimpl.getMessage());
            }
            Result.m4888boximpl(objM4889constructorimpl);
            resultData = resultData2;
            return o(resultData);
        }
        ResultKt.throwOnFailure(objQ);
        resultData = (ResultData) objQ;
        if (resultData.b()) {
            ip4 ip4Var = lo4.managerApi;
            Node nodeByMac = ip4Var.getNodeByMac(getPairContext().getPairParams().getId());
            if (nodeByMac != null) {
                ip4Var.a("ClouldBound", nodeByMac, mvc.b.e);
            }
            if (((Boolean) ur5.e(getPairContext().getPairParams().getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.pkm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(TaskBindDevice.r((DeviceModel) obj));
                }
            })).booleanValue()) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    String id = getPairContext().getPairParams().getId();
                    MessageEvent messageEventC = d5c.C(true);
                    Intrinsics.checkNotNullExpressionValue(messageEventC, "getIWatchCloudBind(...)");
                    TaskBindDevice$execute$4$resetResult$1 taskBindDevice$execute$4$resetResult$1 = TaskBindDevice$execute$4$resetResult$1.INSTANCE;
                    taskBindDevice$execute$12.L$0 = resultData;
                    taskBindDevice$execute$12.I$0 = 0;
                    taskBindDevice$execute$12.label = 2;
                    objE = DeviceUtilsKt.e(id, messageEventC, taskBindDevice$execute$4$resetResult$1, null, 0L, 0, taskBindDevice$execute$12, 56, null);
                } catch (Throwable th3) {
                    th = th3;
                    resultData2 = resultData;
                    Throwable th22 = th;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th22));
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    Result.m4888boximpl(objM4889constructorimpl);
                    resultData = resultData2;
                    return o(resultData);
                }
                if (objE != coroutine_suspended) {
                    resultData2 = resultData;
                    objQ = objE;
                    gp4.d(getTAG(), "result:" + ((IWatch$IWatchResetResult) objQ).getResultCode());
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    Result.m4888boximpl(objM4889constructorimpl);
                    resultData = resultData2;
                }
                return coroutine_suspended;
            }
            lo4.businessApi.i(getPairContext().getPairParams().getId());
            if (!getPairContext().getPairParams().isTransfer()) {
                OobeHelper oobeHelper = OobeHelper.a;
                String id2 = getPairContext().getPairParams().getId();
                Intrinsics.checkNotNull(id2);
                oobeHelper.h(id2, new b());
            }
        }
        return o(resultData);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.heytap.health.devicepair.manager.a
    public boolean j() {
        return true;
    }

    public final Object q(Continuation<? super ResultData> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        gp4.a(getTAG(), "enter bindDevice");
        tp5.a().g(getPairContext().getDeviceInfoReq(), new a(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
