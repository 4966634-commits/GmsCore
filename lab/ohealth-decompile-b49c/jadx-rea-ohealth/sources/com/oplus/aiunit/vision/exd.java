package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/exd;", "", "<init>", "()V", "", "softness", "Lkotlin/Function0;", "", "draw", "b", "(FLkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function0;)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class exd {

    @NotNull
    public static final exd a = new exd();

    public final void a(@NotNull Function0<Unit> draw) {
        Intrinsics.checkNotNullParameter(draw, "draw");
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, 9728);
        try {
            draw.invoke();
        } finally {
            GLES20.glTexParameteri(36197, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
            GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        }
    }

    public final void b(float softness, @NotNull Function0<Unit> draw) {
        Intrinsics.checkNotNullParameter(draw, "draw");
        if (softness <= 0.0f) {
            a(draw);
        } else {
            draw.invoke();
        }
    }
}
