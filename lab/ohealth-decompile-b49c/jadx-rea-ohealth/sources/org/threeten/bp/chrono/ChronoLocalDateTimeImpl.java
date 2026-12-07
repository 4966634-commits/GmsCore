package org.threeten.bp.chrono;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.q63;
import com.oplus.aiunit.vision.u63;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.chrono.a;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.ValueRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class ChronoLocalDateTimeImpl<D extends org.threeten.bp.chrono.a> extends q63<D> implements a5n, c5n, Serializable {
    private static final int HOURS_PER_DAY = 24;
    private static final long MICROS_PER_DAY = 86400000000L;
    private static final long MILLIS_PER_DAY = 86400000;
    private static final int MINUTES_PER_DAY = 1440;
    private static final int MINUTES_PER_HOUR = 60;
    private static final long NANOS_PER_DAY = 86400000000000L;
    private static final long NANOS_PER_HOUR = 3600000000000L;
    private static final long NANOS_PER_MINUTE = 60000000000L;
    private static final long NANOS_PER_SECOND = 1000000000;
    private static final int SECONDS_PER_DAY = 86400;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final long serialVersionUID = 4556003607393004514L;
    private final D date;
    private final LocalTime time;

    public static /* synthetic */ class a {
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

    private ChronoLocalDateTimeImpl(D d, LocalTime localTime) {
        oha.i(d, "date");
        oha.i(localTime, "time");
        this.date = d;
        this.time = localTime;
    }

    public static <R extends org.threeten.bp.chrono.a> ChronoLocalDateTimeImpl<R> of(R r, LocalTime localTime) {
        return new ChronoLocalDateTimeImpl<>(r, localTime);
    }

    private ChronoLocalDateTimeImpl<D> plusDays(long j) {
        return with(this.date.plus(j, ChronoUnit.DAYS), this.time);
    }

    private ChronoLocalDateTimeImpl<D> plusHours(long j) {
        return plusWithOverflow(this.date, j, 0L, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> plusMinutes(long j) {
        return plusWithOverflow(this.date, 0L, j, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> plusNanos(long j) {
        return plusWithOverflow(this.date, 0L, 0L, 0L, j);
    }

    private ChronoLocalDateTimeImpl<D> plusWithOverflow(D d, long j, long j2, long j3, long j4) {
        if ((j | j2 | j3 | j4) == 0) {
            return with(d, this.time);
        }
        long j5 = (j4 / NANOS_PER_DAY) + (j3 / 86400) + (j2 / 1440) + (j / 24);
        long j6 = (j4 % NANOS_PER_DAY) + ((j3 % 86400) * 1000000000) + ((j2 % 1440) * NANOS_PER_MINUTE) + ((j % 24) * NANOS_PER_HOUR);
        long nanoOfDay = this.time.toNanoOfDay();
        long j7 = j6 + nanoOfDay;
        long jE = j5 + oha.e(j7, NANOS_PER_DAY);
        long jH = oha.h(j7, NANOS_PER_DAY);
        return with(d.plus(jE, ChronoUnit.DAYS), jH == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jH));
    }

    public static q63<?> readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return ((org.threeten.bp.chrono.a) objectInput.readObject()).atTime((LocalTime) objectInput.readObject());
    }

    private Object writeReplace() {
        return new Ser((byte) 12, this);
    }

    @Override // com.oplus.aiunit.vision.q63
    public u63<D> atZone(ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofBest(this, zoneId, null);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() ? this.time.get(f5nVar) : this.date.get(f5nVar) : range(f5nVar).checkValidIntValue(getLong(f5nVar), f5nVar);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() ? this.time.getLong(f5nVar) : this.date.getLong(f5nVar) : f5nVar.getFrom(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isDateBased() || f5nVar.isTimeBased() : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public ChronoLocalDateTimeImpl<D> plusSeconds(long j) {
        return plusWithOverflow(this.date, 0L, 0L, j, 0L);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar.isTimeBased() ? this.time.range(f5nVar) : this.date.range(f5nVar) : f5nVar.rangeRefinedBy(this);
    }

    @Override // com.oplus.aiunit.vision.q63
    public D toLocalDate() {
        return this.date;
    }

    @Override // com.oplus.aiunit.vision.q63
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // com.oplus.aiunit.vision.a5n
    public long until(a5n a5nVar, i5n i5nVar) {
        q63<?> q63VarLocalDateTime = toLocalDate().getChronology().localDateTime(a5nVar);
        if (!(i5nVar instanceof ChronoUnit)) {
            return i5nVar.between(this, q63VarLocalDateTime);
        }
        ChronoUnit chronoUnit = (ChronoUnit) i5nVar;
        if (!chronoUnit.isTimeBased()) {
            org.threeten.bp.chrono.a localDate = q63VarLocalDateTime.toLocalDate();
            if (q63VarLocalDateTime.toLocalTime().isBefore(this.time)) {
                localDate = localDate.minus(1L, (i5n) ChronoUnit.DAYS);
            }
            return this.date.until(localDate, i5nVar);
        }
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        long jN = q63VarLocalDateTime.getLong(chronoField) - this.date.getLong(chronoField);
        switch (a.a[chronoUnit.ordinal()]) {
            case 1:
                jN = oha.n(jN, NANOS_PER_DAY);
                break;
            case 2:
                jN = oha.n(jN, MICROS_PER_DAY);
                break;
            case 3:
                jN = oha.n(jN, MILLIS_PER_DAY);
                break;
            case 4:
                jN = oha.m(jN, SECONDS_PER_DAY);
                break;
            case 5:
                jN = oha.m(jN, MINUTES_PER_DAY);
                break;
            case 6:
                jN = oha.m(jN, 24);
                break;
            case 7:
                jN = oha.m(jN, 2);
                break;
        }
        return oha.k(jN, this.time.until(q63VarLocalDateTime.toLocalTime(), i5nVar));
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.date);
        objectOutput.writeObject(this.time);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.a5n
    public ChronoLocalDateTimeImpl<D> plus(long j, i5n i5nVar) {
        if (i5nVar instanceof ChronoUnit) {
            switch (a.a[((ChronoUnit) i5nVar).ordinal()]) {
                case 1:
                    return plusNanos(j);
                case 2:
                    return plusDays(j / MICROS_PER_DAY).plusNanos((j % MICROS_PER_DAY) * 1000);
                case 3:
                    return plusDays(j / MILLIS_PER_DAY).plusNanos((j % MILLIS_PER_DAY) * 1000000);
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
        return this.date.getChronology().ensureChronoLocalDateTime(i5nVar.addTo(this, j));
    }

    public boolean isSupported(i5n i5nVar) {
        return i5nVar instanceof ChronoUnit ? i5nVar.isDateBased() || i5nVar.isTimeBased() : i5nVar != null && i5nVar.isSupportedBy(this);
    }

    private ChronoLocalDateTimeImpl<D> with(a5n a5nVar, LocalTime localTime) {
        D d = this.date;
        return (d == a5nVar && this.time == localTime) ? this : new ChronoLocalDateTimeImpl<>(d.getChronology().ensureChronoLocalDate(a5nVar), localTime);
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.md5, com.oplus.aiunit.vision.a5n
    public ChronoLocalDateTimeImpl<D> with(c5n c5nVar) {
        if (c5nVar instanceof org.threeten.bp.chrono.a) {
            return with((org.threeten.bp.chrono.a) c5nVar, this.time);
        }
        if (c5nVar instanceof LocalTime) {
            return with(this.date, (LocalTime) c5nVar);
        }
        if (c5nVar instanceof ChronoLocalDateTimeImpl) {
            return this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) c5nVar);
        }
        return this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) c5nVar.adjustInto(this));
    }

    @Override // com.oplus.aiunit.vision.q63, com.oplus.aiunit.vision.a5n
    public ChronoLocalDateTimeImpl<D> with(f5n f5nVar, long j) {
        if (f5nVar instanceof ChronoField) {
            if (f5nVar.isTimeBased()) {
                return with(this.date, this.time.with(f5nVar, j));
            }
            return with(this.date.with(f5nVar, j), this.time);
        }
        return this.date.getChronology().ensureChronoLocalDateTime(f5nVar.adjustInto(this, j));
    }
}
