package com.google.android.gms.internal.wear_companion;

import java.util.logging.Level;

/* loaded from: classes3.dex */
public abstract class zziph extends zzipn implements zzipw {
    public zziph(Level level, boolean z) {
        super(level, false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipn
    public final zzitm zza() {
        return zzitk.zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzipn
    public final boolean zzb(zzipr zziprVar) {
        zzirf zzirfVarZzl = zzl();
        int iZza = zzirfVarZzl.zza();
        int i = 0;
        while (true) {
            if (i >= iZza) {
                break;
            }
            if (zzirfVarZzl.zzb(i).zzd() != "eye3tag") {
                i++;
            } else if (zzirfVarZzl.zzd(zzipl.zza) == null) {
                zzipz zzipzVar = zzipl.zzi;
                if (zzirfVarZzl.zzd(zzipzVar) == null) {
                    zzm(zzipzVar, zziqj.SMALL);
                }
            }
        }
        return super.zzb(zziprVar);
    }
}
