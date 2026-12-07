package com.oplus.aiunit.vision;

import java.util.Locale;
import org.threeten.bp.format.DateTimeFormatterBuilder;
import org.threeten.bp.format.TextStyle;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;

/* loaded from: classes6.dex */
public abstract class ld5 extends nd5 implements ez6 {
    @Override // com.oplus.aiunit.vision.c5n
    public a5n adjustInto(a5n a5nVar) {
        return a5nVar.with(ChronoField.ERA, getValue());
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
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

    @Override // com.oplus.aiunit.vision.b5n
    public boolean isSupported(f5n f5nVar) {
        return f5nVar instanceof ChronoField ? f5nVar == ChronoField.ERA : f5nVar != null && f5nVar.isSupportedBy(this);
    }

    @Override // com.oplus.aiunit.vision.nd5, com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.e()) {
            return (R) ChronoUnit.ERAS;
        }
        if (h5nVar == g5n.a() || h5nVar == g5n.f() || h5nVar == g5n.g() || h5nVar == g5n.d() || h5nVar == g5n.b() || h5nVar == g5n.c()) {
            return null;
        }
        return h5nVar.a(this);
    }
}
