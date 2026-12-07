package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbai extends zzjjo implements zzbaj {
    private static final zzbai zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzbai zzbaiVar = new zzbai();
        zzf = zzbaiVar;
        zzjjo.zzaw(zzbai.class, zzbaiVar);
    }

    private zzbai() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zza() {
        return this.zzb == 1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzbag.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzbai();
            case 2:
                return new zzbah(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"zze", "zzb", zzazm.class, zzayx.class, zzazg.class, zzaxl.class, zzayl.class, zzayr.class, zzaxr.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzbai.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return zzjjjVar;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzazm zzb() {
        return this.zzb == 1 ? (zzazm) this.zze : zzazm.zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zzc() {
        return this.zzb == 2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzayx zzd() {
        return this.zzb == 2 ? (zzayx) this.zze : zzayx.zzg();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zze() {
        return this.zzb == 3;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzazg zzf() {
        return this.zzb == 3 ? (zzazg) this.zze : zzazg.zzd();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zzg() {
        return this.zzb == 4;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzaxl zzh() {
        return this.zzb == 4 ? (zzaxl) this.zze : zzaxl.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zzi() {
        return this.zzb == 5;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzayl zzj() {
        return this.zzb == 5 ? (zzayl) this.zze : zzayl.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zzk() {
        return this.zzb == 6;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzayr zzl() {
        return this.zzb == 6 ? (zzayr) this.zze : zzayr.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final boolean zzm() {
        return this.zzb == 7;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbaj
    public final zzaxr zzn() {
        return this.zzb == 7 ? (zzaxr) this.zze : zzaxr.zzd();
    }
}
