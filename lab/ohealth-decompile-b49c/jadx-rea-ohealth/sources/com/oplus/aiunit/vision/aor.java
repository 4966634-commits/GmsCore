package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzin;
import com.google.android.gms.measurement.internal.zziq;

/* loaded from: classes3.dex */
public final class aor {
    public final zziq a;

    public aor(zziq zziqVar) {
        this.a = zziqVar;
    }

    public static aor b(String str) {
        return new aor((TextUtils.isEmpty(str) || str.length() > 1) ? zziq.UNINITIALIZED : zzin.g(str.charAt(0)));
    }

    public final zziq a() {
        return this.a;
    }

    public final String c() {
        return String.valueOf(zzin.a(this.a));
    }
}
