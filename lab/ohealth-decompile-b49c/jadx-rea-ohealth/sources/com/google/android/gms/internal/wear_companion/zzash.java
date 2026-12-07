package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzash extends zzjjo implements zzjlh {
    private static final zzash zzf;
    private static volatile zzjlo zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzash zzashVar = new zzash();
        zzf = zzashVar;
        zzjjo.zzaw(zzash.class, zzashVar);
    }

    private zzash() {
    }

    public static zzasg zzb() {
        return (zzasg) zzf.zzar();
    }

    public final zzarg zza() {
        return this.zzb == 2 ? (zzarg) this.zze : zzarg.zzd();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzasf.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzash();
            case 2:
                return new zzasg(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"zze", "zzb", zzatk.class, zzarg.class, zzaqq.class, zzaug.class, zzaqt.class, zzatn.class, zzavo.class});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzash.class) {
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

    public final /* synthetic */ void zzc(zzatk zzatkVar) {
        zzatkVar.getClass();
        this.zze = zzatkVar;
        this.zzb = 1;
    }

    public final /* synthetic */ void zzd(zzarg zzargVar) {
        zzargVar.getClass();
        this.zze = zzargVar;
        this.zzb = 2;
    }

    public final /* synthetic */ void zze(zzaqq zzaqqVar) {
        zzaqqVar.getClass();
        this.zze = zzaqqVar;
        this.zzb = 3;
    }

    public final /* synthetic */ void zzg(zzaug zzaugVar) {
        zzaugVar.getClass();
        this.zze = zzaugVar;
        this.zzb = 4;
    }

    public final /* synthetic */ void zzh(zzatn zzatnVar) {
        zzatnVar.getClass();
        this.zze = zzatnVar;
        this.zzb = 6;
    }

    public final /* synthetic */ void zzi(zzavo zzavoVar) {
        zzavoVar.getClass();
        this.zze = zzavoVar;
        this.zzb = 7;
    }
}
