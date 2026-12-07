package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaqt extends zzjjo implements zzjlh {
    private static final zzaqt zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private zzjjr zze;
    private zzjml zzf;
    private zzhu zzg;
    private zzase zzh;
    private zzjjr zzi;
    private zzjju zzj;
    private zzbaq zzk;
    private int zzl;

    static {
        zzaqt zzaqtVar = new zzaqt();
        zzm = zzaqtVar;
        zzjjo.zzaw(zzaqt.class, zzaqtVar);
    }

    private zzaqt() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaqr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaqt();
            case 2:
                return new zzaqs(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\b\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaqt.class) {
                    try {
                        zzjjjVar = zzn;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzm);
                            zzn = zzjjjVar;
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
}
