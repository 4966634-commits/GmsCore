package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzddn extends zzjjo implements zzjlh {
    private static final zzddn zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zzf;
    private String zze = "";
    private String zzg = "";

    static {
        zzddn zzddnVar = new zzddn();
        zzh = zzddnVar;
        zzjjo.zzaw(zzddn.class, zzddnVar);
    }

    private zzddn() {
    }

    public static zzddm zza() {
        return (zzddm) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzddl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzddn();
            case 2:
                return new zzddm(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzddn.class) {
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
        this.zze = "RVC";
    }

    public final /* synthetic */ void zzc(int i) {
        this.zzb |= 2;
        this.zzf = 28;
    }
}
