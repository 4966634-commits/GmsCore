package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaia extends zzjjo implements zzjlh {
    private static final zzaia zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzaia zzaiaVar = new zzaia();
        zzf = zzaiaVar;
        zzjjo.zzaw(zzaia.class, zzaiaVar);
    }

    private zzaia() {
    }

    public static zzaia zzb(byte[] bArr) throws zzjkj {
        return (zzaia) zzjjo.zzaI(zzf, bArr);
    }

    public final zzahz zza() {
        zzahz zzahzVarZzb = zzahz.zzb(this.zze);
        return zzahzVarZzb == null ? zzahz.STATUS_UNSPECIFIED : zzahzVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzahv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaia();
            case 2:
                return new zzahw(bArr);
            case 3:
                zzahz zzahzVar = zzahz.STATUS_UNSPECIFIED;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzahy.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaia.class) {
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
}
