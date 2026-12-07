package org.threeten.bp.temporal;

import com.heytap.health.band.cities.CityBean;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import java.util.Locale;
import java.util.Map;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.Duration;
import org.threeten.bp.LocalDate;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.chrono.b;
import org.threeten.bp.format.ResolverStyle;

/* loaded from: classes6.dex */
public final class IsoFields {
    public static final f5n a = Field.DAY_OF_QUARTER;
    public static final f5n b = Field.QUARTER_OF_YEAR;
    public static final f5n c = Field.WEEK_OF_WEEK_BASED_YEAR;
    public static final f5n d = Field.WEEK_BASED_YEAR;
    public static final i5n e = Unit.WEEK_BASED_YEARS;
    public static final i5n f = Unit.QUARTER_YEARS;

    public enum Field implements f5n {
        DAY_OF_QUARTER { // from class: org.threeten.bp.temporal.IsoFields.Field.1
            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public <R extends a5n> R adjustInto(R r, long j) {
                long from = getFrom(r);
                range().checkValidValue(j, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return (R) r.with(chronoField, r.getLong(chronoField) + (j - from));
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getBaseUnit() {
                return ChronoUnit.DAYS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public long getFrom(b5n b5nVar) {
                if (!b5nVar.isSupported(this)) {
                    throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
                }
                return b5nVar.get(ChronoField.DAY_OF_YEAR) - Field.QUARTER_DAYS[((b5nVar.get(ChronoField.MONTH_OF_YEAR) - 1) / 3) + (IsoChronology.INSTANCE.isLeapYear(b5nVar.getLong(ChronoField.YEAR)) ? 4 : 0)];
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getRangeUnit() {
                return IsoFields.f;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public boolean isSupportedBy(b5n b5nVar) {
                return b5nVar.isSupported(ChronoField.DAY_OF_YEAR) && b5nVar.isSupported(ChronoField.MONTH_OF_YEAR) && b5nVar.isSupported(ChronoField.YEAR) && Field.isIso(b5nVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange range() {
                return ValueRange.of(1L, 90L, 92L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange rangeRefinedBy(b5n b5nVar) {
                if (!b5nVar.isSupported(this)) {
                    throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
                }
                long j = b5nVar.getLong(Field.QUARTER_OF_YEAR);
                if (j == 1) {
                    return IsoChronology.INSTANCE.isLeapYear(b5nVar.getLong(ChronoField.YEAR)) ? ValueRange.of(1L, 91L) : ValueRange.of(1L, 90L);
                }
                return j == 2 ? ValueRange.of(1L, 91L) : (j == 3 || j == 4) ? ValueRange.of(1L, 92L) : range();
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public b5n resolve(Map<f5n, Long> map, b5n b5nVar, ResolverStyle resolverStyle) {
                LocalDate localDatePlusDays;
                ChronoField chronoField = ChronoField.YEAR;
                Long l = map.get(chronoField);
                f5n f5nVar = Field.QUARTER_OF_YEAR;
                Long l2 = map.get(f5nVar);
                if (l == null || l2 == null) {
                    return null;
                }
                int iCheckValidIntValue = chronoField.checkValidIntValue(l.longValue());
                long jLongValue = map.get(Field.DAY_OF_QUARTER).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    localDatePlusDays = LocalDate.of(iCheckValidIntValue, 1, 1).plusMonths(oha.m(oha.p(l2.longValue(), 1L), 3)).plusDays(oha.p(jLongValue, 1L));
                } else {
                    int iCheckValidIntValue2 = f5nVar.range().checkValidIntValue(l2.longValue(), f5nVar);
                    if (resolverStyle == ResolverStyle.STRICT) {
                        int i = 91;
                        if (iCheckValidIntValue2 == 1) {
                            if (!IsoChronology.INSTANCE.isLeapYear(iCheckValidIntValue)) {
                                i = 90;
                            }
                        } else if (iCheckValidIntValue2 != 2) {
                            i = 92;
                        }
                        ValueRange.of(1L, i).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDatePlusDays = LocalDate.of(iCheckValidIntValue, ((iCheckValidIntValue2 - 1) * 3) + 1, 1).plusDays(jLongValue - 1);
                }
                map.remove(this);
                map.remove(chronoField);
                map.remove(f5nVar);
                return localDatePlusDays;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "DayOfQuarter";
            }
        },
        QUARTER_OF_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.2
            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public <R extends a5n> R adjustInto(R r, long j) {
                long from = getFrom(r);
                range().checkValidValue(j, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return (R) r.with(chronoField, r.getLong(chronoField) + ((j - from) * 3));
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getBaseUnit() {
                return IsoFields.f;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public long getFrom(b5n b5nVar) {
                if (b5nVar.isSupported(this)) {
                    return (b5nVar.getLong(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: QuarterOfYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getRangeUnit() {
                return ChronoUnit.YEARS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public boolean isSupportedBy(b5n b5nVar) {
                return b5nVar.isSupported(ChronoField.MONTH_OF_YEAR) && Field.isIso(b5nVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange range() {
                return ValueRange.of(1L, 4L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange rangeRefinedBy(b5n b5nVar) {
                return range();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "QuarterOfYear";
            }
        },
        WEEK_OF_WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.3
            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public <R extends a5n> R adjustInto(R r, long j) {
                range().checkValidValue(j, this);
                return (R) r.plus(oha.p(j, getFrom(r)), ChronoUnit.WEEKS);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getBaseUnit() {
                return ChronoUnit.WEEKS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public String getDisplayName(Locale locale) {
                oha.i(locale, CityBean.LOCALE);
                return "Week";
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public long getFrom(b5n b5nVar) {
                if (b5nVar.isSupported(this)) {
                    return Field.getWeek(LocalDate.from(b5nVar));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getRangeUnit() {
                return IsoFields.e;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public boolean isSupportedBy(b5n b5nVar) {
                return b5nVar.isSupported(ChronoField.EPOCH_DAY) && Field.isIso(b5nVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange range() {
                return ValueRange.of(1L, 52L, 53L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange rangeRefinedBy(b5n b5nVar) {
                if (b5nVar.isSupported(this)) {
                    return Field.getWeekRange(LocalDate.from(b5nVar));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public b5n resolve(Map<f5n, Long> map, b5n b5nVar, ResolverStyle resolverStyle) {
                LocalDate localDateWith;
                long j;
                f5n f5nVar = Field.WEEK_BASED_YEAR;
                Long l = map.get(f5nVar);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l2 = map.get(chronoField);
                if (l == null || l2 == null) {
                    return null;
                }
                int iCheckValidIntValue = f5nVar.range().checkValidIntValue(l.longValue(), f5nVar);
                long jLongValue = map.get(Field.WEEK_OF_WEEK_BASED_YEAR).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    long jLongValue2 = l2.longValue();
                    if (jLongValue2 > 7) {
                        long j2 = jLongValue2 - 1;
                        j = j2 / 7;
                        jLongValue2 = (j2 % 7) + 1;
                    } else if (jLongValue2 < 1) {
                        j = (jLongValue2 / 7) - 1;
                        jLongValue2 = (jLongValue2 % 7) + 7;
                    } else {
                        j = 0;
                    }
                    localDateWith = LocalDate.of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).plusWeeks(j).with((f5n) chronoField, jLongValue2);
                } else {
                    int iCheckValidIntValue2 = chronoField.checkValidIntValue(l2.longValue());
                    if (resolverStyle == ResolverStyle.STRICT) {
                        Field.getWeekRange(LocalDate.of(iCheckValidIntValue, 1, 4)).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDateWith = LocalDate.of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).with((f5n) chronoField, iCheckValidIntValue2);
                }
                map.remove(this);
                map.remove(f5nVar);
                map.remove(chronoField);
                return localDateWith;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekOfWeekBasedYear";
            }
        },
        WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.4
            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public <R extends a5n> R adjustInto(R r, long j) {
                if (!isSupportedBy(r)) {
                    throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
                }
                int iCheckValidIntValue = range().checkValidIntValue(j, Field.WEEK_BASED_YEAR);
                LocalDate localDateFrom = LocalDate.from((b5n) r);
                int i = localDateFrom.get(ChronoField.DAY_OF_WEEK);
                int week = Field.getWeek(localDateFrom);
                if (week == 53 && Field.getWeekRange(iCheckValidIntValue) == 52) {
                    week = 52;
                }
                return (R) r.with(LocalDate.of(iCheckValidIntValue, 1, 4).plusDays((i - r3.get(r6)) + ((week - 1) * 7)));
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getBaseUnit() {
                return IsoFields.e;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public long getFrom(b5n b5nVar) {
                if (b5nVar.isSupported(this)) {
                    return Field.getWeekBasedYear(LocalDate.from(b5nVar));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i5n getRangeUnit() {
                return ChronoUnit.FOREVER;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public boolean isSupportedBy(b5n b5nVar) {
                return b5nVar.isSupported(ChronoField.EPOCH_DAY) && Field.isIso(b5nVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange range() {
                return ChronoField.YEAR.range();
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, com.oplus.aiunit.vision.f5n
            public ValueRange rangeRefinedBy(b5n b5nVar) {
                return ChronoField.YEAR.range();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekBasedYear";
            }
        };

        private static final int[] QUARTER_DAYS = {0, 90, 181, 273, 0, 91, 182, 274};

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeek(LocalDate localDate) {
            int iOrdinal = localDate.getDayOfWeek().ordinal();
            int dayOfYear = localDate.getDayOfYear() - 1;
            int i = (3 - iOrdinal) + dayOfYear;
            int i2 = i - ((i / 7) * 7);
            int i3 = i2 - 3;
            if (i3 < -3) {
                i3 = i2 + 4;
            }
            if (dayOfYear < i3) {
                return (int) getWeekRange(localDate.withDayOfYear(180).minusYears(1L)).getMaximum();
            }
            int i4 = ((dayOfYear - i3) / 7) + 1;
            if (i4 != 53 || i3 == -3 || (i3 == -2 && localDate.isLeapYear())) {
                return i4;
            }
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeekBasedYear(LocalDate localDate) {
            int year = localDate.getYear();
            int dayOfYear = localDate.getDayOfYear();
            if (dayOfYear <= 3) {
                return dayOfYear - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
            }
            if (dayOfYear >= 363) {
                return ((dayOfYear - 363) - (localDate.isLeapYear() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
            }
            return year;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ValueRange getWeekRange(LocalDate localDate) {
            return ValueRange.of(1L, getWeekRange(getWeekBasedYear(localDate)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isIso(b5n b5nVar) {
            return b.from(b5nVar).equals(IsoChronology.INSTANCE);
        }

        @Override // com.oplus.aiunit.vision.f5n
        public abstract /* synthetic */ a5n adjustInto(a5n a5nVar, long j);

        public abstract /* synthetic */ i5n getBaseUnit();

        public String getDisplayName(Locale locale) {
            oha.i(locale, CityBean.LOCALE);
            return toString();
        }

        @Override // com.oplus.aiunit.vision.f5n
        public abstract /* synthetic */ long getFrom(b5n b5nVar);

        public abstract /* synthetic */ i5n getRangeUnit();

        @Override // com.oplus.aiunit.vision.f5n
        public boolean isDateBased() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public abstract /* synthetic */ boolean isSupportedBy(b5n b5nVar);

        @Override // com.oplus.aiunit.vision.f5n
        public boolean isTimeBased() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public abstract /* synthetic */ ValueRange range();

        @Override // com.oplus.aiunit.vision.f5n
        public abstract /* synthetic */ ValueRange rangeRefinedBy(b5n b5nVar);

        @Override // com.oplus.aiunit.vision.f5n
        public b5n resolve(Map<f5n, Long> map, b5n b5nVar, ResolverStyle resolverStyle) {
            return null;
        }

        /* synthetic */ Field(a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int getWeekRange(int i) {
            LocalDate localDateOf = LocalDate.of(i, 1, 1);
            if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
                return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.isLeapYear()) ? 53 : 52;
            }
            return 53;
        }
    }

    public enum Unit implements i5n {
        WEEK_BASED_YEARS("WeekBasedYears", Duration.ofSeconds(31556952)),
        QUARTER_YEARS("QuarterYears", Duration.ofSeconds(7889238));

        private final Duration duration;
        private final String name;

        Unit(String str, Duration duration) {
            this.name = str;
            this.duration = duration;
        }

        @Override // com.oplus.aiunit.vision.i5n
        public <R extends a5n> R addTo(R r, long j) {
            int i = a.a[ordinal()];
            if (i == 1) {
                return (R) r.with(IsoFields.d, oha.k(r.get(r4), j));
            }
            if (i == 2) {
                return (R) r.plus(j / 256, ChronoUnit.YEARS).plus((j % 256) * 3, ChronoUnit.MONTHS);
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // com.oplus.aiunit.vision.i5n
        public long between(a5n a5nVar, a5n a5nVar2) {
            int i = a.a[ordinal()];
            if (i == 1) {
                f5n f5nVar = IsoFields.d;
                return oha.p(a5nVar2.getLong(f5nVar), a5nVar.getLong(f5nVar));
            }
            if (i == 2) {
                return a5nVar.until(a5nVar2, ChronoUnit.MONTHS) / 3;
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // com.oplus.aiunit.vision.i5n
        public Duration getDuration() {
            return this.duration;
        }

        @Override // com.oplus.aiunit.vision.i5n
        public boolean isDateBased() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.i5n
        public boolean isDurationEstimated() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.i5n
        public boolean isSupportedBy(a5n a5nVar) {
            return a5nVar.isSupported(ChronoField.EPOCH_DAY);
        }

        @Override // com.oplus.aiunit.vision.i5n
        public boolean isTimeBased() {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Unit.values().length];
            a = iArr;
            try {
                iArr[Unit.WEEK_BASED_YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Unit.QUARTER_YEARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
