package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import androidx.health.connect.client.records.metadata.DeviceTypes;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzfna {
    public static final zzfna zza;
    public static final zzfna zzb;
    public static final zzfna zzc;
    public static final zzfna zzd;
    public static final zzfna zze;
    public static final zzfna zzf;
    private static final /* synthetic */ zzfna[] zzh;
    private static final /* synthetic */ EnumEntries zzi;
    private final List zzg;

    static {
        zzfna zzfnaVar = new zzfna("CALENDAR", 0, CollectionsKt.listOf("android.permission.READ_CALENDAR"));
        zza = zzfnaVar;
        zzfna zzfnaVar2 = new zzfna("CONTACTS", 1, CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"}));
        zzb = zzfnaVar2;
        zzfna zzfnaVar3 = new zzfna("LOCATION", 2, CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}));
        zzc = zzfnaVar3;
        zzfna zzfnaVar4 = new zzfna("BLUETOOTH", 3, Build.VERSION.SDK_INT >= 31 ? CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}) : CollectionsKt.emptyList());
        zzd = zzfnaVar4;
        zzfna zzfnaVar5 = new zzfna(DeviceTypes.PHONE, 4, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_PHONE_STATE", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG"}), (Iterable) CollectionsKt.listOf("android.permission.ANSWER_PHONE_CALLS")));
        zze = zzfnaVar5;
        zzfna zzfnaVar6 = new zzfna("SMS", 5, CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_SMS", "android.permission.SEND_SMS"}));
        zzf = zzfnaVar6;
        zzfna[] zzfnaVarArr = {zzfnaVar, zzfnaVar2, zzfnaVar3, zzfnaVar4, zzfnaVar5, zzfnaVar6};
        zzh = zzfnaVarArr;
        zzi = EnumEntriesKt.enumEntries(zzfnaVarArr);
    }

    private zzfna(String str, int i, List list) {
        this.zzg = list;
    }

    public static zzfna[] values() {
        return (zzfna[]) zzh.clone();
    }

    public final List zza() {
        return this.zzg;
    }
}
