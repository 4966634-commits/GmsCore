package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzabt extends zzjjo implements zzjlh {
    private static final zzabt zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private zzjhx zze = zzjhx.zzb;
    private String zzf = "";
    private String zzg = "";

    static {
        zzabt zzabtVar = new zzabt();
        zzh = zzabtVar;
        zzjjo.zzaw(zzabt.class, zzabtVar);
    }

    private zzabt() {
    }

    public static zzabs zza() {
        return (zzabs) zzh.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzabr.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzabt();
            case 2:
                return new zzabs(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ည\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzabt.class) {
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

    public final /* synthetic */ void zzb(zzjhx zzjhxVar) {
        this.zzb |= 1;
        this.zze = zzjhxVar;
    }

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }
}
