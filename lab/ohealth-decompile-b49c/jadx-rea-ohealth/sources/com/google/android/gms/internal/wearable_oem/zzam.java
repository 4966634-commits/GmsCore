package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzam implements zzak {
    private static final zzak zzb = zzal.zza;
    private final zzao zza = new zzao();
    private volatile zzak zzc;
    private Object zzd;

    public zzam(zzak zzakVar) {
        this.zzc = zzakVar;
    }

    public final String toString() {
        Object string = this.zzc;
        if (string == zzb) {
            String strValueOf = String.valueOf(this.zzd);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzak
    public final Object zza() {
        zzak zzakVar = this.zzc;
        zzak zzakVar2 = zzb;
        if (zzakVar != zzakVar2) {
            synchronized (this.zza) {
                try {
                    if (this.zzc != zzakVar2) {
                        Object objZza = this.zzc.zza();
                        this.zzd = objZza;
                        this.zzc = zzakVar2;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.zzd;
    }
}
