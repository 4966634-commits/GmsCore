package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.WeekPair;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0015J\u001d\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\"\u0010!J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020%2\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0004¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00020\u0004¢\u0006\u0004\b.\u0010,J\u001d\u0010/\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b/\u0010!J\u0015\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b2\u00101J\u001d\u00104\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u0006¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b;\u0010:J\u0015\u0010<\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020%2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b>\u0010:¨\u0006?"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/a$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "date", "", TtmlNode.TAG_P, "(Ljava/time/LocalDate;)J", "Ljava/time/LocalDateTime;", "q", "(Ljava/time/LocalDateTime;)J", "time", "j", "(J)Ljava/time/LocalDate;", "k", "(J)Ljava/time/LocalDateTime;", "startDate", "endDate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "", "w", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "startTime", "d", "(J)J", "c", "b", "localDate", TtmlNode.ANNOTATION_POSITION_BEFORE, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/time/LocalDate;Z)Ljava/time/LocalDate;", "u", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "Lcom/oplus/aiunit/vision/ggp;", "g", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)Lcom/oplus/aiunit/vision/ggp;", "endTime", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;J)Lcom/oplus/aiunit/vision/ggp;", CmcdData.STREAMING_FORMAT_SS, "()Ljava/time/LocalDate;", "o", "v", "e", "f", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "date1", "y", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "time1", "x", "(JJ)Z", "r", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/ggp;", CmcdData.STREAM_TYPE_LIVE, "n", "(Ljava/time/LocalDate;)I", "t", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.step.detail.ui.stephistory2.datamanager.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.step.detail.ui.stephistory2.datamanager.a$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0393a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[BaseItemView.CARD_MODE.values().length];
                try {
                    iArr[BaseItemView.CARD_MODE.MONTH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BaseItemView.CARD_MODE.YEAR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[BaseItemView.CARD_MODE.WEEK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return (int) RangesKt.coerceAtLeast(endDate.toEpochDay() - startDate.toEpochDay(), 0L);
        }

        public final int b(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            return (((endDate.getYear() - startDate.getYear()) * 12) + endDate.getMonthValue()) - startDate.getMonthValue();
        }

        public final long c(long startTime) {
            return j(startTime).atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        public final long d(long startTime) {
            return j(startTime).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @NotNull
        public final LocalDate e(@NotNull LocalDate localDate, boolean before) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        @NotNull
        public final LocalDate f(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        @NotNull
        public final WeekPair g(@NotNull BaseItemView.CARD_MODE mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            int i = C0393a.$EnumSwitchMapping$0[mode.ordinal()];
            if (i == 1) {
                LocalDate localDateMinusDays = o().minusDays(30L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                return l(localDateMinusDays, o());
            }
            if (i != 2) {
                LocalDate localDateMinusDays2 = s().minusDays(6L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
                return r(localDateMinusDays2, s());
            }
            LocalDate localDateMinusMonths = v().withDayOfMonth(1).minusMonths(11L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
            return t(localDateMinusMonths, v());
        }

        @NotNull
        public final WeekPair h(@NotNull BaseItemView.CARD_MODE mode, long endTime) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            int i = C0393a.$EnumSwitchMapping$0[mode.ordinal()];
            if (i == 1) {
                LocalDate localDate = (LocalDate) RangesKt.coerceAtMost(b.j(endTime).plusDays(30L), o());
                LocalDate localDateMinusDays = localDate.minusDays(30L);
                Intrinsics.checkNotNull(localDateMinusDays);
                Intrinsics.checkNotNull(localDate);
                return l(localDateMinusDays, localDate);
            }
            if (i != 2) {
                LocalDate localDate2 = (LocalDate) RangesKt.coerceAtMost(b.j(endTime).plusDays(6L), s());
                LocalDate localDateMinusDays2 = localDate2.minusDays(6L);
                Intrinsics.checkNotNull(localDateMinusDays2);
                Intrinsics.checkNotNull(localDate2);
                return r(localDateMinusDays2, localDate2);
            }
            LocalDate localDate3 = (LocalDate) RangesKt.coerceAtMost(b.j(endTime).plusYears(1L), v());
            LocalDate localDateMinusMonths = localDate3.withDayOfMonth(1).minusMonths(11L);
            Intrinsics.checkNotNull(localDateMinusMonths);
            Intrinsics.checkNotNull(localDate3);
            return t(localDateMinusMonths, localDate3);
        }

        @NotNull
        public final LocalDate i(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            LocalDate localDateWith = date.with(TemporalAdjusters.lastDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        @NotNull
        public final LocalDate j(long time) {
            LocalDate localDate = k(time).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            return localDate;
        }

        @NotNull
        public final LocalDateTime k(long time) {
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault());
            Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
            return localDateTimeOfInstant;
        }

        @NotNull
        public final WeekPair l(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            LocalDate localDateMinusMonths = startDate.minusMonths(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
            LocalDate localDateMinusDays = startDate.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            return new WeekPair(localDateMinusMonths, localDateMinusDays, startDate, endDate);
        }

        @NotNull
        public final LocalDate m(@NotNull LocalDate localDate, boolean before) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            if (before) {
                LocalDate localDateWith = localDate.with(TemporalAdjusters.previous(DayOfWeek.MONDAY));
                Intrinsics.checkNotNull(localDateWith);
                return localDateWith;
            }
            LocalDate localDateWith2 = localDate.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
            Intrinsics.checkNotNull(localDateWith2);
            return localDateWith2;
        }

        public final int n(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            LocalDate localDateWith2 = date.with(TemporalAdjusters.lastDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith2, "with(...)");
            return a(localDateWith, localDateWith2) + 1;
        }

        @NotNull
        public final LocalDate o() {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            LocalDate localDatePlusDays = e(localDateNow, true).plusDays(30L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            return localDatePlusDays;
        }

        @JvmStatic
        public final long p(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return RangesKt.coerceAtLeast(date.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), 0L);
        }

        public final long q(@NotNull LocalDateTime date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return date.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @NotNull
        public final WeekPair r(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            LocalDate localDateMinusDays = startDate.minusDays(7L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            LocalDate localDateMinusDays2 = startDate.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
            return new WeekPair(localDateMinusDays, localDateMinusDays2, startDate, endDate);
        }

        @NotNull
        public final LocalDate s() {
            LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        @NotNull
        public final WeekPair t(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            LocalDate localDateMinusYears = startDate.minusYears(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusYears, "minusYears(...)");
            LocalDate localDateMinusDays = startDate.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            return new WeekPair(localDateMinusYears, localDateMinusDays, startDate, endDate);
        }

        @NotNull
        public final LocalDate u(@NotNull LocalDate localDate, boolean before) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            if (before) {
                LocalDate localDateWithDayOfYear = localDate.withDayOfYear(1).isBefore(localDate) ? localDate.withDayOfYear(1) : localDate.withDayOfYear(1).minusYears(1L);
                Intrinsics.checkNotNull(localDateWithDayOfYear);
                return localDateWithDayOfYear;
            }
            LocalDate localDateWith = localDate.with(TemporalAdjusters.firstDayOfNextYear());
            Intrinsics.checkNotNull(localDateWith);
            return localDateWith;
        }

        @NotNull
        public final LocalDate v() {
            LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.lastDayOfYear());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        public final boolean w(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(date, "date");
            if (Intrinsics.areEqual(startDate, date) || Intrinsics.areEqual(endDate, date)) {
                return true;
            }
            return date.isAfter(startDate) && date.isBefore(endDate);
        }

        public final boolean x(long time, long time1) {
            return Intrinsics.areEqual(j(time), j(time1));
        }

        public final boolean y(@NotNull LocalDate date, @NotNull LocalDate date1) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(date1, "date1");
            return date.getYear() == date1.getYear() && date1.getMonthValue() == date.getMonthValue();
        }

        public Companion() {
        }
    }
}
