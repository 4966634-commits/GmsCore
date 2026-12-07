package org.threeten.bp.chrono;

import com.oplus.aiunit.vision.a5n;
import com.oplus.aiunit.vision.ez6;
import com.oplus.aiunit.vision.f5n;
import com.oplus.aiunit.vision.g5n;
import com.oplus.aiunit.vision.h5n;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Locale;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.format.TextStyle;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public enum HijrahEra implements ez6 {
    BEFORE_AH,
    AH;

    public static HijrahEra of(int i) {
        if (i == 0) {
            return BEFORE_AH;
        }
        if (i == 1) {
            return AH;
        }
        throw new DateTimeException("HijrahEra not valid");
    }

    public static HijrahEra readExternal(DataInput dataInput) throws IOException {
        return of(dataInput.readByte());
    }

    private Object writeReplace() {
        return new Ser((byte) 4, this);
    }

    @Override // com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        return a5nVar.with(ChronoField.ERA, getValue());
    }

    @Override // com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return f5nVar == ChronoField.ERA ? getValue() : range(f5nVar).checkValidIntValue(getLong(f5nVar), f5nVar);
    }

    public String getDisplayName(TextStyle textStyle, Locale locale) {
        return new DateTimeFormatterBuilder().k(ChronoField.ERA, textStyle).w(locale).d(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public long getLong(f5n f5nVar) {
        if (f5nVar == ChronoField.ERA) {
            return getValue();
        }
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.getFrom(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }

    @Override // com.oplus.aiunit.vision.ez6
    public int getValue() {
        return ordinal();
    }

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar == ChronoField.ERA : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    public int prolepticYear(int i) {
        return this == AH ? i : 1 - i;
    }

    @Override // com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.ERAS;
        }
        if (h5nVar == g5n.a() || h5nVar == g5n.f() || h5nVar == g5n.g() || h5nVar == g5n.d() || h5nVar == g5n.b() || h5nVar == g5n.c()) {
            return null;
        }
        return h5nVar.a(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        if (f5nVar == ChronoField.ERA) {
            return ValueRange.of(1L, 1L);
        }
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.rangeRefinedBy(this);
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }

    public void writeExternal(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(getValue());
    }
}
