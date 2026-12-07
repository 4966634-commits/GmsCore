package com.oplus.aiunit.vision;

import java.util.Comparator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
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
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public abstract class u63<D extends org.threeten.bp.chrono.a> extends md5 implements a5n, Comparable<u63<?>> {
    private static Comparator<u63<?>> INSTANT_COMPARATOR = new a();

    public class a implements Comparator<u63<?>> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(u63<?> u63Var, u63<?> u63Var2) {
            int iB = oha.b(u63Var.toEpochSecond(), u63Var2.toEpochSecond());
            return iB == 0 ? oha.b(u63Var.toLocalTime().toNanoOfDay(), u63Var2.toLocalTime().toNanoOfDay()) : iB;
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            a = iArr;
            try {
                iArr[ChronoField.INSTANT_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ChronoField.OFFSET_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static u63<?> from(b5n b5nVar) {
        oha.i(b5nVar, "temporal");
        if (b5nVar instanceof u63) {
            return (u63) b5nVar;
        }
        org.threeten.bp.chrono.b bVar = (org.threeten.bp.chrono.b) b5nVar.query(g5n.a());
        if (bVar != null) {
            return bVar.zonedDateTime(b5nVar);
        }
        throw new DateTimeException("No Chronology found to create ChronoZonedDateTime: " + b5nVar.getClass());
    }

    public static Comparator<u63<?>> timeLineOrder() {
        return INSTANT_COMPARATOR;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u63) && compareTo((u63<?>) obj) == 0;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return dateTimeFormatter.d(this);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        if (!(f5nVar instanceof ChronoField)) {
            return super.get(f5nVar);
        }
        int i = b.a[((ChronoField) f5nVar).ordinal()];
        if (i != 1) {
            return i != 2 ? toLocalDateTime().get(f5nVar) : getOffset().getTotalSeconds();
        }
        throw new UnsupportedTemporalTypeException("Field too large for an int: " + f5nVar);
    }

    public org.threeten.bp.chrono.b getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.getFrom(this);
        }
        int i = b.a[((ChronoField) f5nVar).ordinal()];
        return i != 1 ? i != 2 ? toLocalDateTime().getLong(f5nVar) : getOffset().getTotalSeconds() : toEpochSecond();
    }

    public abstract ZoneOffset getOffset();

    public abstract ZoneId getZone();

    public int hashCode() {
        return Integer.rotateLeft(getZone().hashCode(), 3) ^ (toLocalDateTime().hashCode() ^ getOffset().hashCode());
    }

    public boolean isAfter(u63<?> u63Var) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = u63Var.toEpochSecond();
        if (epochSecond <= epochSecond2) {
            return epochSecond == epochSecond2 && toLocalTime().getNano() > u63Var.toLocalTime().getNano();
        }
        return true;
    }

    public boolean isBefore(u63<?> u63Var) {
        long epochSecond = toEpochSecond();
        long epochSecond2 = u63Var.toEpochSecond();
        if (epochSecond >= epochSecond2) {
            return epochSecond == epochSecond2 && toLocalTime().getNano() < u63Var.toLocalTime().getNano();
        }
        return true;
    }

    public boolean isEqual(u63<?> u63Var) {
        return toEpochSecond() == u63Var.toEpochSecond() && toLocalTime().getNano() == u63Var.toLocalTime().getNano();
    }

    @Override // com.oplus.aiunit.vision.a5n
    public abstract u63<D> plus(long j, i5n i5nVar);

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        return (h5nVar == g5n.g() || h5nVar == g5n.f()) ? (R) getZone() : h5nVar == g5n.a() ? (R) toLocalDate().getChronology() : h5nVar == g5n.e() ? (R) ChronoUnit.NANOS : h5nVar == g5n.d() ? (R) getOffset() : h5nVar == g5n.b() ? (R) LocalDate.ofEpochDay(toLocalDate().toEpochDay()) : h5nVar == g5n.c() ? (R) toLocalTime() : (R) super.query(h5nVar);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? (f5nVar == ChronoField.INSTANT_SECONDS || f5nVar == ChronoField.OFFSET_SECONDS) ? f5nVar.range() : toLocalDateTime().range(f5nVar) : f5nVar.rangeRefinedBy(this);
    }

    public long toEpochSecond() {
        return ((toLocalDate().toEpochDay() * 86400) + toLocalTime().toSecondOfDay()) - getOffset().getTotalSeconds();
    }

    public Instant toInstant() {
        return Instant.ofEpochSecond(toEpochSecond(), toLocalTime().getNano());
    }

    public D toLocalDate() {
        return (D) toLocalDateTime().toLocalDate();
    }

    public abstract q63<D> toLocalDateTime();

    public LocalTime toLocalTime() {
        return toLocalDateTime().toLocalTime();
    }

    public String toString() {
        String str = toLocalDateTime().toString() + getOffset().toString();
        if (getOffset() == getZone()) {
            return str;
        }
        return str + AbstractJsonLexerKt.BEGIN_LIST + getZone().toString() + AbstractJsonLexerKt.END_LIST;
    }

    @Override // com.oplus.aiunit.vision.a5n
    public abstract u63<D> with(f5n f5nVar, long j);

    public abstract u63<D> withEarlierOffsetAtOverlap();

    public abstract u63<D> withLaterOffsetAtOverlap();

    public abstract u63<D> withZoneSameInstant(ZoneId zoneId);

    public abstract u63<D> withZoneSameLocal(ZoneId zoneId);

    @Override // java.lang.Comparable
    public int compareTo(u63<?> u63Var) {
        int iB = oha.b(toEpochSecond(), u63Var.toEpochSecond());
        return (iB == 0 && (iB = toLocalTime().getNano() - u63Var.toLocalTime().getNano()) == 0 && (iB = toLocalDateTime().compareTo(u63Var.toLocalDateTime())) == 0 && (iB = getZone().getId().compareTo(u63Var.getZone().getId())) == 0) ? toLocalDate().getChronology().compareTo(u63Var.toLocalDate().getChronology()) : iB;
    }

    @Override // com.oplus.aiunit.vision.md5
    public u63<D> minus(e5n e5nVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.minus(e5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5
    public u63<D> plus(e5n e5nVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.plus(e5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public u63<D> with(c5n c5nVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.with(c5nVar));
    }

    @Override // com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public u63<D> minus(long j, i5n i5nVar) {
        return toLocalDate().getChronology().ensureChronoZonedDateTime(super.minus(j, i5nVar));
    }
}
