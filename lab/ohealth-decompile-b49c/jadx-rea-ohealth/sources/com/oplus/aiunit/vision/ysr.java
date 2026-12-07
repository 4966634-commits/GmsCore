package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes3.dex */
public final class ysr extends tqr<Boolean> {
    public ysr(dtr dtrVar, String str, Boolean bool, boolean z) {
        super(dtrVar, str, bool);
    }

    @Override // com.oplus.aiunit.vision.tqr
    public final /* synthetic */ Boolean h(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (dkr.c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (dkr.d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.k() + ": " + String.valueOf(obj));
        return null;
    }
}
