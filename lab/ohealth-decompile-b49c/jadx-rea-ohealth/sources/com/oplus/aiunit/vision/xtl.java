package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/xtl;", "", "<init>", "()V", "Ljava/time/LocalDate;", "selected", "earliest", "latest", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Lkotlin/Pair;", "", TypedValues.AttributesType.S_TARGET, "axisMin", "axisMax", "visibleRange", "b", "(FFFF)F", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class xtl {

    @NotNull
    public static final xtl a = new xtl();

    @NotNull
    public final Pair<LocalDate, LocalDate> a(@NotNull LocalDate selected, @NotNull LocalDate earliest, @NotNull LocalDate latest) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(earliest, "earliest");
        Intrinsics.checkNotNullParameter(latest, "latest");
        LocalDate localDate = (LocalDate) RangesKt.coerceIn(selected.with((TemporalAdjuster) DayOfWeek.MONDAY), earliest, (LocalDate) RangesKt.coerceAtLeast(latest.minusDays(6L), earliest));
        return TuplesKt.to(localDate, localDate.plusDays(6L));
    }

    public final float b(float target, float axisMin, float axisMax, float visibleRange) {
        return RangesKt.coerceIn(target, axisMin, RangesKt.coerceAtLeast(axisMax - visibleRange, axisMin));
    }
}
