package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaai extends zzjjo implements zzjlh {
    private static final zzaai zze;
    private static volatile zzjlo zzf;
    private zzjkg zzb = zzjjo.zzaF();

    static {
        zzaai zzaaiVar = new zzaai();
        zze = zzaaiVar;
        zzjjo.zzaw(zzaai.class, zzaaiVar);
    }

    private zzaai() {
    }

    public static zzaah zzb() {
        return (zzaah) zze.zzar();
    }

    public static zzaai zzc() {
        return zze;
    }

    public final int zza() {
        return this.zzb.size();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaag.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaai();
            case 2:
                return new zzaah(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzaaf.class});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaai.class) {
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

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzjkg zzjkgVar = this.zzb;
        if (!zzjkgVar.zza()) {
            this.zzb = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzb);
    }
}
