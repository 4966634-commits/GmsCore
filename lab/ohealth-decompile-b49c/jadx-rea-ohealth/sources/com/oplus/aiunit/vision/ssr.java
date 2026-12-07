package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes3.dex */
public final class ssr extends tqr<Double> {
    public ssr(dtr dtrVar, String str, Double d, boolean z) {
        super(dtrVar, str, d);
    }

    @Override // com.oplus.aiunit.vision.tqr
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final Double h(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        Log.e("PhenotypeFlag", "Invalid double value for " + super.k() + ": " + String.valueOf(obj));
        return null;
    }
}
