package org.threeten.bp.chrono;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.e5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.i5n;
import com.oplus.aiunit.vision.oha;
import com.oplus.aiunit.vision.r63;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;

/* loaded from: classes6.dex */
final class ChronoPeriodImpl extends r63 implements Serializable {
    private static final long serialVersionUID = 275618735781L;
    private final b chronology;
    private final int days;
    private final int months;
    private final int years;

    public ChronoPeriodImpl(b bVar, int i, int i2, int i3) {
        this.chronology = bVar;
        this.years = i;
        this.months = i2;
        this.days = i3;
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public a5n addTo(a5n a5nVar) {
        oha.i(a5nVar, "temporal");
        b bVar = (b) a5nVar.query(g5n.a());
        if (bVar != null && !this.chronology.equals(bVar)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + bVar.getId());
        }
        int i = this.years;
        if (i != 0) {
            a5nVar = a5nVar.plus(i, ChronoUnit.YEARS);
        }
        int i2 = this.months;
        if (i2 != 0) {
            a5nVar = a5nVar.plus(i2, ChronoUnit.MONTHS);
        }
        int i3 = this.days;
        return i3 != 0 ? a5nVar.plus(i3, ChronoUnit.DAYS) : a5nVar;
    }

    @Override // com.oplus.aiunit.vision.r63
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) obj;
            if (this.years == chronoPeriodImpl.years && this.months == chronoPeriodImpl.months && this.days == chronoPeriodImpl.days && this.chronology.equals(chronoPeriodImpl.chronology)) {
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
        return this.chronology;
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public List<i5n> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    @Override // com.oplus.aiunit.vision.r63
    public int hashCode() {
        return this.chronology.hashCode() + Integer.rotateLeft(this.years, 16) + Integer.rotateLeft(this.months, 8) + this.days;
    }

    @Override // com.oplus.aiunit.vision.r63
    public r63 minus(e5n e5nVar) {
        if (e5nVar instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) e5nVar;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, oha.o(this.years, chronoPeriodImpl.years), oha.o(this.months, chronoPeriodImpl.months), oha.o(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to subtract amount: " + e5nVar);
    }

    @Override // com.oplus.aiunit.vision.r63
    public r63 multipliedBy(int i) {
        return new ChronoPeriodImpl(this.chronology, oha.l(this.years, i), oha.l(this.months, i), oha.l(this.days, i));
    }

    @Override // com.oplus.aiunit.vision.r63
    public r63 normalized() {
        b bVar = this.chronology;
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        if (!bVar.range(chronoField).isFixed()) {
            return this;
        }
        long maximum = (this.chronology.range(chronoField).getMaximum() - this.chronology.range(chronoField).getMinimum()) + 1;
        long j = (this.years * maximum) + this.months;
        return new ChronoPeriodImpl(this.chronology, oha.q(j / maximum), oha.q(j % maximum), this.days);
    }

    @Override // com.oplus.aiunit.vision.r63
    public r63 plus(e5n e5nVar) {
        if (e5nVar instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) e5nVar;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, oha.j(this.years, chronoPeriodImpl.years), oha.j(this.months, chronoPeriodImpl.months), oha.j(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to add amount: " + e5nVar);
    }

    @Override // com.oplus.aiunit.vision.r63, com.oplus.aiunit.vision.e5n
    public a5n subtractFrom(a5n a5nVar) {
        oha.i(a5nVar, "temporal");
        b bVar = (b) a5nVar.query(g5n.a());
        if (bVar != null && !this.chronology.equals(bVar)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + bVar.getId());
        }
        int i = this.years;
        if (i != 0) {
            a5nVar = a5nVar.minus(i, ChronoUnit.YEARS);
        }
        int i2 = this.months;
        if (i2 != 0) {
            a5nVar = a5nVar.minus(i2, ChronoUnit.MONTHS);
        }
        int i3 = this.days;
        return i3 != 0 ? a5nVar.minus(i3, ChronoUnit.DAYS) : a5nVar;
    }

    @Override // com.oplus.aiunit.vision.r63
    public String toString() {
        if (isZero()) {
            return this.chronology + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.chronology);
        sb.append(' ');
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
}
