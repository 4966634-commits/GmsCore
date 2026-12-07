package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzaug extends zzjjo implements zzjlh {
    private static final zzaug zzn;
    private static volatile zzjlo zzo;
    private int zzb;
    private zzjjr zze;
    private zzjml zzf;
    private zzase zzg;
    private zzjjr zzh;
    private zzbaq zzi;
    private zzjkg zzj = zzjjo.zzaF();
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        zzaug zzaugVar = new zzaug();
        zzn = zzaugVar;
        zzjjo.zzaw(zzaug.class, zzaugVar);
    }

    private zzaug() {
    }

    public static zzauf zzb() {
        return (zzauf) zzn.zzar();
    }

    public final List zza() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaue.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaug();
            case 2:
                return new zzauf(bArr);
            case 3:
                return zzjjo.zzax(zzn, "\u0000\t\u0000\u0001\u0001\n\t\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0006ဉ\u0004\u0007\u001b\b\f\tင\u0005\nင\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzhu.class, "zzk", "zzl", "zzm"});
            case 4:
                return zzn;
            case 5:
                zzjlo zzjloVar = zzo;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaug.class) {
                    try {
                        zzjjjVar = zzo;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzn);
                            zzo = zzjjjVar;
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

    public final /* synthetic */ void zzc(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zze = zzjjrVar;
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzd(zzjml zzjmlVar) {
        zzjmlVar.getClass();
        this.zzf = zzjmlVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zze(zzase zzaseVar) {
        zzaseVar.getClass();
        this.zzg = zzaseVar;
        this.zzb |= 4;
    }

    public final /* synthetic */ void zzg(zzjjr zzjjrVar) {
        zzjjrVar.getClass();
        this.zzh = zzjjrVar;
        this.zzb |= 8;
    }

    public final /* synthetic */ void zzh(zzbaq zzbaqVar) {
        zzbaqVar.getClass();
        this.zzi = zzbaqVar;
        this.zzb |= 16;
    }

    public final /* synthetic */ void zzi(Iterable iterable) {
        zzjkg zzjkgVar = this.zzj;
        if (!zzjkgVar.zza()) {
            this.zzj = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzj);
    }

    public final /* synthetic */ void zzj(zzaso zzasoVar) {
        this.zzk = zzasoVar.zza();
    }

    public final /* synthetic */ void zzk(int i) {
        this.zzb |= 32;
        this.zzl = i;
    }

    public final /* synthetic */ void zzl(int i) {
        this.zzb |= 64;
        this.zzm = i;
    }
}
