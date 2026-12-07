package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzahq extends zzjjo implements zzjlh {
    private static final zzahq zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private int zze;
    private zzaiv zzf;
    private long zzg;

    static {
        zzahq zzahqVar = new zzahq();
        zzh = zzahqVar;
        zzjjo.zzaw(zzahq.class, zzahqVar);
    }

    private zzahq() {
    }

    public static zzahm zzc() {
        return (zzahm) zzh.zzar();
    }

    public static zzahq zzd() {
        return zzh;
    }

    public final zzahp zza() {
        zzahp zzahpVarZzb = zzahp.zzb(this.zze);
        return zzahpVarZzb == null ? zzahp.TYPE_UNKNOWN : zzahpVarZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzahl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzahq();
            case 2:
                return new zzahm(bArr);
            case 3:
                zzahp zzahpVar = zzahp.TYPE_UNKNOWN;
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zze", zzaho.zza, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzahq.class) {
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

    public final long zzb() {
        return this.zzg;
    }

    public final /* synthetic */ void zze(zzahp zzahpVar) {
        this.zze = zzahpVar.zza();
        this.zzb |= 1;
    }

    public final /* synthetic */ void zzg(long j) {
        this.zzb |= 4;
        this.zzg = j;
    }
}
