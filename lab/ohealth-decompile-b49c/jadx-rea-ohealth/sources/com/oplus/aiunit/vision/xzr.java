package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_common.zzii;
import com.google.android.gms.internal.mlkit_vision_common.zzio;

/* loaded from: classes3.dex */
public final class xzr {
    public Long a;
    public zzio b;
    public zzii c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Integer g;

    public final xzr b(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final xzr c(Integer num) {
        this.d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final xzr d(zzii zziiVar) {
        this.c = zziiVar;
        return this;
    }

    public final xzr e(Integer num) {
        this.f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final xzr f(zzio zzioVar) {
        this.b = zzioVar;
        return this;
    }

    public final xzr g(Integer num) {
        this.e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final xzr h(Integer num) {
        this.g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final h0s j() {
        return new h0s(this, null);
    }
}
