package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.a;
import com.heytap.health.settings.watch.schoolmode.proto.SchoolModeProto$SchoolModeSet;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.lo4;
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

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskGetParentalControlStatus;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskGetParentalControlStatus extends a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskGetParentalControlStatus(@NotNull PairContext pairContext) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.TAG = "TaskGetParentalControlStatus";
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) {
        TaskGetParentalControlStatus$execute$1 taskGetParentalControlStatus$execute$1;
        String id;
        UserDeviceInfo boundDeviceInfoByMac;
        String str;
        ResultData resultDataD;
        Throwable th;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        if (continuation instanceof TaskGetParentalControlStatus$execute$1) {
            taskGetParentalControlStatus$execute$1 = (TaskGetParentalControlStatus$execute$1) continuation;
            int i = taskGetParentalControlStatus$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskGetParentalControlStatus$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskGetParentalControlStatus$execute$1 = new TaskGetParentalControlStatus$execute$1(this, continuation);
            }
        }
        TaskGetParentalControlStatus$execute$1 taskGetParentalControlStatus$execute$12 = taskGetParentalControlStatus$execute$1;
        Object objE = taskGetParentalControlStatus$execute$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskGetParentalControlStatus$execute$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objE);
            id = getPairContext().getPairParams().getId();
            Intrinsics.checkNotNull(id);
            try {
                Result.Companion companion = Result.INSTANCE;
                boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(id);
            } catch (Throwable th2) {
                th = th2;
                str = id;
                Result.Companion companion2 = Result.INSTANCE;
                id = str;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
            }
            if (!gjd.a(boundDeviceInfoByMac).h()) {
                resultDataD = ResultData.Companion.d(ResultData.INSTANCE, 0, getPairContext().getPairParams().getModel() + " " + (boundDeviceInfoByMac != null ? boundDeviceInfoByMac.getFirmwareVersion() : null) + " not support ParentalControl", 1, null);
                objM4889constructorimpl = Result.m4889constructorimpl(resultDataD);
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    return objM4889constructorimpl;
                }
                lo4.businessApi.j(id, false);
                return ResultData.Companion.d(ResultData.INSTANCE, 0, "ParentalControlStatus error:" + thM4892exceptionOrNullimpl.getMessage(), 1, null);
            }
            MessageEvent messageEventP = d5c.P();
            Intrinsics.checkNotNullExpressionValue(messageEventP, "getParentalControlEnableStatus(...)");
            TaskGetParentalControlStatus$execute$2$result$1 taskGetParentalControlStatus$execute$2$result$1 = TaskGetParentalControlStatus$execute$2$result$1.INSTANCE;
            taskGetParentalControlStatus$execute$12.L$0 = id;
            taskGetParentalControlStatus$execute$12.L$1 = SpillingKt.nullOutSpilledVariable(boundDeviceInfoByMac);
            taskGetParentalControlStatus$execute$12.I$0 = 0;
            taskGetParentalControlStatus$execute$12.label = 1;
            objE = DeviceUtilsKt.e(id, messageEventP, taskGetParentalControlStatus$execute$2$result$1, null, 0L, 3, taskGetParentalControlStatus$execute$12, 24, null);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = id;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) taskGetParentalControlStatus$execute$12.L$0;
            try {
                ResultKt.throwOnFailure(objE);
            } catch (Throwable th3) {
                th = th3;
                Result.Companion companion22 = Result.INSTANCE;
                id = str;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
            }
        }
        boolean z = ((SchoolModeProto$SchoolModeSet) objE).getEnable() == 1;
        lo4.businessApi.j(str, z);
        id = str;
        resultDataD = ResultData.Companion.d(ResultData.INSTANCE, 0, "ParentalControlStatus " + z, 1, null);
        objM4889constructorimpl = Result.m4889constructorimpl(resultDataD);
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
        }
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }
}
