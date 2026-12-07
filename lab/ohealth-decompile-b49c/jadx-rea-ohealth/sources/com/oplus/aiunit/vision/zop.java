package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/zop;", "", "<init>", "()V", "", "pixelData", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class zop {

    @NotNull
    public static final zop a = new zop();

    public final boolean a(@NotNull byte[] pixelData) {
        Intrinsics.checkNotNullParameter(pixelData, "pixelData");
        if (pixelData.length % 4 != 0) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < pixelData.length; i += 4) {
            if ((pixelData[i + 3] & 255) > 0) {
                int i2 = pixelData[i] & 255;
                int i3 = pixelData[i + 1] & 255;
                int i4 = pixelData[i + 2] & 255;
                if (i2 != 255 || i3 != 255 || i4 != 255) {
                    return false;
                }
                z = true;
            }
        }
        return z;
    }
}
