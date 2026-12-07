package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Comparator;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.a;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;

/* loaded from: classes6.dex */
public abstract class q63<D extends org.threeten.bp.chrono.a> extends md5 implements a5n, c5n, Comparable<q63<?>> {
    private static final Comparator<q63<?>> DATE_TIME_COMPARATOR = new a();

    public class a implements Comparator<q63<?>> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(q63<?> q63Var, q63<?> q63Var2) {
            int iB = oha.b(q63Var.toLocalDate().toEpochDay(), q63Var2.toLocalDate().toEpochDay());
            return iB == 0 ? oha.b(q63Var.toLocalTime().toNanoOfDay(), q63Var2.toLocalTime().toNanoOfDay()) : iB;
        }
    }

    public static q63<?> from(b5n b5nVar) {
        oha.i(b5nVar, "temporal");
        if (b5nVar instanceof q63) {
            return (q63) b5nVar;
        }
        org.threeten.bp.chrono.b bVar = (org.threeten.bp.chrono.b) b5nVar.query(g5n.a());
        if (bVar != null) {
            return bVar.localDateTime(b5nVar);
        }
        throw new DateTimeException("No Chronology found to create ChronoLocalDateTime: " + b5nVar.getClass());
    }

    public static Comparator<q63<?>> timeLineOrder() {
        return DATE_TIME_COMPARATOR;
    }

    @Override // com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        return a5nVar.with(ChronoField.EPOCH_DAY, toLocalDate().toEpochDay()).with(ChronoField.NANO_OF_DAY, toLocalTime().toNanoOfDay());
    }

    public abstract u63<D> atZone(ZoneId zoneId);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q63) && compareTo((q63<?>) obj) == 0;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return dateTimeFormatter.d(this);
    }

    public org.threeten.bp.chrono.b getChronology() {
        return toLocalDate().getChronology();
    }

    public int hashCode() {
        return toLocalTime().hashCode() ^ toLocalDate().hashCode();
    }

    public boolean isAfter(q63<?> q63Var) {
        long epochDay = toLocalDate().toEpochDay();
        long epochDay2 = q63Var.toLocalDate().toEpochDay();
        if (epochDay <= epochDay2) {
            return epochDay == epochDay2 && toLocalTime().toNanoOfDay() > q63Var.toLocalTime().toNanoOfDay();
        }
        return true;
    }

    public boolean isBefore(q63<?> q63Var) {
        long epochDay = toLocalDate().toEpochDay();
        long epochDay2 = q63Var.toLocalDate().toEpochDay();
        if (epochDay >= epochDay2) {
            return epochDay == epochDay2 && toLocalTime().toNanoOfDay() < q63Var.toLocalTime().toNanoOfDay();
        }
        return true;
    }

    public boolean isEqual(q63<?> q63Var) {
        return toLocalTime().toNanoOfDay() == q63Var.toLocalTime().toNanoOfDay() && toLocalDate().toEpochDay() == q63Var.toLocalDate().toEpochDay();
    }

    @Override // com.oplus.aiunit.vision.a5n
    public abstract q63<D> plus(long j, i5n i5nVar);

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.a()) {
            return (R) getChronology();
        }
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.NANOS;
        }
        if (h5nVar == g5n.b()) {
            return (R) LocalDate.ofEpochDay(toLocalDate().toEpochDay());
        }
        if (h5nVar == g5n.c()) {
            return (R) toLocalTime();
        }
        if (h5nVar == g5n.f() || h5nVar == g5n.g() || h5nVar == g5n.d()) {
            return null;
        }
        return (R) super.query(h5nVar);
    }

    public long toEpochSecond(ZoneOffset zoneOffset) {
        oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        return ((toLocalDate().toEpochDay() * 86400) + toLocalTime().toSecondOfDay()) - zoneOffset.getTotalSeconds();
    }

    public Instant toInstant(ZoneOffset zoneOffset) {
        return Instant.ofEpochSecond(toEpochSecond(zoneOffset), toLocalTime().getNano());
    }

    public abstract D toLocalDate();

    public abstract LocalTime toLocalTime();

    public String toString() {
        return toLocalDate().toString() + 'T' + toLocalTime().toString();
    }

    @Override // com.oplus.aiunit.vision.a5n
    public abstract q63<D> with(f5n f5nVar, long j);

    @Override // java.lang.Comparable
    public int compareTo(q63<?> q63Var) {
        int iCompareTo = toLocalDate().compareTo(q63Var.toLocalDate());
        return (iCompareTo == 0 && (iCompareTo = toLocalTime().compareTo(q63Var.toLocalTime())) == 0) ? getChronology().compareTo(q63Var.getChronology()) : iCompareTo;
    }

    @Override // com.oplus.aiunit.vision.md5
    public q63<D> minus(e5n e5nVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.minus(e5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5
    public q63<D> plus(e5n e5nVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.plus(e5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public q63<D> with(c5n c5nVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.with(c5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public q63<D> minus(long j, i5n i5nVar) {
        return toLocalDate().getChronology().ensureChronoLocalDateTime(super.minus(j, i5nVar));
    }
}
