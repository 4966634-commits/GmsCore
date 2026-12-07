package org.threeten.bp;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.e5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.u63;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.zone.ZoneOffsetTransition;
import org.threeten.bp.zone.ZoneRules;

/* loaded from: classes6.dex */
public final class ZonedDateTime extends u63<LocalDate> implements a5n, Serializable {
    public static final h5n<ZonedDateTime> FROM = new a();
    private static final long serialVersionUID = -6260982410461394882L;
    private final LocalDateTime dateTime;
    private final ZoneOffset offset;
    private final ZoneId zone;

    public class a implements h5n<ZonedDateTime> {
        @Override // com.oplus.aiunit.vision.h5n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZonedDateTime a(b5n b5nVar) {
            return ZonedDateTime.from(b5nVar);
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

    private ZonedDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        this.dateTime = localDateTime;
        this.offset = zoneOffset;
        this.zone = zoneId;
    }

    private static ZonedDateTime create(long j, int i, ZoneId zoneId) {
        ZoneOffset offset = zoneId.getRules().getOffset(Instant.ofEpochSecond(j, i));
        return new ZonedDateTime(LocalDateTime.ofEpochSecond(j, i, offset), offset, zoneId);
    }

    public static ZonedDateTime from(b5n b5nVar) {
        if (b5nVar instanceof ZonedDateTime) {
            return (ZonedDateTime) b5nVar;
        }
        try {
            ZoneId zoneIdFrom = ZoneId.from(b5nVar);
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            if (b5nVar.isSupported(chronoField)) {
                try {
                    return create(b5nVar.getLong(chronoField), b5nVar.get(ChronoField.NANO_OF_SECOND), zoneIdFrom);
                } catch (DateTimeException unused) {
                }
            }
            return of(LocalDateTime.from(b5nVar), zoneIdFrom);
        } catch (DateTimeException unused2) {
            throw new DateTimeException("Unable to obtain ZonedDateTime from TemporalAccessor: " + b5nVar + ", type " + b5nVar.getClass().getName());
        }
    }

    public static ZonedDateTime now() {
        return now(Clock.systemDefaultZone());
    }

    public static ZonedDateTime of(LocalDate localDate, LocalTime localTime, ZoneId zoneId) {
        return of(LocalDateTime.of(localDate, localTime), zoneId);
    }

