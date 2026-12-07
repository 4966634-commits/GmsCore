package org.threeten.bp;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.e5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.r63;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.chrono.a;
import org.threeten.bp.chrono.b;
import org.threeten.bp.format.DateTimeParseException;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;

/* loaded from: classes6.dex */
public final class Period extends r63 implements Serializable {
    private static final long serialVersionUID = -8290556941213247973L;
    private final int days;
    private final int months;
    private final int years;
    public static final Period ZERO = new Period(0, 0, 0);
    private static final Pattern PATTERN = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);

    private Period(int i, int i2, int i3) {
        this.years = i;
        this.months = i2;
        this.days = i3;
    }

    public static Period between(LocalDate localDate, LocalDate localDate2) {
        return localDate.until((a) localDate2);
    }

    private static Period create(int i, int i2, int i3) {
        return ((i | i2) | i3) == 0 ? ZERO : new Period(i, i2, i3);
    }

    public static Period from(e5n e5nVar) {
        if (e5nVar instanceof Period) {
            return (Period) e5nVar;
        }
        if ((e5nVar instanceof r63) && !IsoChronology.INSTANCE.equals(((r63) e5nVar).getChronology())) {
            throw new DateTimeException("Period requires ISO chronology: " + e5nVar);
        }
        oha.i(e5nVar, "amount");
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        for (i5n i5nVar : e5nVar.getUnits()) {
            long j = e5nVar.get(i5nVar);
            if (i5nVar == ChronoUnit.YEARS) {
                iQ = oha.q(j);
            } else if (i5nVar == ChronoUnit.MONTHS) {
                iQ2 = oha.q(j);
            } else {
                if (i5nVar != ChronoUnit.DAYS) {
                    throw new DateTimeException("Unit must be Years, Months or Days, but was " + i5nVar);
                }
                iQ3 = oha.q(j);
            }
        }
        return create(iQ, iQ2, iQ3);
    }

    public static Period of(int i, int i2, int i3) {
        return create(i, i2, i3);
    }

    public static Period ofDays(int i) {
        return create(0, 0, i);
    }

    public static Period ofMonths(int i) {
        return create(0, i, 0);
    }

    public static Period ofWeeks(int i) {
        return create(0, 0, oha.l(i, 7));
    }

    public static Period ofYears(int i) {
        return create(i, 0, 0);
    }

    public static Period parse(CharSequence charSequence) {
        oha.i(charSequence, "text");
        Matcher matcher = PATTERN.matcher(charSequence);
        if (matcher.matches()) {
            int i = "-".equals(matcher.group(1)) ? -1 : 1;
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(4);
            String strGroup4 = matcher.group(5);
            if (strGroup != null || strGroup2 != null || strGroup3 != null || strGroup4 != null) {
                try {
                    return create(parseNumber(charSequence, strGroup, i), parseNumber(charSequence, strGroup2, i), oha.j(parseNumber(charSequence, strGroup4, i), oha.l(parseNumber(charSequence, strGroup3, i), 7)));
                } catch (NumberFormatException e) {
                    throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0).initCause(e));
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0);
    }

    private static int parseNumber(CharSequence charSequence, String str, int i) {
        if (str == null) {
            return 0;
        }
        try {
            return oha.l(Integer.parseInt(str), i);
        } catch (ArithmeticException e) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0).initCause(e));
        }
    }

    private Object readResolve() {
        return ((this.years | this.months) | this.days) == 0 ? ZERO : this;
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public a5n addTo(a5n a5nVar) {
        oha.i(a5nVar, "temporal");
        int i = this.years;
        if (i != 0) {
            a5nVar = this.months != 0 ? a5nVar.plus(toTotalMonths(), ChronoUnit.MONTHS) : a5nVar.plus(i, ChronoUnit.YEARS);
        } else {
            int i2 = this.months;
            if (i2 != 0) {
                a5nVar = a5nVar.plus(i2, ChronoUnit.MONTHS);
            }
        }
        int i3 = this.days;
        return i3 != 0 ? a5nVar.plus(i3, ChronoUnit.DAYS) : a5nVar;
    }

    @Override // com.oplus.aiunit.vision.r63
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Period) {
            Period period = (Period) obj;
            if (this.years == period.years && this.months == period.months && this.days == period.days) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public long get(i5n i5nVar) {
        int i;
        if (i5nVar == ChronoUnit.YEARS) {
            i = this.years;
        } else if (i5nVar == ChronoUnit.MONTHS) {
            i = this.months;
        } else {
            if (i5nVar != ChronoUnit.DAYS) {
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + i5nVar);
            }
            i = this.days;
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.r63
    public b getChronology() {
        return IsoChronology.INSTANCE;
    }

    public int getDays() {
        return this.days;
    }

    public int getMonths() {
        return this.months;
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public List<i5n> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    public int getYears() {
        return this.years;
    }

    @Override // com.oplus.aiunit.vision.r63
    public int hashCode() {
        return this.years + Integer.rotateLeft(this.months, 8) + Integer.rotateLeft(this.days, 16);
    }

    @Override // com.oplus.aiunit.vision.r63
    public boolean isNegative() {
        return this.years < 0 || this.months < 0 || this.days < 0;
    }

    @Override // com.oplus.aiunit.vision.r63
    public boolean isZero() {
        return this == ZERO;
    }

    public Period minusDays(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusDays(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusDays(j2);
    }

    public Period minusMonths(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusMonths(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusMonths(j2);
    }

    public Period minusYears(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusYears(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusYears(j2);
    }

    public Period plusDays(long j) {
        return j == 0 ? this : create(this.years, this.months, oha.q(oha.k(this.days, j)));
    }

    public Period plusMonths(long j) {
        return j == 0 ? this : create(this.years, oha.q(oha.k(this.months, j)), this.days);
    }

    public Period plusYears(long j) {
        return j == 0 ? this : create(oha.q(oha.k(this.years, j)), this.months, this.days);
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public a5n subtractFrom(a5n a5nVar) {
        oha.i(a5nVar, "temporal");
        int i = this.years;
        if (i != 0) {
            a5nVar = this.months != 0 ? a5nVar.minus(toTotalMonths(), ChronoUnit.MONTHS) : a5nVar.minus(i, ChronoUnit.YEARS);
        } else {
            int i2 = this.months;
            if (i2 != 0) {
                a5nVar = a5nVar.minus(i2, ChronoUnit.MONTHS);
            }
        }
        int i3 = this.days;
        return i3 != 0 ? a5nVar.minus(i3, ChronoUnit.DAYS) : a5nVar;
    }

    @Override // com.oplus.aiunit.vision.r63
    public String toString() {
        if (this == ZERO) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('P');
        int i = this.years;
        if (i != 0) {
            sb.append(i);
            sb.append('Y');
        }
        int i2 = this.months;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        int i3 = this.days;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }

    public long toTotalMonths() {
        return (this.years * 12) + this.months;
    }

    public Period withDays(int i) {
        return i == this.days ? this : create(this.years, this.months, i);
    }

    public Period withMonths(int i) {
        return i == this.months ? this : create(this.years, i, this.days);
    }

    public Period withYears(int i) {
        return i == this.years ? this : create(i, this.months, this.days);
    }

    @Override // com.oplus.aiunit.vision.r63
    public Period minus(e5n e5nVar) {
        Period periodFrom = from(e5nVar);
        return create(oha.o(this.years, periodFrom.years), oha.o(this.months, periodFrom.months), oha.o(this.days, periodFrom.days));
    }

    @Override // com.oplus.aiunit.vision.r63
    public Period multipliedBy(int i) {
        return (this == ZERO || i == 1) ? this : create(oha.l(this.years, i), oha.l(this.months, i), oha.l(this.days, i));
    }

    @Override // com.oplus.aiunit.vision.r63
    public Period negated() {
        return multipliedBy(-1);
    }

    @Override // com.oplus.aiunit.vision.r63
    public Period normalized() {
        long totalMonths = toTotalMonths();
        long j = totalMonths / 12;
        int i = (int) (totalMonths % 12);
        return (j == ((long) this.years) && i == this.months) ? this : create(oha.q(j), i, this.days);
    }

    @Override // com.oplus.aiunit.vision.r63
    public Period plus(e5n e5nVar) {
        Period periodFrom = from(e5nVar);
        return create(oha.j(this.years, periodFrom.years), oha.j(this.months, periodFrom.months), oha.j(this.days, periodFrom.days));
    }
}
