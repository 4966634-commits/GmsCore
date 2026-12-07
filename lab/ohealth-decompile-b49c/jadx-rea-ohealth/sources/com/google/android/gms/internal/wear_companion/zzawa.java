package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzawa extends zzjjo implements zzjlh {
    private static final zzawa zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private zzjjr zze;
    private zzjkc zzf = zzjjo.zzaz();

    static {
        zzawa zzawaVar = new zzawa();
        zzg = zzawaVar;
        zzjjo.zzaw(zzawa.class, zzawaVar);
    }

    private zzawa() {
    }

    public static zzavz zza() {
        return (zzavz) zzg.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzavy.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzawa();
            case 2:
                return new zzavz(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzawa.class) {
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

    public final /* synthetic */ void zzb(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzjkc zzjkcVar = this.zzf;
        if (!zzjkcVar.zza()) {
            this.zzf = zzjjo.zzaA(zzjkcVar);
        }
        zzjhb.zzak(iterable, this.zzf);
    }
}
