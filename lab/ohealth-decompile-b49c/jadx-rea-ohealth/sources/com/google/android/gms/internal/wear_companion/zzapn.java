package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzapn extends zzjjo implements zzjlh {
    private static final zzapn zzf;
    private static volatile zzjlo zzg;
    private int zzb;
    private int zze;

    static {
        zzapn zzapnVar = new zzapn();
        zzf = zzapnVar;
        zzjjo.zzaw(zzapn.class, zzapnVar);
    }

    private zzapn() {
    }

    public static zzapn zzb(byte[] bArr) throws zzjkj {
        return (zzapn) zzjjo.zzaI(zzf, bArr);
    }

    public static zzapm zzc() {
        return (zzapm) zzf.zzar();
    }

    public final zzapp zza() {
        zzapp zzappVar;
        int i = this.zze;
        zzapp zzappVar2 = zzapp.RESULT_UNKNOWN;
        switch (i) {
            case 0:
                zzappVar = zzapp.RESULT_UNKNOWN;
                break;
            case 1:
                zzappVar = zzapp.RESULT_SUCCESS;
                break;
            case 2:
                zzappVar = zzapp.RESULT_FAILURE_REASON_UNKNOWN;
                break;
            case 3:
                zzappVar = zzapp.RESULT_FAILURE_USAGE_DATA_NOT_FETCHED;
                break;
            case 4:
                zzappVar = zzapp.RESULT_FAILURE_USAGE_DATA_PROVIDER_DOES_NOT_EXIST;
                break;
            case 5:
                zzappVar = zzapp.RESULT_FAILURE_USAGE_DATA_PROVIDER_NOT_AVAILABLE;
                break;
            case 6:
                zzappVar = zzapp.RESULT_FAILURE_PARSING_REQUEST;
                break;
            default:
                zzappVar = null;
                break;
        }
        return zzappVar == null ? zzapp.UNRECOGNIZED : zzappVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzapl.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzapn();
            case 2:
                return new zzapm(bArr);
            case 3:
                return zzjjo.zzax(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zzb", "zze"});
            case 4:
                return zzf;
            case 5:
                zzjlo zzjloVar = zzg;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzapn.class) {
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

    public final /* synthetic */ void zzd(zzapp zzappVar) {
        this.zze = zzappVar.zza();
        this.zzb |= 1;
    }
}
