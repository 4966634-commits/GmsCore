package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzans extends zzjjo implements zzjlh {
    private static final zzans zzm;
    private static volatile zzjlo zzn;
    private int zzb;
    private int zzh;
    private int zzk;
    private String zze = "";
    private zzjkc zzf = zzjjo.zzaz();
    private zzjkc zzg = zzjjo.zzaz();
    private zzjkg zzi = zzjjo.zzaF();
    private String zzj = "";
    private String zzl = "";

    static {
        zzans zzansVar = new zzans();
        zzm = zzansVar;
        zzjjo.zzaw(zzans.class, zzansVar);
    }

    private zzans() {
    }

    public static zzanr zza() {
        return (zzanr) zzm.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzanp.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzans();
            case 2:
                return new zzanr(bArr);
            case 3:
                return zzjjo.zzax(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0003\u0000\u0001ဈ\u0000\u0002'\u0003'\u0004င\u0001\u0005\u001a\u0006ဈ\u0002\u0007င\u0003\bဈ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
            case 4:
                return zzm;
            case 5:
                zzjlo zzjloVar = zzn;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzans.class) {
                    try {
                        zzjjjVar = zzn;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzm);
                            zzn = zzjjjVar;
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

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzjkc zzjkcVar = this.zzf;
        if (!zzjkcVar.zza()) {
            this.zzf = zzjjo.zzaA(zzjkcVar);
        }
        zzjhb.zzak(iterable, this.zzf);
    }

    public final /* synthetic */ void zzd(Iterable iterable) {
        zzjkc zzjkcVar = this.zzg;
        if (!zzjkcVar.zza()) {
            this.zzg = zzjjo.zzaA(zzjkcVar);
        }
        zzjhb.zzak(iterable, this.zzg);
    }

    public final /* synthetic */ void zze(int i) {
        this.zzb |= 2;
        this.zzh = i;
    }

    public final /* synthetic */ void zzg(Iterable iterable) {
        zzjkg zzjkgVar = this.zzi;
        if (!zzjkgVar.zza()) {
            this.zzi = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzi);
    }

    public final /* synthetic */ void zzh(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzj = str;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zzb |= 8;
        this.zzk = i;
    }

    public final /* synthetic */ void zzj(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzl = str;
    }
}
