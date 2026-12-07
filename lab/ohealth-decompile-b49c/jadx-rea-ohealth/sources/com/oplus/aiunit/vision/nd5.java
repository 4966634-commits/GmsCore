package com.oplus.aiunit.vision;

import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.ValueRange;

/* loaded from: classes6.dex */
public abstract class nd5 implements b5n {
    @Override // com.oplus.aiunit.vision.b5n
    public int get(f5n f5nVar) {
        return range(f5nVar).checkValidIntValue(getLong(f5nVar), f5nVar);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public <R> R query(h5n<R> h5nVar) {
        if (h5nVar == g5n.g() || h5nVar == g5n.a() || h5nVar == g5n.e()) {
            return null;
        }
        return h5nVar.a(this);
    }

    @Override // com.oplus.aiunit.vision.b5n
    public ValueRange range(f5n f5nVar) {
        if (!(f5nVar instanceof ChronoField)) {
            return f5nVar.rangeRefinedBy(this);
        }
        if (isSupported(f5nVar)) {
            return f5nVar.range();
        }
        throw new UnsupportedTemporalTypeException("Unsupported field: " + f5nVar);
    }
}
