package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaaf extends zzjjo implements zzjlh {
    private static final zzaaf zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zzg;
    private boolean zzi;
    private String zze = "";
    private String zzf = "";
    private zzjhx zzh = zzjhx.zzb;

    static {
        zzaaf zzaafVar = new zzaaf();
        zzj = zzaafVar;
        zzjjo.zzaw(zzaaf.class, zzaafVar);
    }

    private zzaaf() {
    }

    public static zzaae zza() {
        return (zzaae) zzj.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaad.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaaf();
            case 2:
                return new zzaae(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ည\u0003\u0005ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaaf.class) {
                    try {
                        zzjjjVar = zzk;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzj);
                            zzk = zzjjjVar;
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzb |= 4;
        this.zzg = i;
    }

    public final /* synthetic */ void zze(boolean z) {
        this.zzb |= 16;
        this.zzi = z;
    }
}
