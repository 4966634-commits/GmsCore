package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;

/* loaded from: classes3.dex */
public final class tus {
    public Long a;
    public zzrb b;
    public Boolean c;
    public Boolean d;
    public Boolean e;

    public final tus a(Boolean bool) {
        this.d = bool;
        return this;
    }

    public final tus b(Boolean bool) {
        this.e = bool;
        return this;
    }

    public final tus c(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final tus d(zzrb zzrbVar) {
        this.b = zzrbVar;
        return this;
    }

    public final tus e(Boolean bool) {
        this.c = bool;
        return this;
    }

    public final vus f() {
        return new vus(this, null);
    }
}
