package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.op9;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0019\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0004\u001a\u0019\u0010\n\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0006¢\u0006\u0004\b\n\u0010\b\u001a\u0019\u0010\u000b\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0004\u001a\u0019\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\r*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\r*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\n \u0002*\u0004\u0018\u00010\u00000\u0000*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u0000*\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\u0017*\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0011\u0010\u001e\u001a\u00020\u0006*\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010#\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b#\u0010\u0015\u001a\u0011\u0010$\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Ljava/time/LocalDate;", "", "kotlin.jvm.PlatformType", "n", "(Ljava/time/LocalDate;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "", "r", "(J)Ljava/lang/String;", "q", TtmlNode.TAG_P, "o", "date", "", "b", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/time/LocalDate;)J", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "d", "Ljava/time/LocalDateTime;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/time/LocalDate;)Ljava/time/LocalDateTime;", "j", "(J)Ljava/time/LocalDate;", "k", "(J)Ljava/time/LocalDateTime;", "c", "(J)J", "weekAgo", "e", "(Ljava/time/LocalDate;I)Ljava/time/LocalDate;", CmcdData.STREAMING_FORMAT_HLS, "g", "step_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class b {
    public static final int a(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return a.INSTANCE.a(localDate, date);
    }

    public static final int b(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return a.INSTANCE.a(localDate, date) + 1;
    }

    public static final long c(long j) {
        return a.INSTANCE.c(j);
    }

    @NotNull
    public static final LocalDate d(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return a.INSTANCE.i(localDate);
    }

    @NotNull
    public static final LocalDate e(@NotNull LocalDate localDate, int i) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        LocalDate localDateMinusWeeks = localDate.with((TemporalAdjuster) DayOfWeek.MONDAY).minusWeeks(RangesKt.coerceAtLeast(i, 0));
        Intrinsics.checkNotNullExpressionValue(localDateMinusWeeks, "minusWeeks(...)");
        return localDateMinusWeeks;
    }

    public static final int f(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return a.INSTANCE.b(localDate, date);
    }

    @NotNull
    public static final LocalDate g(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfNextMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return localDateWith;
    }

    @NotNull
    public static final LocalDate h(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        if (Intrinsics.areEqual(localDate, localDate.withDayOfMonth(1))) {
            LocalDate localDateWithDayOfMonth = localDate.minusDays(1L).withDayOfMonth(1);
            Intrinsics.checkNotNull(localDateWithDayOfMonth);
            return localDateWithDayOfMonth;
        }
        LocalDate localDateWithDayOfMonth2 = localDate.withDayOfMonth(1);
        Intrinsics.checkNotNull(localDateWithDayOfMonth2);
        return localDateWithDayOfMonth2;
    }

    public static final LocalDate i(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.withDayOfMonth(1);
    }

    @NotNull
    public static final LocalDate j(long j) {
        return a.INSTANCE.j(j);
    }

    @NotNull
    public static final LocalDateTime k(long j) {
        return a.INSTANCE.k(j);
    }

    @NotNull
    public static final LocalDateTime l(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return a.INSTANCE.k(m(localDate));
    }

    public static final long m(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return a.INSTANCE.p(localDate);
    }

    public static final String n(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(m(localDate), "MMMdd");
    }

    public static final String o(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(m(localDate), "yyyy");
    }

    public static final String p(long j) {
        return op9.d(j, "yyyyMMM");
    }

    public static final String q(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(m(localDate), "yyyyMMM");
    }

    public static final String r(long j) {
        return op9.d(j, "yyyyMMMdd");
    }

    public static final String s(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(m(localDate), "yyyyMMMdd");
    }
}
