package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcnw implements zzckc {
    public static final zzcnw zza;
    public static final zzcnw zzb;
    private static final /* synthetic */ zzcnw[] zze;
    private static final /* synthetic */ EnumEntries zzf;
    private final String zzc;
    private final String zzd;

    static {
        zzcnw zzcnwVar = new zzcnw("RETRIEVE_ANDROID_ID_SUCCESS", 0, "app-install-oobe-android-id-available", "Number of times app install step in OOBE was android id available.");
        zza = zzcnwVar;
        zzcnw zzcnwVar2 = new zzcnw("RETRIEVE_ANDROID_ID_FAILURE", 1, "app-install-oobe-android-id-unavailable", "Number of times app install step in OOBE was android id unavailable.");
        zzb = zzcnwVar2;
        zzcnw[] zzcnwVarArr = {zzcnwVar, zzcnwVar2};
        zze = zzcnwVarArr;
        zzf = EnumEntriesKt.enumEntries(zzcnwVarArr);
    }

    private zzcnw(String str, int i, String str2, String str3) {
        this.zzc = str2;
        this.zzd = str3;
    }

    public static zzcnw[] values() {
        return (zzcnw[]) zze.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzc;
    }
}
