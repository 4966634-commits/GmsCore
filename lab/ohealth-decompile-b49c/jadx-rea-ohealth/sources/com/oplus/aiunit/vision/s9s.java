package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzkk;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class s9s implements w9s {
    @Override // com.oplus.aiunit.vision.w9s
    public final boolean a(Object obj) {
        return !((zzkk) obj).zzd();
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final Map<?, ?> b(Object obj) {
        return (zzkk) obj;
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final Object c(Object obj, Object obj2) {
        zzkk zzkkVarZzb = (zzkk) obj;
        zzkk zzkkVar = (zzkk) obj2;
        if (!zzkkVar.isEmpty()) {
            if (!zzkkVarZzb.zzd()) {
                zzkkVarZzb = zzkkVarZzb.zzb();
            }
            zzkkVarZzb.zza(zzkkVar);
        }
        return zzkkVarZzb;
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final int d(int i, Object obj, Object obj2) {
        zzkk zzkkVar = (zzkk) obj;
        if (zzkkVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzkkVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final o9s<?, ?> zza(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final Object zzb(Object obj) {
        return zzkk.zza().zzb();
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final Object zzc(Object obj) {
        ((zzkk) obj).zzc();
        return obj;
    }

    @Override // com.oplus.aiunit.vision.w9s
    public final Map<?, ?> zze(Object obj) {
        return (zzkk) obj;
    }
}
