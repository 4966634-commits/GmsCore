package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class zzjeo extends zzjbm {
    private final zzjer zza;

    public zzjeo(zzjer zzjerVar) {
        this.zza = zzjerVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        Object objZzc = zzc();
        Map map = this.zza.zzb;
        try {
            zzjgwVar.zze();
            while (zzjgwVar.zzg()) {
                zzjep zzjepVar = (zzjep) map.get(zzjgwVar.zzi());
                if (zzjepVar == null) {
                    zzjgwVar.zzp();
                } else {
                    zzd(objZzc, zzjgwVar, zzjepVar);
                }
            }
            zzjgwVar.zzf();
            return zzf(objZzc);
        } catch (IllegalAccessException e) {
            throw zzjgk.zzk(e);
        } catch (IllegalStateException e2) {
            throw new zzjba(e2);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (obj == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjgyVar.zzj();
        try {
            Iterator it = this.zza.zzc.iterator();
            while (it.hasNext()) {
                ((zzjep) it.next()).zza(zzjgyVar, obj);
            }
            zzjgyVar.zzk();
        } catch (IllegalAccessException e) {
            throw zzjgk.zzk(e);
        }
    }

    public abstract Object zzc();

    public abstract void zzd(Object obj, zzjgw zzjgwVar, zzjep zzjepVar) throws IllegalAccessException, IOException;

    public abstract Object zzf(Object obj);
}
