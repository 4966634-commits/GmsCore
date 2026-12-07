package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes3.dex */
public final class lsr extends tqr<Long> {
    public lsr(dtr dtrVar, String str, Long l, boolean z) {
        super(dtrVar, str, l);
    }

    @Override // com.oplus.aiunit.vision.tqr
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final Long h(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        Log.e("PhenotypeFlag", "Invalid long value for " + super.k() + ": " + String.valueOf(obj));
        return null;
    }
}
