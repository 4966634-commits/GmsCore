package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcoc implements zzckc {
    public static final zzcoc zza;
    public static final zzcoc zzb;
    public static final zzcoc zzc;
    public static final zzcoc zzd;
    public static final zzcoc zze;
    public static final zzcoc zzf;
    public static final zzcoc zzg;
    public static final zzcoc zzh;
    public static final zzcoc zzi;
    private static final /* synthetic */ zzcoc[] zzl;
    private static final /* synthetic */ EnumEntries zzm;
    private final String zzj;
    private final String zzk;

    static {
        zzcoc zzcocVar = new zzcoc("NOTIFICATION_BRIDGED", 0, "notification-bridged", "Number of notifications bridged to watch from Companion");
        zza = zzcocVar;
        zzcoc zzcocVar2 = new zzcoc("NOTIFICATION_BRIDGED_WITH_ASSET", 1, "notification-bridged-asset", "Number of notifications bridged to watch from Companion that contains an asset (excluding icons)");
        zzb = zzcocVar2;
        zzcoc zzcocVar3 = new zzcoc("NOTIFICATION_BRIDGED_WITH_ASSET_RESIZED_SUCCESS", 2, "notification-bridged-asset-resized-success", "Number of notification assets bridged to watch from Companion that has successfully been scaled down");
        zzc = zzcocVar3;
        zzcoc zzcocVar4 = new zzcoc("NOTIFICATION_BRIDGED_WITH_ASSET_RESIZED_FAILURE", 3, "notification-bridged-asset-resized-failure", "Number of notification assets bridged to watch from Companion that has unsuccessfully been scaled down");
        zzd = zzcocVar4;
        zzcoc zzcocVar5 = new zzcoc("NOTIFICATION_BRIDGED_WITH_ASSET_COMPRESSION_SUCCESS", 4, "notification-bridged-asset-compression-success", "Number of notification assets bridged to watch from Companion that has been successfully compressed");
        zze = zzcocVar5;
        zzcoc zzcocVar6 = new zzcoc("NOTIFICATION_BRIDGED_WITH_ASSET_COMPRESSION_FAILURE", 5, "notification-bridged-asset-compression-failure", "Number of notification assets bridged to watch from Companion that has been unsuccessfully compressed");
        zzf = zzcocVar6;
        zzcoc zzcocVar7 = new zzcoc("NOTIFICATION_FILTERED_DUPLICATE_UPDATE", 6, "notification-filtered-duplicate-update", "Number of notifications filtered as the notification received was a duplicate update");
        zzg = zzcocVar7;
        zzcoc zzcocVar8 = new zzcoc("NOTIFICATION_NULL_APP_NAME", 7, "notification-null-app-name", "Number of notifications for which the app name is null");
        zzh = zzcocVar8;
        zzcoc zzcocVar9 = new zzcoc("NOTIFICATION_RON", 8, "notification-ron", "Number of RON notifications in Companion");
        zzi = zzcocVar9;
        zzcoc[] zzcocVarArr = {zzcocVar, zzcocVar2, zzcocVar3, zzcocVar4, zzcocVar5, zzcocVar6, zzcocVar7, zzcocVar8, zzcocVar9};
        zzl = zzcocVarArr;
        zzm = EnumEntriesKt.enumEntries(zzcocVarArr);
    }

    private zzcoc(String str, int i, String str2, String str3) {
        this.zzj = str2;
        this.zzk = str3;
    }

    public static zzcoc[] values() {
        return (zzcoc[]) zzl.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzj;
    }
}
