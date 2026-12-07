package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.CervicalMucusRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "", "apiValue", "", "<init>", "(Ljava/lang/String;II)V", "getApiValue", "()I", "SYSTEM", "DARK", "LIGHT", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ThemeConfiguration {
    public static final ThemeConfiguration DARK;
    public static final ThemeConfiguration LIGHT;
    public static final ThemeConfiguration SYSTEM;
    private static final /* synthetic */ ThemeConfiguration[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        ThemeConfiguration themeConfiguration = new ThemeConfiguration("SYSTEM", 0, 1);
        SYSTEM = themeConfiguration;
        ThemeConfiguration themeConfiguration2 = new ThemeConfiguration("DARK", 1, 3);
        DARK = themeConfiguration2;
        ThemeConfiguration themeConfiguration3 = new ThemeConfiguration("LIGHT", 2, 2);
        LIGHT = themeConfiguration3;
        ThemeConfiguration[] themeConfigurationArr = {themeConfiguration, themeConfiguration2, themeConfiguration3};
        zzb = themeConfigurationArr;
        zzc = EnumEntriesKt.enumEntries(themeConfigurationArr);
    }

    private ThemeConfiguration(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<ThemeConfiguration> getEntries() {
        return zzc;
    }

    public static ThemeConfiguration valueOf(String str) {
        return (ThemeConfiguration) Enum.valueOf(ThemeConfiguration.class, str);
    }

    public static ThemeConfiguration[] values() {
        return (ThemeConfiguration[]) zzb.clone();
    }

    /* renamed from: getApiValue, reason: from getter */
    public final int getZza() {
        return this.zza;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = zza.zza[ordinal()];
        if (i == 1) {
            return "dark";
        }
        if (i == 2) {
            return CervicalMucusRecord.Sensation.LIGHT;
        }
        if (i == 3) {
            return "system";
        }
        throw new NoWhenBranchMatchedException();
    }
}
