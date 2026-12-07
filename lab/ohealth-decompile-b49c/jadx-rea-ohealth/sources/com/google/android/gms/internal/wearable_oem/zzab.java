package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
public final class zzab extends zzcr implements zzdy {
    private static final zzab zzg;
    private int zzb;
    private zzaa zze;
    private byte zzf = 2;
    private int zzd = 1;

    static {
        zzab zzabVar = new zzab();
        zzg = zzabVar;
        zzcr.zzV(zzab.class, zzabVar);
    }

    private zzab() {
    }

    public static zzw zzb() {
        return (zzw) zzg.zzQ();
    }

    public static zzab zzc() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzcr
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return zzcr.zzW(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᴌ\u0000\u0002ᐉ\u0001", new Object[]{"zzb", "zzd", zzx.zza, "zze"});
        }
        if (i2 == 3) {
            return new zzab();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzw(bArr);
        }
        if (i2 == 5) {
            return zzg;
        }
        this.zzf = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final zzaa zza() {
        zzaa zzaaVar = this.zze;
        return zzaaVar == null ? zzaa.zzq() : zzaaVar;
    }

    public final /* synthetic */ void zzd(zzaa zzaaVar) {
        zzaaVar.getClass();
        this.zze = zzaaVar;
        this.zzb |= 2;
    }

    public final int zzf() {
        int iZza = zzy.zza(this.zzd);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzd = i;
        this.zzb |= 1;
    }
}
