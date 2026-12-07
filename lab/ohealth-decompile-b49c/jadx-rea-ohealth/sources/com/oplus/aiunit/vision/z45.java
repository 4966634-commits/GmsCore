package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjuster;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\b*\u00020\b2\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\b*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u0000*\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0018\u001a\u00020\u000f*\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\r\u001a\u0011\u0010\u001e\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0011\u0010 \u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b \u0010\r\u001a\u0011\u0010!\u001a\u00020\b*\u00020\b¢\u0006\u0004\b!\u0010\u001f\u001a\u0019\u0010\"\u001a\u00020\u0005*\u00020\b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010$\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b$\u0010\u0007\u001a\u0019\u0010&\u001a\n %*\u0004\u0018\u00010\u00000\u0000*\u00020\u0000¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010(\u001a\n %*\u0004\u0018\u00010\u00000\u0000*\u00020\u0000¢\u0006\u0004\b(\u0010'\u001a\u0019\u0010)\u001a\n %*\u0004\u0018\u00010\u00000\u0000*\u00020\u0000¢\u0006\u0004\b)\u0010'\u001a\u0011\u0010*\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b*\u0010'\u001a\u0011\u0010+\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b+\u0010'\u001a!\u0010/\u001a\u00020.*\u00020\u00002\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00102\u001a\n %*\u0004\u0018\u00010101*\u00020\u0000¢\u0006\u0004\b2\u00103\u001a\u0019\u00104\u001a\n %*\u0004\u0018\u00010101*\u00020\b¢\u0006\u0004\b4\u00105\u001a\u0019\u00106\u001a\n %*\u0004\u0018\u00010101*\u00020\b¢\u0006\u0004\b6\u00105\u001a\u0019\u00107\u001a\n %*\u0004\u0018\u00010101*\u00020\b¢\u0006\u0004\b7\u00105\u001a\u0019\u00108\u001a\n %*\u0004\u0018\u00010101*\u00020\b¢\u0006\u0004\b8\u00105\u001a\u0019\u00109\u001a\n %*\u0004\u0018\u00010101*\u00020\b¢\u0006\u0004\b9\u00105\u001a\u0019\u0010:\u001a\n %*\u0004\u0018\u00010101*\u00020\u0000¢\u0006\u0004\b:\u00103\u001a\u0019\u0010;\u001a\n %*\u0004\u0018\u00010101*\u00020\u0000¢\u0006\u0004\b;\u00103\u001a\u0011\u0010<\u001a\u00020.*\u00020\u0000¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010>\u001a\u00020.*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b>\u0010?\u001a\u0011\u0010@\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b@\u0010\u0007¨\u0006A"}, d2 = {"Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/srg;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/srg;", "z", "", "r", "(Ljava/time/LocalDate;)I", "", "dateRange", "b", "(JI)J", "x", "(Ljava/time/LocalDate;)J", "q", "Ljava/time/LocalDateTime;", "y", "(Ljava/time/LocalDateTime;)J", "w", "(J)I", "v", "(Ljava/time/LocalDate;)Ljava/time/LocalDateTime;", "t", "(J)Ljava/time/LocalDate;", "u", "(J)Ljava/time/LocalDateTime;", "date", "d", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "n", CmcdData.OBJECT_TYPE_MANIFEST, "(J)J", "f", "e", "c", "(JJ)I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "kotlin.jvm.PlatformType", "B", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "k", TtmlNode.TAG_P, "g", "o", "startDate", "endDate", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "", ExifInterface.LONGITUDE_EAST, "(Ljava/time/LocalDate;)Ljava/lang/String;", "D", "(J)Ljava/lang/String;", UserInfo.SEX_FEMALE, "I", "C", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "H", "G", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDate;)Z", "j", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", CmcdData.STREAMING_FORMAT_SS, "lib_base_overseasRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class z45 {
    public static final int A(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.getDayOfWeek().getValue();
    }

    public static final LocalDate B(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.with((TemporalAdjuster) DayOfWeek.MONDAY).minusDays(1L);
    }

    public static final String C(long j) {
        return op9.d(j, "HH:mm");
    }

    public static final String D(long j) {
        return op9.d(j, "MMMdd");
    }

    public static final String E(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(x(localDate), "MMMdd");
    }

    public static final String F(long j) {
        return op9.d(j, "MMM-dd HH:mm");
    }

    public static final String G(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(x(localDate), "yyyyMM");
    }

    public static final String H(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return op9.d(x(localDate), "yyyyMMMdd");
    }

    public static final String I(long j) {
        return op9.d(j, "yyyy-MMM-dd HH:mm");
    }

    public static final String a(long j) {
        return op9.d(j, "M/d");
    }

    public static final long b(long j, int i) {
        LocalDate localDatePlusDays = t(j).plusDays(i - 1);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return x(localDatePlusDays);
    }

    public static final int c(long j, long j2) {
        return d(t(j), t(j2));
    }

    public static final int d(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return w45.a.a(localDate, date);
    }

    public static final long e(long j) {
        return w45.a.c(j);
    }

    public static final long f(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.a.c(x(localDate));
    }

    @NotNull
    public static final LocalDate g(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.a.f(localDate);
    }

    public static final boolean h(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.getYear() == LocalDate.now().getYear();
    }

    public static final boolean i(@NotNull LocalDate localDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return w45.a.k(startDate, endDate, localDate);
    }

    public static final boolean j(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return localDate.getYear() == date.getYear() && localDate.getMonthValue() == date.getMonthValue();
    }

    public static final LocalDate k(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.with((TemporalAdjuster) DayOfWeek.MONDAY);
    }

    @NotNull
    public static final RelativeDateRange l(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        LocalDate localDateMinusDays = localDate.minusDays(30L);
        LocalDate localDateMinusDays2 = localDateMinusDays.minusDays(1L);
        LocalDate localDateMinusDays3 = localDateMinusDays2.minusDays(30L);
        if (localDateMinusDays.getDayOfMonth() == 1) {
            Intrinsics.checkNotNull(localDateMinusDays2);
            LocalDate localDateO = o(localDateMinusDays2);
            Intrinsics.checkNotNull(localDateMinusDays);
            return new RelativeDateRange(localDateO, localDateMinusDays2, localDateMinusDays, g(localDateMinusDays));
        }
        Intrinsics.checkNotNull(localDateMinusDays3);
        Intrinsics.checkNotNull(localDateMinusDays2);
        Intrinsics.checkNotNull(localDateMinusDays);
        return new RelativeDateRange(localDateMinusDays3, localDateMinusDays2, localDateMinusDays, localDate);
    }

    public static final long m(long j) {
        return w45.a.d(j);
    }

    public static final long n(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.a.d(x(localDate));
    }

    @NotNull
    public static final LocalDate o(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.a.e(localDate);
    }

    public static final LocalDate p(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.with((TemporalAdjuster) DayOfWeek.SUNDAY);
    }

    public static final long q(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.a.c(w45.i(localDate));
    }

    public static final int r(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return s(localDate);
    }

    public static final int s(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return (localDate.getYear() * 10000) + (localDate.getMonthValue() * 100) + localDate.getDayOfMonth();
    }

    @NotNull
    public static final LocalDate t(long j) {
        return w45.g(j);
    }

    @NotNull
    public static final LocalDateTime u(long j) {
        return w45.a.h(j);
    }

    @NotNull
    public static final LocalDateTime v(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.a.h(x(localDate));
    }

    public static final int w(long j) {
        return (int) ((j / 1000) / 60);
    }

    public static final long x(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return w45.i(localDate);
    }

    public static final long y(@NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return w45.a.j(localDateTime);
    }

    @NotNull
    public static final RelativeDateRange z(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        LocalDate localDateMinusDays = localDate.minusDays(6L);
        LocalDate localDateMinusDays2 = localDateMinusDays.minusDays(1L);
        LocalDate localDateMinusDays3 = localDateMinusDays2.minusDays(6L);
        Intrinsics.checkNotNull(localDateMinusDays3);
        Intrinsics.checkNotNull(localDateMinusDays2);
        Intrinsics.checkNotNull(localDateMinusDays);
        return new RelativeDateRange(localDateMinusDays3, localDateMinusDays2, localDateMinusDays, localDate);
    }
}
