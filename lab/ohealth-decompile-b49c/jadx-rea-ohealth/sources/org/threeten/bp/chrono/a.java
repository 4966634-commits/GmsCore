package org.threeten.bp.chrono;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.e5n;
import com.oplus.aiunit.vision.ez6;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.md5;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.q63;
import com.oplus.aiunit.vision.r63;
import java.util.Comparator;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;

/* loaded from: classes6.dex */
public abstract class a extends md5 implements a5n, c5n, Comparable<a> {
    private static final Comparator<a> DATE_COMPARATOR = new C0646a();

    /* renamed from: org.threeten.bp.chrono.a$a, reason: collision with other inner class name */
    public class C0646a implements Comparator<a> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            return oha.b(aVar.toEpochDay(), aVar2.toEpochDay());
        }
    }

    public static a from(b5n b5nVar) {
        oha.i(b5nVar, "temporal");
        if (b5nVar instanceof a) {
            return (a) b5nVar;
        }
        b bVar = (b) b5nVar.query(g5n.a());
        if (bVar != null) {
            return bVar.date(b5nVar);
        }
        throw new DateTimeException("No Chronology found to create ChronoLocalDate: " + b5nVar.getClass());
    }

    public static Comparator<a> timeLineOrder() {
        return DATE_COMPARATOR;
    }

    public a5n adjustInto(a5n a5nVar) {
        return a5nVar.with(ChronoField.EPOCH_DAY, toEpochDay());
    }

    public q63<?> atTime(LocalTime localTime) {
        return ChronoLocalDateTimeImpl.of(this, localTime);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && compareTo((a) obj) == 0;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return dateTimeFormatter.d(this);
    }

    public abstract b getChronology();

    public ez6 getEra() {
        return getChronology().eraOf(get(ChronoField.ERA));
    }

    public int hashCode() {
        long epochDay = toEpochDay();
        return getChronology().hashCode() ^ ((int) (epochDay ^ (epochDay >>> 32)));
    }

    public boolean isAfter(a aVar) {
        return toEpochDay() > aVar.toEpochDay();
    }

    public boolean isBefore(a aVar) {
        return toEpochDay() < aVar.toEpochDay();
    }

    public boolean isEqual(a aVar) {
        return toEpochDay() == aVar.toEpochDay();
    }

    public boolean isLeapYear() {
        return getChronology().isLeapYear(getLong(ChronoField.YEAR));
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isDateBased() : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public abstract int lengthOfMonth();

    public int lengthOfYear() {
        return isLeapYear() ? 366 : 365;
    }

    @Override // com.oplus.aiunit.vision.a5n
    public abstract a plus(long j, i5n i5nVar);

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.a()) {
            return (R) getChronology();
        }
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.DAYS;
        }
        if (h5nVar == g5n.b()) {
            return (R) LocalDate.ofEpochDay(toEpochDay());
        }
        if (h5nVar == g5n.c() || h5nVar == g5n.f() || h5nVar == g5n.g() || h5nVar == g5n.d()) {
            return null;
        }
        return (R) super.query(h5nVar);
    }

    public long toEpochDay() {
        return getLong(ChronoField.EPOCH_DAY);
    }

    public String toString() {
        long j = getLong(ChronoField.YEAR_OF_ERA);
        long j2 = getLong(ChronoField.MONTH_OF_YEAR);
        long j3 = getLong(ChronoField.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(getChronology().toString());
        sb.append(" ");
        sb.append(getEra());
        sb.append(" ");
        sb.append(j);
        sb.append(j2 < 10 ? "-0" : "-");
        sb.append(j2);
        sb.append(j3 < 10 ? "-0" : "-");
        sb.append(j3);
        return sb.toString();
    }

    public abstract r63 until(a aVar);

    @Override // com.oplus.aiunit.vision.a5n
    public abstract a with(f5n f5nVar, long j);

    @Override // java.lang.Comparable
    public int compareTo(a aVar) {
        int iB = oha.b(toEpochDay(), aVar.toEpochDay());
        return iB == 0 ? getChronology().compareTo(aVar.getChronology()) : iB;
    }

    @Override // com.oplus.aiunit.vision.md5
    public a minus(e5n e5nVar) {
        return getChronology().ensureChronoLocalDate(super.minus(e5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5
    public a plus(e5n e5nVar) {
        return getChronology().ensureChronoLocalDate(super.plus(e5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public a with(c5n c5nVar) {
        return getChronology().ensureChronoLocalDate(super.with(c5nVar));
    }

    public boolean isSupported(i5n i5nVar) {
        if (i5nVar instanceof ChronoUnit) {
            return i5nVar.isDateBased();
        }
        return i5nVar != null && i5nVar.isSupportedBy(this);
    }

    @Override // com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public a minus(long j, i5n i5nVar) {
        return getChronology().ensureChronoLocalDate(super.minus(j, i5nVar));
    }
}
