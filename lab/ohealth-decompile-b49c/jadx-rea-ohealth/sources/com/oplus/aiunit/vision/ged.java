package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/ged;", "", "Lcom/oplus/aiunit/vision/qc3;", "pipeline", "<init>", "(Lcom/oplus/aiunit/vision/qc3;)V", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/qc3;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ged {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final qc3 pipeline;

    public ged(@NotNull qc3 pipeline) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        this.pipeline = pipeline;
    }

    @NotNull
    public final Bitmap a() {
        return this.pipeline.i1();
    }
}
