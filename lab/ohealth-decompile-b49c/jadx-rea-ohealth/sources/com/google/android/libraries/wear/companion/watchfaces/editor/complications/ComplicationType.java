package com.google.android.libraries.wear.companion.watchfaces.editor.complications;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationType;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", "TYPE_NOT_CONFIGURED", "TYPE_EMPTY", "TYPE_SHORT_TEXT", "TYPE_LONG_TEXT", "TYPE_RANGED_VALUE", "TYPE_ICON", "TYPE_SMALL_IMAGE", "TYPE_LARGE_IMAGE", "TYPE_NO_PERMISSION", "TYPE_NO_DATA", "TYPE_GOAL_PROGRESS", "TYPE_WEIGHTED_ELEMENTS", "java.com.google.android.libraries.wear.companion.watchfaces.editor.complications_complications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ComplicationType {
    public static final ComplicationType TYPE_EMPTY;
    public static final ComplicationType TYPE_GOAL_PROGRESS;
    public static final ComplicationType TYPE_ICON;
    public static final ComplicationType TYPE_LARGE_IMAGE;
    public static final ComplicationType TYPE_LONG_TEXT;
    public static final ComplicationType TYPE_NOT_CONFIGURED;
    public static final ComplicationType TYPE_NO_DATA;
    public static final ComplicationType TYPE_NO_PERMISSION;
    public static final ComplicationType TYPE_RANGED_VALUE;
    public static final ComplicationType TYPE_SHORT_TEXT;
    public static final ComplicationType TYPE_SMALL_IMAGE;
    public static final ComplicationType TYPE_WEIGHTED_ELEMENTS;
    private static final /* synthetic */ ComplicationType[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        ComplicationType complicationType = new ComplicationType("TYPE_NOT_CONFIGURED", 0, 1);
        TYPE_NOT_CONFIGURED = complicationType;
        ComplicationType complicationType2 = new ComplicationType("TYPE_EMPTY", 1, 2);
        TYPE_EMPTY = complicationType2;
        ComplicationType complicationType3 = new ComplicationType("TYPE_SHORT_TEXT", 2, 3);
        TYPE_SHORT_TEXT = complicationType3;
        ComplicationType complicationType4 = new ComplicationType("TYPE_LONG_TEXT", 3, 4);
        TYPE_LONG_TEXT = complicationType4;
        ComplicationType complicationType5 = new ComplicationType("TYPE_RANGED_VALUE", 4, 5);
        TYPE_RANGED_VALUE = complicationType5;
        ComplicationType complicationType6 = new ComplicationType("TYPE_ICON", 5, 6);
        TYPE_ICON = complicationType6;
        ComplicationType complicationType7 = new ComplicationType("TYPE_SMALL_IMAGE", 6, 7);
        TYPE_SMALL_IMAGE = complicationType7;
        ComplicationType complicationType8 = new ComplicationType("TYPE_LARGE_IMAGE", 7, 8);
        TYPE_LARGE_IMAGE = complicationType8;
        ComplicationType complicationType9 = new ComplicationType("TYPE_NO_PERMISSION", 8, 9);
        TYPE_NO_PERMISSION = complicationType9;
        ComplicationType complicationType10 = new ComplicationType("TYPE_NO_DATA", 9, 10);
        TYPE_NO_DATA = complicationType10;
        ComplicationType complicationType11 = new ComplicationType("TYPE_GOAL_PROGRESS", 10, 13);
        TYPE_GOAL_PROGRESS = complicationType11;
        ComplicationType complicationType12 = new ComplicationType("TYPE_WEIGHTED_ELEMENTS", 11, 14);
        TYPE_WEIGHTED_ELEMENTS = complicationType12;
        ComplicationType[] complicationTypeArr = {complicationType, complicationType2, complicationType3, complicationType4, complicationType5, complicationType6, complicationType7, complicationType8, complicationType9, complicationType10, complicationType11, complicationType12};
        zzb = complicationTypeArr;
        zzc = EnumEntriesKt.enumEntries(complicationTypeArr);
    }

    private ComplicationType(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<ComplicationType> getEntries() {
        return zzc;
    }

    public static ComplicationType valueOf(String str) {
        return (ComplicationType) Enum.valueOf(ComplicationType.class, str);
    }

    public static ComplicationType[] values() {
        return (ComplicationType[]) zzb.clone();
    }

    /* renamed from: getIndex, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
