package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzbia {
    public static final zzbia zza;
    public static final zzbia zzb;
    private static final /* synthetic */ zzbia[] zzc;
    private static final /* synthetic */ EnumEntries zzd;

    static {
        zzbia zzbiaVar = new zzbia("MODIFIED", 0);
        zza = zzbiaVar;
        zzbia zzbiaVar2 = new zzbia("NOTHING_TO_DO", 1);
        zzb = zzbiaVar2;
        zzbia[] zzbiaVarArr = {zzbiaVar, zzbiaVar2};
        zzc = zzbiaVarArr;
        zzd = EnumEntriesKt.enumEntries(zzbiaVarArr);
    }

    private zzbia(String str, int i) {
    }

    public static zzbia[] values() {
        return (zzbia[]) zzc.clone();
    }
}
