package com.heytap.health.devicelog.feedback;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.co2;
import com.oplus.aiunit.vision.xec;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/devicelog/feedback/RTOSNoCloudFeedback;", "Lcom/heytap/health/devicelog/feedback/RTOSFeedback;", "<init>", "()V", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "fbOption", "", "o", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "isRTOSDevice", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RTOSNoCloudFeedback extends RTOSFeedback {
    @Override // com.heytap.health.devicelog.feedback.RTOSFeedback, com.oplus.aiunit.vision.tr9
    /* renamed from: i */
    public boolean getIsRTOSDevice() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // com.heytap.health.devicelog.feedback.RTOSFeedback, com.heytap.health.devicelog.feedback.Feedback
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super String> continuation) {
        RTOSNoCloudFeedback$doSync$1 rTOSNoCloudFeedback$doSync$1;
        RTOSNoCloudFeedback rTOSNoCloudFeedback;
        if (continuation instanceof RTOSNoCloudFeedback$doSync$1) {
            rTOSNoCloudFeedback$doSync$1 = (RTOSNoCloudFeedback$doSync$1) continuation;
            int i = rTOSNoCloudFeedback$doSync$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                rTOSNoCloudFeedback$doSync$1.label = i - Integer.MIN_VALUE;
                rTOSNoCloudFeedback = this;
            } else {
                rTOSNoCloudFeedback = this;
                rTOSNoCloudFeedback$doSync$1 = new RTOSNoCloudFeedback$doSync$1(rTOSNoCloudFeedback, continuation);
            }
        }
        Object objA = rTOSNoCloudFeedback$doSync$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = rTOSNoCloudFeedback$doSync$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            co2 co2Var = new co2(new b(), new SyncLogFiles(), new xec());
            LogGetParam logGetParam = new LogGetParam(feedbackOption, rTOSNoCloudFeedback.r(), rTOSNoCloudFeedback.q(), rTOSNoCloudFeedback.s(), null, null, null, 112, null);
            rTOSNoCloudFeedback$doSync$1.L$0 = SpillingKt.nullOutSpilledVariable(feedbackOption);
            rTOSNoCloudFeedback$doSync$1.label = 1;
            objA = co2Var.a(logGetParam, rTOSNoCloudFeedback$doSync$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        return ((LogGetResult) objA).getFid();
    }
}
