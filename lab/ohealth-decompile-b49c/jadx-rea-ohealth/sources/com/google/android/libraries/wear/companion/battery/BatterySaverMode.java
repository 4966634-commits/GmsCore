package com.google.android.libraries.wear.companion.battery;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/battery/BatterySaverMode;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "LIGHT", "TRADITIONAL_WATCH", "TIME_ONLY", "CUSTOM", "java.com.google.android.libraries.wear.companion.battery_battery"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BatterySaverMode {
    public static final BatterySaverMode CUSTOM;
    public static final BatterySaverMode LIGHT;
    public static final BatterySaverMode NONE;
    public static final BatterySaverMode TIME_ONLY;
    public static final BatterySaverMode TRADITIONAL_WATCH;
    private static final /* synthetic */ BatterySaverMode[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        BatterySaverMode batterySaverMode = new BatterySaverMode("NONE", 0);
        NONE = batterySaverMode;
        BatterySaverMode batterySaverMode2 = new BatterySaverMode("LIGHT", 1);
        LIGHT = batterySaverMode2;
        BatterySaverMode batterySaverMode3 = new BatterySaverMode("TRADITIONAL_WATCH", 2);
        TRADITIONAL_WATCH = batterySaverMode3;
        BatterySaverMode batterySaverMode4 = new BatterySaverMode("TIME_ONLY", 3);
        TIME_ONLY = batterySaverMode4;
        BatterySaverMode batterySaverMode5 = new BatterySaverMode("CUSTOM", 4);
        CUSTOM = batterySaverMode5;
        BatterySaverMode[] batterySaverModeArr = {batterySaverMode, batterySaverMode2, batterySaverMode3, batterySaverMode4, batterySaverMode5};
        zza = batterySaverModeArr;
        zzb = EnumEntriesKt.enumEntries(batterySaverModeArr);
    }

    private BatterySaverMode(String str, int i) {
    }

    public static EnumEntries<BatterySaverMode> getEntries() {
        return zzb;
    }

    public static BatterySaverMode valueOf(String str) {
        return (BatterySaverMode) Enum.valueOf(BatterySaverMode.class, str);
    }

    public static BatterySaverMode[] values() {
        return (BatterySaverMode[]) zza.clone();
    }
}
