package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.PreviewComposeBand;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/km5;", "", "<init>", "()V", "", "layerZ", "Lcom/heytap/health/video/api/PreviewComposeBand;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/video/api/PreviewComposeBand;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class km5 {

    @NotNull
    public static final km5 a = new km5();

    @NotNull
    public final PreviewComposeBand a(int layerZ) {
        return layerZ == -4 ? PreviewComposeBand.SLOT_BACK : layerZ <= -2 ? PreviewComposeBand.UNDER_VIDEO : layerZ <= 10 ? PreviewComposeBand.MIDDLE : PreviewComposeBand.TOP;
    }
}
