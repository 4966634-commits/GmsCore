package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzanh extends zzjjo implements zzjlh {
    private static final zzanh zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzanh zzanhVar = new zzanh();
        zzf = zzanhVar;
        zzjjo.zzaw(zzanh.class, zzanhVar);
    }

    private zzanh() {
    }

    public static zzand zza() {
        return (zzand) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzanc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzanh();
            case 2:
                return new zzand(bArr);
            case 3:
                zzang zzangVar = zzang.UNSPECIFIED;
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zze", zzanf.zza});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzanh.class) {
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

    public final /* synthetic */ void zzb(zzang zzangVar) {
        this.zze = zzangVar.zza();
        this.zzb |= 1;
    }
}
