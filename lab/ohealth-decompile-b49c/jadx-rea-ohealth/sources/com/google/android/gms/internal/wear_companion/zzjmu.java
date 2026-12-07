package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjmu extends zzjms {
    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ void zza(Object obj, int i, long j) {
        ((zzjmt) obj).zzk(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ void zzb(Object obj, int i, int i2) {
        ((zzjmt) obj).zzk((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ void zzc(Object obj, int i, long j) {
        ((zzjmt) obj).zzk((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ void zzd(Object obj, int i, zzjhx zzjhxVar) {
        ((zzjmt) obj).zzk((i << 3) | 2, zzjhxVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ void zze(Object obj, int i, Object obj2) {
        ((zzjmt) obj).zzk((i << 3) | 3, (zzjmt) obj2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ Object zzf() {
        return zzjmt.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ Object zzg(Object obj) {
        zzjmt zzjmtVar = (zzjmt) obj;
        zzjmtVar.zzd();
        return zzjmtVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ Object zzh(Object obj) {
        zzjjo zzjjoVar = (zzjjo) obj;
        zzjmt zzjmtVar = zzjjoVar.zzc;
        if (zzjmtVar != zzjmt.zza()) {
            return zzjmtVar;
        }
        zzjmt zzjmtVarZzb = zzjmt.zzb();
        zzjjoVar.zzc = zzjmtVarZzb;
        return zzjmtVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final /* synthetic */ void zzi(Object obj, Object obj2) {
        ((zzjjo) obj).zzc = (zzjmt) obj2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjms
    public final void zzj(Object obj) {
        ((zzjjo) obj).zzc.zzd();
    }
}
