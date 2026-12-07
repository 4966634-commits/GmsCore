package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcoa implements zzckc {
    public static final zzcoa zza;
    public static final zzcoa zzb;
    public static final zzcoa zzc;
    public static final zzcoa zzd;
    private static final /* synthetic */ zzcoa[] zzg;
    private static final /* synthetic */ EnumEntries zzh;
    private final String zze;
    private final String zzf;

    static {
        zzcoa zzcoaVar = new zzcoa("EXPERIENCE_API_SET_APP_THEME", 0, "experience-api-set-app-theme", "Number of times set app theme is called in experience api");
        zza = zzcoaVar;
        zzcoa zzcoaVar2 = new zzcoa("EXPERIENCE_API_GET_APP_THEME", 1, "experience-api-get-app-theme", "Number of times get app theme is called in experience api");
        zzb = zzcoaVar2;
        zzcoa zzcoaVar3 = new zzcoa("EXPERIENCE_API_GET_CANONICAL_APP_THEME", 2, "experience-api-get-canonical-app-theme", "Number of times get canonical app theme is called in experience api");
        zzc = zzcoaVar3;
        zzcoa zzcoaVar4 = new zzcoa("EXPERIENCE_API_SET_MATERIAL_3_EXPERIENCE", 3, "experience-api-set-material-3-experience", "Number of times material 3 experience is being set through set app theme");
        zzd = zzcoaVar4;
        zzcoa[] zzcoaVarArr = {zzcoaVar, zzcoaVar2, zzcoaVar3, zzcoaVar4};
        zzg = zzcoaVarArr;
        zzh = EnumEntriesKt.enumEntries(zzcoaVarArr);
    }

    private zzcoa(String str, int i, String str2, String str3) {
        this.zze = str2;
        this.zzf = str3;
    }

    public static zzcoa[] values() {
        return (zzcoa[]) zzg.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zze;
    }
}
