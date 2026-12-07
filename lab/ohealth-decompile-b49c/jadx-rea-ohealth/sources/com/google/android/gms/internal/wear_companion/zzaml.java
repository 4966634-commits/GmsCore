package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaml extends zzjjo implements zzjlh {
    private static final zzaml zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzaml zzamlVar = new zzaml();
        zzf = zzamlVar;
        zzjjo.zzaw(zzaml.class, zzamlVar);
    }

    private zzaml() {
    }

    public static zzaml zzc() {
        return zzf;
    }

    public final zzalz zza() {
        return this.zzb == 2 ? (zzalz) this.zze : zzalz.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzalu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaml();
            case 2:
                return new zzalv(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"zze", "zzb", zzalx.class, zzalz.class, zzami.class, zzamk.class, zzamf.class, zzamd.class, zzamb.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaml.class) {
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

    public final zzamd zzb() {
        return this.zzb == 6 ? (zzamd) this.zze : zzamd.zzb();
    }

    public final int zze() {
        int i = this.zzb;
        int i2 = zzamg.zza;
        switch (i) {
            case 0:
                return zzamg.zzh;
            case 1:
                return zzamg.zza;
            case 2:
                return zzamg.zzb;
            case 3:
                return zzamg.zzc;
            case 4:
                return zzamg.zzd;
            case 5:
                return zzamg.zze;
            case 6:
                return zzamg.zzf;
            case 7:
                return zzamg.zzg;
            default:
                return 0;
        }
    }
}
