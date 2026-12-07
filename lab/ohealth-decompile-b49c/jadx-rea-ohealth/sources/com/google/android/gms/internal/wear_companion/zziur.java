package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziur extends zzjjo implements zzjlh {
    private static final zziur zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private String zze = "";

    static {
        zziur zziurVar = new zziur();
        zzf = zziurVar;
        zzjjo.zzaw(zziur.class, zziurVar);
    }

    private zziur() {
    }

    public static zziuq zza() {
        return (zziuq) zzf.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzitv.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zziur();
            case 2:
                return new zziuq(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zziur.class) {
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

    public final /* synthetic */ void zzb(String str) {
        this.zzb |= 1;
        this.zze = "6.1.9-eap01";
    }
}
