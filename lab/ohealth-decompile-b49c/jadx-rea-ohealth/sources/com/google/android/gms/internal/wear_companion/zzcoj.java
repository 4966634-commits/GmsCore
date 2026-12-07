package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class zzcoj implements zzckc {
    public static final zzcoj zza;
    public static final zzcoj zzb;
    public static final zzcoj zzc;
    public static final zzcoj zzd;
    public static final zzcoj zze;
    private static final /* synthetic */ zzcoj[] zzf;
    private static final /* synthetic */ EnumEntries zzg;

    static {
        final String str = "UPDATES_PAUSED_ON_LAUNCH";
        final int i = 0;
        zzcoj zzcojVar = new zzcoj(str, i) { // from class: com.google.android.gms.internal.wear_companion.zzcog
            private final String zzf;

            {
                super("UPDATES_PAUSED_ON_LAUNCH", 0, null);
                this.zzf = "pause-updates-pause-on-launch";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzf;
            }
        };
        zza = zzcojVar;
        final String str2 = "UPDATES_PAUSED_IN_CDM";
        final int i2 = 1;
        zzcoj zzcojVar2 = new zzcoj(str2, i2) { // from class: com.google.android.gms.internal.wear_companion.zzcof
            private final String zzf;

            {
                super("UPDATES_PAUSED_IN_CDM", 1, null);
                this.zzf = "pause-updates-pause-from-cdm";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzf;
            }
        };
        zzb = zzcojVar2;
        final String str3 = "UPDATES_PAUSED_AFTER_FP";
        final int i3 = 2;
        zzcoj zzcojVar3 = new zzcoj(str3, i3) { // from class: com.google.android.gms.internal.wear_companion.zzcoe
            private final String zzf;

            {
                super("UPDATES_PAUSED_AFTER_FP", 2, null);
                this.zzf = "pause-updates-pause-from-fastpair";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzf;
            }
        };
        zzc = zzcojVar3;
        final String str4 = "UPDATES_RESUMED_AFTER_OOBE";
        final int i4 = 3;
        zzcoj zzcojVar4 = new zzcoj(str4, i4) { // from class: com.google.android.gms.internal.wear_companion.zzcoh
            private final String zzf;

            {
                super("UPDATES_RESUMED_AFTER_OOBE", 3, null);
                this.zzf = "pause-updates-resume-at-end-of-oobe";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzf;
            }
        };
        zzd = zzcojVar4;
        final String str5 = "UPDATES_RESUMED_BY_TIMEOUT";
        final int i5 = 4;
        zzcoj zzcojVar5 = new zzcoj(str5, i5) { // from class: com.google.android.gms.internal.wear_companion.zzcoi
            private final String zzf;

            {
                super("UPDATES_RESUMED_BY_TIMEOUT", 4, null);
                this.zzf = "pause-updates-resume-after-timeout";
            }

            @Override // com.google.android.gms.internal.wear_companion.zzbph
            public final String zzb() {
                return this.zzf;
            }
        };
        zze = zzcojVar5;
        zzcoj[] zzcojVarArr = {zzcojVar, zzcojVar2, zzcojVar3, zzcojVar4, zzcojVar5};
        zzf = zzcojVarArr;
        zzg = EnumEntriesKt.enumEntries(zzcojVarArr);
    }

    public /* synthetic */ zzcoj(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static zzcoj[] values() {
        return (zzcoj[]) zzf.clone();
    }
}
