package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdz extends zzjjo implements zzjlh {
    private static final zzdz zzb;
    private static volatile zzjlo zze;

    static {
        zzdz zzdzVar = new zzdz();
        zzb = zzdzVar;
        zzjjo.zzaw(zzdz.class, zzdzVar);
    }

    private zzdz() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzdx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzdz();
            case 2:
                return new zzdy(bArr);
            case 3:
                return zzjjo.zzax(zzb, "\u0000\u0000", null);
            case 4:
                return zzb;
            case 5:
                zzjlo zzjloVar = zze;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzdz.class) {
                    try {
                        zzjjjVar = zze;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzb);
                            zze = zzjjjVar;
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
