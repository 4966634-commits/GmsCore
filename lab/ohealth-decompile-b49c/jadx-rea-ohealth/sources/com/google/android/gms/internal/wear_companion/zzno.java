package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzno extends zzjjo implements zzjlh {
    private static final zzno zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private zzjkg zzf = zzjjo.zzaF();
    private zzpq zzg;

    static {
        zzno zznoVar = new zzno();
        zzh = zznoVar;
        zzjjo.zzaw(zzno.class, zznoVar);
    }

    private zzno() {
    }

    public static zznn zza() {
        return (zznn) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zznm.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzno();
            case 2:
                return new zznn(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002\u001a\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzno.class) {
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

    public final /* synthetic */ void zzc(Iterable iterable) {
        zzjkg zzjkgVar = this.zzf;
        if (!zzjkgVar.zza()) {
            this.zzf = zzjjo.zzaG(zzjkgVar);
        }
        zzjhb.zzak(iterable, this.zzf);
    }

    public final /* synthetic */ void zzd(zzpq zzpqVar) {
        zzpqVar.getClass();
        this.zzg = zzpqVar;
        this.zzb |= 2;
    }
}
