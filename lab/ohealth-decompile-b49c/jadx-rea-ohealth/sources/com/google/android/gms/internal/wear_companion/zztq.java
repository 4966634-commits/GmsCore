package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zztq extends zzjjo implements zzjlh {
    private static final zztq zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private zzvh zzf;

    static {
        zztq zztqVar = new zztq();
        zzg = zztqVar;
        zzjjo.zzaw(zztq.class, zztqVar);
    }

    private zztq() {
    }

    public static zztq zzc() {
        return zzg;
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzto.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zztq();
            case 2:
                return new zztp(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zztq.class) {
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

    public final zzvh zzb() {
        zzvh zzvhVar = this.zzf;
        return zzvhVar == null ? zzvh.zzc() : zzvhVar;
    }
}
