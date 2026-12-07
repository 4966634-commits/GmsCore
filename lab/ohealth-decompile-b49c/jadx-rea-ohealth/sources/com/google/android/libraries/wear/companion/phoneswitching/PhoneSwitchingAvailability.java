package com.google.android.libraries.wear.companion.phoneswitching;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingAvailability;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE", "NO_GOOGLE_ACCOUNT", "UNAVAILABLE", "UNSUPPORTED_PHONE", "java.com.google.android.libraries.wear.companion.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PhoneSwitchingAvailability {
    public static final PhoneSwitchingAvailability AVAILABLE;
    public static final PhoneSwitchingAvailability NO_GOOGLE_ACCOUNT;
    public static final PhoneSwitchingAvailability UNAVAILABLE;
    public static final PhoneSwitchingAvailability UNSUPPORTED_PHONE;
    private static final /* synthetic */ PhoneSwitchingAvailability[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        PhoneSwitchingAvailability phoneSwitchingAvailability = new PhoneSwitchingAvailability("AVAILABLE", 0);
        AVAILABLE = phoneSwitchingAvailability;
        PhoneSwitchingAvailability phoneSwitchingAvailability2 = new PhoneSwitchingAvailability("NO_GOOGLE_ACCOUNT", 1);
        NO_GOOGLE_ACCOUNT = phoneSwitchingAvailability2;
        PhoneSwitchingAvailability phoneSwitchingAvailability3 = new PhoneSwitchingAvailability("UNAVAILABLE", 2);
        UNAVAILABLE = phoneSwitchingAvailability3;
        PhoneSwitchingAvailability phoneSwitchingAvailability4 = new PhoneSwitchingAvailability("UNSUPPORTED_PHONE", 3);
        UNSUPPORTED_PHONE = phoneSwitchingAvailability4;
        PhoneSwitchingAvailability[] phoneSwitchingAvailabilityArr = {phoneSwitchingAvailability, phoneSwitchingAvailability2, phoneSwitchingAvailability3, phoneSwitchingAvailability4};
        zza = phoneSwitchingAvailabilityArr;
        zzb = EnumEntriesKt.enumEntries(phoneSwitchingAvailabilityArr);
    }

    private PhoneSwitchingAvailability(String str, int i) {
    }

    public static EnumEntries<PhoneSwitchingAvailability> getEntries() {
        return zzb;
    }

    public static PhoneSwitchingAvailability valueOf(String str) {
        return (PhoneSwitchingAvailability) Enum.valueOf(PhoneSwitchingAvailability.class, str);
    }

    public static PhoneSwitchingAvailability[] values() {
        return (PhoneSwitchingAvailability[]) zza.clone();
    }
}
