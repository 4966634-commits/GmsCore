package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaus extends zzjjo implements zzjlh {
    private static final zzaus zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzauj zze;

    static {
        zzaus zzausVar = new zzaus();
        zzf = zzausVar;
        zzjjo.zzaw(zzaus.class, zzausVar);
    }

    private zzaus() {
    }

    public static zzaur zzb() {
        return (zzaur) zzf.zzar();
    }

    public final zzauj zza() {
        zzauj zzaujVar = this.zze;
        return zzaujVar == null ? zzauj.zzd() : zzaujVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzauq.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaus();
            case 2:
                return new zzaur(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaus.class) {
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

    public final /* synthetic */ void zzc(zzauj zzaujVar) {
        zzaujVar.getClass();
        this.zze = zzaujVar;
        this.zzb |= 1;
    }
}
