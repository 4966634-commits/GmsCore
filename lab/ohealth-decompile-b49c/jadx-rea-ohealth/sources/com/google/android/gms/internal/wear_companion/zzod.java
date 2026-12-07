package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzod extends zzjjo implements zzjlh {
    private static final zzod zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private String zze = "";

    static {
        zzod zzodVar = new zzod();
        zzf = zzodVar;
        zzjjo.zzaw(zzod.class, zzodVar);
    }

    private zzod() {
    }

    public static zzoc zzb() {
        return (zzoc) zzf.zzar();
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzob.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzod();
            case 2:
                return new zzoc(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzod.class) {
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }
}
