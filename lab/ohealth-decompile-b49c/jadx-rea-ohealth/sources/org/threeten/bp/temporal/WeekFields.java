package org.threeten.bp.temporal;

import com.heytap.health.band.cities.CityBean;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import java.io.InvalidObjectException;
import java.io.Serializable;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.Year;
import org.threeten.bp.chrono.b;
import org.threeten.bp.format.ResolverStyle;

/* loaded from: classes6.dex */
public final class WeekFields implements Serializable {
    private static final ConcurrentMap<String, WeekFields> CACHE = new ConcurrentHashMap(4, 0.75f, 2);
    public static final WeekFields ISO = new WeekFields(DayOfWeek.MONDAY, 4);
    public static final WeekFields SUNDAY_START = of(DayOfWeek.SUNDAY, 1);
    private static final long serialVersionUID = -1177360819670808121L;
    private final DayOfWeek firstDayOfWeek;
    private final int minimalDays;
    private final transient f5n dayOfWeek = a.g(this);
    private final transient f5n weekOfMonth = a.i(this);
    private final transient f5n weekOfYear = a.k(this);
    private final transient f5n weekOfWeekBasedYear = a.j(this);
    private final transient f5n weekBasedYear = a.h(this);

    public static class a implements f5n {
        public static final ValueRange n = ValueRange.of(1, 7);
        public static final ValueRange o = ValueRange.of(0, 1, 4, 6);
        public static final ValueRange p = ValueRange.of(0, 1, 52, 54);
        public static final ValueRange q = ValueRange.of(1, 52, 53);
        public static final ValueRange r = ChronoField.YEAR.range();
        public final String i;
        public final WeekFields j;
        public final i5n k;
        public final i5n l;
        public final ValueRange m;

        public a(String str, WeekFields weekFields, i5n i5nVar, i5n i5nVar2, ValueRange valueRange) {
            this.i = str;
            this.j = weekFields;
            this.k = i5nVar;
            this.l = i5nVar2;
            this.m = valueRange;
        }

        public static a g(WeekFields weekFields) {
            return new a("DayOfWeek", weekFields, ChronoUnit.DAYS, ChronoUnit.WEEKS, n);
        }

        public static a h(WeekFields weekFields) {
            return new a("WeekBasedYear", weekFields, IsoFields.e, ChronoUnit.FOREVER, r);
        }

        public static a i(WeekFields weekFields) {
            return new a("WeekOfMonth", weekFields, ChronoUnit.WEEKS, ChronoUnit.MONTHS, o);
        }

        public static a j(WeekFields weekFields) {
            return new a("WeekOfWeekBasedYear", weekFields, ChronoUnit.WEEKS, IsoFields.e, q);
        }

        public static a k(WeekFields weekFields) {
            return new a("WeekOfYear", weekFields, ChronoUnit.WEEKS, ChronoUnit.YEARS, p);
        }

