package com.google.android.libraries.wear.companion.phoneswitching;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/phoneswitching/EnablePhoneSwitchingError;", "", "<init>", "(Ljava/lang/String;I)V", "UNAVAILABLE", "NO_GOOGLE_ACCOUNT", "LOW_BATTERY", "UNKNOWN", "WATCH_LOCKED", "WATCH_FRP_LOCKED", "java.com.google.android.libraries.wear.companion.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class EnablePhoneSwitchingError {
    public static final EnablePhoneSwitchingError LOW_BATTERY;
    public static final EnablePhoneSwitchingError NO_GOOGLE_ACCOUNT;
    public static final EnablePhoneSwitchingError UNAVAILABLE;
    public static final EnablePhoneSwitchingError UNKNOWN;
    public static final EnablePhoneSwitchingError WATCH_FRP_LOCKED;
    public static final EnablePhoneSwitchingError WATCH_LOCKED;
    private static final /* synthetic */ EnablePhoneSwitchingError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        EnablePhoneSwitchingError enablePhoneSwitchingError = new EnablePhoneSwitchingError("UNAVAILABLE", 0);
        UNAVAILABLE = enablePhoneSwitchingError;
        EnablePhoneSwitchingError enablePhoneSwitchingError2 = new EnablePhoneSwitchingError("NO_GOOGLE_ACCOUNT", 1);
        NO_GOOGLE_ACCOUNT = enablePhoneSwitchingError2;
        EnablePhoneSwitchingError enablePhoneSwitchingError3 = new EnablePhoneSwitchingError("LOW_BATTERY", 2);
        LOW_BATTERY = enablePhoneSwitchingError3;
        EnablePhoneSwitchingError enablePhoneSwitchingError4 = new EnablePhoneSwitchingError("UNKNOWN", 3);
        UNKNOWN = enablePhoneSwitchingError4;
        EnablePhoneSwitchingError enablePhoneSwitchingError5 = new EnablePhoneSwitchingError("WATCH_LOCKED", 4);
        WATCH_LOCKED = enablePhoneSwitchingError5;
        EnablePhoneSwitchingError enablePhoneSwitchingError6 = new EnablePhoneSwitchingError("WATCH_FRP_LOCKED", 5);
        WATCH_FRP_LOCKED = enablePhoneSwitchingError6;
        EnablePhoneSwitchingError[] enablePhoneSwitchingErrorArr = {enablePhoneSwitchingError, enablePhoneSwitchingError2, enablePhoneSwitchingError3, enablePhoneSwitchingError4, enablePhoneSwitchingError5, enablePhoneSwitchingError6};
        zza = enablePhoneSwitchingErrorArr;
        zzb = EnumEntriesKt.enumEntries(enablePhoneSwitchingErrorArr);
    }

    private EnablePhoneSwitchingError(String str, int i) {
    }

    public static EnumEntries<EnablePhoneSwitchingError> getEntries() {
        return zzb;
    }

    public static EnablePhoneSwitchingError valueOf(String str) {
        return (EnablePhoneSwitchingError) Enum.valueOf(EnablePhoneSwitchingError.class, str);
    }

    public static EnablePhoneSwitchingError[] values() {
        return (EnablePhoneSwitchingError[]) zza.clone();
    }
}
