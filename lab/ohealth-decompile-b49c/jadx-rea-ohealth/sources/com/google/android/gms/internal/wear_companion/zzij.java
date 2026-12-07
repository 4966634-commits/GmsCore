package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzij extends zzjjo implements zzjlh {
    private static final zzij zzk;
    private static volatile zzjlo zzl;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        zzij zzijVar = new zzij();
        zzk = zzijVar;
        zzjjo.zzaw(zzij.class, zzijVar);
    }

    private zzij() {
    }

    public static zzii zzn() {
        return (zzii) zzk.zzar();
    }

    public static zzij zzo() {
        return zzk;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzih.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzij();
            case 2:
                return new zzii(bArr);
            case 3:
                return zzjjo.zzax(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
            case 4:
                return zzk;
            case 5:
                zzjlo zzjloVar = zzl;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzij.class) {
                    try {
                        zzjjjVar = zzl;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzk);
                            zzl = zzjjjVar;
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

    public final String zzb() {
        return this.zze;
    }

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        return (this.zzb & 4) != 0;
    }

    public final String zzg() {
        return this.zzg;
    }

    public final boolean zzh() {
        return (this.zzb & 8) != 0;
    }

    public final String zzi() {
        return this.zzh;
    }

    public final boolean zzj() {
        return (this.zzb & 16) != 0;
    }

    public final String zzk() {
        return this.zzi;
    }

    public final boolean zzl() {
        return (this.zzb & 32) != 0;
    }

    public final String zzm() {
        return this.zzj;
    }

    public final /* synthetic */ void zzp(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzq(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzr(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    public final /* synthetic */ void zzs(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }

    public final /* synthetic */ void zzt(String str) {
        str.getClass();
        this.zzb |= 16;
        this.zzi = str;
    }

    public final /* synthetic */ void zzu(String str) {
        str.getClass();
        this.zzb |= 32;
        this.zzj = str;
    }
}
