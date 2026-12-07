package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzasm extends zzjjo implements zzjlh {
    private static final zzasm zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzasm zzasmVar = new zzasm();
        zzf = zzasmVar;
        zzjjo.zzaw(zzasm.class, zzasmVar);
    }

    private zzasm() {
    }

    public static zzasm zzj() {
        return zzf;
    }

    public final boolean zza() {
        return this.zzb == 1;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzask.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzasm();
            case 2:
                return new zzasl(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"zze", "zzb", zzatf.class, zzasz.class, zzasr.class, zzatc.class, zzavl.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzasm.class) {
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

    public final zzatf zzb() {
        return this.zzb == 1 ? (zzatf) this.zze : zzatf.zze();
    }

    public final boolean zzc() {
        return this.zzb == 2;
    }

    public final zzasz zzd() {
        return this.zzb == 2 ? (zzasz) this.zze : zzasz.zzc();
    }

    public final zzasr zze() {
        return this.zzb == 3 ? (zzasr) this.zze : zzasr.zzd();
    }

    public final boolean zzg() {
        return this.zzb == 4;
    }

    public final zzatc zzh() {
        return this.zzb == 4 ? (zzatc) this.zze : zzatc.zzd();
    }

    public final zzavl zzi() {
        return this.zzb == 5 ? (zzavl) this.zze : zzavl.zzb();
    }
}
