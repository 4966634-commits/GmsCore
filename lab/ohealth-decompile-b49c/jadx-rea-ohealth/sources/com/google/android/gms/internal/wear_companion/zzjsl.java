package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjsl implements zzjsg, zzjss {
    private static final Object zza = new Object();
    private volatile zzjss zzb;
    private volatile Object zzc = zza;

    private zzjsl(zzjss zzjssVar) {
        this.zzb = zzjssVar;
    }

    public static zzjss zza(zzjss zzjssVar) {
        zzjssVar.getClass();
        return zzjssVar instanceof zzjsl ? zzjssVar : new zzjsl(zzjssVar);
    }

    public static zzjsg zzc(zzjss zzjssVar) {
        zzjssVar.getClass();
        return new zzjsl(zzjssVar);
    }

    private final synchronized Object zzd() {
        try {
            Object obj = this.zzc;
            Object obj2 = zza;
            if (obj != obj2) {
                return obj;
            }
            Object objZzb = this.zzb.zzb();
            Object obj3 = this.zzc;
            if (obj3 != obj2 && obj3 != objZzb) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZzb + ". This is likely due to a circular dependency.");
            }
            this.zzc = objZzb;
            this.zzb = null;
            return objZzb;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjsg, com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final Object zzb() {
        Object obj = this.zzc;
        return obj == zza ? zzd() : obj;
    }
}
