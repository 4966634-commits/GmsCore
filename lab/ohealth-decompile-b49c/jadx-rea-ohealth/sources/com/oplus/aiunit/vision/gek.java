package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/gek;", "", "<init>", "()V", "Landroid/content/res/Configuration;", "configuration", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/res/Configuration;)I", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class gek {

    @NotNull
    public static final gek a = new gek();

    public final int a(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(configuration.screenWidthDp, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(configuration.screenHeightDp, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(iCoerceAtLeast - 32, 0);
        return configuration.smallestScreenWidthDp >= 600 ? Math.min(476, iCoerceAtLeast3) : iCoerceAtLeast > iCoerceAtLeast2 ? Math.min(456, iCoerceAtLeast3) : iCoerceAtLeast3;
    }

    public final int b(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return RangesKt.coerceAtLeast(a(configuration), 296);
    }
}
