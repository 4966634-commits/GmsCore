package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcnz implements zzbpk, zzckc {
    public static final zzcnz zza;
    public static final zzcnz zzb;
    public static final zzcnz zzc;
    public static final zzcnz zzd;
    public static final zzcnz zze;
    public static final zzcnz zzf;
    private static final /* synthetic */ zzcnz[] zzi;
    private static final /* synthetic */ EnumEntries zzj;
    private final String zzg;
    private final String zzh;

    static {
        zzcnz zzcnzVar = new zzcnz("VOIP_ACTIONS_INITIALIZED_COUNT", 0, "contact-sync-voip-actions-initialized-count", "Total voip actions count fetched from contacts xml file");
        zza = zzcnzVar;
        zzcnz zzcnzVar2 = new zzcnz("VOIP_ACTIONS_CACHED_COUNT", 1, "contact-sync-voip-actions-cached-count", "Total voip actions count in the contactsMimeTypes cache");
        zzb = zzcnzVar2;
        zzcnz zzcnzVar3 = new zzcnz("COMPANION_CONTACTS_SYNC_FINISHED_RAW_CONTACTS_COUNT", 2, "contact-sync-finished-cp2-raw-contacts-count", "Number of raw contacts in phone CP2 after sync finished");
        zzc = zzcnzVar3;
        zzcnz zzcnzVar4 = new zzcnz("COMPANION_CONTACTS_SYNC_FINISHED_DATAITEMS_COUNT", 3, "contact-sync-finished-dataitem-raw-contacts-count", "Number of data items in phone after sync finished");
        zzd = zzcnzVar4;
        zzcnz zzcnzVar5 = new zzcnz("SYNCED_LOW_RES_PHOTO_SIZE", 4, "contact-sync-synced-low-res-photo-size", "Byte size of low res photos synced");
        zze = zzcnzVar5;
        zzcnz zzcnzVar6 = new zzcnz("SYNCED_HIGH_RES_PHOTO_SIZE", 5, "contact-sync-synced-high-res-photo-size", "Byte size of high res photos synced");
        zzf = zzcnzVar6;
        zzcnz[] zzcnzVarArr = {zzcnzVar, zzcnzVar2, zzcnzVar3, zzcnzVar4, zzcnzVar5, zzcnzVar6};
        zzi = zzcnzVarArr;
        zzj = EnumEntriesKt.enumEntries(zzcnzVarArr);
    }

    private zzcnz(String str, int i, String str2, String str3) {
        this.zzg = str2;
        this.zzh = str3;
    }

    public static zzcnz[] values() {
        return (zzcnz[]) zzi.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpk
    public final String zza() {
        return "companion-sdk-android:".concat(String.valueOf(this.zzg));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbpk
    public final zzbpl zzc() {
        return zzbpl.zza;
    }
}
