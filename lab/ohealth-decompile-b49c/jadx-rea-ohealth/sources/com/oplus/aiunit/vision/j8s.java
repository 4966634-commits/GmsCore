package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class j8s implements jes {
    public static final nas b = new z8s();
    public final nas a;

    public j8s() {
        this(new h9s(w3s.a(), b));
    }

    @Override // com.oplus.aiunit.vision.jes
    public final <T> yds<T> zza(Class<T> cls) {
        fes.o(cls);
        x9s x9sVarZza = this.a.zza(cls);
        if (x9sVarZza.zzc()) {
            return com.google.android.gms.internal.measurement.x1.e(fes.f(), s2s.a(), x9sVarZza.zza());
        }
        return com.google.android.gms.internal.measurement.v1.i(cls, x9sVarZza, pcs.a(), z7s.a(), fes.f(), v8s.a[x9sVarZza.zzb().ordinal()] != 1 ? s2s.a() : null, fas.a());
    }

    public j8s(nas nasVar) {
        this.a = (nas) p4s.f(nasVar, "messageInfoFactory");
    }
}
