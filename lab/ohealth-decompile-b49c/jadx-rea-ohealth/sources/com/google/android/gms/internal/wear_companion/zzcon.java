package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcon implements zzckc {
    public static final zzcon zza;
    public static final zzcon zzb;
    public static final zzcon zzc;
    public static final zzcon zzd;
    private static final /* synthetic */ zzcon[] zzg;
    private static final /* synthetic */ EnumEntries zzh;
    private final String zze;
    private final String zzf;

    static {
        zzcon zzconVar = new zzcon("CONNECTED_WIFI_SYNC_SUCCESS", 0, "connected-wifi-sync-success", "Number of times wifi sync of network configured on phone successfully syncs to the watch");
        zza = zzconVar;
        zzcon zzconVar2 = new zzcon("CONNECTED_WIFI_SYNC_FAILURE", 1, "connected-wifi-sync-failure", "Number of times wifi sync of network configured on phone fails to sync to the watch");
        zzb = zzconVar2;
        zzcon zzconVar3 = new zzcon("SELECTED_WIFI_SYNC_SUCCESS", 2, "selected-wifi-sync-success", "Number of times selected wifi network sync from wifi step is successful");
        zzc = zzconVar3;
        zzcon zzconVar4 = new zzcon("SELECTED_WIFI_SYNC_FAILURE", 3, "selected-wifi-sync-failure", "Number of times selected wifi network sync from wifi step fails");
        zzd = zzconVar4;
        zzcon[] zzconVarArr = {zzconVar, zzconVar2, zzconVar3, zzconVar4};
        zzg = zzconVarArr;
        zzh = EnumEntriesKt.enumEntries(zzconVarArr);
    }

    private zzcon(String str, int i, String str2, String str3) {
        this.zze = str2;
        this.zzf = str3;
    }

    public static zzcon[] values() {
        return (zzcon[]) zzg.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zze;
    }
}