    public static ZonedDateTime ofInstant(Instant instant, ZoneId zoneId) {
        oha.i(instant, "instant");
        oha.i(zoneId, "zone");
        return create(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    private static ZonedDateTime ofLenient(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        oha.i(localDateTime, "localDateTime");
        oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        oha.i(zoneId, "zone");
        if (!(zoneId instanceof ZoneOffset) || zoneOffset.equals(zoneId)) {
            return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
        }
        throw new IllegalArgumentException("ZoneId must match ZoneOffset");
    }

    public static ZonedDateTime ofLocal(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        oha.i(localDateTime, "localDateTime");
        oha.i(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, (ZoneOffset) zoneId, zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        List<ZoneOffset> validOffsets = rules.getValidOffsets(localDateTime);
        if (validOffsets.size() == 1) {
            zoneOffset = validOffsets.get(0);
        } else if (validOffsets.size() == 0) {
            ZoneOffsetTransition transition = rules.getTransition(localDateTime);
            localDateTime = localDateTime.plusSeconds(transition.getDuration().getSeconds());
            zoneOffset = transition.getOffsetAfter();
        } else if (zoneOffset == null || !validOffsets.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) oha.i(validOffsets.get(0), TypedValues.CycleType.S_WAVE_OFFSET);
        }
        return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
    }

    public static ZonedDateTime ofStrict(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        oha.i(localDateTime, "localDateTime");
        oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        oha.i(zoneId, "zone");
        ZoneRules rules = zoneId.getRules();
        if (rules.isValidOffset(localDateTime, zoneOffset)) {
            return new ZonedDateTime(localDateTime, zoneOffset, zoneId);
        }
        ZoneOffsetTransition transition = rules.getTransition(localDateTime);
        if (transition != null && transition.isGap()) {
            throw new DateTimeException("LocalDateTime '" + localDateTime + "' does not exist in zone '" + zoneId + "' due to a gap in the local time-line, typically caused by daylight savings");
        }
        throw new DateTimeException("ZoneOffset '" + zoneOffset + "' is not valid for LocalDateTime '" + localDateTime + "' in zone '" + zoneId + "'");
    }

    public static ZonedDateTime parse(CharSequence charSequence) {
        return parse(charSequence, DateTimeFormatter.p);
    }

    public static ZonedDateTime readExternal(DataInput dataInput) throws IOException {
        return ofLenient(LocalDateTime.readExternal(dataInput), ZoneOffset.readExternal(dataInput), (ZoneId) Ser.read(dataInput));
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private ZonedDateTime resolveInstant(LocalDateTime localDateTime) {
        return ofInstant(localDateTime, this.offset, this.zone);
    }

    private ZonedDateTime resolveLocal(LocalDateTime localDateTime) {
        return ofLocal(localDateTime, this.zone, this.offset);
    }

    private ZonedDateTime resolveOffset(ZoneOffset zoneOffset) {
        return (zoneOffset.equals(this.offset) || !this.zone.getRules().isValidOffset(this.dateTime, zoneOffset)) ? this : new ZonedDateTime(this.dateTime, zoneOffset, this.zone);
    }

    private Object writeReplace() {
        return new Ser((byte) 6, this);
    }

    @Override // com.oplus.aiunit.vision.u63
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.dateTime.equals(zonedDateTime.dateTime) && this.offset.equals(zonedDateTime.offset) && this.zone.equals(zonedDateTime.zone)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.u63
    public String format(DateTimeFormatter dateTimeFormatter) {
        return super.format(dateTimeFormatter);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        if (!(f5nVar instanceof ChronoField)) {
            return super.get(f5nVar);
        }
        int i = b.a[((ChronoField) f5nVar).ordinal()];
        if (i != 1) {
            return i != 2 ? this.dateTime.get(f5nVar) : getOffset().getTotalSeconds();
        }
        throw new DateTimeException("Field too large for an int: " + f5nVar);
    }

    public int getDayOfMonth() {
        return this.dateTime.getDayOfMonth();
    }

    public DayOfWeek getDayOfWeek() {
        return this.dateTime.getDayOfWeek();
    }

    public int getDayOfYear() {
        return this.dateTime.getDayOfYear();
    }

    public int getHour() {
        return this.dateTime.getHour();
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.getFrom(this);
        }
        int i = b.a[((ChronoField) f5nVar).ordinal()];
        return i != 1 ? i != 2 ? this.dateTime.getLong(f5nVar) : getOffset().getTotalSeconds() : toEpochSecond();
    }

    public int getMinute() {
        return this.dateTime.getMinute();
    }

    public Month getMonth() {
        return this.dateTime.getMonth();
    }

    public int getMonthValue() {
        return this.dateTime.getMonthValue();
    }

    public int getNano() {
        return this.dateTime.getNano();
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZoneOffset getOffset() {
        return this.offset;
    }

    public int getSecond() {
        return this.dateTime.getSecond();
    }

    public int getYear() {
        return this.dateTime.getYear();
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZoneId getZone() {
        return this.zone;
    }

    @Override // com.oplus.aiunit.vision.u63
    public int hashCode() {
        return Integer.rotateLeft(this.zone.hashCode(), 3) ^ (this.dateTime.hashCode() ^ this.offset.hashCode());
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        if (f5nVar instanceof ChronoField) {
            return true;
        }
        return f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public ZonedDateTime minusDays(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusDays(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusDays(j2);
    }

    public ZonedDateTime minusHours(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusHours(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusHours(j2);
    }

    public ZonedDateTime minusMinutes(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusMinutes(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusMinutes(j2);
    }

    public ZonedDateTime minusMonths(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusMonths(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusMonths(j2);
    }

    public ZonedDateTime minusNanos(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusNanos(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusNanos(j2);
    }

    public ZonedDateTime minusSeconds(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusSeconds(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusSeconds(j2);
    }

    public ZonedDateTime minusWeeks(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusWeeks(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusWeeks(j2);
    }

    public ZonedDateTime minusYears(long j) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plusYears(Long.MAX_VALUE);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plusYears(j2);
    }

    public ZonedDateTime plusDays(long j) {
        return resolveLocal(this.dateTime.plusDays(j));
    }

    public ZonedDateTime plusHours(long j) {
        return resolveInstant(this.dateTime.plusHours(j));
    }

    public ZonedDateTime plusMinutes(long j) {
        return resolveInstant(this.dateTime.plusMinutes(j));
    }

    public ZonedDateTime plusMonths(long j) {
        return resolveLocal(this.dateTime.plusMonths(j));
    }

    public ZonedDateTime plusNanos(long j) {
        return resolveInstant(this.dateTime.plusNanos(j));
    }

    public ZonedDateTime plusSeconds(long j) {
        return resolveInstant(this.dateTime.plusSeconds(j));
    }

    public ZonedDateTime plusWeeks(long j) {
        return resolveLocal(this.dateTime.plusWeeks(j));
    }

    public ZonedDateTime plusYears(long j) {
        return resolveLocal(this.dateTime.plusYears(j));
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        return h5nVar == g5n.b() ? (R) toLocalDate() : (R) super.query(h5nVar);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? (f5nVar == ChronoField.INSTANT_SECONDS || f5nVar == ChronoField.OFFSET_SECONDS) ? f5nVar.range() : this.dateTime.range(f5nVar) : f5nVar.rangeRefinedBy(this);
    }

    @Override // com.oplus.aiunit.vision.u63
    public LocalTime toLocalTime() {
        return this.dateTime.toLocalTime();
    }

    public OffsetDateTime toOffsetDateTime() {
        return OffsetDateTime.of(this.dateTime, this.offset);
    }

    @Override // com.oplus.aiunit.vision.u63
    public String toString() {
        String str = this.dateTime.toString() + this.offset.toString();
        if (this.offset == this.zone) {
            return str;
        }
        return str + AbstractJsonLexerKt.BEGIN_LIST + this.zone.toString() + AbstractJsonLexerKt.END_LIST;
    }

    public ZonedDateTime truncatedTo(i5n i5nVar) {
        return resolveLocal(this.dateTime.truncatedTo(i5nVar));
    }

    @Override // com.oplus.aiunit.vision.a5n
    public long until(a5n a5nVar, i5n i5nVar) {
        ZonedDateTime zonedDateTimeFrom = from((b5n) a5nVar);
        if (!(i5nVar instanceof ChronoUnit)) {
            return i5nVar.between(this, zonedDateTimeFrom);
        }
        ZonedDateTime zonedDateTimeWithZoneSameInstant = zonedDateTimeFrom.withZoneSameInstant(this.zone);
        return i5nVar.isDateBased() ? this.dateTime.until(zonedDateTimeWithZoneSameInstant.dateTime, i5nVar) : toOffsetDateTime().until(zonedDateTimeWithZoneSameInstant.toOffsetDateTime(), i5nVar);
    }

    public ZonedDateTime withDayOfMonth(int i) {
        return resolveLocal(this.dateTime.withDayOfMonth(i));
    }

    public ZonedDateTime withDayOfYear(int i) {
        return resolveLocal(this.dateTime.withDayOfYear(i));
    }

    public ZonedDateTime withFixedOffsetZone() {
        if (this.zone.equals(this.offset)) {
            return this;
        }
        LocalDateTime localDateTime = this.dateTime;
        ZoneOffset zoneOffset = this.offset;
        return new ZonedDateTime(localDateTime, zoneOffset, zoneOffset);
    }

    public ZonedDateTime withHour(int i) {
        return resolveLocal(this.dateTime.withHour(i));
    }

    public ZonedDateTime withMinute(int i) {
        return resolveLocal(this.dateTime.withMinute(i));
    }

    public ZonedDateTime withMonth(int i) {
        return resolveLocal(this.dateTime.withMonth(i));
    }

    public ZonedDateTime withNano(int i) {
        return resolveLocal(this.dateTime.withNano(i));
    }

    public ZonedDateTime withSecond(int i) {
        return resolveLocal(this.dateTime.withSecond(i));
    }

    public ZonedDateTime withYear(int i) {
        return resolveLocal(this.dateTime.withYear(i));
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        this.dateTime.writeExternal(dataOutput);
        this.offset.writeExternal(dataOutput);
        this.zone.write(dataOutput);
    }

    public static ZonedDateTime now(ZoneId zoneId) {
        return now(Clock.system(zoneId));
    }

    public static ZonedDateTime of(LocalDateTime localDateTime, ZoneId zoneId) {
        return ofLocal(localDateTime, zoneId, null);
    }

    public static ZonedDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        oha.i(dateTimeFormatter, "formatter");
        return (ZonedDateTime) dateTimeFormatter.l(charSequence, FROM);
    }

    public boolean isSupported(i5n i5nVar) {
        return i5nVar instanceof ChronoUnit ? i5nVar.isDateBased() || i5nVar.isTimeBased() : i5nVar != null && i5nVar.isSupportedBy(this);
    }

    @Override // com.oplus.aiunit.vision.u63
    public LocalDate toLocalDate() {
        return this.dateTime.toLocalDate();
    }

    @Override // com.oplus.aiunit.vision.u63
    public LocalDateTime toLocalDateTime() {
        return this.dateTime;
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZonedDateTime withEarlierOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(this.dateTime);
        if (transition != null && transition.isOverlap()) {
            ZoneOffset offsetBefore = transition.getOffsetBefore();
            if (!offsetBefore.equals(this.offset)) {
                return new ZonedDateTime(this.dateTime, offsetBefore, this.zone);
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZonedDateTime withLaterOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(toLocalDateTime());
        if (transition != null) {
            ZoneOffset offsetAfter = transition.getOffsetAfter();
            if (!offsetAfter.equals(this.offset)) {
                return new ZonedDateTime(this.dateTime, offsetAfter, this.zone);
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZonedDateTime withZoneSameInstant(ZoneId zoneId) {
        oha.i(zoneId, "zone");
        return this.zone.equals(zoneId) ? this : create(this.dateTime.toEpochSecond(this.offset), this.dateTime.getNano(), zoneId);
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZonedDateTime withZoneSameLocal(ZoneId zoneId) {
        oha.i(zoneId, "zone");
        return this.zone.equals(zoneId) ? this : ofLocal(this.dateTime, zoneId, this.offset);
    }

    public static ZonedDateTime now(Clock clock) {
        oha.i(clock, "clock");
        return ofInstant(clock.instant(), clock.getZone());
    }

    public static ZonedDateTime of(int i, int i2, int i3, int i4, int i5, int i6, int i7, ZoneId zoneId) {
        return ofLocal(LocalDateTime.of(i, i2, i3, i4, i5, i6, i7), zoneId, null);
    }

    public static ZonedDateTime ofInstant(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneId zoneId) {
        oha.i(localDateTime, "localDateTime");
        oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        oha.i(zoneId, "zone");
        return create(localDateTime.toEpochSecond(zoneOffset), localDateTime.getNano(), zoneId);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.md5
    public ZonedDateTime minus(e5n e5nVar) {
        return (ZonedDateTime) e5nVar.subtractFrom(this);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.md5
    public ZonedDateTime plus(e5n e5nVar) {
        return (ZonedDateTime) e5nVar.addTo(this);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public ZonedDateTime with(c5n c5nVar) {
        if (c5nVar instanceof LocalDate) {
            return resolveLocal(LocalDateTime.of((LocalDate) c5nVar, this.dateTime.toLocalTime()));
        }
        if (c5nVar instanceof LocalTime) {
            return resolveLocal(LocalDateTime.of(this.dateTime.toLocalDate(), (LocalTime) c5nVar));
        }
        if (c5nVar instanceof LocalDateTime) {
            return resolveLocal((LocalDateTime) c5nVar);
        }
        if (c5nVar instanceof Instant) {
            Instant instant = (Instant) c5nVar;
            return create(instant.getEpochSecond(), instant.getNano(), this.zone);
        }
        if (c5nVar instanceof ZoneOffset) {
            return resolveOffset((ZoneOffset) c5nVar);
        }
        return (ZonedDateTime) c5nVar.adjustInto(this);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public ZonedDateTime minus(long j, i5n i5nVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = plus(Long.MAX_VALUE, i5nVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.plus(j2, i5nVar);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.a5n
    public ZonedDateTime plus(long j, i5n i5nVar) {
        if (i5nVar instanceof ChronoUnit) {
            if (i5nVar.isDateBased()) {
                return resolveLocal(this.dateTime.plus(j, i5nVar));
            }
            return resolveInstant(this.dateTime.plus(j, i5nVar));
        }
        return (ZonedDateTime) i5nVar.addTo(this, j);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.a5n
    public ZonedDateTime with(f5n f5nVar, long j) {
        if (f5nVar instanceof ChronoField) {
            ChronoField chronoField = (ChronoField) f5nVar;
            int i = b.a[chronoField.ordinal()];
            if (i == 1) {
                return create(j, getNano(), this.zone);
            }
            if (i != 2) {
                return resolveLocal(this.dateTime.with(f5nVar, j));
            }
            return resolveOffset(ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j)));
        }
        return (ZonedDateTime) f5nVar.adjustInto(this, j);
    }
}
