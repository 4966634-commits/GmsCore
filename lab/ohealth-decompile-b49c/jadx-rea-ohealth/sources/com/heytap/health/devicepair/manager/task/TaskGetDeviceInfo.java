package com.heytap.health.devicepair.manager.task;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo;
import com.heytap.health.devicepair.manager.params.PairParams;
import com.heytap.health.devicepair.manager.task.TaskGetDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.w56;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0094@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskGetDeviceInfo;", "Lcom/heytap/health/devicepair/manager/basetask/BaseTaskGetDeviceInfo;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "", "number", "Lcom/heytap/health/devicepair/manager/ResultData;", "u", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskGetDeviceInfo extends BaseTaskGetDeviceInfo {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskGetDeviceInfo(@NotNull PairContext pairContext) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.TAG = "TaskGetDeviceInfo";
    }

    public static final String B(TaskGetDeviceInfo taskGetDeviceInfo, DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.Y6() ? taskGetDeviceInfo.getPairContext().getPairParams().getId() : dMProto$ConnectDeviceInfo.getDeviceBleMac();
    }

    public static final int C(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.u7(dMProto$ConnectDeviceInfo.getBoardId(), dMProto$ConnectDeviceInfo.getProjectId());
    }

    @Override // com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo, com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u(@NotNull String str, @NotNull Continuation<? super ResultData> continuation) throws InvalidProtocolBufferException {
        TaskGetDeviceInfo$getDeviceInfoByDevice$1 taskGetDeviceInfo$getDeviceInfoByDevice$1;
        final DMProto$ConnectDeviceInfo from;
        TaskGetDeviceInfo taskGetDeviceInfo;
        Bundle extra;
        final TaskGetDeviceInfo taskGetDeviceInfo2 = this;
        if (continuation instanceof TaskGetDeviceInfo$getDeviceInfoByDevice$1) {
            taskGetDeviceInfo$getDeviceInfoByDevice$1 = (TaskGetDeviceInfo$getDeviceInfoByDevice$1) continuation;
            int i = taskGetDeviceInfo$getDeviceInfoByDevice$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskGetDeviceInfo$getDeviceInfoByDevice$1.label = i - Integer.MIN_VALUE;
            } else {
                taskGetDeviceInfo$getDeviceInfoByDevice$1 = new TaskGetDeviceInfo$getDeviceInfoByDevice$1(taskGetDeviceInfo2, continuation);
            }
        }
        TaskGetDeviceInfo$getDeviceInfoByDevice$1 taskGetDeviceInfo$getDeviceInfoByDevice$12 = taskGetDeviceInfo$getDeviceInfoByDevice$1;
        Object objB = taskGetDeviceInfo$getDeviceInfoByDevice$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskGetDeviceInfo$getDeviceInfoByDevice$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            ip4 ip4Var = lo4.managerApi;
            String id = taskGetDeviceInfo2.getPairContext().getPairParams().getId();
            Intrinsics.checkNotNull(id);
            Node nodeByMac = ip4Var.getNodeByMac(id);
            from = DMProto$ConnectDeviceInfo.parseFrom((nodeByMac == null || (extra = nodeByMac.getExtra()) == null) ? null : extra.getByteArray(Node.DEVICE_INFO));
            if (from == null) {
                MessageEvent messageEventQ = d5c.q(str, taskGetDeviceInfo2.getPairContext().getPairParams().getId());
                try {
                    nn4 nn4Var = lo4.devicePrimary.callApi;
                    String id2 = taskGetDeviceInfo2.getPairContext().getPairParams().getId();
                    Intrinsics.checkNotNull(id2);
                    Intrinsics.checkNotNull(messageEventQ);
                    taskGetDeviceInfo$getDeviceInfoByDevice$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    taskGetDeviceInfo$getDeviceInfoByDevice$12.L$1 = taskGetDeviceInfo2;
                    taskGetDeviceInfo$getDeviceInfoByDevice$12.L$2 = SpillingKt.nullOutSpilledVariable(messageEventQ);
                    taskGetDeviceInfo$getDeviceInfoByDevice$12.I$0 = 0;
                    taskGetDeviceInfo$getDeviceInfoByDevice$12.label = 1;
                    objB = nn4.b(nn4Var, id2, messageEventQ, null, 0L, 0, taskGetDeviceInfo$getDeviceInfoByDevice$12, 28, null);
                    if (objB == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    taskGetDeviceInfo = taskGetDeviceInfo2;
                } catch (Exception e) {
                    e = e;
                    return a.c(taskGetDeviceInfo2, 0, ResultData.PairFailType.PB, "0107 send message error:" + e.getMessage(), 1, null);
                }
            }
            if (from.getDeviceBtMac() != null) {
                return a.c(taskGetDeviceInfo2, 0, ResultData.PairFailType.PB, "notifyDeviceInfoReqReceived: connectDevice is null or connectDevice mac is null", 1, null);
            }
            gp4.a(taskGetDeviceInfo2.getTAG(), "update deviceinfo : " + from);
            PairParams pairParams = taskGetDeviceInfo2.getPairContext().getPairParams();
            String deviceModel = from.getDeviceModel();
            Intrinsics.checkNotNullExpressionValue(deviceModel, "getDeviceModel(...)");
            pairParams.setModel(deviceModel);
            g5d.i(taskGetDeviceInfo2.getPairContext().getContext(), taskGetDeviceInfo2.getPairContext().getPairParams().getModel());
            g5d.h(taskGetDeviceInfo2.getPairContext().getContext(), taskGetDeviceInfo2.getPairContext().getPairParams().getId());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().t(w56.a(from.getDeviceSn(), taskGetDeviceInfo2.getDEFAULT_VALUE()));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().u(String.valueOf(from.getDeviceType()));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().v(taskGetDeviceInfo2.getPairContext().getPairParams().getId());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().w(w56.a(from.getDeviceSoftVersion(), taskGetDeviceInfo2.getDEFAULT_VALUE()));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().x(w56.a(from.getDeviceHardVersion(), taskGetDeviceInfo2.getDEFAULT_VALUE()));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().A(taskGetDeviceInfo2.getPairContext().getPairParams().getId());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().n((String) ur5.e(taskGetDeviceInfo2.getPairContext().getPairParams().getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.zlm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskGetDeviceInfo.B(this.i, from, (DeviceModel) obj);
                }
            }));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().C(taskGetDeviceInfo2.getPairContext().getPairParams().getModel());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().B(from.getManufacturer());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().p(from.getBtName());
            if (!TextUtils.isEmpty(from.getDeviceSku())) {
                taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().G(from.getDeviceSku());
            }
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().E(from.getProjectId());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().q(from.getBoardId());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().H(((Number) ur5.e(taskGetDeviceInfo2.getPairContext().getPairParams().getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.amm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(TaskGetDeviceInfo.C(from, (DeviceModel) obj));
                }
            })).intValue());
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().s(w56.a(from.getOsVersion(), taskGetDeviceInfo2.getDEFAULT_OS_VERSION()));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().D(w56.a(from.getDeviceOtaVersion(), taskGetDeviceInfo2.getDEFAULT_VALUE()));
            taskGetDeviceInfo2.getPairContext().getDeviceInfoReq().o(taskGetDeviceInfo2.getPairContext().k());
            PairContext pairContext = taskGetDeviceInfo2.getPairContext();
            String strA = w56.a(from.getDeviceImei(), taskGetDeviceInfo2.getDEFAULT_VALUE());
            Intrinsics.checkNotNullExpressionValue(strA, "checkAndGetValue(...)");
            pairContext.u(strA);
            PairContext pairContext2 = taskGetDeviceInfo2.getPairContext();
            String strA2 = w56.a(from.getDeviceSn(), taskGetDeviceInfo2.getDEFAULT_VALUE());
            Intrinsics.checkNotNullExpressionValue(strA2, "checkAndGetValue(...)");
            pairContext2.v(strA2);
            PairContext pairContext3 = taskGetDeviceInfo2.getPairContext();
            String ssoid = from.getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            pairContext3.w(ssoid);
            mz0.h().x(taskGetDeviceInfo2.getPairContext().getPairParams().getModel(), taskGetDeviceInfo2.getPairContext().getPairParams().getId(), from.getDeviceBleMac());
            return ResultData.Companion.d(ResultData.INSTANCE, 0, "get device info by device success", 1, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        taskGetDeviceInfo = (TaskGetDeviceInfo) taskGetDeviceInfo$getDeviceInfoByDevice$12.L$1;
        try {
            ResultKt.throwOnFailure(objB);
        } catch (Exception e2) {
            e = e2;
            taskGetDeviceInfo2 = taskGetDeviceInfo;
            return a.c(taskGetDeviceInfo2, 0, ResultData.PairFailType.PB, "0107 send message error:" + e.getMessage(), 1, null);
        }
        MessageEvent messageEvent = (MessageEvent) objB;
        if (messageEvent == null) {
            taskGetDeviceInfo2 = taskGetDeviceInfo;
            try {
                return a.c(taskGetDeviceInfo2, 0, ResultData.PairFailType.PB, "0107 rsp is null", 1, null);
            } catch (Exception e3) {
                e = e3;
                return a.c(taskGetDeviceInfo2, 0, ResultData.PairFailType.PB, "0107 send message error:" + e.getMessage(), 1, null);
            }
        }
        try {
            from = DMProto$ConnectDeviceInfo.parseFrom(messageEvent.getData());
            if (from == null) {
                TaskGetDeviceInfo taskGetDeviceInfo3 = taskGetDeviceInfo;
                try {
                    return a.c(taskGetDeviceInfo3, 0, ResultData.PairFailType.PB, "notifyDeviceInfoReqReceived parseFrom is null", 1, null);
                } catch (InvalidProtocolBufferException e4) {
                    e = e4;
                    taskGetDeviceInfo = taskGetDeviceInfo3;
                    return a.c(taskGetDeviceInfo, 0, ResultData.PairFailType.PB, "0107 rsp parse error:" + e.getMessage(), 1, null);
                }
            }
            if (from.getDeviceBtMac() != null) {
            }
        } catch (InvalidProtocolBufferException e5) {
            e = e5;
        }
    }
}
