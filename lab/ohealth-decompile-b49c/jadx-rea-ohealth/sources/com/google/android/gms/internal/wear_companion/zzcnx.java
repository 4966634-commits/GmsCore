package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzcnx implements zzckc {
    public static final zzcnx zza;
    public static final zzcnx zzb;
    public static final zzcnx zzc;
    public static final zzcnx zzd;
    private static final /* synthetic */ zzcnx[] zzg;
    private static final /* synthetic */ EnumEntries zzh;
    private final String zze;
    private final String zzf;

    static {
        zzcnx zzcnxVar = new zzcnx("BOND_LOSS_DETECTED", 0, "bond-loss-bond-loss-detected", "Number of times bond loss was detected by the bond loss listener");
        zza = zzcnxVar;
        zzcnx zzcnxVar2 = new zzcnx("BOND_LOSS_RECOVERY_DETECTED", 1, "bond-loss-bond-recovery-detected", "Number of times bond loss recovery was identified");
        zzb = zzcnxVar2;
        zzcnx zzcnxVar3 = new zzcnx("BOND_LOSS_REMOVE_WATCH_ATTEMPTED", 2, "bond-loss-bond-remove-watch-attempted", "Number of times bond loss was attempted to be resolved by removing the watch");
        zzc = zzcnxVar3;
        zzcnx zzcnxVar4 = new zzcnx("BOND_LOSS_REPAIR_WATCH_ATTEMPTED", 3, "bond-loss-bond-repair-watch-attempted", "Number of times bond loss was attempted to be resolved by repairing the watch");
        zzd = zzcnxVar4;
        zzcnx[] zzcnxVarArr = {zzcnxVar, zzcnxVar2, zzcnxVar3, zzcnxVar4};
        zzg = zzcnxVarArr;
        zzh = EnumEntriesKt.enumEntries(zzcnxVarArr);
    }

    private zzcnx(String str, int i, String str2, String str3) {
        this.zze = str2;
        this.zzf = str3;
    }

    public static zzcnx[] values() {
        return (zzcnx[]) zzg.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zze;
    }
}
