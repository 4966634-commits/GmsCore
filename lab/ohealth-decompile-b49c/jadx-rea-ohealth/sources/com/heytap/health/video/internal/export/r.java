package com.heytap.health.video.internal.export;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/video/internal/export/r;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "videoUri", "", "thumbWidthPx", "thumbHeightPx", "fallbackRotationDegrees", "", "precise", "Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;IIIZ)Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", "Landroid/content/Context;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class r {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public r(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Nullable
    public final NormalSdrThumbnailExtractor a(@NotNull Uri videoUri, int thumbWidthPx, int thumbHeightPx, int fallbackRotationDegrees, boolean precise) {
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        return NormalSdrThumbnailExtractor.s.a(this.context, videoUri, RangesKt.coerceAtLeast(thumbWidthPx, 1), RangesKt.coerceAtLeast(thumbHeightPx, 1), fallbackRotationDegrees, precise);
    }
}
