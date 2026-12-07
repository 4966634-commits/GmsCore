package com.google.android.gms.internal.wear_companion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzifh implements zzbgt {
    public static final zzifh zzA;
    private static final /* synthetic */ zzifh[] zzC;
    private static final /* synthetic */ EnumEntries zzD;
    public static final zzifh zza;
    public static final zzifh zzb;
    public static final zzifh zzc;
    public static final zzifh zzd;
    public static final zzifh zze;
    public static final zzifh zzf;
    public static final zzifh zzg;
    public static final zzifh zzh;
    public static final zzifh zzi;
    public static final zzifh zzj;
    public static final zzifh zzk;
    public static final zzifh zzl;
    public static final zzifh zzm;
    public static final zzifh zzn;
    public static final zzifh zzo;
    public static final zzifh zzp;
    public static final zzifh zzq;
    public static final zzifh zzr;
    public static final zzifh zzs;
    public static final zzifh zzt;
    public static final zzifh zzu;
    public static final zzifh zzv;
    public static final zzifh zzw;
    public static final zzifh zzx;
    public static final zzifh zzy;
    public static final zzifh zzz;
    private final String zzB;

    static {
        zzifh zzifhVar = new zzifh("EDITOR_START_EDITING_REQUEST", 0, "EDITOR_START_EDITING_REQUEST");
        zza = zzifhVar;
        zzifh zzifhVar2 = new zzifh("EDITOR_START_EDITING_FAILURE", 1, "EDITOR_START_EDITING_FAILURE");
        zzb = zzifhVar2;
        zzifh zzifhVar3 = new zzifh("EDITOR_START_EDITING_SUCCESS", 2, "EDITOR_START_EDITING_SUCCESS");
        zzc = zzifhVar3;
        zzifh zzifhVar4 = new zzifh("EDITOR_SUBSCRIBED_TO_WATCH_SESSION_STREAM", 3, "EDITOR_SUBSCRIBED_TO_WATCH_SESSION_STREAM");
        zzd = zzifhVar4;
        zzifh zzifhVar5 = new zzifh("EDITOR_SET_PREVIEW_IMAGE", 4, "EDITOR_SET_PREVIEW_IMAGE");
        zze = zzifhVar5;
        zzifh zzifhVar6 = new zzifh("EDITOR_STOP_EDITING_REQUEST", 5, "EDITOR_STOP_EDITING_REQUEST");
        zzf = zzifhVar6;
        zzifh zzifhVar7 = new zzifh("EDITOR_STOP_EDITING_FAILURE", 6, "EDITOR_STOP_EDITING_FAILURE");
        zzg = zzifhVar7;
        zzifh zzifhVar8 = new zzifh("EDITOR_STOP_EDITING_SUCCESS", 7, "EDITOR_STOP_EDITING_SUCCESS");
        zzh = zzifhVar8;
        zzifh zzifhVar9 = new zzifh("EDITOR_RECEIVED_WATCH_FACE_METADATA", 8, "EDITOR_RECEIVED_WATCH_FACE_METADATA");
        zzi = zzifhVar9;
        zzifh zzifhVar10 = new zzifh("EDITOR_PROCESS_STYLE_AND_COMPLICATIONS_FAILURE", 9, "EDITOR_PROCESS_STYLE_AND_COMPLICATIONS_FAILURE");
        zzj = zzifhVar10;
        zzifh zzifhVar11 = new zzifh("EDITOR_PROCESS_STYLE_AND_COMPLICATIONS_SUCCESS", 10, "EDITOR_PROCESS_STYLE_AND_COMPLICATIONS_SUCCESS");
        zzk = zzifhVar11;
        zzifh zzifhVar12 = new zzifh("EDITOR_UPDATE_PHOTOS_FAILURE", 11, "EDITOR_UPDATE_PHOTOS_FAILURE");
        zzl = zzifhVar12;
        zzifh zzifhVar13 = new zzifh("EDITOR_UPDATE_PHOTOS_SUCCESS", 12, "EDITOR_UPDATE_PHOTOS_SUCCESS");
        zzm = zzifhVar13;
        zzifh zzifhVar14 = new zzifh("SESSION_CONTROLLER_START_EDITING_SESSION_REQUEST", 13, "SESSION_CONTROLLER_START_EDITING_SESSION_REQUEST");
        zzn = zzifhVar14;
        zzifh zzifhVar15 = new zzifh("SESSION_CONTROLLER_START_EDITING_SESSION_FAILURE", 14, "SESSION_CONTROLLER_START_EDITING_SESSION_FAILURE");
        zzo = zzifhVar15;
        zzifh zzifhVar16 = new zzifh("SESSION_CONTROLLER_START_EDITING_SESSION_SUCCESS", 15, "SESSION_CONTROLLER_START_EDITING_SESSION_SUCCESS");
        zzp = zzifhVar16;
        zzifh zzifhVar17 = new zzifh("SESSION_CONTROLLER_END_SESSION_REQUEST", 16, "SESSION_CONTROLLER_END_SESSION_REQUEST");
        zzq = zzifhVar17;
        zzifh zzifhVar18 = new zzifh("SESSION_CONTROLLER_END_SESSION_FAILURE", 17, "SESSION_CONTROLLER_END_SESSION_FAILURE");
        zzr = zzifhVar18;
        zzifh zzifhVar19 = new zzifh("SESSION_CONTROLLER_END_SESSION_SUCCESS", 18, "SESSION_CONTROLLER_END_SESSION_SUCCESS");
        zzs = zzifhVar19;
        zzifh zzifhVar20 = new zzifh("SESSION_CONTROLLER_REQUEST_SCREENSHOT", 19, "SESSION_CONTROLLER_REQUEST_SCREENSHOT");
        zzt = zzifhVar20;
        zzifh zzifhVar21 = new zzifh("SESSION_CONTROLLER_REQUEST_SCREENSHOT_FAILURE", 20, "SESSION_CONTROLLER_REQUEST_SCREENSHOT_FAILURE");
        zzu = zzifhVar21;
        zzifh zzifhVar22 = new zzifh("SESSION_CONTROLLER_REQUEST_SCREENSHOT_SUCCESS", 21, "SESSION_CONTROLLER_REQUEST_SCREENSHOT_SUCCESS");
        zzv = zzifhVar22;
        zzifh zzifhVar23 = new zzifh("CHANNEL_CONTROLLER_ACQUIRE_REMOTE_REQUEST", 22, "CHANNEL_CONTROLLER_ACQUIRE_REMOTE_REQUEST");
        zzw = zzifhVar23;
        zzifh zzifhVar24 = new zzifh("CHANNEL_CONTROLLER_ACQUIRE_REMOTE_SUCCESS", 23, "CHANNEL_CONTROLLER_ACQUIRE_REMOTE_SUCCESS");
        zzx = zzifhVar24;
        zzifh zzifhVar25 = new zzifh("CHANNEL_CONTROLLER_ACQUIRE_REMOTE_FAILURE", 24, "CHANNEL_CONTROLLER_ACQUIRE_REMOTE_FAILURE");
        zzy = zzifhVar25;
        zzifh zzifhVar26 = new zzifh("CHANNEL_CONTROLLER_START_READING_FROM_WATCH", 25, "CHANNEL_CONTROLLER_START_READING_FROM_WATCH");
        zzz = zzifhVar26;
        zzifh zzifhVar27 = new zzifh("CHANNEL_CONTROLLER_CLOSE_EDITING_CHANNEL", 26, "CHANNEL_CONTROLLER_CLOSE_EDITING_CHANNEL");
        zzA = zzifhVar27;
        zzifh[] zzifhVarArr = {zzifhVar, zzifhVar2, zzifhVar3, zzifhVar4, zzifhVar5, zzifhVar6, zzifhVar7, zzifhVar8, zzifhVar9, zzifhVar10, zzifhVar11, zzifhVar12, zzifhVar13, zzifhVar14, zzifhVar15, zzifhVar16, zzifhVar17, zzifhVar18, zzifhVar19, zzifhVar20, zzifhVar21, zzifhVar22, zzifhVar23, zzifhVar24, zzifhVar25, zzifhVar26, zzifhVar27};
        zzC = zzifhVarArr;
        zzD = EnumEntriesKt.enumEntries(zzifhVarArr);
    }

    private zzifh(String str, int i, String str2) {
        this.zzB = str2;
    }

    public static zzifh[] values() {
        return (zzifh[]) zzC.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbgt
    public final String zza() {
        return this.zzB;
    }
}
