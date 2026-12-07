package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class hm5 {
    @NotNull
    public static final DepthOverlayExportTrack a(boolean z, @NotNull DepthOverlayExportTrack exportTrack) {
        Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
        return !z ? DepthOverlayExportTrack.PREVIEW_ONLY : exportTrack;
    }
}
