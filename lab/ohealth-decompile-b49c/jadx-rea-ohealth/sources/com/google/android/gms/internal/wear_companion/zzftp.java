package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
final class zzftp {
    public static final zzftp zza;
    public static final zzftp zzb;
    public static final zzftp zzc;
    public static final zzftp zzd;
    private static final /* synthetic */ zzftp[] zze;
    private static final /* synthetic */ EnumEntries zzf;

    static {
        zzftp zzftpVar = new zzftp("STOPPED", 0);
        zza = zzftpVar;
        zzftp zzftpVar2 = new zzftp("STARTED", 1);
        zzb = zzftpVar2;
        zzftp zzftpVar3 = new zzftp("STOPPING", 2);
        zzc = zzftpVar3;
        zzftp zzftpVar4 = new zzftp("RESTARTING", 3);
        zzd = zzftpVar4;
        zzftp[] zzftpVarArr = {zzftpVar, zzftpVar2, zzftpVar3, zzftpVar4};
        zze = zzftpVarArr;
        zzf = EnumEntriesKt.enumEntries(zzftpVarArr);
    }

    private zzftp(String str, int i) {
    }

    public static zzftp[] values() {
        return (zzftp[]) zze.clone();
    }
}
