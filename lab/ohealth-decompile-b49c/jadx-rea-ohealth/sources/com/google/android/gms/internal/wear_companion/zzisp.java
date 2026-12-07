package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import java.util.logging.Level;

/* loaded from: classes3.dex */
final class zzisp extends zzisd {
    private final String zza;
    private final zziqz zzb;
    private final Level zzc;
    private final Set zzd;
    private final zzirm zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzisp(String str, String str2, boolean z, zziqz zziqzVar, boolean z2, boolean z3) {
        super(str2);
        Level level = Level.ALL;
        int i = zzisq.zza;
        this.zza = "";
        this.zzb = zziqzVar;
        this.zzc = level;
        this.zzd = zzisq.zzb;
        this.zze = zzisq.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public final boolean zzb(Level level) {
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirb
    public final void zzc(zziqx zziqxVar) {
        String strZza = (String) zziqxVar.zzl().zzd(zziqp.zza);
        if (strZza == null) {
            strZza = zza();
        }
        if (strZza == null) {
            strZza = zziqxVar.zzg().zza();
            int iIndexOf = strZza.indexOf(36, strZza.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strZza = strZza.substring(0, iIndexOf);
            }
        }
        zzisq.zzi(zziqxVar, zzisj.zza(this.zza, strZza, true), this.zzb, this.zzc, this.zzd, this.zze);
    }
}
