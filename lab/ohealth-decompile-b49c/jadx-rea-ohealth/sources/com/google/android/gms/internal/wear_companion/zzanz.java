package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
public final class zzanz extends zzjjo implements zzjlh {
    private static final zzanz zzh;
    private static volatile zzjlo zzi;
    private int zzb;
    private long zzf;
    private zzjkg zze = zzjjo.zzaF();
    private String zzg = "";

    static {
        zzanz zzanzVar = new zzanz();
        zzh = zzanzVar;
        zzjjo.zzaw(zzanz.class, zzanzVar);
    }

    private zzanz() {
    }

    public static zzanz zzc(byte[] bArr) throws zzjkj {
        return (zzanz) zzjjo.zzaI(zzh, bArr);
    }

    public static zzany zzd() {
        return (zzany) zzh.zzar();
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzanx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzanz();
            case 2:
                return new zzany(bArr);
            case 3:
                return zzjjo.zzax(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဃ\u0000\u0003ဈ\u0001", new Object[]{"zzb", "zze", zzanw.class, "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                zzjlo zzjloVar = zzi;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzanz.class) {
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
        return this.zzf;
    }

    public final /* synthetic */ void zze(zzanw zzanwVar) {
        zzanwVar.getClass();
        zzjkg zzjkgVar = this.zze;
        if (!zzjkgVar.zza()) {
            this.zze = zzjjo.zzaG(zzjkgVar);
        }
        this.zze.add(zzanwVar);
    }

    public final /* synthetic */ void zzg(long j) {
        this.zzb |= 1;
        this.zzf = j;
    }

    public final /* synthetic */ void zzh(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzg = str;
    }
}
