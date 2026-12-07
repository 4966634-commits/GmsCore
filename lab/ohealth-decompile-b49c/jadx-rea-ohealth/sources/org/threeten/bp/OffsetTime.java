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
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.oha;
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
public final class OffsetTime extends nd5 implements a5n, c5n, Comparable<OffsetTime>, Serializable {
    private static final long serialVersionUID = 7264499704384272492L;
    private final ZoneOffset offset;
    private final LocalTime time;
    public static final OffsetTime MIN = LocalTime.MIN.atOffset(ZoneOffset.MAX);
    public static final OffsetTime MAX = LocalTime.MAX.atOffset(ZoneOffset.MIN);
    public static final h5n<OffsetTime> FROM = new a();

    public class a implements h5n<OffsetTime> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OffsetTime a(b5n b5nVar) {
            return OffsetTime.from(b5nVar);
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

    private OffsetTime(LocalTime localTime, ZoneOffset zoneOffset) {
        this.time = (LocalTime) oha.i(localTime, "time");
        this.offset = (ZoneOffset) oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
    }

    public static OffsetTime from(b5n b5nVar) {
        if (b5nVar instanceof OffsetTime) {
            return (OffsetTime) b5nVar;
        }
        try {
            return new OffsetTime(LocalTime.from(b5nVar), ZoneOffset.from(b5nVar));
        } catch (DateTimeException unused) {
            throw new DateTimeException("Unable to obtain OffsetTime from TemporalAccessor: " + b5nVar + ", type " + b5nVar.getClass().getName());
        }
    }

    public static OffsetTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static OffsetTime of(LocalTime localTime, ZoneOffset zoneOffset) {
        return new OffsetTime(localTime, zoneOffset);
    }

    public static OffsetTime ofInstant(Instant instant, ZoneId zoneId) {
        oha.i(instant, "instant");
        oha.i(zoneId, "zone");
        ZoneOffset offset = zoneId.getRules().getOffset(instant);
        long epochSecond = ((instant.getEpochSecond() % 86400) + offset.getTotalSeconds()) % 86400;
        if (epochSecond < 0) {
            epochSecond += 86400;
        }
        return new OffsetTime(LocalTime.ofSecondOfDay(epochSecond, instant.getNano()), offset);
    }

