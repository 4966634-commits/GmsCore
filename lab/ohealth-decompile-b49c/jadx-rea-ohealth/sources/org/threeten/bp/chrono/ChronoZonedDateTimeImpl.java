package org.threeten.bp.chrono;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.b5n;
import com.oplus.aiunit.vision.c5n;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.q63;
import com.oplus.aiunit.vision.u63;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDateTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.a;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.zone.ZoneOffsetTransition;
import org.threeten.bp.zone.ZoneRules;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class ChronoZonedDateTimeImpl<D extends org.threeten.bp.chrono.a> extends u63<D> implements Serializable {
    private static final long serialVersionUID = -5261813987200935591L;
    private final ChronoLocalDateTimeImpl<D> dateTime;
    private final ZoneOffset offset;
    private final ZoneId zone;

    public static /* synthetic */ class a {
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

    private ChronoZonedDateTimeImpl(ChronoLocalDateTimeImpl<D> chronoLocalDateTimeImpl, ZoneOffset zoneOffset, ZoneId zoneId) {
        this.dateTime = (ChronoLocalDateTimeImpl) oha.i(chronoLocalDateTimeImpl, "dateTime");
        this.offset = (ZoneOffset) oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        this.zone = (ZoneId) oha.i(zoneId, "zone");
    }

    private ChronoZonedDateTimeImpl<D> create(Instant instant, ZoneId zoneId) {
        return ofInstant(toLocalDate().getChronology(), instant, zoneId);
    }

    public static <R extends org.threeten.bp.chrono.a> u63<R> ofBest(ChronoLocalDateTimeImpl<R> chronoLocalDateTimeImpl, ZoneId zoneId, ZoneOffset zoneOffset) {
        oha.i(chronoLocalDateTimeImpl, "localDateTime");
        oha.i(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ChronoZonedDateTimeImpl(chronoLocalDateTimeImpl, (ZoneOffset) zoneId, zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        LocalDateTime localDateTimeFrom = LocalDateTime.from((b5n) chronoLocalDateTimeImpl);
        List<ZoneOffset> validOffsets = rules.getValidOffsets(localDateTimeFrom);
        if (validOffsets.size() == 1) {
            zoneOffset = validOffsets.get(0);
        } else if (validOffsets.size() == 0) {
            ZoneOffsetTransition transition = rules.getTransition(localDateTimeFrom);
            chronoLocalDateTimeImpl = chronoLocalDateTimeImpl.plusSeconds(transition.getDuration().getSeconds());
            zoneOffset = transition.getOffsetAfter();
        } else if (zoneOffset == null || !validOffsets.contains(zoneOffset)) {
            zoneOffset = validOffsets.get(0);
        }
        oha.i(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        return new ChronoZonedDateTimeImpl(chronoLocalDateTimeImpl, zoneOffset, zoneId);
    }

    public static <R extends org.threeten.bp.chrono.a> ChronoZonedDateTimeImpl<R> ofInstant(b bVar, Instant instant, ZoneId zoneId) {
        ZoneOffset offset = zoneId.getRules().getOffset(instant);
        oha.i(offset, TypedValues.CycleType.S_WAVE_OFFSET);
        return new ChronoZonedDateTimeImpl<>((ChronoLocalDateTimeImpl) bVar.localDateTime(LocalDateTime.ofEpochSecond(instant.getEpochSecond(), instant.getNano(), offset)), offset, zoneId);
    }

    public static u63<?> readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        q63 q63Var = (q63) objectInput.readObject();
        ZoneOffset zoneOffset = (ZoneOffset) objectInput.readObject();
        return q63Var.atZone(zoneOffset).withZoneSameLocal((ZoneId) objectInput.readObject());
    }

    private Object readResolve() throws ObjectStreamException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new Ser((byte) 13, this);
    }

    @Override // com.oplus.aiunit.vision.u63
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u63) && compareTo((u63<?>) obj) == 0;
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZoneOffset getOffset() {
        return this.offset;
    }

    @Override // com.oplus.aiunit.vision.u63
    public ZoneId getZone() {
        return this.zone;
    }

    @Override // com.oplus.aiunit.vision.u63
    public int hashCode() {
        return Integer.rotateLeft(getZone().hashCode(), 3) ^ (toLocalDateTime().hashCode() ^ getOffset().hashCode());
    }

    public boolean isSupported(i5n i5nVar) {
        return i5nVar instanceof ChronoUnit ? i5nVar.isDateBased() || i5nVar.isTimeBased() : i5nVar != null && i5nVar.isSupportedBy(this);
    }

    @Override // com.oplus.aiunit.vision.u63
    public q63<D> toLocalDateTime() {
        return this.dateTime;
    }

    @Override // com.oplus.aiunit.vision.u63
    public String toString() {
        String str = toLocalDateTime().toString() + getOffset().toString();
        if (getOffset() == getZone()) {
            return str;
        }
        return str + AbstractJsonLexerKt.BEGIN_LIST + getZone().toString() + AbstractJsonLexerKt.END_LIST;
    }

    @Override // com.oplus.aiunit.vision.a5n
    public long until(a5n a5nVar, i5n i5nVar) {
        u63<?> u63VarZonedDateTime = toLocalDate().getChronology().zonedDateTime(a5nVar);
        if (!(i5nVar instanceof ChronoUnit)) {
            return i5nVar.between(this, u63VarZonedDateTime);
        }
        return this.dateTime.until(u63VarZonedDateTime.withZoneSameInstant(this.offset).toLocalDateTime(), i5nVar);
    }

    @Override // com.oplus.aiunit.vision.u63
    public u63<D> withEarlierOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(LocalDateTime.from((b5n) this));
        if (transition != null && transition.isOverlap()) {
            ZoneOffset offsetBefore = transition.getOffsetBefore();
            if (!offsetBefore.equals(this.offset)) {
                return new ChronoZonedDateTimeImpl(this.dateTime, offsetBefore, this.zone);
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.u63
    public u63<D> withLaterOffsetAtOverlap() {
        ZoneOffsetTransition transition = getZone().getRules().getTransition(LocalDateTime.from((b5n) this));
        if (transition != null) {
            ZoneOffset offsetAfter = transition.getOffsetAfter();
            if (!offsetAfter.equals(getOffset())) {
                return new ChronoZonedDateTimeImpl(this.dateTime, offsetAfter, this.zone);
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.u63
    public u63<D> withZoneSameInstant(ZoneId zoneId) {
        oha.i(zoneId, "zone");
        return this.zone.equals(zoneId) ? this : create(this.dateTime.toInstant(this.offset), zoneId);
    }

    @Override // com.oplus.aiunit.vision.u63
    public u63<D> withZoneSameLocal(ZoneId zoneId) {
        return ofBest(this.dateTime, zoneId, this.offset);
    }

    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.dateTime);
        objectOutput.writeObject(this.offset);
        objectOutput.writeObject(this.zone);
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.a5n
    public u63<D> plus(long j, i5n i5nVar) {
        return i5nVar instanceof ChronoUnit ? with((c5n) this.dateTime.plus(j, i5nVar)) : toLocalDate().getChronology().ensureChronoZonedDateTime(i5nVar.addTo(this, j));
    }

    @Override // com.oplus.aiunit.vision.u63, com.oplus.aiunit.vision.a5n
    public u63<D> with(f5n f5nVar, long j) {
        if (!(f5nVar instanceof ChronoField)) {
            return toLocalDate().getChronology().ensureChronoZonedDateTime(f5nVar.adjustInto(this, j));
        }
        ChronoField chronoField = (ChronoField) f5nVar;
        int i = a.a[chronoField.ordinal()];
        if (i == 1) {
            return plus(j - toEpochSecond(), (i5n) ChronoUnit.SECONDS);
        }
        if (i != 2) {
            return ofBest(this.dateTime.with(f5nVar, j), this.zone, this.offset);
        }
        return create(this.dateTime.toInstant(ZoneOffset.ofTotalSeconds(chronoField.checkValidIntValue(j))), this.zone);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        if (f5nVar instanceof ChronoField) {
            return true;
        }
        return f5nVar != null && f5nVar.isSupportedBy(this);
    }
}
