package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzfxu {
    public static final zzfxt zza;
    public static final zzfxu zzb;
    public static final zzfxu zzc;
    public static final zzfxu zzd;
    public static final zzfxu zze;
    public static final zzfxu zzf;
    public static final zzfxu zzg;
    public static final zzfxu zzh;
    public static final zzfxu zzi;
    public static final zzfxu zzj;
    public static final zzfxu zzk;
    public static final zzfxu zzl;
    public static final zzfxu zzm;
    private static final /* synthetic */ zzfxu[] zzo;
    private static final /* synthetic */ EnumEntries zzp;
    private final int zzn;

    static {
        zzfxu zzfxuVar = new zzfxu("EVENT_TYPE_UNKNOWN", 0, 0);
        zzb = zzfxuVar;
        zzfxu zzfxuVar2 = new zzfxu("EVENT_TYPE_ACCOUNT_DEEPLINK", 1, 1);
        zzc = zzfxuVar2;
        zzfxu zzfxuVar3 = new zzfxu("EVENT_TYPE_OTA_NOTIFICATION", 2, 2);
        zzd = zzfxuVar3;
        zzfxu zzfxuVar4 = new zzfxu("EVENT_TYPE_PHOTO_PICKER_DEEPLINK", 3, 3);
        zze = zzfxuVar4;
        zzfxu zzfxuVar5 = new zzfxu("EVENT_TYPE_BATTERY_FULLY_CHARGED", 4, 4);
        zzf = zzfxuVar5;
        zzfxu zzfxuVar6 = new zzfxu("EVENT_TYPE_WATCH_OFF_CHARGER", 5, 5);
        zzg = zzfxuVar6;
        zzfxu zzfxuVar7 = new zzfxu("EVENT_TYPE_SEND_SMS", 6, 6);
        zzh = zzfxuVar7;
        zzfxu zzfxuVar8 = new zzfxu("EVENT_TYPE_LOCALE_SETTINGS_DEEPLINK", 7, 7);
        zzi = zzfxuVar8;
        zzfxu zzfxuVar9 = new zzfxu("EVENT_TYPE_COMPANION_APP_UPGRADE_REQUEST", 8, 8);
        zzj = zzfxuVar9;
        zzfxu zzfxuVar10 = new zzfxu("EVENT_TYPE_START_REMOTE_ACTIVITY", 9, 9);
        zzk = zzfxuVar10;
        zzfxu zzfxuVar11 = new zzfxu("EVENT_TYPE_CHARGING_ERROR", 10, 10);
        zzl = zzfxuVar11;
        zzfxu zzfxuVar12 = new zzfxu("EVENT_TYPE_NOTIFICATION_COOLDOWN_DEEPLINK", 11, 11);
        zzm = zzfxuVar12;
        zzfxu[] zzfxuVarArr = {zzfxuVar, zzfxuVar2, zzfxuVar3, zzfxuVar4, zzfxuVar5, zzfxuVar6, zzfxuVar7, zzfxuVar8, zzfxuVar9, zzfxuVar10, zzfxuVar11, zzfxuVar12};
        zzo = zzfxuVarArr;
        zzp = EnumEntriesKt.enumEntries(zzfxuVarArr);
        zza = new zzfxt(null);
    }

    private zzfxu(String str, int i, int i2) {
        this.zzn = i2;
    }

    public static zzfxu[] values() {
        return (zzfxu[]) zzo.clone();
    }

    public final int zza() {
        return this.zzn;
    }
}
