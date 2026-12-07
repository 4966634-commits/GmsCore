package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.ThumbnailDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/hcn;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/video/api/ThumbnailDataSource;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/heytap/health/video/api/ThumbnailDataSource;", "", "precise", "b", "(Landroid/content/Context;Z)Lcom/heytap/health/video/api/ThumbnailDataSource;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class hcn {

    @NotNull
    public static final hcn a = new hcn();

    @NotNull
    public final ThumbnailDataSource a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ihj(context, false, 2, null);
    }

    @NotNull
    public final ThumbnailDataSource b(@NotNull Context context, boolean precise) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ihj(context, precise);
    }
}
