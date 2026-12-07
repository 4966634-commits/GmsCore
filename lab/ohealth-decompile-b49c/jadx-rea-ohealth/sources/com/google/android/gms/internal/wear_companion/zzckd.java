package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzckd implements zzckc {
    public static final zzckd zza;
    public static final zzckd zzb;
    public static final zzckd zzc;
    public static final zzckd zzd;
    public static final zzckd zze;
    public static final zzckd zzf;
    public static final zzckd zzg;
    public static final zzckd zzh;
    private static final /* synthetic */ zzckd[] zzk;
    private static final /* synthetic */ EnumEntries zzl;
    private final String zzi;
    private final String zzj;

    static {
        zzckd zzckdVar = new zzckd("COMPANION_SETUP_LOGGING_SESSION_FALSE_END", 0, "setup-logging-session-false-end", "Number of times we try to end a setup session that has not started");
        zza = zzckdVar;
        zzckd zzckdVar2 = new zzckd("COMPANION_SETUP_LOGGING_STAGE_EXTRA_START", 1, "setup-logging-stage-extra-start", "Number of times we try to log the start of a stage we have already logged the start of");
        zzb = zzckdVar2;
        zzckd zzckdVar3 = new zzckd("COMPANION_SETUP_LOGGING_STAGE_FALSE_END", 2, "setup-logging-stage-false-end", "Number of times we try to log the end of a stage we haven't logged the start of");
        zzc = zzckdVar3;
        zzckd zzckdVar4 = new zzckd("COMPANION_SETUP_LOGGING_STAGE_LOG_OUTSIDE_SESSION", 3, "setup-logging-stage-log-outside-session", "Number of times we try to log an event outside of a setup session");
        zzd = zzckdVar4;
        zzckd zzckdVar5 = new zzckd("COMPANION_SETUP_LOGGING_SESSION_EXTRA_START", 4, "companion-setup-logging-session-extra-start", "Number of times we try to start a setup session we have already started");
        zze = zzckdVar5;
        zzckd zzckdVar6 = new zzckd("COMPANION_SETUP_SESSION_END_SUCCESSFUL", 5, "companion-setup-session-end-successful", "Number of times the setup session ended successfully");
        zzf = zzckdVar6;
        zzckd zzckdVar7 = new zzckd("COMPANION_SETUP_SESSION_END_FAILED", 6, "companion-setup-session-end-failed", "Number of times the setup session ended unsuccessfully");
        zzg = zzckdVar7;
        zzckd zzckdVar8 = new zzckd("COMPANION_SETUP_SESSION_START", 7, "companion-setup-session-start", "Number of times the setup session started");
        zzh = zzckdVar8;
        zzckd[] zzckdVarArr = {zzckdVar, zzckdVar2, zzckdVar3, zzckdVar4, zzckdVar5, zzckdVar6, zzckdVar7, zzckdVar8};
        zzk = zzckdVarArr;
        zzl = EnumEntriesKt.enumEntries(zzckdVarArr);
    }

    private zzckd(String str, int i, String str2, String str3) {
        this.zzi = str2;
        this.zzj = str3;
    }

    public static zzckd[] values() {
        return (zzckd[]) zzk.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbph
    public final String zzb() {
        return this.zzi;
    }
}
