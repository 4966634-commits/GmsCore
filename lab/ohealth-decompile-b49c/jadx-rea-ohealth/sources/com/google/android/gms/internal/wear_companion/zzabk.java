package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzabk extends zzjjo implements zzjlh {
    private static final zzabk zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private int zzf;

    static {
        zzabk zzabkVar = new zzabk();
        zzg = zzabkVar;
        zzjjo.zzaw(zzabk.class, zzabkVar);
    }

    private zzabk() {
    }

    public static zzabj zza() {
        return (zzabj) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzabi.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzabk();
            case 2:
                return new zzabj(bArr);
            case 3:
                int i2 = zzabe.zza;
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", "zzf", zzabd.zza});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzabk.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final /* synthetic */ void zzb(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzf = zzabe.zza(i);
        this.zzb |= 2;
    }
}