    public static OffsetTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.l);
    }

    public static OffsetTime readExternal(DataInput dataInput) throws IOException {
        return of(LocalTime.readExternal(dataInput), ZoneOffset.readExternal(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private long toEpochNano() {
        return this.time.toNanoOfDay() - (this.offset.getTotalSeconds() * C.NANOS_PER_SECOND);
    }

    private Object writeReplace() {
        return new Ser((byte) 66, this);
    }

    @Override // com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        return a5nVar.with(ChronoField.NANO_OF_DAY, this.time.toNanoOfDay()).with(ChronoField.OFFSET_SECONDS, getOffset().getTotalSeconds());
    }

    public OffsetDateTime atDate(LocalDate localDate) {
        return OffsetDateTime.of(localDate, this.time, this.offset);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetTime) {
            OffsetTime offsetTime = (OffsetTime) obj;
            if (this.time.equals(offsetTime.time) && this.offset.equals(offsetTime.offset)) {
                return true;
            }
        }
        return false;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return dateTimeFormatter.d(this);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return super.get(f5nVar);
    }

    public int getHour() {
        return this.time.getHour();
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar == ChronoField.OFFSET_SECONDS ? getOffset().getTotalSeconds() : this.time.getLong(f5nVar) : f5nVar.getFrom(this);
    }

    public int getMinute() {
        return this.time.getMinute();
    }

    public int getNano() {
        return this.time.getNano();
    }

    public ZoneOffset getOffset() {
        return this.offset;
    }

    public int getSecond() {
        return this.time.getSecond();
    }

    public int hashCode() {
        return this.offset.hashCode() ^ this.time.hashCode();
    }

    public boolean isAfter(OffsetTime offsetTime) {
        return toEpochNano() > offsetTime.toEpochNano();
    }

    public boolean isBefore(OffsetTime offsetTime) {
        return toEpochNano() < offsetTime.toEpochNano();
    }

    public boolean isEqual(OffsetTime offsetTime) {
        return toEpochNano() == offsetTime.toEpochNano();
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() || f5nVar == ChronoField.OFFSET_SECONDS : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public OffsetTime minusHours(long j) {
        return with(this.time.minusHours(j), this.offset);
    }

    public OffsetTime minusMinutes(long j) {
        return with(this.time.minusMinutes(j), this.offset);
    }

    public OffsetTime minusNanos(long j) {
        return with(this.time.minusNanos(j), this.offset);
    }

    public OffsetTime minusSeconds(long j) {
        return with(this.time.minusSeconds(j), this.offset);
    }

    public OffsetTime plusHours(long j) {
        return with(this.time.plusHours(j), this.offset);
    }

    public OffsetTime plusMinutes(long j) {
        return with(this.time.plusMinutes(j), this.offset);
    }

    public OffsetTime plusNanos(long j) {
        return with(this.time.plusNanos(j), this.offset);
    }

    public OffsetTime plusSeconds(long j) {
        return with(this.time.plusSeconds(j), this.offset);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.NANOS;
        }
        if (h5nVar == g5n.d() || h5nVar == g5n.f()) {
            return (R) getOffset();
        }
        if (h5nVar == g5n.c()) {
            return (R) this.time;
        }
        if (h5nVar == g5n.a() || h5nVar == g5n.b() || h5nVar == g5n.g()) {
            return null;
        }
        return (R) super.query(h5nVar);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar == ChronoField.OFFSET_SECONDS ? f5nVar.range() : this.time.range(f5nVar) : f5nVar.rangeRefinedBy(this);
    }

    public LocalTime toLocalTime() {
        return this.time;
    }

    public String toString() {
        return this.time.toString() + this.offset.toString();
    }

    public OffsetTime truncatedTo(i5n i5nVar) {
        return with(this.time.truncatedTo(i5nVar), this.offset);
    }

    @Override // com.oplus.aiunit.vision.a5n
    public long until(a5n a5nVar, i5n i5nVar) {
        OffsetTime offsetTimeFrom = from(a5nVar);
        if (!(i5nVar instanceof ChronoUnit)) {
            return i5nVar.between(this, offsetTimeFrom);
        }
        long epochNano = offsetTimeFrom.toEpochNano() - toEpochNano();
        switch (b.a[((ChronoUnit) i5nVar).ordinal()]) {
            case 1:
                return epochNano;
            case 2:
                return epochNano / 1000;
            case 3:
                return epochNano / 1000000;
            case 4:
                return epochNano / C.NANOS_PER_SECOND;
            case 5:
                return epochNano / 60000000000L;
            case 6:
                return epochNano / 3600000000000L;
            case 7:
                return epochNano / 43200000000000L;
            default:
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + i5nVar);
        }
    }

    public OffsetTime withHour(int i) {
        return with(this.time.withHour(i), this.offset);
    }

    public OffsetTime withMinute(int i) {
        return with(this.time.withMinute(i), this.offset);
    }

    public OffsetTime withNano(int i) {
        return with(this.time.withNano(i), this.offset);
    }

    public OffsetTime withOffsetSameInstant(ZoneOffset zoneOffset) {
        if (zoneOffset.equals(this.offset)) {
            return this;
        }
        return new OffsetTime(this.time.plusSeconds(zoneOffset.getTotalSeconds() - this.offset.getTotalSeconds()), zoneOffset);
    }

    public OffsetTime withOffsetSameLocal(ZoneOffset zoneOffset) {
        return (zoneOffset == null || !zoneOffset.equals(this.offset)) ? new OffsetTime(this.time, zoneOffset) : this;
    }

    public OffsetTime withSecond(int i) {
        return with(this.time.withSecond(i), this.offset);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        this.time.writeExternal(dataOutput);
        this.offset.writeExternal(dataOutput);
    }

    public static OffsetTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static OffsetTime of(int i, int i2, int i3, int i4, ZoneOffset zoneOffset) {
        return new OffsetTime(LocalTime.of(i, i2, i3, i4), zoneOffset);
    }

    public static OffsetTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return (OffsetTime) dateTimeFormatter.l(charSequence, FROM);
    }

    @Override // java.lang.Comparable
    public int compareTo(OffsetTime offsetTime) {
        if (this.offset.equals(offsetTime.offset)) {
            return this.time.compareTo(offsetTime.time);
        }
        int iB = oha.b(toEpochNano(), offsetTime.toEpochNano());
        return iB == 0 ? this.time.compareTo(offsetTime.time) : iB;
    }

    public static OffsetTime now(Clock clock) {
        oha.i(clock, "clock");
        Instant instant = clock.instant();
        return ofInstant(instant, clock.getZone().getRules().getOffset(instant));
    }

    private OffsetTime with(LocalTime localTime, ZoneOffset zoneOffset) {
        return (this.time == localTime && this.offset.equals(zoneOffset)) ? this : new OffsetTime(localTime, zoneOffset);
    }

    public OffsetTime minus(e5n e5nVar) {
        return (OffsetTime) e5nVar.subtractFrom(this);
    }

    public OffsetTime plus(e5n e5nVar) {
        return (OffsetTime) e5nVar.addTo(this);
    }

    public boolean isSupported(i5n i5nVar) {
        if (i5nVar instanceof ChronoUnit) {
            return i5nVar.isTimeBased();
        }
        return i5nVar != null && i5nVar.isSupportedBy(this);
    }

    @Override // com.oplus.aiunit.vision.a5n
    public OffsetTime minus(long j, i5n i5nVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plus(Long.MAX_VALUE, i5nVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plus(j2, i5nVar);
    }

    @Override // com.oplus.aiunit.vision.a5n
    public OffsetTime plus(long j, i5n i5nVar) {
        if (i5nVar instanceof ChronoUnit) {
            return with(this.time.plus(j, i5nVar), this.offset);
        }
        return (OffsetTime) i5nVar.addTo(this, j);
    }

    @Override // com.oplus.aiunit.vision.a5n
    public OffsetTime with(c5n c5nVar) {
        if (c5nVar instanceof LocalTime) {
            return with((LocalTime) c5nVar, this.offset);
        }
        if (c5nVar instanceof ZoneOffset) {
            return with(this.time, (ZoneOffset) c5nVar);
        }
        if (c5nVar instanceof OffsetTime) {
            return (OffsetTime) c5nVar;
        }
        return (OffsetTime) c5nVar.adjustInto(this);
    }

    @Override // com.oplus.aiunit.vision.a5n
    public OffsetTime with(f5n f5nVar, long j) {
        if (f5nVar instanceof ChronoField) {
            if (f5nVar == ChronoField.OFFSET_SECONDS) {
                return with(this.time, ZoneOffset.ofTotalSeconds(((ChronoField) f5nVar).checkValidIntValue(j)));
            }
            return with(this.time.with(f5nVar, j), this.offset);
        }
        return (OffsetTime) f5nVar.adjustInto(this, j);
    }
}
