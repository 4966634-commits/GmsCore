package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaid extends zzjjo implements zzjlh {
    private static final zzaid zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private boolean zze;

    static {
        zzaid zzaidVar = new zzaid();
        zzf = zzaidVar;
        zzjjo.zzaw(zzaid.class, zzaidVar);
    }

    private zzaid() {
    }

    public static zzaic zza() {
        return (zzaic) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaib.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaid();
            case 2:
                return new zzaic(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaid.class) {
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

    public final /* synthetic */ void zzb(boolean z) {
        this.zzb |= 1;
        this.zze = true;
    }
}
