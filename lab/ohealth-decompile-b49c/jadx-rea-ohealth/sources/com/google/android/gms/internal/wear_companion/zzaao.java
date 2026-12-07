package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaao extends zzjjo implements zzjlh {
    private static final zzaao zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private String zze = "";
    private zzaai zzf;

    static {
        zzaao zzaaoVar = new zzaao();
        zzg = zzaaoVar;
        zzjjo.zzaw(zzaao.class, zzaaoVar);
    }

    private zzaao() {
    }

    public static zzaan zzb() {
        return (zzaan) zzg.zzar();
    }

    public final zzaai zza() {
        zzaai zzaaiVar = this.zzf;
        return zzaaiVar == null ? zzaai.zzc() : zzaaiVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzaam.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaao();
            case 2:
                return new zzaan(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaao.class) {
                    try {
                        zzjjjVar = zzh;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzg);
                            zzh = zzjjjVar;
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

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzd(zzaai zzaaiVar) {
        zzaaiVar.getClass();
        this.zzf = zzaaiVar;
        this.zzb |= 2;
    }
}
