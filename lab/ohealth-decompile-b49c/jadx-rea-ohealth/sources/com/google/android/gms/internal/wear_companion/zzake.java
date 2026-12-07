package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzake extends zzjjo implements zzjlh {
    private static final zzake zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzake zzakeVar = new zzake();
        zzf = zzakeVar;
        zzjjo.zzaw(zzake.class, zzakeVar);
    }

    private zzake() {
    }

    public static zzaka zzb() {
        return (zzaka) zzf.zzar();
    }

    public static zzake zzc() {
        return zzf;
    }

    public final zzakd zza() {
        zzakd zzakdVarZzb = zzakd.zzb(this.zze);
        return zzakdVarZzb == null ? zzakd.STATE_UNKNOWN : zzakdVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzajz.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzake();
            case 2:
                return new zzaka(bArr);
            case 3:
                zzakd zzakdVar = zzakd.STATE_UNKNOWN;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzakc.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzake.class) {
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

    public final /* synthetic */ void zzd(zzakd zzakdVar) {
        this.zze = zzakdVar.zza();
        this.zzb |= 1;
    }
}
