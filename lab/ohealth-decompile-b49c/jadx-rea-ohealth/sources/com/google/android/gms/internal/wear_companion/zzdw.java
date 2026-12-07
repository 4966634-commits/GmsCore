package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdw extends zzjjo implements zzjlh {
    private static final zzdw zzn;
    private static volatile zzjlo zzo;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;

    static {
        zzdw zzdwVar = new zzdw();
        zzn = zzdwVar;
        zzjjo.zzaw(zzdw.class, zzdwVar);
    }

    private zzdw() {
    }

    public static zzdw zzl(byte[] bArr) throws zzjkj {
        return (zzdw) zzjjo.zzaI(zzn, bArr);
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjo
    public final Object zzaP(int i, Object obj, Object obj2) {
        zzjlo zzjjjVar;
        int[] iArr = zzdu.zza;
        byte[] bArr = null;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return new zzdw();
            case 2:
                return new zzdv(bArr);
            case 3:
                return zzjjo.zzax(zzn, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001င\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004င\u0003\u0005င\u0004\u0006ဌ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
            case 4:
                return zzn;
            case 5:
                zzjlo zzjloVar = zzo;
                if (zzjloVar != null) {
                    return zzjloVar;
                }
                synchronized (zzdw.class) {
                    try {
                        zzjjjVar = zzo;
                        if (zzjjjVar == null) {
                            zzjjjVar = new zzjjj(zzn);
                            zzo = zzjjjVar;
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

    public final zzeh zzb() {
        int i = this.zzf;
        zzeh zzehVar = zzeh.CHARGING_STATUS_UNKNOWN;
        zzeh zzehVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzeh.CHARGING_STATUS_FULL : zzeh.CHARGING_STATUS_NOT_CHARGING : zzeh.CHARGING_STATUS_DISCHARGING : zzeh.CHARGING_STATUS_CHARGING : zzeh.CHARGING_STATUS_UNKNOWN;
        return zzehVar2 == null ? zzeh.UNRECOGNIZED : zzehVar2;
    }

    public final zzej zzc() {
        int i = this.zzg;
        zzej zzejVar = zzej.POWER_SOURCE_TYPE_NONE;
        zzej zzejVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzej.POWER_SOURCE_TYPE_WIRELESS : zzej.POWER_SOURCE_TYPE_DOCK : zzej.POWER_SOURCE_TYPE_USB : zzej.POWER_SOURCE_TYPE_AC : zzej.POWER_SOURCE_TYPE_NONE;
        return zzejVar2 == null ? zzej.UNRECOGNIZED : zzejVar2;
    }

    public final int zzd() {
        return this.zzh;
    }

    public final int zze() {
        return this.zzi;
    }

    public final zzdt zzg() {
        int i = this.zzj;
        zzdt zzdtVar = zzdt.BATTERY_SAVER_MODE_NONE;
        zzdt zzdtVar2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzdt.BATTERY_SAVER_MODE_CUSTOM : zzdt.BATTERY_SAVER_MODE_TIME_ONLY : zzdt.BATTERY_SAVER_MODE_TRADITIONAL_WATCH : zzdt.BATTERY_SAVER_MODE_LIGHT : zzdt.BATTERY_SAVER_MODE_NONE;
        return zzdtVar2 == null ? zzdt.UNRECOGNIZED : zzdtVar2;
    }

    public final boolean zzh() {
        return (this.zzb & 64) != 0;
    }

    public final long zzi() {
        return this.zzk;
    }

    public final long zzj() {
        return this.zzl;
    }

    public final long zzk() {
        return this.zzm;
    }
}
