package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaum extends zzjjo implements zzjlh {
    private static final zzaum zzf;
    private static volatile zzjlo zzg;
    private String zzb = "";
    private zzjhx zze = zzjhx.zzb;

    static {
        zzaum zzaumVar = new zzaum();
        zzf = zzaumVar;
        zzjjo.zzaw(zzaum.class, zzaumVar);
    }

    private zzaum() {
    }

    public static zzaul zzc() {
        return (zzaul) zzf.zzar();
    }

    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzauk.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaum();
            case 2:
                return new zzaul(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaum.class) {
                    try {
                        zzjjjVar = zzg;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzf);
                            zzg = zzjjjVar;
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

    public final zzjhx zzb() {
        return this.zze;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb = str;
    }

    public final /* synthetic */ void zze(zzjhx zzjhxVar) {
        this.zze = zzjhxVar;
    }
}
