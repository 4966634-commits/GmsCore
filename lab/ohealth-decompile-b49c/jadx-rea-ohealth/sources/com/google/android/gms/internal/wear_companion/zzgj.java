package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzgj extends zzjjo implements zzjlh {
    private static final zzgj zzj;
    private static volatile zzjlo zzk;
    private int zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private int zzi;

    static {
        zzgj zzgjVar = new zzgj();
        zzj = zzgjVar;
        zzjjo.zzaw(zzgj.class, zzgjVar);
    }

    private zzgj() {
    }

    public static zzgi zza() {
        return (zzgi) zzj.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzgh.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzgj();
            case 2:
                return new zzgi(bArr);
            case 3:
                zzgo zzgoVar = zzgo.DISCONNECT_CODE_UNKNOWN;
                return zzjjo.zzax(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005င\u0004", new Object[]{"zzb", "zze", zzgn.zza, "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                zzjlo zzjloVar = zzk;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzgj.class) {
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

    public final /* synthetic */ void zzb(zzgo zzgoVar) {
        this.zze = zzgoVar.zza();
        this.zzb |= 1;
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

    public final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 8;
        this.zzh = str;
    }
}
