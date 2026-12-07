package com.google.android.gms.internal.wearable_oem;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzad extends zzcr implements zzdy {
    private static final zzad zze;
    private byte zzd = 2;
    private zzda zzb = zzcr.zzaa();

    static {
        zzad zzadVar = new zzad();
        zze = zzadVar;
        zzcr.zzV(zzad.class, zzadVar);
    }

    private zzad() {
    }

    public static zzad zzb(byte[] bArr) throws zzdd {
        return (zzad) zzcr.zzac(zze, bArr);
    }

    public static zzad zzc(byte[] bArr, zzce zzceVar) throws zzdd {
        return (zzad) zzcr.zzad(zze, bArr, zzceVar);
    }

    public static zzu zzd() {
        return (zzu) zze.zzQ();
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzcr
    public final Object zzG(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzd);
        }
        if (i2 == 2) {
            return zzcr.zzW(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzb", zzac.class});
        }
        if (i2 == 3) {
            return new zzad();
        }
        byte[] bArr = null;
        if (i2 == 4) {
            return new zzu(bArr);
        }
        if (i2 == 5) {
            return zze;
        }
        this.zzd = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List zza() {
        return this.zzb;
    }

    public final /* synthetic */ void zze(Iterable iterable) {
        zzda zzdaVar = this.zzb;
        if (!zzdaVar.zza()) {
            this.zzb = zzcr.zzab(zzdaVar);
        }
        zzbh.zzK(iterable, this.zzb);
    }
}
