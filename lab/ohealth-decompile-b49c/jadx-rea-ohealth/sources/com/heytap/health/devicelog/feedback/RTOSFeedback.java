package com.heytap.health.devicelog.feedback;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.devicelog.feedback.a;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.file.LogKitProto$LogListRsp;
import com.oplus.aiunit.vision.LogGetParam;
import com.oplus.aiunit.vision.LogGetResult;
import com.oplus.aiunit.vision.co2;
import com.oplus.aiunit.vision.j3o;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/devicelog/feedback/RTOSFeedback;", "Lcom/heytap/health/devicelog/feedback/Feedback;", "<init>", "()V", "Lkotlin/Pair;", "", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "feedbackOption", "Lcom/heytap/health/devicelog/feedback/a$a;", "n", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fbOption", "o", "w", "Z", "f", "()Z", "forceConnected", "x", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isRTOSDevice", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class RTOSFeedback extends Feedback {

    /* renamed from: w, reason: from kotlin metadata */
    public final boolean forceConnected;

    /* renamed from: x, reason: from kotlin metadata */
    public final boolean isRTOSDevice = true;

    public static /* synthetic */ Object x(RTOSFeedback rTOSFeedback, FeedbackOption feedbackOption, Continuation<? super a.C0344a> continuation) {
        return a.C0344a.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object y(RTOSFeedback rTOSFeedback, FeedbackOption feedbackOption, Continuation<? super String> continuation) {
        RTOSFeedback$doSync$1 rTOSFeedback$doSync$1;
        RTOSFeedback rTOSFeedback2;
        if (continuation instanceof RTOSFeedback$doSync$1) {
            rTOSFeedback$doSync$1 = (RTOSFeedback$doSync$1) continuation;
            int i = rTOSFeedback$doSync$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                rTOSFeedback$doSync$1.label = i - Integer.MIN_VALUE;
                rTOSFeedback2 = rTOSFeedback;
            } else {
                rTOSFeedback2 = rTOSFeedback;
                rTOSFeedback$doSync$1 = new RTOSFeedback$doSync$1(rTOSFeedback2, continuation);
            }
        }
        Object objA = rTOSFeedback$doSync$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = rTOSFeedback$doSync$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            co2 co2Var = new co2(new WaitDevicePackage(), new b(), new SyncLogFiles(), new UploadFileOcloud(), new j3o());
            LogGetParam logGetParam = new LogGetParam(feedbackOption, rTOSFeedback2.r(), rTOSFeedback2.q(), rTOSFeedback2.s(), null, null, null, 112, null);
            rTOSFeedback$doSync$1.L$0 = SpillingKt.nullOutSpilledVariable(rTOSFeedback2);
            rTOSFeedback$doSync$1.L$1 = SpillingKt.nullOutSpilledVariable(feedbackOption);
            rTOSFeedback$doSync$1.label = 1;
            objA = co2Var.a(logGetParam, rTOSFeedback$doSync$1);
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

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object z(RTOSFeedback rTOSFeedback, Continuation<? super Pair<Boolean, ? extends List<String>>> continuation) throws InvalidProtocolBufferException, DMCallException {
        RTOSFeedback$loadHistoryLogs$1 rTOSFeedback$loadHistoryLogs$1;
        if (continuation instanceof RTOSFeedback$loadHistoryLogs$1) {
            rTOSFeedback$loadHistoryLogs$1 = (RTOSFeedback$loadHistoryLogs$1) continuation;
            int i = rTOSFeedback$loadHistoryLogs$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                rTOSFeedback$loadHistoryLogs$1.label = i - Integer.MIN_VALUE;
            } else {
                rTOSFeedback$loadHistoryLogs$1 = new RTOSFeedback$loadHistoryLogs$1(rTOSFeedback, continuation);
            }
        }
        RTOSFeedback$loadHistoryLogs$1 rTOSFeedback$loadHistoryLogs$12 = rTOSFeedback$loadHistoryLogs$1;
        Object objF = rTOSFeedback$loadHistoryLogs$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = rTOSFeedback$loadHistoryLogs$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            nn4 nn4Var = lo4.devicePrimary.callApi;
            MessageEvent messageEvent = new MessageEvent(28, 2, null);
            rTOSFeedback$loadHistoryLogs$12.L$0 = SpillingKt.nullOutSpilledVariable(rTOSFeedback);
            rTOSFeedback$loadHistoryLogs$12.label = 1;
            objF = nn4.f(nn4Var, messageEvent, null, 0L, 0, rTOSFeedback$loadHistoryLogs$12, 14, null);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        Intrinsics.checkNotNull(objF);
        return TuplesKt.to(Boxing.boxBoolean(false), LogKitProto$LogListRsp.parseFrom(((MessageEvent) objF).getData()).getLogListList());
    }

    @Override // com.oplus.aiunit.vision.tr9
    @Nullable
    public Object a(@NotNull Continuation<? super Pair<Boolean, ? extends List<String>>> continuation) {
        return z(this, continuation);
    }

    @Override // com.oplus.aiunit.vision.tr9
    /* renamed from: f, reason: from getter */
    public boolean getForceConnected() {
        return this.forceConnected;
    }

    @Override // com.oplus.aiunit.vision.tr9
    /* renamed from: i, reason: from getter */
    public boolean getIsRTOSDevice() {
        return this.isRTOSDevice;
    }

    @Override // com.heytap.health.devicelog.feedback.Feedback
    @Nullable
    public Object n(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super a.C0344a> continuation) {
        return x(this, feedbackOption, continuation);
    }

    @Override // com.heytap.health.devicelog.feedback.Feedback
    @Nullable
    public Object o(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super String> continuation) {
        return y(this, feedbackOption, continuation);
    }
}
