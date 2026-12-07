package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.StepType;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class zzgnn {
    public static final zzgnn zza = new zzgnn();
    private static final List zzb;
    private static final List zzc;
    private static final List zzd;
    private static final List zze;
    private static final List zzf;
    private static final List zzg;
    private static final List zzh;
    private static final List zzi;

    static {
        StepType stepType = StepType.WATCH_CONNECTION;
        StepType stepType2 = StepType.PHONE_SWITCHING;
        StepType stepType3 = StepType.GOOGLE_ACCOUNTS;
        StepType stepType4 = StepType.GMS_CHECK_IN;
        StepType stepType5 = StepType.SECONDARY_TERMS_OF_SERVICE;
        StepType stepType6 = StepType.RESTORE;
        StepType stepType7 = StepType.GOOGLE_ASSISTANT;
        StepType stepType8 = StepType.LOCK_SCREEN;
        StepType stepType9 = StepType.APP_INSTALL;
        StepType stepType10 = StepType.CDM_PERMISSION_SYNC_CONSENT;
        StepType stepType11 = StepType.DISABLE_BATTERY_OPTIMIZATION;
        StepType stepType12 = StepType.CALENDAR_PERMISSION;
        StepType stepType13 = StepType.CONTACTS_PERMISSION;
        StepType stepType14 = StepType.PHONE_PERMISSION;
        StepType stepType15 = StepType.SMS_PERMISSION;
        StepType stepType16 = StepType.NOTIFICATION_ACCESS;
        StepType stepType17 = StepType.DAY_ZERO_OTA_UPDATE;
        StepType stepType18 = StepType.DONE;
        zzb = CollectionsKt.listOf((Object[]) new StepType[]{stepType, stepType2, stepType3, stepType4, stepType5, stepType6, stepType7, stepType8, stepType9, stepType10, stepType11, stepType12, stepType13, stepType14, stepType15, stepType16, stepType17, stepType18});
        zzc = CollectionsKt.listOf((Object[]) new StepType[]{stepType, stepType8, stepType10, stepType11, stepType12, stepType13, stepType14, stepType15, stepType16, stepType18});
        zzd = CollectionsKt.listOf((Object[]) new StepType[]{stepType, StepType.WIFI_CONNECTION, stepType3, stepType4, stepType17, stepType18});
        StepType stepType19 = StepType.TERMS_OF_SERVICE;
        StepType stepType20 = StepType.BLUETOOTH_PERMISSION;
        StepType stepType21 = StepType.LOCATION_PERMISSION;
        StepType stepType22 = StepType.DISCOVERY;
        StepType stepType23 = StepType.PAIRING;
        StepType stepType24 = StepType.COMPANION_DEVICE_MANAGER_ASSOCIATION;
        zze = CollectionsKt.listOf((Object[]) new StepType[]{stepType19, stepType20, stepType21, stepType22, stepType23, stepType24});
        zzf = CollectionsKt.listOf((Object[]) new StepType[]{stepType19, stepType20, StepType.CDM_DISCOVERY, stepType23});
        zzg = CollectionsKt.listOf((Object[]) new StepType[]{stepType19, stepType20, stepType24});
        zzh = CollectionsKt.listOf((Object[]) new StepType[]{stepType19, stepType20, stepType23, stepType24});
        zzi = CollectionsKt.listOf((Object[]) new StepType[]{stepType19, StepType.EMULATOR_CONNECTION, stepType3, stepType11, stepType12, stepType13, stepType14, stepType15, stepType16});
    }

    private zzgnn() {
    }

    public final List zza() {
        return zzb;
    }

    public final List zzb() {
        return zzd;
    }

    public final List zzc() {
        return zze;
    }

    public final List zzd() {
        return zzf;
    }

    public final List zze() {
        return zzg;
    }

    public final List zzf() {
        return zzh;
    }

    public final List zzg() {
        return zzi;
    }
}
