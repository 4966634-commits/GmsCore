package com.google.android.libraries.wear.companion.phoneswitching;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingStatus;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", "ABORTED", "COMPLETED", "java.com.google.android.libraries.wear.companion.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PhoneSwitchingStatus {
    public static final PhoneSwitchingStatus ABORTED;
    public static final PhoneSwitchingStatus COMPLETED;
    public static final PhoneSwitchingStatus STARTED;
    private static final /* synthetic */ PhoneSwitchingStatus[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        PhoneSwitchingStatus phoneSwitchingStatus = new PhoneSwitchingStatus("STARTED", 0);
        STARTED = phoneSwitchingStatus;
        PhoneSwitchingStatus phoneSwitchingStatus2 = new PhoneSwitchingStatus("ABORTED", 1);
        ABORTED = phoneSwitchingStatus2;
        PhoneSwitchingStatus phoneSwitchingStatus3 = new PhoneSwitchingStatus("COMPLETED", 2);
        COMPLETED = phoneSwitchingStatus3;
        PhoneSwitchingStatus[] phoneSwitchingStatusArr = {phoneSwitchingStatus, phoneSwitchingStatus2, phoneSwitchingStatus3};
        zza = phoneSwitchingStatusArr;
        zzb = EnumEntriesKt.enumEntries(phoneSwitchingStatusArr);
    }

    private PhoneSwitchingStatus(String str, int i) {
    }

    public static EnumEntries<PhoneSwitchingStatus> getEntries() {
        return zzb;
    }

    public static PhoneSwitchingStatus valueOf(String str) {
        return (PhoneSwitchingStatus) Enum.valueOf(PhoneSwitchingStatus.class, str);
    }

    public static PhoneSwitchingStatus[] values() {
        return (PhoneSwitchingStatus[]) zza.clone();
    }
}
