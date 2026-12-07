package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/a1k;", "", "<init>", "()V", "", "sportMode", "", "isPaused", "isFatBurnMode", "Lcom/oplus/aiunit/vision/f38;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZZ)Lcom/oplus/aiunit/vision/f38;", "b", "(IZ)Lcom/oplus/aiunit/vision/f38;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a1k {

    @NotNull
    public static final a1k a = new a1k();

    @Nullable
    public final FluidCloudSportIconLottieSpec a(int sportMode, boolean isPaused, boolean isFatBurnMode) {
        if (isPaused) {
            return null;
        }
        return b(sportMode, isFatBurnMode);
    }

    public final FluidCloudSportIconLottieSpec b(int sportMode, boolean isFatBurnMode) {
        String strB;
        try {
            File fileG = x0k.a.g(sportMode, isFatBurnMode);
            if (fileG == null || (strB = z0k.a.b(fileG)) == null) {
                return null;
            }
            return new FluidCloudSportIconLottieSpec(strB, -1);
        } catch (Throwable th) {
            f2b.v("SportCastFcLottiePolicy", "resolve null: exception " + th.getMessage());
            return null;
        }
    }
}
