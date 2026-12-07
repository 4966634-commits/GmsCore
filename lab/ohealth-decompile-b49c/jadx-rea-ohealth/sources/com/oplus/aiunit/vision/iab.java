package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Z", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class iab {
    public static final boolean a(@NotNull GlOverlayVideoKind glOverlayVideoKind) {
        Intrinsics.checkNotNullParameter(glOverlayVideoKind, "<this>");
        return glOverlayVideoKind == GlOverlayVideoKind.MASKED_SLOT_SPLIT || glOverlayVideoKind == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE;
    }
}
