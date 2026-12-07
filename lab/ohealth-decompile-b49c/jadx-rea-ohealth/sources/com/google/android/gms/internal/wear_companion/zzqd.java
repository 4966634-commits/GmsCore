package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzqd extends zzjjo implements zzjlh {
    private static final zzqd zzg;
    private static volatile zzjlo zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzqd zzqdVar = new zzqd();
        zzg = zzqdVar;
        zzjjo.zzaw(zzqd.class, zzqdVar);
    }

    private zzqd() {
    }

    public final zzqa zza() {
        zzqa zzqaVar;
        int i = this.zze;
        zzqa zzqaVar2 = zzqa.TETHER_FEATURE_UNKNOWN;
        switch (i) {
            case 0:
                zzqaVar = zzqa.TETHER_FEATURE_UNKNOWN;
                break;
            case 1:
                zzqaVar = zzqa.TETHER_FEATURE_LICENSE_SYNC;
                break;
            case 2:
                zzqaVar = zzqa.TETHER_FEATURE_CALENDAR_SYNC;
                break;
            case 3:
                zzqaVar = zzqa.TETHER_FEATURE_CONTACTS_SYNC;
                break;
            case 4:
                zzqaVar = zzqa.TETHER_FEATURE_LANGUAGE_SYNC;
                break;
            case 5:
                zzqaVar = zzqa.TETHER_FEATURE_TIME_SYNC;
                break;
            case 6:
                zzqaVar = zzqa.TETHER_FEATURE_COMPANION_CALL_MODULE;
                break;
            case 7:
                zzqaVar = zzqa.TETHER_FEATURE_MEDIA_CONTROL;
                break;
            case 8:
                zzqaVar = zzqa.TETHER_FEATURE_NOTIFICATION_BRIDGING;
                break;
            case 9:
                zzqaVar = zzqa.TETHER_FEATURE_RE_AUTH;
                break;
            case 10:
                zzqaVar = zzqa.TETHER_FEATURE_RESTORE;
                break;
            case 11:
                zzqaVar = zzqa.TETHER_FEATURE_PHONE_SWITCHING;
                break;
            case 12:
                zzqaVar = zzqa.TETHER_FEATURE_FIND_MY_PHONE;
                break;
            case 13:
                zzqaVar = zzqa.TETHER_FEATURE_REMOTE_INTENTS;
                break;
            case 14:
                zzqaVar = zzqa.TETHER_FEATURE_OAUTH;
                break;
            case 15:
                zzqaVar = zzqa.TETHER_FEATURE_SYSTEM_SETTINGS_SYNC;
                break;
            case 16:
                zzqaVar = zzqa.DEVICE_POLICY_IS_SUPERVISED;
                break;
            default:
                zzqaVar = null;
                break;
        }
        return zzqaVar == null ? zzqa.UNRECOGNIZED : zzqaVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzpx.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzqd();
            case 2:
                return new zzpy(bArr);
            case 3:
                return zzjjo.zzax(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zze", "zzf"});
            case 4:
                return zzg;
            case 5:
                zzjlo zzjloVar = zzh;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzqd.class) {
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

    public final zzqc zzb() {
        int i = this.zzf;
        zzqc zzqcVar = zzqc.STATUS_UNKNOWN;
        zzqc zzqcVar2 = i != 0 ? i != 1 ? i != 2 ? null : zzqc.STATUS_DISABLED : zzqc.STATUS_ENABLED : zzqc.STATUS_UNKNOWN;
        return zzqcVar2 == null ? zzqc.UNRECOGNIZED : zzqcVar2;
    }
}
