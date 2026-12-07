package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaau extends zzjjo implements zzjlh {
    private static final zzaau zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private String zze = "";
    private int zzf;
    private zzaai zzg;

    static {
        zzaau zzaauVar = new zzaau();
        zzh = zzaauVar;
        zzjjo.zzaw(zzaau.class, zzaauVar);
    }

    private zzaau() {
    }

    public static zzaat zza() {
        return (zzaat) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaas.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaau();
            case 2:
                return new zzaat(bArr);
            case 3:
                int i2 = zzabn.zza;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzabm.zza, "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaau.class) {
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
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzc(zzaai zzaaiVar) {
        zzaaiVar.getClass();
        this.zzg = zzaaiVar;
        this.zzb |= 4;
    }

    public final int zze() {
        int iZzb = zzabn.zzb(this.zzf);
        return iZzb == 0 ? zzabn.zza : iZzb;
    }

    public final /* synthetic */ void zzg(int i) {
        this.zzf = zzabn.zza(i);
        this.zzb |= 2;
    }
}
