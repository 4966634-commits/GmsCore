package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzddq extends zzjjo implements zzjlh {
    private static final zzddq zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        zzddq zzddqVar = new zzddq();
        zzj = zzddqVar;
        zzjjo.zzaw(zzddq.class, zzddqVar);
    }

    private zzddq() {
    }

    public static zzddp zza() {
        return (zzddp) zzj.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzddo.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzddq();
            case 2:
                return new zzddp(bArr);
            case 3:
                return zzjjo.zzax(zzj, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzddq.class) {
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
        this.zzb |= 2;
        this.zzf = "wear3";
    }

    public final /* synthetic */ void zzd(String str) {
        this.zzb |= 4;
        this.zzg = "wear3";
    }

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }

    public final /* synthetic */ void zzg(String str) {
        this.zzb |= 16;
        this.zzi = "Android";
    }
}
