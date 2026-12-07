package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzabq extends zzjjo implements zzjlh {
    private static final zzabq zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzjhx zze = zzjhx.zzb;

    static {
        zzabq zzabqVar = new zzabq();
        zzf = zzabqVar;
        zzjjo.zzaw(zzabq.class, zzabqVar);
    }

    private zzabq() {
    }

    public static zzabp zza() {
        return (zzabp) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzabo.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzabq();
            case 2:
                return new zzabp(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzabq.class) {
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

    public final /* synthetic */ void zzb(zzjhx zzjhxVar) {
        this.zzb |= 1;
        this.zze = zzjhxVar;
    }
}
