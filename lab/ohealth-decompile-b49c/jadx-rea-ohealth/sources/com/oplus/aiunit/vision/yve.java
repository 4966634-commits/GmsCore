package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/yve;", "", "<init>", "()V", "", "pixels", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([I)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class yve {

    @NotNull
    public static final yve a = new yve();

    public final boolean a(@NotNull int[] pixels) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        int length = pixels.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            int i2 = pixels[i];
            int i3 = i2 >>> 24;
            if (i3 != 0 && i3 != 255) {
                int i4 = i3 / 2;
                pixels[i] = (RangesKt.coerceAtMost(((((i2 >>> 16) & 255) * 255) + i4) / i3, 255) << 16) | (i3 << 24) | (RangesKt.coerceAtMost(((((i2 >>> 8) & 255) * 255) + i4) / i3, 255) << 8) | RangesKt.coerceAtMost((((i2 & 255) * 255) + i4) / i3, 255);
                z = true;
            }
        }
        return z;
    }
}
