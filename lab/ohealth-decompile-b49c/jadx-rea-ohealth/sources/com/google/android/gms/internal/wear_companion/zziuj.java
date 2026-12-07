package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziuj extends zzjjo implements zzjlh {
    private static final zziuj zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        zziuj zziujVar = new zziuj();
        zzk = zziujVar;
        zzjjo.zzaw(zziuj.class, zziujVar);
    }

    private zziuj() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziuj();
            case 2:
                return new zziuf(bArr);
            case 3:
                int i2 = zziui.zza;
                zzjka zzjkaVar = zziuh.zza;
                int i3 = zziue.zza;
                zzjka zzjkaVar2 = zziud.zza;
                int i4 = zziub.zza;
                return zzjjo.zzax(zzk, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zze", "zzf", zzjkaVar, "zzg", zzjkaVar2, "zzh", zziua.zza, "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziuj.class) {
                    try {
                        zzjjjVar = zzl;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzk);
                            zzl = zzjjjVar;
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
}
