package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzeb implements zzei {
    private final zzdx zza;
    private final zzet zzb;
    private final boolean zzc;
    private final zzcf zzd;

    private zzeb(zzet zzetVar, zzcf zzcfVar, zzdx zzdxVar) {
        this.zzb = zzetVar;
        this.zzc = zzdxVar instanceof zzco;
        this.zzd = zzcfVar;
        this.zza = zzdxVar;
    }

    public static zzeb zzg(zzet zzetVar, zzcf zzcfVar, zzdx zzdxVar) {
        return new zzeb(zzetVar, zzcfVar, zzdxVar);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final Object zza() {
        zzdx zzdxVar = this.zza;
        return zzdxVar instanceof zzcr ? ((zzcr) zzdxVar).zzN() : zzdxVar.zzae().zzw();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzcr) obj).zzc.equals(((zzcr) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzco) obj).zzb.equals(((zzco) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final int zzc(Object obj) {
        int iHashCode = ((zzcr) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzco) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final void zzd(Object obj, Object obj2) {
        zzek.zzE(this.zzb, obj, obj2);
        if (this.zzc) {
            zzek.zzD(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final int zze(Object obj) {
        int iZzh = ((zzcr) obj).zzc.zzh();
        return this.zzc ? iZzh + ((zzco) obj).zzb.zzf() : iZzh;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final void zzf(Object obj, zzfg zzfgVar) throws IOException {
        Iterator itZzc = ((zzco) obj).zzb.zzc();
        while (itZzc.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzc.next();
            zzci zzciVar = (zzci) entry.getKey();
            if (zzciVar.zzc() != zzff.MESSAGE || zzciVar.zzd() || zzciVar.zze()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzdf) {
                zzfgVar.zzv(zzciVar.zza(), ((zzdf) entry).zza().zzc());
            } else {
                zzfgVar.zzv(zzciVar.zza(), entry.getValue());
            }
        }
        ((zzcr) obj).zzc.zzf(zzfgVar);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        zzcr zzcrVar = (zzcr) obj;
        if (zzcrVar.zzc == zzeu.zza()) {
            zzcrVar.zzc = zzeu.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final void zzj(Object obj) {
        this.zzb.zza(obj);
        this.zzd.zza(obj);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzei
    public final boolean zzk(Object obj) {
        return ((zzco) obj).zzb.zze();
    }
}