        public final int a(int i, int i2) {
            return ((i + 7) + (i2 - 1)) / 7;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public <R extends a5n> R adjustInto(R r2, long j) {
            int iCheckValidIntValue = this.m.checkValidIntValue(j, this);
            if (iCheckValidIntValue == r2.get(this)) {
                return r2;
            }
            if (this.l != ChronoUnit.FOREVER) {
                return (R) r2.plus(iCheckValidIntValue - r1, this.k);
            }
            int i = r2.get(this.j.weekOfWeekBasedYear);
            long j2 = (long) ((j - r1) * 52.1775d);
            ChronoUnit chronoUnit = ChronoUnit.WEEKS;
            a5n a5nVarPlus = r2.plus(j2, chronoUnit);
            if (a5nVarPlus.get(this) > iCheckValidIntValue) {
                return (R) a5nVarPlus.minus(a5nVarPlus.get(this.j.weekOfWeekBasedYear), chronoUnit);
            }
            if (a5nVarPlus.get(this) < iCheckValidIntValue) {
                a5nVarPlus = a5nVarPlus.plus(2L, chronoUnit);
            }
            R r3 = (R) a5nVarPlus.plus(i - a5nVarPlus.get(this.j.weekOfWeekBasedYear), chronoUnit);
            return r3.get(this) > iCheckValidIntValue ? (R) r3.minus(1L, chronoUnit) : r3;
        }

        public final int b(b5n b5nVar, int i) {
            return oha.f(b5nVar.get(ChronoField.DAY_OF_WEEK) - i, 7) + 1;
        }

        public final int c(b5n b5nVar) {
            int iF = oha.f(b5nVar.get(ChronoField.DAY_OF_WEEK) - this.j.getFirstDayOfWeek().getValue(), 7) + 1;
            int i = b5nVar.get(ChronoField.YEAR);
            long jF = f(b5nVar, iF);
            if (jF == 0) {
                return i - 1;
            }
            if (jF < 53) {
                return i;
            }
            return jF >= ((long) a(m(b5nVar.get(ChronoField.DAY_OF_YEAR), iF), (Year.isLeap((long) i) ? 366 : 365) + this.j.getMinimalDaysInFirstWeek())) ? i + 1 : i;
        }

        public final int d(b5n b5nVar) {
            int iF = oha.f(b5nVar.get(ChronoField.DAY_OF_WEEK) - this.j.getFirstDayOfWeek().getValue(), 7) + 1;
            long jF = f(b5nVar, iF);
            if (jF == 0) {
                return ((int) f(b.from(b5nVar).date(b5nVar).minus(1L, (i5n) ChronoUnit.WEEKS), iF)) + 1;
            }
            if (jF >= 53) {
                if (jF >= a(m(b5nVar.get(ChronoField.DAY_OF_YEAR), iF), (Year.isLeap((long) b5nVar.get(ChronoField.YEAR)) ? 366 : 365) + this.j.getMinimalDaysInFirstWeek())) {
                    return (int) (jF - (r5 - 1));
                }
            }
            return (int) jF;
        }

        public final long e(b5n b5nVar, int i) {
            int i2 = b5nVar.get(ChronoField.DAY_OF_MONTH);
            return a(m(i2, i), i2);
        }

        public final long f(b5n b5nVar, int i) {
            int i2 = b5nVar.get(ChronoField.DAY_OF_YEAR);
            return a(m(i2, i), i2);
        }

        @Override // com.oplus.aiunit.vision.f5n
        public long getFrom(b5n b5nVar) {
            int iC;
            int iF = oha.f(b5nVar.get(ChronoField.DAY_OF_WEEK) - this.j.getFirstDayOfWeek().getValue(), 7) + 1;
            i5n i5nVar = this.l;
            if (i5nVar == ChronoUnit.WEEKS) {
                return iF;
            }
            if (i5nVar == ChronoUnit.MONTHS) {
                int i = b5nVar.get(ChronoField.DAY_OF_MONTH);
                iC = a(m(i, iF), i);
            } else if (i5nVar == ChronoUnit.YEARS) {
                int i2 = b5nVar.get(ChronoField.DAY_OF_YEAR);
                iC = a(m(i2, iF), i2);
            } else if (i5nVar == IsoFields.e) {
                iC = d(b5nVar);
            } else {
                if (i5nVar != ChronoUnit.FOREVER) {
                    throw new IllegalStateException("unreachable");
                }
                iC = c(b5nVar);
            }
            return iC;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public boolean isDateBased() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public boolean isSupportedBy(b5n b5nVar) {
            if (!b5nVar.isSupported(ChronoField.DAY_OF_WEEK)) {
                return false;
            }
            i5n i5nVar = this.l;
            if (i5nVar == ChronoUnit.WEEKS) {
                return true;
            }
            if (i5nVar == ChronoUnit.MONTHS) {
                return b5nVar.isSupported(ChronoField.DAY_OF_MONTH);
            }
            if (i5nVar == ChronoUnit.YEARS) {
                return b5nVar.isSupported(ChronoField.DAY_OF_YEAR);
            }
            if (i5nVar == IsoFields.e || i5nVar == ChronoUnit.FOREVER) {
                return b5nVar.isSupported(ChronoField.EPOCH_DAY);
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public boolean isTimeBased() {
            return false;
        }

        public final ValueRange l(b5n b5nVar) {
            int iF = oha.f(b5nVar.get(ChronoField.DAY_OF_WEEK) - this.j.getFirstDayOfWeek().getValue(), 7) + 1;
            long jF = f(b5nVar, iF);
            if (jF == 0) {
                return l(b.from(b5nVar).date(b5nVar).minus(2L, (i5n) ChronoUnit.WEEKS));
            }
            return jF >= ((long) a(m(b5nVar.get(ChronoField.DAY_OF_YEAR), iF), (Year.isLeap((long) b5nVar.get(ChronoField.YEAR)) ? 366 : 365) + this.j.getMinimalDaysInFirstWeek())) ? l(b.from(b5nVar).date(b5nVar).plus(2L, (i5n) ChronoUnit.WEEKS)) : ValueRange.of(1L, r0 - 1);
        }

        public final int m(int i, int i2) {
            int iF = oha.f(i - i2, 7);
            return iF + 1 > this.j.getMinimalDaysInFirstWeek() ? 7 - iF : -iF;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public ValueRange range() {
            return this.m;
        }

        @Override // com.oplus.aiunit.vision.f5n
        public ValueRange rangeRefinedBy(b5n b5nVar) {
            ChronoField chronoField;
            i5n i5nVar = this.l;
            if (i5nVar == ChronoUnit.WEEKS) {
                return this.m;
            }
            if (i5nVar == ChronoUnit.MONTHS) {
                chronoField = ChronoField.DAY_OF_MONTH;
            } else {
                if (i5nVar != ChronoUnit.YEARS) {
                    if (i5nVar == IsoFields.e) {
                        return l(b5nVar);
                    }
                    if (i5nVar == ChronoUnit.FOREVER) {
                        return b5nVar.range(ChronoField.YEAR);
                    }
                    throw new IllegalStateException("unreachable");
                }
                chronoField = ChronoField.DAY_OF_YEAR;
            }
            int iM = m(b5nVar.get(chronoField), oha.f(b5nVar.get(ChronoField.DAY_OF_WEEK) - this.j.getFirstDayOfWeek().getValue(), 7) + 1);
            ValueRange valueRangeRange = b5nVar.range(chronoField);
            return ValueRange.of(a(iM, (int) valueRangeRange.getMinimum()), a(iM, (int) valueRangeRange.getMaximum()));
        }

        @Override // com.oplus.aiunit.vision.f5n
        public b5n resolve(Map<f5n, Long> map, b5n b5nVar, ResolverStyle resolverStyle) {
            long jCheckValidIntValue;
            org.threeten.bp.chrono.a aVarDate;
            long jCheckValidIntValue2;
            org.threeten.bp.chrono.a aVarDate2;
            long jCheckValidIntValue3;
            int iB;
            long jF;
            int value = this.j.getFirstDayOfWeek().getValue();
            if (this.l == ChronoUnit.WEEKS) {
                map.put(ChronoField.DAY_OF_WEEK, Long.valueOf(oha.f((value - 1) + (this.m.checkValidIntValue(map.remove(this).longValue(), this) - 1), 7) + 1));
                return null;
            }
            ChronoField chronoField = ChronoField.DAY_OF_WEEK;
            if (!map.containsKey(chronoField)) {
                return null;
            }
            if (this.l == ChronoUnit.FOREVER) {
                if (!map.containsKey(this.j.weekOfWeekBasedYear)) {
                    return null;
                }
                b bVarFrom = b.from(b5nVar);
                int iF = oha.f(chronoField.checkValidIntValue(map.get(chronoField).longValue()) - value, 7) + 1;
                int iCheckValidIntValue = range().checkValidIntValue(map.get(this).longValue(), this);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    aVarDate2 = bVarFrom.date(iCheckValidIntValue, 1, this.j.getMinimalDaysInFirstWeek());
                    jCheckValidIntValue3 = map.get(this.j.weekOfWeekBasedYear).longValue();
                    iB = b(aVarDate2, value);
                    jF = f(aVarDate2, iB);
                } else {
                    aVarDate2 = bVarFrom.date(iCheckValidIntValue, 1, this.j.getMinimalDaysInFirstWeek());
                    jCheckValidIntValue3 = this.j.weekOfWeekBasedYear.range().checkValidIntValue(map.get(this.j.weekOfWeekBasedYear).longValue(), this.j.weekOfWeekBasedYear);
                    iB = b(aVarDate2, value);
                    jF = f(aVarDate2, iB);
                }
                org.threeten.bp.chrono.a aVarPlus = aVarDate2.plus(((jCheckValidIntValue3 - jF) * 7) + (iF - iB), (i5n) ChronoUnit.DAYS);
                if (resolverStyle == ResolverStyle.STRICT && aVarPlus.getLong(this) != map.get(this).longValue()) {
                    throw new DateTimeException("Strict mode rejected date parsed to a different year");
                }
                map.remove(this);
                map.remove(this.j.weekOfWeekBasedYear);
                map.remove(chronoField);
                return aVarPlus;
            }
            ChronoField chronoField2 = ChronoField.YEAR;
            if (!map.containsKey(chronoField2)) {
                return null;
            }
            int iF2 = oha.f(chronoField.checkValidIntValue(map.get(chronoField).longValue()) - value, 7) + 1;
            int iCheckValidIntValue2 = chronoField2.checkValidIntValue(map.get(chronoField2).longValue());
            b bVarFrom2 = b.from(b5nVar);
            i5n i5nVar = this.l;
            ChronoUnit chronoUnit = ChronoUnit.MONTHS;
            if (i5nVar != chronoUnit) {
                if (i5nVar != ChronoUnit.YEARS) {
                    throw new IllegalStateException("unreachable");
                }
                long jLongValue = map.remove(this).longValue();
                org.threeten.bp.chrono.a aVarDate3 = bVarFrom2.date(iCheckValidIntValue2, 1, 1);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    jCheckValidIntValue = ((jLongValue - f(aVarDate3, b(aVarDate3, value))) * 7) + (iF2 - r3);
                } else {
                    jCheckValidIntValue = (iF2 - r3) + ((this.m.checkValidIntValue(jLongValue, this) - f(aVarDate3, b(aVarDate3, value))) * 7);
                }
                org.threeten.bp.chrono.a aVarPlus2 = aVarDate3.plus(jCheckValidIntValue, (i5n) ChronoUnit.DAYS);
                if (resolverStyle == ResolverStyle.STRICT && aVarPlus2.getLong(chronoField2) != map.get(chronoField2).longValue()) {
                    throw new DateTimeException("Strict mode rejected date parsed to a different year");
                }
                map.remove(this);
                map.remove(chronoField2);
                map.remove(chronoField);
                return aVarPlus2;
            }
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (!map.containsKey(chronoField3)) {
                return null;
            }
            long jLongValue2 = map.remove(this).longValue();
            if (resolverStyle == ResolverStyle.LENIENT) {
                aVarDate = bVarFrom2.date(iCheckValidIntValue2, 1, 1).plus(map.get(chronoField3).longValue() - 1, (i5n) chronoUnit);
                jCheckValidIntValue2 = ((jLongValue2 - e(aVarDate, b(aVarDate, value))) * 7) + (iF2 - r3);
            } else {
                aVarDate = bVarFrom2.date(iCheckValidIntValue2, chronoField3.checkValidIntValue(map.get(chronoField3).longValue()), 8);
                jCheckValidIntValue2 = (iF2 - r3) + ((this.m.checkValidIntValue(jLongValue2, this) - e(aVarDate, b(aVarDate, value))) * 7);
            }
            org.threeten.bp.chrono.a aVarPlus3 = aVarDate.plus(jCheckValidIntValue2, (i5n) ChronoUnit.DAYS);
            if (resolverStyle == ResolverStyle.STRICT && aVarPlus3.getLong(chronoField3) != map.get(chronoField3).longValue()) {
                throw new DateTimeException("Strict mode rejected date parsed to a different month");
            }
            map.remove(this);
            map.remove(chronoField2);
            map.remove(chronoField3);
            map.remove(chronoField);
            return aVarPlus3;
        }

        public String toString() {
            return this.i + "[" + this.j.toString() + "]";
        }
    }

    private WeekFields(DayOfWeek dayOfWeek, int i) {
        oha.i(dayOfWeek, "firstDayOfWeek");
        if (i < 1 || i > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.firstDayOfWeek = dayOfWeek;
        this.minimalDays = i;
    }

    public static WeekFields of(Locale locale) {
        oha.i(locale, CityBean.LOCALE);
        return of(DayOfWeek.SUNDAY.plus(r4.getFirstDayOfWeek() - 1), new GregorianCalendar(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return of(this.firstDayOfWeek, this.minimalDays);
        } catch (IllegalArgumentException e) {
            throw new InvalidObjectException("Invalid WeekFields" + e.getMessage());
        }
    }

    public f5n dayOfWeek() {
        return this.dayOfWeek;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WeekFields) && hashCode() == obj.hashCode();
    }

    public DayOfWeek getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public int getMinimalDaysInFirstWeek() {
        return this.minimalDays;
    }

    public int hashCode() {
        return (this.firstDayOfWeek.ordinal() * 7) + this.minimalDays;
    }

    public String toString() {
        return "WeekFields[" + this.firstDayOfWeek + AbstractJsonLexerKt.COMMA + this.minimalDays + AbstractJsonLexerKt.END_LIST;
    }

    public f5n weekBasedYear() {
        return this.weekBasedYear;
    }

    public f5n weekOfMonth() {
        return this.weekOfMonth;
    }

    public f5n weekOfWeekBasedYear() {
        return this.weekOfWeekBasedYear;
    }

    public f5n weekOfYear() {
        return this.weekOfYear;
    }

    public static WeekFields of(DayOfWeek dayOfWeek, int i) {
        String str = dayOfWeek.toString() + i;
        ConcurrentMap<String, WeekFields> concurrentMap = CACHE;
        WeekFields weekFields = concurrentMap.get(str);
        if (weekFields != null) {
            return weekFields;
        }
        concurrentMap.putIfAbsent(str, new WeekFields(dayOfWeek, i));
        return concurrentMap.get(str);
    }
}
