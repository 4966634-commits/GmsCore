package com.oplus.aiunit.vision;

import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.model.DepthCompositionMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0007H&¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\t¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nn5;", "", "Landroid/view/Surface;", "surface", "", "y", "(Landroid/view/Surface;)V", "", "v", "()Z", CmcdData.STREAMING_FORMAT_HLS, "u", "Lcom/heytap/health/video/model/DepthCompositionMode;", "f", "()Lcom/heytap/health/video/model/DepthCompositionMode;", "Lkotlin/Function0;", Constants.EXTRA_INTENT_ACTION, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "holdFailed", "x", "(Z)V", "c", "()Landroid/view/Surface;", "previewSurface", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "b", "()Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "w", "depthEffectEnabled", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface nn5 {
    @NotNull
    SingleVideoDepthCompositeView b();

    @Nullable
    Surface c();

    @NotNull
    DepthCompositionMode f();

    boolean h();

    void i(@NotNull Function0<Unit> action);

    boolean u();

    boolean v();

    boolean w();

    void x(boolean holdFailed);

    void y(@NotNull Surface surface);
}
