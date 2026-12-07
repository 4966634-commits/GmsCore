package com.oplus.aiunit.vision;

import android.net.Uri;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/tn5;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "b", "()Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "Landroid/net/Uri;", "n", "()Landroid/net/Uri;", "originalVideoUri", "d", "portraitVideoUri", "Landroid/view/Surface;", "c", "()Landroid/view/Surface;", "previewSurface", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface tn5 {
    void a();

    @NotNull
    SingleVideoDepthCompositeView b();

    @Nullable
    Surface c();

    @Nullable
    Uri d();

    void m();

    @Nullable
    Uri n();

    void s();
}
