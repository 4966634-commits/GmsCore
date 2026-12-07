package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class hus {
    public Long a;
    public Long b;
    public Long c;
    public Long d;
    public Long e;
    public Long f;

    public final hus a(Long l) {
        this.c = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hus b(Long l) {
        this.d = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hus c(Long l) {
        this.a = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hus d(Long l) {
        this.e = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hus e(Long l) {
        this.b = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final hus f(Long l) {
        this.f = Long.valueOf(l.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final jus g() {
        return new jus(this, null);
    }
}
