package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzrh extends zzjjo implements zzjlh {
    private static final zzrh zze;
    private static volatile zzjlo zzf;
    private zzjkg zzb = zzjjo.zzaF();

    static {
        zzrh zzrhVar = new zzrh();
        zze = zzrhVar;
        zzjjo.zzaw(zzrh.class, zzrhVar);
    }

    private zzrh() {
    }

    public static zzrg zza() {
        return (zzrg) zze.zzar();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzrc.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzrh();
            case 2:
                return new zzrg(bArr);
            case 3:
                return zzjjo.zzax(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"zzb"});
            case 4:
                return zze;
            case 5:
                zzjlo zzjloVar = zzf;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzrh.class) {
                    try {
                        zzjjjVar = zzf;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zze);
                            zzf = zzjjjVar;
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
        zzjkg zzjkgVar = this.zzb;
        if (!zzjkgVar.zza()) {
            this.zzb = zzjjo.zzaG(zzjkgVar);
        }
        this.zzb.add(str);
    }
}
