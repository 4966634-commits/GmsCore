package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaza extends zzjjo implements zzjlh {
    private static final zzaza zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private zzazu zze;

    static {
        zzaza zzazaVar = new zzaza();
        zzf = zzazaVar;
        zzjjo.zzaw(zzaza.class, zzazaVar);
    }

    private zzaza() {
    }

    public static zzaza zzc(byte[] bArr) throws zzjkj {
        return (zzaza) zzjjo.zzaI(zzf, bArr);
    }

    public static zzayz zzd() {
        return (zzayz) zzf.zzar();
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzayy.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzaza();
            case 2:
                return new zzayz(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzaza.class) {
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

    public final zzazu zzb() {
        zzazu zzazuVar = this.zze;
        return zzazuVar == null ? zzazu.zzd() : zzazuVar;
    }

    public final /* synthetic */ void zze(zzazu zzazuVar) {
        zzazuVar.getClass();
        this.zze = zzazuVar;
        this.zzb |= 1;
    }
}
