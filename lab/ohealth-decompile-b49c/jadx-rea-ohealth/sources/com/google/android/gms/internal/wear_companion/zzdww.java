package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageOptions;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzdww {
    public static final zzdww zza;
    public static final zzdww zzb;
    public static final zzdww zzc;
    public static final zzdww zzd;
    public static final zzdww zze;
    public static final zzdww zzf;
    public static final zzdww zzg;
    public static final zzdww zzh;
    private static final /* synthetic */ zzdww[] zzk;
    private static final /* synthetic */ EnumEntries zzl;
    private final long zzi;
    private final int zzj;

    static {
        zzdww zzdwwVar = new zzdww("METADATA_UPDATE", 0, zzdwx.zza, 1);
        zza = zzdwwVar;
        zzdww zzdwwVar2 = new zzdww("METADATA_WITH_ARTWORK_UPDATE", 1, zzdwx.zzc, 0);
        zzb = zzdwwVar2;
        zzdww zzdwwVar3 = new zzdww("QUEUE_UPDATE", 2, zzdwx.zza, 0);
        zzc = zzdwwVar3;
        zzdww zzdwwVar4 = new zzdww("PLAYBACK_STATE_UPDATE", 3, zzdwx.zzb, 1);
        zzd = zzdwwVar4;
        zzdww zzdwwVar5 = new zzdww("EXTRAS_UPDATE", 4, zzdwx.zzb, 0);
        zze = zzdwwVar5;
        zzdww zzdwwVar6 = new zzdww("VOLUME_UPDATE", 5, zzdwx.zzb, 1);
        zzf = zzdwwVar6;
        zzdww zzdwwVar7 = new zzdww("CONTROLLER_UPDATE", 6, zzdwx.zzc, 0);
        zzg = zzdwwVar7;
        zzdww zzdwwVar8 = new zzdww("NOTIFICATIONS_UPDATE", 7, zzdwx.zzb, 0);
        zzh = zzdwwVar8;
        zzdww[] zzdwwVarArr = {zzdwwVar, zzdwwVar2, zzdwwVar3, zzdwwVar4, zzdwwVar5, zzdwwVar6, zzdwwVar7, zzdwwVar8};
        zzk = zzdwwVarArr;
        zzl = EnumEntriesKt.enumEntries(zzdwwVarArr);
    }

    private zzdww(String str, int i, long j, int i2) {
        this.zzi = j;
        this.zzj = i2;
    }

    public static zzdww[] values() {
        return (zzdww[]) zzk.clone();
    }

    public final long zza() {
        return this.zzi;
    }

    public final MessageOptions zzb() {
        return new MessageOptions(this.zzj);
    }
}
