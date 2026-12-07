package com.oplus.aiunit.vision;

import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.protocol.file.LogKitProto$LogKitStateRsp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tH¦@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0014R\u0014\u0010 \u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/tr9;", "", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "fbOption", "", "b", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/heytap/health/devicelog/feedback/FeedbackOption;)V", "Lkotlin/Pair;", "", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClear", "()V", "Landroidx/lifecycle/LiveData;", "Lcom/heytap/health/devicelog/feedback/a;", "d", "()Landroidx/lifecycle/LiveData;", "feedbackStage", "", "e", "logSyncProgress", "c", "fileUploadProgress", "Lcom/heytap/health/protocol/file/LogKitProto$LogKitStateRsp;", CmcdData.STREAMING_FORMAT_HLS, "logStateChange", "f", "()Z", "forceConnected", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isRTOSDevice", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface tr9 {
    @Nullable
    Object a(@NotNull Continuation<? super Pair<Boolean, ? extends List<String>>> continuation);

    @Nullable
    Object b(@NotNull FeedbackOption feedbackOption, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    LiveData<Float> c();

    @NotNull
    LiveData<com.heytap.health.devicelog.feedback.a> d();

    @NotNull
    LiveData<Float> e();

    /* renamed from: f */
    boolean getForceConnected();

    void g(@NotNull FeedbackOption fbOption);

    @NotNull
    LiveData<LogKitProto$LogKitStateRsp> h();

    /* renamed from: i */
    boolean getIsRTOSDevice();

    default void onClear() {
    }
}
