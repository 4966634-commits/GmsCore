package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjsw implements zzjss {
    private static final Object zza = new Object();
    private volatile zzjss zzb;
    private volatile Object zzc = zza;

    private zzjsw(zzjss zzjssVar) {
        this.zzb = zzjssVar;
    }

    public static zzjss zza(zzjss zzjssVar) {
        return ((zzjssVar instanceof zzjsw) || (zzjssVar instanceof zzjsl)) ? zzjssVar : new zzjsw(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzjss zzjssVar = this.zzb;
        if (zzjssVar == null) {
            return this.zzc;
        }
        Object objZzb = zzjssVar.zzb();
        this.zzc = objZzb;
        this.zzb = null;
        return objZzb;
    }
}
