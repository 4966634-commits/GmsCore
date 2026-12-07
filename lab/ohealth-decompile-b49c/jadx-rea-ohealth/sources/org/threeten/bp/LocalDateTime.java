package org.threeten.bp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.C;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.e5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.q63;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public final class LocalDateTime extends q63<LocalDate> implements a5n, c5n, Serializable {
    private static final long serialVersionUID = 6207766400415563566L;
    private final LocalDate date;
    private final LocalTime time;
    public static final LocalDateTime MIN = of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = of(LocalDate.MAX, LocalTime.MAX);
    public static final h5n<LocalDateTime> FROM = new a();

    public class a implements h5n<LocalDateTime> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalDateTime a(b5n b5nVar) {
            return LocalDateTime.from(b5nVar);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            a = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.date = localDate;
        this.time = localTime;
    }

    private int compareTo0(LocalDateTime localDateTime) {
        int iCompareTo0 = this.date.compareTo0(localDateTime.toLocalDate());
        return iCompareTo0 == 0 ? this.time.compareTo(localDateTime.toLocalTime()) : iCompareTo0;
    }

    public static LocalDateTime from(b5n b5nVar) {
        if (b5nVar instanceof LocalDateTime) {
            return (LocalDateTime) b5nVar;
        }
        if (b5nVar instanceof ZonedDateTime) {
            return ((ZonedDateTime) b5nVar).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.from(b5nVar), LocalTime.from(b5nVar));
        } catch (DateTimeException unused) {
            throw new DateTimeException("Unable to obtain LocalDateTime from TemporalAccessor: " + b5nVar + ", type " + b5nVar.getClass().getName());
        }
    }

    public static LocalDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static LocalDateTime of(int i, Month month, int i2, int i3, int i4) {
        return new LocalDateTime(LocalDate.of(i, month, i2), LocalTime.of(i3, i4));
    }

    public static LocalDateTime ofEpochSecond(long j, int i, ZoneOffset zoneOffset) {
        oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        return new LocalDateTime(LocalDate.ofEpochDay(oha.e(j + zoneOffset.getTotalSeconds(), 86400L)), LocalTime.ofSecondOfDay(oha.g(r2, 86400), i));
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        oha.i(instant, "instant");
        oha.i(zoneId, "zone");
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), zoneId.getRules().getOffset(instant));
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.n);
    }

    private LocalDateTime plusWithOverflow(LocalDate localDate, long j, long j2, long j3, long j4, int i) {
        if ((j | j2 | j3 | j4) == 0) {
            return with(localDate, this.time);
        }
        long j5 = i;
        long j6 = (j4 % 86400000000000L) + ((j3 % 86400) * C.NANOS_PER_SECOND) + ((j2 % 1440) * 60000000000L) + ((j % 24) * 3600000000000L);
        long nanoOfDay = this.time.toNanoOfDay();
        long j7 = (j6 * j5) + nanoOfDay;
        long jE = (((j4 / 86400000000000L) + (j3 / 86400) + (j2 / 1440) + (j / 24)) * j5) + oha.e(j7, 86400000000000L);
        long jH = oha.h(j7, 86400000000000L);
        return with(localDate.plusDays(jE), jH == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jH));
    }

    public static LocalDateTime readExternal(DataInput dataInput) throws IOException {
        return of(LocalDate.readExternal(dataInput), LocalTime.readExternal(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        return super.adjustInto(a5nVar);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.of(this, zoneOffset);
    }

    @Override // com.oplus.aiunit.vision.q63
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.date.equals(localDateTime.date) && this.time.equals(localDateTime.time)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.q63
    public String format(DateTimeFormatter dateTimeFormatter) {
        return super.format(dateTimeFormatter);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() ? this.time.get(f5nVar) : this.date.get(f5nVar) : super.get(f5nVar);
    }

    public int getDayOfMonth() {
        return this.date.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.date.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.date.getDayOfYear();
    }

    public int getHour() {
        return this.time.getHour();
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() ? this.time.getLong(f5nVar) : this.date.getLong(f5nVar) : f5nVar.getFrom(this);
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public Month getMonth() {
        return this.date.getMonth();
    }

    public int getMonthValue() {
        return this.date.getMonthValue();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int getYear() {
        return this.date.getYear();
    }

    @Override // com.oplus.aiunit.vision.q63
    public int hashCode() {
        return this.time.hashCode() ^ this.date.hashCode();
    }

    @Override // com.oplus.aiunit.vision.q63
    public boolean isAfter(q63<?> q63Var) {
        return q63Var instanceof LocalDateTime ? compareTo0((LocalDateTime) q63Var) > 0 : super.isAfter(q63Var);
    }

    @Override // com.oplus.aiunit.vision.q63
    public boolean isBefore(q63<?> q63Var) {
        return q63Var instanceof LocalDateTime ? compareTo0((LocalDateTime) q63Var) < 0 : super.isBefore(q63Var);
    }

    @Override // com.oplus.aiunit.vision.q63
    public boolean isEqual(q63<?> q63Var) {
        return q63Var instanceof LocalDateTime ? compareTo0((LocalDateTime) q63Var) == 0 : super.isEqual(q63Var);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isDateBased() || f5nVar.isTimeBased() : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public LocalDateTime minusDays(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusDays(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusDays(j2);
    }

    public LocalDateTime minusHours(long j) {
        return plusWithOverflow(this.date, j, 0L, 0L, 0L, -1);
    }

    public LocalDateTime minusMinutes(long j) {
        return plusWithOverflow(this.date, 0L, j, 0L, 0L, -1);
    }

    public LocalDateTime minusMonths(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusMonths(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusMonths(j2);
    }

    public LocalDateTime minusNanos(long j) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j, -1);
    }

    public LocalDateTime minusSeconds(long j) {
        return plusWithOverflow(this.date, 0L, 0L, j, 0L, -1);
    }

    public LocalDateTime minusWeeks(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusWeeks(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusWeeks(j2);
    }

    public LocalDateTime minusYears(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusYears(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusYears(j2);
    }

    public LocalDateTime plusDays(long j) {
        return with(this.date.plusDays(j), this.time);
    }

    public LocalDateTime plusHours(long j) {
        return plusWithOverflow(this.date, j, 0L, 0L, 0L, 1);
    }

    public LocalDateTime plusMinutes(long j) {
        return plusWithOverflow(this.date, 0L, j, 0L, 0L, 1);
    }

    public LocalDateTime plusMonths(long j) {
        return with(this.date.plusMonths(j), this.time);
    }

    public LocalDateTime plusNanos(long j) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j, 1);
    }

    public LocalDateTime plusSeconds(long j) {
        return plusWithOverflow(this.date, 0L, 0L, j, 0L, 1);
    }

    public LocalDateTime plusWeeks(long j) {
        return with(this.date.plusWeeks(j), this.time);
    }

    public LocalDateTime plusYears(long j) {
        return with(this.date.plusYears(j), this.time);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        return h5nVar == g5n.b() ? (R) toLocalDate() : (R) super.query(h5nVar);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() ? this.time.range(f5nVar) : this.date.range(f5nVar) : f5nVar.rangeRefinedBy(this);
    }

    @Override // com.oplus.aiunit.vision.q63
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // com.oplus.aiunit.vision.q63
    public String toString() {
        return this.date.toString() + 'T' + this.time.toString();
    }

    public LocalDateTime truncatedTo(i5n i5nVar) {
        return with(this.date, this.time.truncatedTo(i5nVar));
    }

    @Override // com.oplus.aiunit.vision.a5n
    public long until(a5n a5nVar, i5n i5nVar) {
        LocalDateTime localDateTimeFrom = from((b5n) a5nVar);
        if (!(i5nVar instanceof ChronoUnit)) {
            return i5nVar.between(this, localDateTimeFrom);
        }
        ChronoUnit chronoUnit = (ChronoUnit) i5nVar;
        if (!chronoUnit.isTimeBased()) {
            LocalDate localDatePlusDays = localDateTimeFrom.date;
            if (localDatePlusDays.isAfter(this.date) && localDateTimeFrom.time.isBefore(this.time)) {
                localDatePlusDays = localDatePlusDays.minusDays(1L);
            } else if (localDatePlusDays.isBefore(this.date) && localDateTimeFrom.time.isAfter(this.time)) {
                localDatePlusDays = localDatePlusDays.plusDays(1L);
            }
            return this.date.until(localDatePlusDays, i5nVar);
        }
        long jDaysUntil = this.date.daysUntil(localDateTimeFrom.date);
        long nanoOfDay = localDateTimeFrom.time.toNanoOfDay() - this.time.toNanoOfDay();
        if (jDaysUntil > 0 && nanoOfDay < 0) {
            jDaysUntil--;
            nanoOfDay += 86400000000000L;
        } else if (jDaysUntil < 0 && nanoOfDay > 0) {
            jDaysUntil++;
            nanoOfDay -= 86400000000000L;
        }
        switch (b.a[chronoUnit.ordinal()]) {
            case 1:
                return oha.k(oha.n(jDaysUntil, 86400000000000L), nanoOfDay);
            case 2:
                return oha.k(oha.n(jDaysUntil, 86400000000L), nanoOfDay / 1000);
            case 3:
                return oha.k(oha.n(jDaysUntil, 86400000L), nanoOfDay / 1000000);
            case 4:
                return oha.k(oha.m(jDaysUntil, 86400), nanoOfDay / C.NANOS_PER_SECOND);
            case 5:
                return oha.k(oha.m(jDaysUntil, 1440), nanoOfDay / 60000000000L);
            case 6:
                return oha.k(oha.m(jDaysUntil, 24), nanoOfDay / 3600000000000L);
            case 7:
                return oha.k(oha.m(jDaysUntil, 2), nanoOfDay / 43200000000000L);
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + i5nVar);
        }
    }

    public LocalDateTime withDayOfMonth(int i) {
        return with(this.date.withDayOfMonth(i), this.time);
    }

    public LocalDateTime withDayOfYear(int i) {
        return with(this.date.withDayOfYear(i), this.time);
    }

    public LocalDateTime withHour(int i) {
        return with(this.date, this.time.withHour(i));
    }

    public LocalDateTime withMinute(int i) {
        return with(this.date, this.time.withMinute(i));
    }

    public LocalDateTime withMonth(int i) {
        return with(this.date.withMonth(i), this.time);
    }

    public LocalDateTime withNano(int i) {
        return with(this.date, this.time.withNano(i));
    }

    public LocalDateTime withSecond(int i) {
        return with(this.date, this.time.withSecond(i));
    }

    public LocalDateTime withYear(int i) {
        return with(this.date.withYear(i), this.time);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        this.date.writeExternal(dataOutput);
        this.time.writeExternal(dataOutput);
    }

    public static LocalDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static LocalDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.l(charSequence, FROM);
    }

    @Override // com.oplus.aiunit.vision.q63
    public ZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.of(this, zoneId);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.oplus.aiunit.vision.q63, java.lang.Comparable
    public int compareTo(q63<?> q63Var) {
        return q63Var instanceof LocalDateTime ? compareTo0((LocalDateTime) q63Var) : super.compareTo(q63Var);
    }

    @Override // com.oplus.aiunit.vision.q63
    public LocalDate toLocalDate() {
        return this.date;
    }

    public static LocalDateTime now(Clock clock) {
        oha.i(clock, "clock");
        Instant instant = clock.instant();
        return ofEpochSecond(instant.getEpochSecond(), instant.getNano(), clock.getZone().getRules().getOffset(instant));
    }

    public static LocalDateTime of(int i, Month month, int i2, int i3, int i4, int i5) {
        return new LocalDateTime(LocalDate.of(i, month, i2), LocalTime.of(i3, i4, i5));
    }

    public boolean isSupported(i5n i5nVar) {
        return i5nVar instanceof ChronoUnit ? i5nVar.isDateBased() || i5nVar.isTimeBased() : i5nVar != null && i5nVar.isSupportedBy(this);
    }

    private LocalDateTime with(LocalDate localDate, LocalTime localTime) {
        return (this.date == localDate && this.time == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.md5
    public LocalDateTime minus(e5n e5nVar) {
        return (LocalDateTime) e5nVar.subtractFrom(this);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.md5
    public LocalDateTime plus(e5n e5nVar) {
        return (LocalDateTime) e5nVar.addTo(this);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public LocalDateTime minus(long j, i5n i5nVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plus(Long.MAX_VALUE, i5nVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plus(j2, i5nVar);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.a5n
    public LocalDateTime plus(long j, i5n i5nVar) {
        if (i5nVar instanceof ChronoUnit) {
            switch (b.a[((ChronoUnit) i5nVar).ordinal()]) {
                case 1:
                    return plusNanos(j);
                case 2:
                    return plusDays(j / 86400000000L).plusNanos((j % 86400000000L) * 1000);
                case 3:
                    return plusDays(j / 86400000).plusNanos((j % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j);
                case 5:
                    return plusMinutes(j);
                case 6:
                    return plusHours(j);
                case 7:
                    return plusDays(j / 256).plusHours((j % 256) * 12);
                default:
                    return with(this.date.plus(j, i5nVar), this.time);
            }
        }
        return (LocalDateTime) i5nVar.addTo(this, j);
    }

    public static LocalDateTime of(int i, Month month, int i2, int i3, int i4, int i5, int i6) {
        return new LocalDateTime(LocalDate.of(i, month, i2), LocalTime.of(i3, i4, i5, i6));
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public LocalDateTime with(c5n c5nVar) {
        if (c5nVar instanceof LocalDate) {
            return with((LocalDate) c5nVar, this.time);
        }
        if (c5nVar instanceof LocalTime) {
            return with(this.date, (LocalTime) c5nVar);
        }
        if (c5nVar instanceof LocalDateTime) {
            return (LocalDateTime) c5nVar;
        }
        return (LocalDateTime) c5nVar.adjustInto(this);
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.of(i4, i5));
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5, int i6) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.of(i4, i5, i6));
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.a5n
    public LocalDateTime with(f5n f5nVar, long j) {
        if (f5nVar instanceof ChronoField) {
            if (f5nVar.isTimeBased()) {
                return with(this.date, this.time.with(f5nVar, j));
            }
            return with(this.date.with(f5nVar, j), this.time);
        }
        return (LocalDateTime) f5nVar.adjustInto(this, j);
    }

    public static LocalDateTime of(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new LocalDateTime(LocalDate.of(i, i2, i3), LocalTime.of(i4, i5, i6, i7));
    }

    public static LocalDateTime of(LocalDate localDate, LocalTime localTime) {
        oha.i(localDate, "date");
        oha.i(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }
}
