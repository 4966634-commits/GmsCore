package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaep extends zzjjo implements zzjlh {
    private static final zzaep zze;
    private static volatile zzjlo zzf;
    private int zzb;

    static {
        zzaep zzaepVar = new zzaep();
        zze = zzaepVar;
        zzjjo.zzaw(zzaep.class, zzaepVar);
    }

    private zzaep() {
    }

    public static zzaep zzb(zzjhx zzjhxVar) throws zzjkj {
        return (zzaep) zzjjo.zzaH(zze, zzjhxVar);
    }

    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaen.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaep();
            case 2:
                return new zzaeo(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaep.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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

    public final int zzd() {
        int i = this.zzb;
        int i2 = zzaer.zza;
        int i3 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? 0 : zzaer.zze : zzaer.zzd : zzaer.zzc : zzaer.zzb : zzaer.zza;
        return i3 == 0 ? zzaer.zzf : i3;
    }
}
