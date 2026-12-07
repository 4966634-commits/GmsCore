package com.heytap.health.devicelog.feedback;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device.log.DeviceFileRepo;
import com.heytap.health.devicelog.feedback.a;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xea;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/devicelog/feedback/SyncLogFiles;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/g1b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "", "c", "(Lcom/oplus/aiunit/vision/f1b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SyncLogFiles implements xea<LogGetParam, LogGetResult> {

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/devicelog/feedback/SyncLogFiles$a", "Lcom/heytap/health/device/log/DeviceFileRepo$a;", "", "progress", "", "parentDir", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FLjava/lang/String;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements DeviceFileRepo.a {
        public final /* synthetic */ LogGetParam a;

        public a(LogGetParam logGetParam) {
            this.a = logGetParam;
        }

        @Override // com.heytap.health.device.log.DeviceFileRepo.a
        public void a(float progress, String parentDir) {
            if (progress > 0.0f) {
                MutableLiveData<Float> mutableLiveDataA = this.a.a();
                Intrinsics.checkNotNull(mutableLiveDataA);
                mutableLiveDataA.postValue(Float.valueOf((0.8f * progress) + 0.2f));
            }
            f2b.c(Feedback.INSTANCE.a(), "doSyncDeviceLog onProgress: " + progress);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull xea.a<LogGetParam, LogGetResult> aVar, @NotNull Continuation<? super LogGetResult> continuation) {
        SyncLogFiles$intercept$1 syncLogFiles$intercept$1;
        LogGetParam logGetParam;
        FeedbackOption fbOption;
        Map<String, String> fileKeys;
        IllegalStateException illegalStateException;
        xea.a<LogGetParam, LogGetResult> aVar2;
        LogGetParam logGetParam2;
        FeedbackOption feedbackOption;
        LogGetParam logGetParam3;
        if (continuation instanceof SyncLogFiles$intercept$1) {
            syncLogFiles$intercept$1 = (SyncLogFiles$intercept$1) continuation;
            int i = syncLogFiles$intercept$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                syncLogFiles$intercept$1.label = i - Integer.MIN_VALUE;
            } else {
                syncLogFiles$intercept$1 = new SyncLogFiles$intercept$1(this, continuation);
            }
        }
        Object obj = syncLogFiles$intercept$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = syncLogFiles$intercept$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            logGetParam = (LogGetParam) aVar.request();
            fbOption = logGetParam.getFbOption();
            List<String> uploadFailFiles = fbOption.getUploadFailFiles();
            if ((uploadFailFiles != null && !uploadFailFiles.isEmpty()) || ((fileKeys = fbOption.getFileKeys()) != null && !fileKeys.isEmpty())) {
                f2b.o(Feedback.INSTANCE.a(), "SyncLogFiles skip, current is pre commit error now retry");
                syncLogFiles$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                syncLogFiles$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
                syncLogFiles$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                syncLogFiles$intercept$1.label = 1;
                Object objA = aVar.a(logGetParam, syncLogFiles$intercept$1);
                if (objA != coroutine_suspended) {
                    return objA;
                }
            } else if (fbOption.getCollectLog()) {
                MutableLiveData<com.heytap.health.devicelog.feedback.a> mutableLiveDataC = logGetParam.c();
                Intrinsics.checkNotNull(mutableLiveDataC);
                mutableLiveDataC.postValue(a.b.a);
                try {
                    syncLogFiles$intercept$1.L$0 = aVar;
                    syncLogFiles$intercept$1.L$1 = logGetParam;
                    syncLogFiles$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                    syncLogFiles$intercept$1.label = 2;
                    if (c(logGetParam, syncLogFiles$intercept$1) != coroutine_suspended) {
                    }
                } catch (IllegalStateException e) {
                    illegalStateException = e;
                    aVar2 = aVar;
                    logGetParam2 = logGetParam;
                    IllegalStateException illegalStateException2 = illegalStateException;
                    f2b.o(Feedback.INSTANCE.a(), "SyncLogFiles error " + illegalStateException2.getMessage() + " retry once");
                    syncLogFiles$intercept$1.L$0 = aVar2;
                    syncLogFiles$intercept$1.L$1 = logGetParam2;
                    syncLogFiles$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                    syncLogFiles$intercept$1.L$3 = SpillingKt.nullOutSpilledVariable(illegalStateException2);
                    syncLogFiles$intercept$1.label = 3;
                    if (this.c(logGetParam2, syncLogFiles$intercept$1) != coroutine_suspended) {
                    }
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                FeedbackOption feedbackOption2 = (FeedbackOption) syncLogFiles$intercept$1.L$2;
                logGetParam = (LogGetParam) syncLogFiles$intercept$1.L$1;
                aVar2 = (xea.a) syncLogFiles$intercept$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    fbOption = feedbackOption2;
                    aVar = aVar2;
                } catch (IllegalStateException e2) {
                    illegalStateException = e2;
                    fbOption = feedbackOption2;
                    logGetParam2 = logGetParam;
                    IllegalStateException illegalStateException22 = illegalStateException;
                    f2b.o(Feedback.INSTANCE.a(), "SyncLogFiles error " + illegalStateException22.getMessage() + " retry once");
                    syncLogFiles$intercept$1.L$0 = aVar2;
                    syncLogFiles$intercept$1.L$1 = logGetParam2;
                    syncLogFiles$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                    syncLogFiles$intercept$1.L$3 = SpillingKt.nullOutSpilledVariable(illegalStateException22);
                    syncLogFiles$intercept$1.label = 3;
                    if (this.c(logGetParam2, syncLogFiles$intercept$1) != coroutine_suspended) {
                        feedbackOption = fbOption;
                        logGetParam3 = logGetParam2;
                        aVar = aVar2;
                        logGetParam = logGetParam3;
                        fbOption = feedbackOption;
                        syncLogFiles$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                        syncLogFiles$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
                        syncLogFiles$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
                        syncLogFiles$intercept$1.L$3 = null;
                        syncLogFiles$intercept$1.label = 4;
                        Object objA2 = aVar.a(logGetParam, syncLogFiles$intercept$1);
                        if (objA2 != coroutine_suspended) {
                        }
                    }
                }
            } else if (i2 == 3) {
                feedbackOption = (FeedbackOption) syncLogFiles$intercept$1.L$2;
                LogGetParam logGetParam4 = (LogGetParam) syncLogFiles$intercept$1.L$1;
                xea.a<LogGetParam, LogGetResult> aVar3 = (xea.a) syncLogFiles$intercept$1.L$0;
                ResultKt.throwOnFailure(obj);
                logGetParam3 = logGetParam4;
                aVar = aVar3;
                logGetParam = logGetParam3;
                fbOption = feedbackOption;
            } else if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        ResultKt.throwOnFailure(obj);
        return obj;
        syncLogFiles$intercept$1.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        syncLogFiles$intercept$1.L$1 = SpillingKt.nullOutSpilledVariable(logGetParam);
        syncLogFiles$intercept$1.L$2 = SpillingKt.nullOutSpilledVariable(fbOption);
        syncLogFiles$intercept$1.L$3 = null;
        syncLogFiles$intercept$1.label = 4;
        Object objA22 = aVar.a(logGetParam, syncLogFiles$intercept$1);
        return objA22 != coroutine_suspended ? coroutine_suspended : objA22;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(LogGetParam logGetParam, Continuation<? super Unit> continuation) {
        SyncLogFiles$doSyncDeviceLog$1 syncLogFiles$doSyncDeviceLog$1;
        if (continuation instanceof SyncLogFiles$doSyncDeviceLog$1) {
            syncLogFiles$doSyncDeviceLog$1 = (SyncLogFiles$doSyncDeviceLog$1) continuation;
            int i = syncLogFiles$doSyncDeviceLog$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                syncLogFiles$doSyncDeviceLog$1.label = i - Integer.MIN_VALUE;
            } else {
                syncLogFiles$doSyncDeviceLog$1 = new SyncLogFiles$doSyncDeviceLog$1(this, continuation);
            }
        }
        SyncLogFiles$doSyncDeviceLog$1 syncLogFiles$doSyncDeviceLog$12 = syncLogFiles$doSyncDeviceLog$1;
        Object objM = syncLogFiles$doSyncDeviceLog$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = syncLogFiles$doSyncDeviceLog$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            if (!logGetParam.getFbOption().getLogNames().isEmpty()) {
                logGetParam.g().addAll(logGetParam.getFbOption().getLogNames());
            }
            if (logGetParam.g().isEmpty()) {
                f2b.o(Feedback.INSTANCE.a(), "doSyncDeviceLog no log to sync");
                return Unit.INSTANCE;
            }
            DeviceFileRepo deviceFileRepo = DeviceFileRepo.i;
            List list = CollectionsKt.toList(logGetParam.g());
            a aVar = new a(logGetParam);
            syncLogFiles$doSyncDeviceLog$12.L$0 = logGetParam;
            syncLogFiles$doSyncDeviceLog$12.label = 1;
            objM = DeviceFileRepo.m(deviceFileRepo, 0, null, list, aVar, syncLogFiles$doSyncDeviceLog$12, 3, null);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            logGetParam = (LogGetParam) syncLogFiles$doSyncDeviceLog$12.L$0;
            ResultKt.throwOnFailure(objM);
        }
        List list2 = (List) objM;
        if (list2 == null || list2.isEmpty()) {
            throw new IllegalStateException("文件同步失败，请5分钟后重试，同时勾选'更多日志'选项");
        }
        logGetParam.f().addAll(0, list2);
        return Unit.INSTANCE;
    }
}
