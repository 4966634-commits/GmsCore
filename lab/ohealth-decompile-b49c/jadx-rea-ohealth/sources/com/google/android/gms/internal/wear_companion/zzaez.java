package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaez extends zzjjo implements zzjlh {
    private static final zzaez zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private String zzf = "";
    private zzafk zzg;

    static {
        zzaez zzaezVar = new zzaez();
        zzh = zzaezVar;
        zzjjo.zzaw(zzaez.class, zzaezVar);
    }

    private zzaez() {
    }

    public static zzaey zza() {
        return (zzaey) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaex.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaez();
            case 2:
                return new zzaey(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ለ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaez.class) {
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
        this.zzb |= 1;
        this.zze = i;
    }

    public final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(zzafk zzafkVar) {
        zzafkVar.getClass();
        this.zzg = zzafkVar;
        this.zzb |= 4;
    }
}
