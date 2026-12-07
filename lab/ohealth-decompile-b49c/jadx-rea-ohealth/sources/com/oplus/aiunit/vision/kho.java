package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.VideoExporter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/xgo;", "Landroid/content/Context;", "context", "Lcom/heytap/health/video/api/VideoExporter;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xgo;Landroid/content/Context;)Lcom/heytap/health/video/api/VideoExporter;", "lib_video_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class kho {
    @NotNull
    public static final VideoExporter a(@NotNull xgo xgoVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(xgoVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return jho.a.a(context);
    }
}
