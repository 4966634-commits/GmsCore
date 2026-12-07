package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjz extends zzjjo implements zzjlh {
    private static final zzjz zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private String zze = "";

    static {
        zzjz zzjzVar = new zzjz();
        zzf = zzjzVar;
        zzjjo.zzaw(zzjz.class, zzjzVar);
    }

    private zzjz() {
    }

    public static zzjy zzc() {
        return (zzjy) zzf.zzar();
    }

    public static zzjz zzd() {
        return zzf;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzjx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzjz();
            case 2:
                return new zzjy(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzjz.class) {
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

    public final String zzb() {
        return this.zze;
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }
}
