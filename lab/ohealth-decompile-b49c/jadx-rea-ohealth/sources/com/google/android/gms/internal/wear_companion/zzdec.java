package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdec extends zzjjo implements zzjlh {
    private static final zzdec zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private String zzf = "";
    private int zzg;

    static {
        zzdec zzdecVar = new zzdec();
        zzh = zzdecVar;
        zzjjo.zzaw(zzdec.class, zzdecVar);
    }

    private zzdec() {
    }

    public static zzdeb zza() {
        return (zzdeb) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzdea.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzdec();
            case 2:
                return new zzdeb(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003င\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzdec.class) {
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

    public final /* synthetic */ void zzb(int i) {
        this.zzb |= 4;
        this.zzg = i;
    }
}
