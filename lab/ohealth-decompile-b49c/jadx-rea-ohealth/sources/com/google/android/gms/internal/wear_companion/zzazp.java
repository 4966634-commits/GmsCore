package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzazp extends zzjjo implements zzjlh {
    private static final zzazp zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private zzjml zzh;
    private zzjml zzi;

    static {
        zzazp zzazpVar = new zzazp();
        zzj = zzazpVar;
        zzjjo.zzaw(zzazp.class, zzazpVar);
    }

    private zzazp() {
    }

    public static zzazp zzd() {
        return zzj;
    }

    public final zzazr zza() {
        int i = this.zze;
        zzazr zzazrVar = zzazr.SELECT_NOT_SPECIFIED;
        zzazr zzazrVar2 = i != 0 ? i != 1 ? i != 2 ? null : zzazr.SELECT_MULTIPLE : zzazr.SELECT_SINGLE : zzazr.SELECT_NOT_SPECIFIED;
        return zzazrVar2 == null ? zzazr.UNRECOGNIZED : zzazrVar2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzazn.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzazp();
            case 2:
                return new zzazo(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0002င\u0000\u0003င\u0001\u0004ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzazp.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final int zzb() {
        return this.zzf;
    }

    public final int zzc() {
        return this.zzg;
    }
}
