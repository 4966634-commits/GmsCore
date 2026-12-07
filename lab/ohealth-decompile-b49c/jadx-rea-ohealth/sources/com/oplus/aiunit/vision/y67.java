package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"", "Lkotlin/Pair;", "b", "(J)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class y67 {
    @NotNull
    public static final Pair<Long, Long> a(long j) {
        LocalDate localDateO = z45.o(z45.t(j));
        Long lValueOf = Long.valueOf(z45.n(localDateO));
        LocalDate localDatePlusMonths = localDateO.plusMonths(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        return TuplesKt.to(lValueOf, Long.valueOf(z45.n(localDatePlusMonths) - 1));
    }

    @NotNull
    public static final Pair<Long, Long> b(long j) {
        LocalDate localDateK = z45.k(z45.t(j));
        Intrinsics.checkNotNull(localDateK);
        Long lValueOf = Long.valueOf(z45.n(localDateK));
        LocalDate localDatePlusDays = localDateK.plusDays(7L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return TuplesKt.to(lValueOf, Long.valueOf(z45.n(localDatePlusDays) - 1));
    }

    @NotNull
    public static final Pair<Long, Long> c(long j) {
        LocalDate localDateWithMonth = z45.t(j).withMonth(1);
        Intrinsics.checkNotNullExpressionValue(localDateWithMonth, "withMonth(...)");
        LocalDate localDateO = z45.o(localDateWithMonth);
        Long lValueOf = Long.valueOf(z45.n(localDateO));
        LocalDate localDatePlusYears = localDateO.plusYears(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusYears, "plusYears(...)");
        return TuplesKt.to(lValueOf, Long.valueOf(z45.n(localDatePlusYears) - 1));
    }
}
