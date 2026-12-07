package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzavo extends zzjjo implements zzjlh {
    private static final zzavo zzf;
    private static volatile zzjlo zzg;
    private String zzb = "";
    private zzjkg zze = zzjjo.zzaF();

    static {
        zzavo zzavoVar = new zzavo();
        zzf = zzavoVar;
        zzjjo.zzaw(zzavo.class, zzavoVar);
    }

    private zzavo() {
    }

    public static zzavn zza() {
        return (zzavn) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzavm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzavo();
            case 2:
                return new zzavn(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002Ț", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzavo.class) {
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

    public final /* synthetic */ void zzb(String str) {
        str.getClass();
        this.zzb = str;
    }

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzjkg zzjkgVar = this.zze;
        if (!zzjkgVar.zza()) {
            this.zze = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zze);
    }
}
