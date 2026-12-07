package com.heytap.health.video.api;

import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.PreviewWindowPolicy;
import com.oplus.aiunit.vision.TextureWindowState;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010\u0013J\u001f\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020$2\b\b\u0002\u0010*\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020-H\u0096@¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010\u0013J\u001a\u00102\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020-H\u0096@¢\u0006\u0004\b2\u00100J\u0010\u00103\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020$H&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020$H\u0016¢\u0006\u0004\b8\u00107J/\u0010<\u001a\u00020\u00042\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000109H\u0016¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u0004H\u0097@¢\u0006\u0004\b>\u00104J\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010\u0013J\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u0013J\u000f\u0010A\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010\u0013J\u000f\u0010B\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\u0013J\u0010\u0010C\u001a\u00020\u0004H\u0096@¢\u0006\u0004\bC\u00104J\u001a\u0010D\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020-H\u0096@¢\u0006\u0004\bD\u00100J!\u0010G\u001a\u00020\u00042\u0006\u0010E\u001a\u00020 2\b\b\u0002\u0010F\u001a\u00020$H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\rH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\rH\u0016¢\u0006\u0004\bK\u0010J¨\u0006LÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/video/api/VideoEditorPreview;", "", "Landroid/view/ViewGroup;", "parent", "", ExifInterface.LONGITUDE_EAST, "(Landroid/view/ViewGroup;)V", "Lcom/oplus/aiunit/vision/hpe;", "spec", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "U", "()Lcom/oplus/aiunit/vision/hpe;", "", "widthPx", "heightPx", "j", "(II)V", "X", "()V", "", "dxNormalized", "dyNormalized", "n", "(FF)V", "scaleFactor", "o", "(F)V", "Lcom/oplus/aiunit/vision/rxe;", "policy", "Q", "(Lcom/oplus/aiunit/vision/rxe;)V", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/i9n;", "g0", "", "depthEffectEnabled", "outlineEffectEnabled", "B", "(ZZ)Z", "requireRingBeforePresent", "requireOverlayBeforePresent", "r0", "(ZZ)V", "", "timeoutMs", "D", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "y", "S", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Function0;", "onReady", "onDestroyed", "k", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", UserInfo.SEX_FEMALE, TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "m0", ExifInterface.GPS_DIRECTION_TRUE, "e0", "Y", TypedValues.AttributesType.S_TARGET, "resetFirst", "R", "(Lcom/oplus/aiunit/vision/i9n;Z)V", "o0", "()I", "q0", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface VideoEditorPreview {
    @Deprecated(message = "业务请优先使用 DepthPreviewEditor 语义 API")
    static /* synthetic */ Object W(VideoEditorPreview videoEditorPreview, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object Z(VideoEditorPreview videoEditorPreview, long j, Continuation<? super Boolean> continuation) {
        VideoEditorPreview$awaitExportReadiness$1 videoEditorPreview$awaitExportReadiness$1;
        if (continuation instanceof VideoEditorPreview$awaitExportReadiness$1) {
            videoEditorPreview$awaitExportReadiness$1 = (VideoEditorPreview$awaitExportReadiness$1) continuation;
            int i = videoEditorPreview$awaitExportReadiness$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditorPreview$awaitExportReadiness$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditorPreview$awaitExportReadiness$1 = new VideoEditorPreview$awaitExportReadiness$1(videoEditorPreview, continuation);
            }
        }
        Object objWithTimeoutOrNull = videoEditorPreview$awaitExportReadiness$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditorPreview$awaitExportReadiness$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 1L);
            VideoEditorPreview$awaitExportReadiness$2 videoEditorPreview$awaitExportReadiness$2 = new VideoEditorPreview$awaitExportReadiness$2(videoEditorPreview, null);
            videoEditorPreview$awaitExportReadiness$1.L$0 = SpillingKt.nullOutSpilledVariable(videoEditorPreview);
            videoEditorPreview$awaitExportReadiness$1.J$0 = j;
            videoEditorPreview$awaitExportReadiness$1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jCoerceAtLeast, videoEditorPreview$awaitExportReadiness$2, videoEditorPreview$awaitExportReadiness$1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    static /* synthetic */ Object b0(VideoEditorPreview videoEditorPreview, long j, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(true);
    }

    static /* synthetic */ Object n0(VideoEditorPreview videoEditorPreview, long j, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(true);
    }

    static /* synthetic */ Object p0(VideoEditorPreview videoEditorPreview, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object t0(VideoEditorPreview videoEditorPreview, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object w0(VideoEditorPreview videoEditorPreview, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    static /* synthetic */ void y0(VideoEditorPreview videoEditorPreview, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareFreshStagePresentation");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        videoEditorPreview.r0(z, z2);
    }

    default boolean B(boolean depthEffectEnabled, boolean outlineEffectEnabled) {
        return false;
    }

    @Nullable
    default Object D(long j, @NotNull Continuation<? super Boolean> continuation) {
        return n0(this, j, continuation);
    }

    void E(@NotNull ViewGroup parent);

    @Deprecated(message = "业务请优先使用 DepthPreviewEditor 语义 API")
    @Nullable
    default Object F(@NotNull Continuation<? super Unit> continuation) {
        return W(this, continuation);
    }

    default void P() {
    }

    default void Q(@NotNull PreviewWindowPolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
    }

    default void R(@NotNull TextureWindowState target, boolean resetFirst) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (resetFirst) {
            g0();
        }
        float visibleWidth = m().getVisibleWidth() / Math.max(target.getVisibleWidth(), 0.01f);
        if (Math.abs(visibleWidth - 1.0f) > 0.001f) {
            o(visibleWidth);
        }
        TextureWindowState textureWindowStateM = m();
        float panX = target.getPanX() - textureWindowStateM.getPanX();
        float panY = target.getPanY() - textureWindowStateM.getPanY();
        if (Math.abs(panX) > 1.0E-4f || Math.abs(panY) > 1.0E-4f) {
            n(panX, panY);
        }
    }

    @Nullable
    default Object S(@NotNull Continuation<? super Unit> continuation) {
        return w0(this, continuation);
    }

    default void T() {
    }

    @NotNull
    PlayerPresentationShapeSpec U();

    boolean V();

    void X();

    @Nullable
    default Object Y(long j, @NotNull Continuation<? super Boolean> continuation) {
        return Z(this, j, continuation);
    }

    default void a() {
    }

    @Nullable
    default Object a0(@NotNull Continuation<? super Unit> continuation) {
        return p0(this, continuation);
    }

    @Nullable
    default Object e0(@NotNull Continuation<? super Unit> continuation) {
        return t0(this, continuation);
    }

    void g0();

    default boolean i() {
        return true;
    }

    void j(int widthPx, int heightPx);

    default void k(@Nullable Function0<Unit> onReady, @Nullable Function0<Unit> onDestroyed) {
    }

    @NotNull
    TextureWindowState m();

    default void m0() {
    }

    void n(float dxNormalized, float dyNormalized);

    void o(float scaleFactor);

    default int o0() {
        return 0;
    }

    default void p() {
    }

    default int q0() {
        return 0;
    }

    default void r0(boolean requireRingBeforePresent, boolean requireOverlayBeforePresent) {
    }

    void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec);

    @Nullable
    default Object y(long j, @NotNull Continuation<? super Boolean> continuation) {
        return b0(this, j, continuation);
    }
}
