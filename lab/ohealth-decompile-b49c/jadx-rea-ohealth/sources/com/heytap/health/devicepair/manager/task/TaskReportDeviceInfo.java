package com.heytap.health.devicepair.manager.task;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.ResultData;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mr5;
import com.oplus.aiunit.vision.tp5;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.zwg;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010 \u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017¨\u0006!"}, d2 = {"Lcom/heytap/health/devicepair/manager/task/TaskReportDeviceInfo;", "Lcom/heytap/health/devicepair/manager/a;", "Lcom/heytap/health/devicepair/manager/PairContext;", "pairContext", "<init>", "(Lcom/heytap/health/devicepair/manager/PairContext;)V", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/devicepair/manager/ResultData;", "r", "", "t", "()V", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "TAG", "", "n", "I", "q", "()I", "u", "(I)V", "currReportCount", "o", "REPORT_TIMES", TtmlNode.TAG_P, "PAIR_RESULT_SUCCESS", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TaskReportDeviceInfo extends com.heytap.health.devicepair.manager.a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: n, reason: from kotlin metadata */
    public int currReportCount;

    /* renamed from: o, reason: from kotlin metadata */
    public final int REPORT_TIMES;

    /* renamed from: p, reason: from kotlin metadata */
    public final int PAIR_RESULT_SUCCESS;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/devicepair/manager/task/TaskReportDeviceInfo$a", "Lcom/oplus/aiunit/vision/mr5;", "", "object", "", "c", "(Ljava/lang/Object;)V", "", "e", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends mr5<Object> {
        public final /* synthetic */ Continuation<ResultData> a;
        public final /* synthetic */ TaskReportDeviceInfo b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super ResultData> continuation, TaskReportDeviceInfo taskReportDeviceInfo) {
            this.a = continuation;
            this.b = taskReportDeviceInfo;
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            super.b(e, errMsg);
            TaskReportDeviceInfo taskReportDeviceInfo = this.b;
            taskReportDeviceInfo.u(taskReportDeviceInfo.getCurrReportCount() + 1);
            Continuation<ResultData> continuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(com.heytap.health.devicepair.manager.a.c(this.b, 0, ResultData.PairFailType.CLOUND, "reportDeviceInfo faile errmsg:" + errMsg, 1, null)));
        }

        @Override // com.oplus.aiunit.vision.mr5
        public void c(Object object) {
            super.c(object);
            Continuation<ResultData> continuation = this.a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(ResultData.INSTANCE.c(this.b.PAIR_RESULT_SUCCESS, "reportDeviceInfo onSuccess")));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskReportDeviceInfo(@NotNull PairContext pairContext) {
        super(pairContext);
        Intrinsics.checkNotNullParameter(pairContext, "pairContext");
        this.TAG = "TaskReportDeviceInfo";
        this.REPORT_TIMES = 3;
        this.PAIR_RESULT_SUCCESS = 200;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0066 -> B:22:0x0069). Please report as a decompilation issue!!! */
    @Override // com.heytap.health.devicepair.manager.a
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super ResultData> continuation) throws Throwable {
        TaskReportDeviceInfo$execute$1 taskReportDeviceInfo$execute$1;
        ResultData resultDataS;
        ResultData resultData;
        if (continuation instanceof TaskReportDeviceInfo$execute$1) {
            taskReportDeviceInfo$execute$1 = (TaskReportDeviceInfo$execute$1) continuation;
            int i = taskReportDeviceInfo$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                taskReportDeviceInfo$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                taskReportDeviceInfo$execute$1 = new TaskReportDeviceInfo$execute$1(this, continuation);
            }
        }
        Object objR = taskReportDeviceInfo$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = taskReportDeviceInfo$execute$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objR);
            gp4.a(getTAG(), "executor->report deviceinfo");
            this.currReportCount = 0;
            resultDataS = s();
            if (resultDataS.b()) {
                resultDataS.getPairExpandBean().setMsg("report deviceinfo default");
                resultData = resultDataS;
                if (this.currReportCount >= this.REPORT_TIMES) {
                }
            }
            return o(resultDataS);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        resultData = (ResultData) taskReportDeviceInfo$execute$1.L$0;
        ResultKt.throwOnFailure(objR);
        resultDataS = (ResultData) objR;
        if (!resultDataS.b()) {
            gp4.a(getTAG(), "execute->" + resultDataS);
            if (this.currReportCount >= this.REPORT_TIMES) {
                taskReportDeviceInfo$execute$1.L$0 = resultData;
                taskReportDeviceInfo$execute$1.label = 1;
                objR = r(taskReportDeviceInfo$execute$1);
                if (objR == coroutine_suspended) {
                    return coroutine_suspended;
                }
                resultDataS = (ResultData) objR;
                if (!resultDataS.b()) {
                }
            } else {
                resultDataS = resultData;
            }
        }
        return o(resultDataS);
    }

    @Override // com.heytap.health.devicepair.manager.a
    @NotNull
    /* renamed from: h, reason: from getter */
    public String getTAG() {
        return this.TAG;
    }

    /* renamed from: q, reason: from getter */
    public final int getCurrReportCount() {
        return this.currReportCount;
    }

    public final Object r(Continuation<? super ResultData> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        tp5.a().i(getPairContext().getDeviceInfoReq(), new a(safeContinuation, this));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final ResultData s() {
        t();
        g5d.k(getPairContext().getContext(), getPairContext().getPairParams().getId(), 11);
        return ResultData.Companion.d(ResultData.INSTANCE, 0, "saveDeiceInfo success", 1, null);
    }

    public final void t() {
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(getPairContext().getPairParams().getId());
        if (boundDeviceInfoByMac == null) {
            gp4.b(getTAG(), "saveDeviceInfo fail not find " + d7b.a(getPairContext().getPairParams().getId()));
            return;
        }
        zwg deviceInfoReq = getPairContext().getDeviceInfoReq();
        boundDeviceInfoByMac.setDeviceName(deviceInfoReq.e());
        boundDeviceInfoByMac.setIwatchKey(deviceInfoReq.g());
        boundDeviceInfoByMac.setIwatchRandom(deviceInfoReq.h());
        boundDeviceInfoByMac.setDeviceMarketName(deviceInfoReq.d());
        boundDeviceInfoByMac.setBleMac(deviceInfoReq.a());
        boundDeviceInfoByMac.setManufacturer(deviceInfoReq.i());
        boundDeviceInfoByMac.setSku(deviceInfoReq.k());
        boundDeviceInfoByMac.setSkuCode(deviceInfoReq.l());
        boundDeviceInfoByMac.setSkuMarketName(deviceInfoReq.m());
        boundDeviceInfoByMac.setBleSecretMetadata(deviceInfoReq.b());
        boundDeviceInfoByMac.setProjectId(deviceInfoReq.j());
        boundDeviceInfoByMac.setBoardId(deviceInfoReq.c());
        boundDeviceInfoByMac.setAppTerminalId(xim.i());
        boundDeviceInfoByMac.setDeviceMarketName(deviceInfoReq.d());
        boundDeviceInfoByMac.setSkuMarketName(deviceInfoReq.m());
        boundDeviceInfoByMac.setImei(getPairContext().getDeviceImei());
        ip4Var.v(boundDeviceInfoByMac, "saveDeviceInfo");
        DMLocalDeviceManager.a.R(boundDeviceInfoByMac);
    }

    public final void u(int i) {
        this.currReportCount = i;
    }
}
