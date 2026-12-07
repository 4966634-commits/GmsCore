package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
public final class zzac extends zzcr implements zzdy {
    private static final zzac zzg;
    private int zzb;
    private zzab zze;
    private byte zzf = 2;
    private String zzd = "";

    static {
        zzac zzacVar = new zzac();
        zzg = zzacVar;
        zzcr.zzV(zzac.class, zzacVar);
    }

    private zzac() {
    }

    public static zzv zzc() {
        return (zzv) zzg.zzQ();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzcr
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return zzcr.zzW(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔈ\u0000\u0002ᔉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new zzac();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzv(bArr);
        }
        if (i2 == 5) {
            return zzg;
        }
        this.zzf = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String zza() {
        return this.zzd;
    }

    public final zzab zzb() {
        zzab zzabVar = this.zze;
        return zzabVar == null ? zzab.zzc() : zzabVar;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void zze(zzab zzabVar) {
        zzabVar.getClass();
        this.zze = zzabVar;
        this.zzb |= 2;
    }
}
