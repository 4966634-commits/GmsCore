package com.heytap.health.devicepair.manager.task.iwatch;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo;
import com.heytap.health.devicepair.manager.params.PairParams;
import com.heytap.health.protocol.iwatch.IWatch$IWatchDeviceInfoResponse;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.w56;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/iwatch/TaskIWatchGetDeviceInfo;", "Lcom/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "", "number", "Lcom/heytap/health/devicepair/manager/ResultData;", "u", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskIWatchGetDeviceInfo extends BaseTaskGetDeviceInfo {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskIWatchGetDeviceInfo(@NotNull PairContext pairContext) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.TAG = "TaskIWatchGetDeviceInfo";
    }

    @Override // com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo, com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u(@NotNull String str, @NotNull Continuation<? super ResultData> continuation) {
        TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1 taskIWatchGetDeviceInfo$getDeviceInfoByDevice$1;
        TaskIWatchGetDeviceInfo taskIWatchGetDeviceInfo;
        Object objM4889constructorimpl;
        if (continuation instanceof TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1) {
            taskIWatchGetDeviceInfo$getDeviceInfoByDevice$1 = (TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1) continuation;
            int i = taskIWatchGetDeviceInfo$getDeviceInfoByDevice$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskIWatchGetDeviceInfo$getDeviceInfoByDevice$1.label = i - Integer.MIN_VALUE;
                taskIWatchGetDeviceInfo = this;
            } else {
                taskIWatchGetDeviceInfo = this;
                taskIWatchGetDeviceInfo$getDeviceInfoByDevice$1 = new TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1(taskIWatchGetDeviceInfo, continuation);
            }
        }
        TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1 taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12 = taskIWatchGetDeviceInfo$getDeviceInfoByDevice$1;
        Object objE = taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                Result.Companion companion = Result.INSTANCE;
                String id = taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId();
                Intrinsics.checkNotNull(id);
                MessageEvent messageEventD = d5c.D();
                Intrinsics.checkNotNullExpressionValue(messageEventD, "getIWatchDeviceInfo(...)");
                TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1 taskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1 = TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1.INSTANCE;
                taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12.I$0 = 0;
                taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12.label = 1;
                objE = DeviceUtilsKt.e(id, messageEventD, taskIWatchGetDeviceInfo$getDeviceInfoByDevice$2$deviceInfoRsp$1, null, 0L, 0, taskIWatchGetDeviceInfo$getDeviceInfoByDevice$12, 56, null);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            IWatch$IWatchDeviceInfoResponse iWatch$IWatchDeviceInfoResponse = (IWatch$IWatchDeviceInfoResponse) objE;
            Node nodeByMac = lo4.managerApi.getNodeByMac(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId());
            String address = nodeByMac != null ? nodeByMac.getAddress() : null;
            gp4.a(taskIWatchGetDeviceInfo.getTAG(), "info:" + o1e.c(iWatch$IWatchDeviceInfoResponse) + "\nmac:" + d7b.a(address));
            PairParams pairParams = taskIWatchGetDeviceInfo.getPairContext().getPairParams();
            String deviceModel = iWatch$IWatchDeviceInfoResponse.getDeviceModel();
            Intrinsics.checkNotNullExpressionValue(deviceModel, "getDeviceModel(...)");
            pairParams.setModel(deviceModel);
            g5d.i(taskIWatchGetDeviceInfo.getPairContext().getContext(), taskIWatchGetDeviceInfo.getPairContext().getPairParams().getModel());
            g5d.h(taskIWatchGetDeviceInfo.getPairContext().getContext(), taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().t(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().y(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getKey());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().z(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getR1());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().u(String.valueOf(iWatch$IWatchDeviceInfoResponse.getDeviceType()));
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().v(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().w(w56.a(iWatch$IWatchDeviceInfoResponse.getDeviceSoftVersion(), taskIWatchGetDeviceInfo.getDEFAULT_VALUE()));
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().x(w56.a(iWatch$IWatchDeviceInfoResponse.getDeviceOsVersion(), taskIWatchGetDeviceInfo.getDEFAULT_OS_VERSION()));
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().A(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().n(address);
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().C(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getModel());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().B(taskIWatchGetDeviceInfo.getDEFAULT_VALUE());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().p(taskIWatchGetDeviceInfo.getDEFAULT_VALUE());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().G(iWatch$IWatchDeviceInfoResponse.getDeviceSku());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().E(taskIWatchGetDeviceInfo.getDEFAULT_VALUE());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().q(taskIWatchGetDeviceInfo.getDEFAULT_VALUE());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().s(w56.a(iWatch$IWatchDeviceInfoResponse.getDeviceOsVersion(), taskIWatchGetDeviceInfo.getDEFAULT_OS_VERSION()));
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().D(w56.a(iWatch$IWatchDeviceInfoResponse.getDeviceSoftVersion(), taskIWatchGetDeviceInfo.getDEFAULT_VALUE()));
            taskIWatchGetDeviceInfo.getPairContext().u(taskIWatchGetDeviceInfo.getDEFAULT_VALUE());
            taskIWatchGetDeviceInfo.getPairContext().v(taskIWatchGetDeviceInfo.getPairContext().getPairParams().getId());
            taskIWatchGetDeviceInfo.getPairContext().w(taskIWatchGetDeviceInfo.getEMPTY_VALUE());
            taskIWatchGetDeviceInfo.getPairContext().getDeviceInfoReq().o(taskIWatchGetDeviceInfo.getEMPTY_VALUE());
            objM4889constructorimpl = Result.m4889constructorimpl(ResultData.Companion.d(ResultData.INSTANCE, 0, "connect success", 1, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        ResultData.Companion companion3 = ResultData.INSTANCE;
        ResultData.PairFailType pairFailType = ResultData.PairFailType.PB;
        String message = thM4892exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "";
        }
        return ResultData.Companion.b(companion3, 0, new ResultData.PairExpandBean(pairFailType, message), 1, null);
    }
}
