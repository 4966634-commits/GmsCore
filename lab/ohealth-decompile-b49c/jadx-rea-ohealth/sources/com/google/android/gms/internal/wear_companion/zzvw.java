package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzvw extends zzjjo implements zzjlh {
    private static final zzvw zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private int zzg;

    static {
        zzvw zzvwVar = new zzvw();
        zzh = zzvwVar;
        zzjjo.zzaw(zzvw.class, zzvwVar);
    }

    private zzvw() {
    }

    public static zzvv zza() {
        return (zzvv) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzvu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzvw();
            case 2:
                return new zzvv(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzvw.class) {
                    try {
                        zzjjjVar = zzi;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzh);
                            zzi = zzjjjVar;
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
        this.zze = str;
    }

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzb |= 4;
        this.zzg = i;
    }
}
