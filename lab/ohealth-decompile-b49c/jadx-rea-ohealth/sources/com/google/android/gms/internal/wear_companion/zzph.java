package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzph extends zzjjo implements zzjlh {
    private static final zzph zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private String zze = "";

    static {
        zzph zzphVar = new zzph();
        zzf = zzphVar;
        zzjjo.zzaw(zzph.class, zzphVar);
    }

    private zzph() {
    }

    public static zzpg zzb() {
        return (zzpg) zzf.zzar();
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzpf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzph();
            case 2:
                return new zzpg(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzph.class) {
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
        this.zzb |= 1;
        this.zze = str;
    }
}
