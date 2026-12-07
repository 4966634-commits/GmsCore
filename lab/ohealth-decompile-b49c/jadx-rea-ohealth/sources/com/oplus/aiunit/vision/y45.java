package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0018\u001a\u0015\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0007\u001a\n \u0001*\u0004\u0018\u00010\u00040\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\t*\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0011\u001a\u00020\t*\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0004*\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001b\u001a\n \u0001*\u0004\u0018\u00010\u00040\u0004*\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\n \u0001*\u0004\u0018\u00010\u00040\u0004*\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0019\u0010\u001f\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 \u001a\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010$\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b$\u0010%\u001a\u0011\u0010&\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b&\u0010%\u001a\u0011\u0010'\u001a\u00020\t*\u00020\u0004¢\u0006\u0004\b'\u0010\u0010\u001a\u0011\u0010(\u001a\u00020\t*\u00020\t¢\u0006\u0004\b(\u0010\u0012\u001a\u0011\u0010)\u001a\u00020\t*\u00020\u0004¢\u0006\u0004\b)\u0010\u0010\u001a\u0011\u0010*\u001a\u00020\t*\u00020\t¢\u0006\u0004\b*\u0010\u0012\u001a\u0019\u0010+\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b+\u0010,\u001a\u0019\u0010-\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.\u001a\u0019\u0010/\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b/\u0010.\u001a\u0011\u00100\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b0\u0010%\u001a\u0011\u00101\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b1\u0010%\u001a!\u00105\u001a\u000204*\u00020\u00042\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b5\u00106\u001a!\u00107\u001a\u000204*\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\t¢\u0006\u0004\b7\u00108\u001a\u0019\u00109\u001a\u00020\u0005*\u00020\u00042\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b9\u0010 \u001a\u001d\u0010<\u001a\u00020!2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020!¢\u0006\u0004\b<\u0010=\u001a\u0011\u0010>\u001a\u00020!*\u00020\u0004¢\u0006\u0004\b>\u0010?\u001a\u0011\u0010@\u001a\u00020!*\u00020\t¢\u0006\u0004\b@\u0010A\u001a\u0011\u0010B\u001a\u00020!*\u00020\u0004¢\u0006\u0004\bB\u0010?\u001a\u0011\u0010C\u001a\u00020!*\u00020\t¢\u0006\u0004\bC\u0010A\u001a\u0011\u0010D\u001a\u00020!*\u00020\u0004¢\u0006\u0004\bD\u0010?\u001a\u0011\u0010E\u001a\u00020!*\u00020\u0004¢\u0006\u0004\bE\u0010?\u001a\u0011\u0010F\u001a\u00020!*\u00020\u0004¢\u0006\u0004\bF\u0010?\u001a\u0011\u0010G\u001a\u00020!*\u00020\t¢\u0006\u0004\bG\u0010A\u001a\u0011\u0010H\u001a\u000204*\u00020\u0004¢\u0006\u0004\bH\u0010I\u001a\u0019\u0010J\u001a\u000204*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\bJ\u0010K¨\u0006L"}, d2 = {"Ljava/time/ZoneId;", "kotlin.jvm.PlatformType", UserInfo.SEX_OTHER, "()Ljava/time/ZoneId;", "Ljava/time/LocalDate;", "", "dateRange", "b", "(Ljava/time/LocalDate;I)Ljava/time/LocalDate;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JI)J", "zoneId", "D", "(Ljava/time/LocalDate;Ljava/time/ZoneId;)J", "y", "(Ljava/time/LocalDate;)J", "x", "(J)J", "k", "()J", "z", "(JLjava/time/ZoneId;)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", "B", "(JLjava/time/ZoneId;)Ljava/time/LocalDateTime;", "day", "t", "(JI)Ljava/time/LocalDate;", "r", "date", "f", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "", "c", "()Ljava/lang/String;", "g", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "N", "v", "u", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "e", "(JJ)I", "q", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/time/LocalDate;", TtmlNode.TAG_P, "j", "w", "startDate", "endDate", "", "n", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", CmcdData.OBJECT_TYPE_MANIFEST, "(JJJ)Z", CmcdData.STREAMING_FORMAT_SS, "time", "pattern", "d", "(JLjava/lang/String;)Ljava/lang/String;", "H", "(Ljava/time/LocalDate;)Ljava/lang/String;", "G", "(J)Ljava/lang/String;", "M", "L", UserInfo.SEX_FEMALE, "J", "K", "I", CmcdData.STREAM_TYPE_LIVE, "(Ljava/time/LocalDate;)Z", "o", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "menstrual_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class y45 {
    public static /* synthetic */ LocalDate A(long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return z(j, zoneId);
    }

    @NotNull
    public static final LocalDateTime B(long j, @NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return v45.a.i(j, zoneId);
    }

    public static /* synthetic */ LocalDateTime C(long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return B(j, zoneId);
    }

    public static final long D(@NotNull LocalDate localDate, @NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return v45.j(localDate, zoneId);
    }

    public static /* synthetic */ long E(LocalDate localDate, ZoneId zoneId, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneId = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneId, "systemDefault(...)");
        }
        return D(localDate, zoneId);
    }

    @NotNull
    public static final String F(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return d(E(localDate, null, 1, null), "MMM");
    }

    @NotNull
    public static final String G(long j) {
        return d(j, "MMMdd");
    }

    @NotNull
    public static final String H(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return d(E(localDate, null, 1, null), "MMMdd");
    }

    @NotNull
    public static final String I(long j) {
        return d(j, "yyyy");
    }

    @NotNull
    public static final String J(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return d(E(localDate, null, 1, null), "yyyy");
    }

    @NotNull
    public static final String K(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return d(E(localDate, null, 1, null), "yyyyMM");
    }

    @NotNull
    public static final String L(long j) {
        return d(j, "yyyyMMMdd");
    }

    @NotNull
    public static final String M(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return d(E(localDate, null, 1, null), "yyyyMMMdd");
    }

    @NotNull
    public static final LocalDate N(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate;
    }

    public static final ZoneId O() {
        return ZoneId.systemDefault();
    }

    public static final long a(long j, int i) {
        LocalDate localDatePlusDays = A(j, null, 1, null).plusDays(i - 1);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return E(localDatePlusDays, null, 1, null);
    }

    public static final LocalDate b(@NotNull LocalDate localDate, int i) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.plusDays(i - 1);
    }

    @NotNull
    public static final String c() {
        String displayName = TimeZone.getDefault().getDisplayName(false, 0);
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        return displayName;
    }

    @NotNull
    public static final String d(long j, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        String strD = op9.d(j, pattern);
        Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
        return strD;
    }

    public static final int e(long j, long j2) {
        return f(A(j, null, 1, null), A(j2, null, 1, null));
    }

    public static final int f(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return v45.a.a(localDate, date);
    }

    @NotNull
    public static final LocalDate g(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate;
    }

    public static final long h(long j) {
        return v45.a.c(j);
    }

    public static final long i(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return v45.a.c(E(localDate, null, 1, null));
    }

    @NotNull
    public static final LocalDate j(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return v45.a.f(localDate);
    }

    public static final long k() {
        return 0L;
    }

    public static final boolean l(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.getYear() == LocalDate.now().getYear();
    }

    public static final boolean m(long j, long j2, long j3) {
        return n(A(j, null, 1, null), A(j2, null, 1, null), A(j3, null, 1, null));
    }

    public static final boolean n(@NotNull LocalDate localDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return v45.a.k(startDate, endDate, localDate);
    }

    public static final boolean o(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return localDate.getYear() == date.getYear() && localDate.getMonthValue() == date.getMonthValue();
    }

    @NotNull
    public static final LocalDate p(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return (LocalDate) RangesKt.coerceAtLeast(localDate, date);
    }

    @NotNull
    public static final LocalDate q(@NotNull LocalDate localDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(date, "date");
        return (LocalDate) RangesKt.coerceAtMost(localDate, date);
    }

    public static final LocalDate r(long j, int i) {
        return A(j, null, 1, null).minusDays(i);
    }

    public static final int s(@NotNull LocalDate localDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return v45.a.b(localDate, endDate);
    }

    public static final LocalDate t(long j, int i) {
        return A(j, null, 1, null).plusDays(i);
    }

    public static final long u(long j) {
        return v45.a.d(j);
    }

    public static final long v(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return v45.a.d(E(localDate, null, 1, null));
    }

    @NotNull
    public static final LocalDate w(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return v45.a.e(localDate);
    }

    public static final long x(long j) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        return y(z(j, zoneIdSystemDefault));
    }

    public static final long y(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        return D(localDate, zoneIdSystemDefault);
    }

    @NotNull
    public static final LocalDate z(long j, @NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return v45.g(j, zoneId);
    }
}
