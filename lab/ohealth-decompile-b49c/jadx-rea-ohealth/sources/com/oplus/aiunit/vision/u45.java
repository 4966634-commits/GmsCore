package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.daily.ui.itemview.CardMode;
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
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/u45;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class u45 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0013J\u001d\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010'J\u001d\u0010*\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b*\u0010\u001fJ\u0015\u0010+\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0019J\u0015\u0010,\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u0019J\u001d\u00100\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b4\u00103J\u0015\u00105\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b5\u00106J\u001d\u00107\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b7\u00103J\u0011\u00108\u001a\u00020\u0006*\u00020\u0004¢\u0006\u0004\b8\u0010\bJ\u0011\u00109\u001a\u00020\u0004*\u00020\u0006¢\u0006\u0004\b9\u0010\u000bJ\u0011\u0010:\u001a\u00020\f*\u00020\u0006¢\u0006\u0004\b:\u0010\u000eJ\u0011\u0010;\u001a\u00020\u0006*\u00020\u0006¢\u0006\u0004\b;\u0010\u0019¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/u45$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "date", "", TtmlNode.TAG_P, "(Ljava/time/LocalDate;)J", "time", "j", "(J)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", "k", "(J)Ljava/time/LocalDateTime;", "startDate", "endDate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "", "v", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "startTime", "d", "(J)J", "c", "b", "localDate", TtmlNode.ANNOTATION_POSITION_BEFORE, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/time/LocalDate;Z)Ljava/time/LocalDate;", "t", "Lcom/heytap/health/daily/ui/itemview/CardMode;", "mode", "Lcom/oplus/aiunit/vision/u45$a$a;", "g", "(Lcom/heytap/health/daily/ui/itemview/CardMode;)Lcom/oplus/aiunit/vision/u45$a$a;", "r", "()Ljava/time/LocalDate;", "o", "u", "e", "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", CmcdData.STREAMING_FORMAT_HLS, "date1", "w", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "q", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/u45$a$a;", CmcdData.STREAM_TYPE_LIVE, "n", "(Ljava/time/LocalDate;)I", CmcdData.STREAMING_FORMAT_SS, "y", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "x", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.u45$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/u45$a$a;", "", "Ljava/time/LocalDate;", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "b", "c", "d", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDate;", "getBeforeStartDate", "getBeforeEndDate", "getStartDate", "getEndDate", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.u45$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class WeekPair {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final LocalDate beforeStartDate;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final LocalDate beforeEndDate;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final LocalDate startDate;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final LocalDate endDate;

            public WeekPair(@NotNull LocalDate beforeStartDate, @NotNull LocalDate beforeEndDate, @NotNull LocalDate startDate, @NotNull LocalDate endDate) {
                Intrinsics.checkNotNullParameter(beforeStartDate, "beforeStartDate");
                Intrinsics.checkNotNullParameter(beforeEndDate, "beforeEndDate");
                Intrinsics.checkNotNullParameter(startDate, "startDate");
                Intrinsics.checkNotNullParameter(endDate, "endDate");
                this.beforeStartDate = beforeStartDate;
                this.beforeEndDate = beforeEndDate;
                this.startDate = startDate;
                this.endDate = endDate;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final LocalDate getBeforeStartDate() {
                return this.beforeStartDate;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final LocalDate getBeforeEndDate() {
                return this.beforeEndDate;
            }

            @NotNull
            /* renamed from: c, reason: from getter */
            public final LocalDate getStartDate() {
                return this.startDate;
            }

            @NotNull
            /* renamed from: d, reason: from getter */
            public final LocalDate getEndDate() {
                return this.endDate;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof WeekPair)) {
                    return false;
                }
                WeekPair weekPair = (WeekPair) other;
                return Intrinsics.areEqual(this.beforeStartDate, weekPair.beforeStartDate) && Intrinsics.areEqual(this.beforeEndDate, weekPair.beforeEndDate) && Intrinsics.areEqual(this.startDate, weekPair.startDate) && Intrinsics.areEqual(this.endDate, weekPair.endDate);
            }

            public int hashCode() {
                return (((((this.beforeStartDate.hashCode() * 31) + this.beforeEndDate.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode();
            }

            @NotNull
            public String toString() {
                return "WeekPair(beforeStartDate=" + this.beforeStartDate + ", beforeEndDate=" + this.beforeEndDate + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.u45$a$b */
        public static final /* synthetic */ class b {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CardMode.values().length];
                try {
                    iArr[CardMode.MONTH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CardMode.YEAR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LocalDateTime A(long j) {
            return u45.INSTANCE.k(j);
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

        @JvmStatic
        public final long c(long startTime) {
            return j(startTime).atTime(23, 59, 59).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @JvmStatic
        public final long d(long startTime) {
            return j(startTime).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @NotNull
        public final LocalDate e(@NotNull LocalDate localDate, boolean before) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            if (before) {
                LocalDate localDateWith = Intrinsics.areEqual(localDate.with(TemporalAdjusters.firstDayOfMonth()), localDate) ? localDate.minusDays(1L).with(TemporalAdjusters.firstDayOfMonth()) : localDate.with(TemporalAdjusters.firstDayOfMonth());
                Intrinsics.checkNotNull(localDateWith);
                return localDateWith;
            }
            LocalDate localDateWith2 = localDate.with(TemporalAdjusters.firstDayOfNextMonth());
            Intrinsics.checkNotNull(localDateWith2);
            return localDateWith2;
        }

        public final long f(long time) {
            LocalDate localDateWith = j(time).with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return p(localDateWith);
        }

        @NotNull
        public final WeekPair g(@NotNull CardMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            int i = b.$EnumSwitchMapping$0[mode.ordinal()];
            if (i == 1) {
                LocalDate localDateMinusDays = o().minusDays(30L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                return l(localDateMinusDays, o());
            }
            if (i != 2) {
                LocalDate localDateMinusDays2 = r().minusDays(6L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
                return q(localDateMinusDays2, r());
            }
            LocalDate localDateMinusMonths = u().withDayOfMonth(1).minusMonths(11L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
            return s(localDateMinusMonths, u());
        }

        public final long h(long time) {
            LocalDate localDateWith = j(time).with(TemporalAdjusters.lastDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return p(localDateWith);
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
            return i(localDateNow);
        }

        @JvmStatic
        public final long p(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return RangesKt.coerceAtLeast(date.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(), 0L);
        }

        @NotNull
        public final WeekPair q(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            LocalDate localDateMinusDays = startDate.minusDays(7L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            LocalDate localDateMinusDays2 = startDate.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
            return new WeekPair(localDateMinusDays, localDateMinusDays2, startDate, endDate);
        }

        @NotNull
        public final LocalDate r() {
            LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        @NotNull
        public final WeekPair s(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            LocalDate localDateMinusYears = startDate.minusYears(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusYears, "minusYears(...)");
            LocalDate localDateMinusDays = startDate.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            return new WeekPair(localDateMinusYears, localDateMinusDays, startDate, endDate);
        }

        @NotNull
        public final LocalDate t(@NotNull LocalDate localDate, boolean before) {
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
        public final LocalDate u() {
            LocalDate localDateWith = LocalDate.now().with(TemporalAdjusters.lastDayOfYear());
            Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
            return localDateWith;
        }

        public final boolean v(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(date, "date");
            if (Intrinsics.areEqual(startDate, date) || Intrinsics.areEqual(endDate, date)) {
                return true;
            }
            return date.isAfter(startDate) && date.isBefore(endDate);
        }

        public final boolean w(@NotNull LocalDate date, @NotNull LocalDate date1) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(date1, "date1");
            return date.getYear() == date1.getYear() && date1.getMonthValue() == date.getMonthValue();
        }

        public final long x(long j) {
            return y(u45.INSTANCE.j(j));
        }

        public final long y(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<this>");
            return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @NotNull
        public final LocalDate z(long j) {
            return u45.INSTANCE.j(j);
        }

        public Companion() {
        }
    }
}
