package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaup extends zzjjo implements zzjlh {
    private static final zzaup zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzaup zzaupVar = new zzaup();
        zzf = zzaupVar;
        zzjjo.zzaw(zzaup.class, zzaupVar);
    }

    private zzaup() {
    }

    public static zzaup zzc(byte[] bArr) throws zzjkj {
        return (zzaup) zzjjo.zzaI(zzf, bArr);
    }

    public static zzauo zzd() {
        return (zzauo) zzf.zzar();
    }

    public final boolean zza() {
        return this.zzb == 2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaun.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaup();
            case 2:
                return new zzauo(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzb", zzaus.class, zzaux.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaup.class) {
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

    public final zzaux zzb() {
        return this.zzb == 2 ? (zzaux) this.zze : zzaux.zzd();
    }

    public final /* synthetic */ void zze(zzaus zzausVar) {
        zzausVar.getClass();
        this.zze = zzausVar;
        this.zzb = 1;
    }
}
