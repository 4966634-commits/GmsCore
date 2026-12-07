package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcny implements zzckc {
    public static final zzcny zzA;
    public static final zzcny zzB;
    private static final /* synthetic */ zzcny[] zzE;
    private static final /* synthetic */ EnumEntries zzF;
    public static final zzcny zza;
    public static final zzcny zzb;
    public static final zzcny zzc;
    public static final zzcny zzd;
    public static final zzcny zze;
    public static final zzcny zzf;
    public static final zzcny zzg;
    public static final zzcny zzh;
    public static final zzcny zzi;
    public static final zzcny zzj;
    public static final zzcny zzk;
    public static final zzcny zzl;
    public static final zzcny zzm;
    public static final zzcny zzn;
    public static final zzcny zzo;
    public static final zzcny zzp;
    public static final zzcny zzq;
    public static final zzcny zzr;
    public static final zzcny zzs;
    public static final zzcny zzt;
    public static final zzcny zzu;
    public static final zzcny zzv;
    public static final zzcny zzw;
    public static final zzcny zzx;
    public static final zzcny zzy;
    public static final zzcny zzz;
    private final String zzC;
    private final String zzD;

    static {
        zzcny zzcnyVar = new zzcny("COMPANION_CONTACT_SYNC_FINISHED", 0, "contact-sync-finished", "Number of times contact syncing in Companion finishes a sync");
        zza = zzcnyVar;
        zzcny zzcnyVar2 = new zzcny("COMPANION_CONTACT_SYNC_INFO_DATA_ITEM_OUT_OF_DATE", 1, "contact-sync-info-data-item-out-of-date", "Number of times the info data item was out-of-date during contact sync");
        zzb = zzcnyVar2;
        zzcny zzcnyVar3 = new zzcny("COMPANION_CONTACT_SYNC_INFO_DATA_ITEM_UP_TO_DATE", 2, "contact-sync-info-data-item-up-to-date", "Number of times the info data item was up-to-date during contact sync");
        zzc = zzcnyVar3;
        zzcny zzcnyVar4 = new zzcny("COMPANION_CONTACT_SYNC_PROFILE_CONTACT_FINISHED", 3, "contact-sync-profile-contact-finished", "Number of times profile contact syncing in Companion finishes a sync");
        zzd = zzcnyVar4;
        zzcny zzcnyVar5 = new zzcny("COMPANION_CONTACT_SYNC_PERMISSION_DENIED", 4, "contact-sync-permission-denied", "Number of times contact sync permission denied");
        zze = zzcnyVar5;
        zzcny zzcnyVar6 = new zzcny("COMPANION_CONTACT_SYNC_RAW_CONTACT_UP_TO_DATE", 5, "contact-sync-raw-contact-up-to-date", "Number of times a raw contact up-to-date during raw contact sync");
        zzf = zzcnyVar6;
        zzcny zzcnyVar7 = new zzcny("COMPANION_CONTACT_SYNC_UPDATE_RAW_CONTACT_TRIGGERED", 6, "contact-sync-update-raw-contact-triggered", "Number of times raw contact update is triggered during contact sync in companion");
        zzg = zzcnyVar7;
        zzcny zzcnyVar8 = new zzcny("COMPANION_CONTACT_SYNC_UPDATE_RAW_CONTACT_FINISHED", 7, "contact-sync-update-raw-contact-finished", "Number of times raw contact update is finished during contact sync in companion");
        zzh = zzcnyVar8;
        zzcny zzcnyVar9 = new zzcny("COMPANION_CONTACT_SYNC_DELETE_RAW_CONTACT_FINISHED", 8, "contact-sync-delete-raw-contact-finished", "Number of times raw contact delete is finished during contact sync in companion");
        zzi = zzcnyVar9;
        zzcny zzcnyVar10 = new zzcny("COMPANION_CONTACT_SYNC_RAW_CONTACT_MATCHED", 9, "contact-sync-raw-contact-matched", "Number of times raw contacts are matched during raw contacts uptate");
        zzj = zzcnyVar10;
        zzcny zzcnyVar11 = new zzcny("COMPANION_CONTACT_SYNC_PERIODIC_FULL_SYNC_TRIGGERED", 10, "contact-sync-periodic-full-sync-triggered", "Number of times periodic full sync finished successfully");
        zzk = zzcnyVar11;
        zzcny zzcnyVar12 = new zzcny("COMPANION_CONTACT_SYNC_PERIODIC_FULL_SYNC_RESCHEDULED", 11, "contact-sync-periodic-full-sync-rescheduled", "Number of times periodic full sync rescheduled");
        zzl = zzcnyVar12;
        zzcny zzcnyVar13 = new zzcny("COMPANION_CONTACT_SYNC_PERIODIC_FULL_SYNC_WATCH_NOT_SUPPORTED", 12, "contact-sync-periodic-full-sync-watch-not-supported", "Number of times watch don't support periodic full sync");
        zzm = zzcnyVar13;
        zzcny zzcnyVar14 = new zzcny("COMPANION_CONTACT_SYNC_PERIODIC_FULL_SYNC_V2_WATCH_NOT_SUPPORTED", 13, "contact-sync-periodic-full-sync-v2-watch-not-supported", "Number of times watch don't support periodic full sync v2");
        zzn = zzcnyVar14;
        zzcny zzcnyVar15 = new zzcny("COMPANION_CONTACT_SYNC_PERIODIC_FULL_SYNC_WATCH_BATTERY_CONDITION_NOT_SATISFIED", 14, "contact-sync-periodic-full-sync-watch-battery-condition-not-satisfied", "Number of times periodic full sync rescheduled because watch battery condition not satisfied");
        zzo = zzcnyVar15;
        zzcny zzcnyVar16 = new zzcny("COMPANION_CONTACT_SYNC_INCREMENTAL_SYNC_ELIGIBLE", 15, "contact-sync-incremental-sync-eligible", "Number of times incremental sync condition is eligible");
        zzp = zzcnyVar16;
        zzcny zzcnyVar17 = new zzcny("COMPANION_CONTACT_SYNC_INCREMENTAL_SYNC_WATCH_IN_BATTERY_SAVER_MODE", 16, "contact-sync-incremental-sync-watch-in-battery-saver-mode", "Number of times incremental sync rescheduled because watch is in battery saver mode");
        zzq = zzcnyVar17;
        zzcny zzcnyVar18 = new zzcny("COMPANION_CONTACT_SYNC_INCREMENTAL_SYNC_WATCH_IN_BATTERY_CRITICAL_MODE", 17, "contact-sync-incremental-sync-watch-in-battery-critical-mode", "Number of times incremental sync rescheduled because watch is in battery critical mode");
        zzr = zzcnyVar18;
        zzcny zzcnyVar19 = new zzcny("COMPANION_CONTACT_SYNC_INCREMENTAL_SYNC_WATCH_IN_BEDTIME_MODE", 18, "contact-sync-incremental-full-sync-watch-in-bedtime-mode", "Number of times periodic full sync rescheduled because watch is in bedtime mode");
        zzs = zzcnyVar19;
        zzcny zzcnyVar20 = new zzcny("COMPANION_CONTACT_SYNC_MIME_TYPE_INITIALIZED", 19, "contact-sync-mime-type-initialized", "Number of times periodic full sync rescheduled because watch is in bedtime mode");
        zzt = zzcnyVar20;
        zzcny zzcnyVar21 = new zzcny("COMPANION_CONTACT_SYNC_MIME_TYPE_DATA_ROW_ADDED", 20, "contact-sync-mime-type-data-row-added", "Number of times 3p mime type data row added to the contact");
        zzu = zzcnyVar21;
        zzcny zzcnyVar22 = new zzcny("COMPANION_CONTACT_SYNC_HIGH_RES_PHOTO_FROM_SERVER_REQUESTED", 21, "contact-sync-high-res-photo-from-server-requested", "Number of times high res photo from server is requested during contact sync");
        zzv = zzcnyVar22;
        zzcny zzcnyVar23 = new zzcny("COMPANION_CONTACT_SYNC_WATCH_INSERTED_CONTACT_RECEIVED", 22, "contact-sync-watch-inserted-contact-received", "Number of times watch inserted contact is received");
        zzw = zzcnyVar23;
        zzcny zzcnyVar24 = new zzcny("COMPANION_CONTACT_SYNC_WATCH_INSERTED_CONTACT_SYNCED", 23, "contact-sync-watch-inserted-contact-synced", "Number of times watch inserted contact is synced");
        zzx = zzcnyVar24;
        zzcny zzcnyVar25 = new zzcny("COMPANION_CONTACT_SYNC_WATCH_UPDATED_CONTACT_RECEIVED", 24, "contact-sync-watch-updated-contact-received", "Number of times watch updated contact is received");
        zzy = zzcnyVar25;
        zzcny zzcnyVar26 = new zzcny("COMPANION_CONTACT_SYNC_WATCH_UPDATED_CONTACT_SYNCED", 25, "contact-sync-watch-updated-contact-synced", "Number of times watch updated contact is synced");
        zzz = zzcnyVar26;
        zzcny zzcnyVar27 = new zzcny("COMPANION_CONTACT_SYNC_WATCH_DELETED_CONTACT_RECEIVED", 26, "contact-sync-watch-deleted-contact-received", "Number of times watch deleted contact is received");
        zzA = zzcnyVar27;
        zzcny zzcnyVar28 = new zzcny("COMPANION_CONTACT_SYNC_WATCH_DELETED_CONTACT_SYNCED", 27, "contact-sync-watch-deleted-contact-synced", "Number of times watch deleted contact is synced");
        zzB = zzcnyVar28;
        zzcny[] zzcnyVarArr = {zzcnyVar, zzcnyVar2, zzcnyVar3, zzcnyVar4, zzcnyVar5, zzcnyVar6, zzcnyVar7, zzcnyVar8, zzcnyVar9, zzcnyVar10, zzcnyVar11, zzcnyVar12, zzcnyVar13, zzcnyVar14, zzcnyVar15, zzcnyVar16, zzcnyVar17, zzcnyVar18, zzcnyVar19, zzcnyVar20, zzcnyVar21, zzcnyVar22, zzcnyVar23, zzcnyVar24, zzcnyVar25, zzcnyVar26, zzcnyVar27, zzcnyVar28};
        zzE = zzcnyVarArr;
        zzF = EnumEntriesKt.enumEntries(zzcnyVarArr);
    }

    private zzcny(String str, int i, String str2, String str3) {
        this.zzC = str2;
        this.zzD = str3;
    }

    public static zzcny[] values() {
        return (zzcny[]) zzE.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzC;
    }
}
