package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/fto;", "", "<init>", "()V", "", "commonCount", "", "hasHistory", "spanCount", "expanded", "Lcom/oplus/aiunit/vision/eto;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZIZ)Lcom/oplus/aiunit/vision/eto;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class fto {

    @NotNull
    public static final fto a = new fto();

    @JvmStatic
    @NotNull
    public static final WatchFaceCenterCollapsePlan a(int commonCount, boolean hasHistory, int spanCount, boolean expanded) {
        if (spanCount < 1) {
            spanCount = 1;
        }
        if (commonCount < 0) {
            commonCount = 0;
        }
        boolean z = hasHistory || commonCount > spanCount;
        boolean z2 = z && expanded;
        if (z && !z2) {
            commonCount = Math.min(commonCount, spanCount);
        }
        return new WatchFaceCenterCollapsePlan(commonCount, z, z2, hasHistory && z2);
    }
}
