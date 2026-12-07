package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzv extends zzjjo implements zzjlh {
    private static final zzv zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzv zzvVar = new zzv();
        zzf = zzvVar;
        zzjjo.zzaw(zzv.class, zzvVar);
    }

    private zzv() {
    }

    public static zzt zzo() {
        return (zzt) zzf.zzar();
    }

    public static zzv zzp() {
        return zzf;
    }

    public final zzu zza() {
        int i = this.zzb;
        zzu zzuVar = zzu.INT_VAL;
        switch (i) {
            case 0:
                return zzu.VALUE_NOT_SET;
            case 1:
                return zzu.INT_VAL;
            case 2:
                return zzu.BOOL_VAL;
            case 3:
                return zzu.SERIALIZED_VAL;
            case 4:
                return zzu.STRING_VAL;
            case 5:
                return zzu.FLOAT_VAL;
            case 6:
                return zzu.LONG_VAL;
            default:
                return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzs.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzv();
            case 2:
                return new zzt(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u00017\u0000\u0002:\u0000\u0003=\u0000\u0004;\u0000\u00054\u0000\u00065\u0000", new Object[]{"zze", "zzb"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzv.class) {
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

    public final boolean zzb() {
        return this.zzb == 1;
    }

    public final int zzc() {
        if (this.zzb == 1) {
            return ((Integer) this.zze).intValue();
        }
        return 0;
    }

    public final boolean zzd() {
        return this.zzb == 2;
    }

    public final boolean zze() {
        if (this.zzb == 2) {
            return ((Boolean) this.zze).booleanValue();
        }
        return false;
    }

    public final boolean zzg() {
        return this.zzb == 3;
    }

    public final zzjhx zzh() {
        return this.zzb == 3 ? (zzjhx) this.zze : zzjhx.zzb;
    }

    public final boolean zzi() {
        return this.zzb == 4;
    }

    public final String zzj() {
        return this.zzb == 4 ? (String) this.zze : "";
    }

    public final boolean zzk() {
        return this.zzb == 5;
    }

    public final float zzl() {
        if (this.zzb == 5) {
            return ((Float) this.zze).floatValue();
        }
        return 0.0f;
    }

    public final boolean zzm() {
        return this.zzb == 6;
    }

    public final long zzn() {
        if (this.zzb == 6) {
            return ((Long) this.zze).longValue();
        }
        return 0L;
    }

    public final /* synthetic */ void zzq(int i) {
        this.zzb = 1;
        this.zze = Integer.valueOf(i);
    }

    public final /* synthetic */ void zzr(boolean z) {
        this.zzb = 2;
        this.zze = Boolean.valueOf(z);
    }

    public final /* synthetic */ void zzs(zzjhx zzjhxVar) {
        this.zzb = 3;
        this.zze = zzjhxVar;
    }

    public final /* synthetic */ void zzt(String str) {
        str.getClass();
        this.zzb = 4;
        this.zze = str;
    }

    public final /* synthetic */ void zzu(float f) {
        this.zzb = 5;
        this.zze = Float.valueOf(f);
    }

    public final /* synthetic */ void zzv(long j) {
        this.zzb = 6;
        this.zze = Long.valueOf(j);
    }
}
