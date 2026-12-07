package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkc extends zzjjo implements zzjlh {
    private static final zzkc zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private String zze = "";

    static {
        zzkc zzkcVar = new zzkc();
        zzf = zzkcVar;
        zzjjo.zzaw(zzkc.class, zzkcVar);
    }

    private zzkc() {
    }

    public static zzkb zzc() {
        return (zzkb) zzf.zzar();
    }

    public static zzkc zzd() {
        return zzf;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzka.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzkc();
            case 2:
                return new zzkb(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzkc.class) {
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
