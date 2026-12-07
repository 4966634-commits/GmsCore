package com.google.android.libraries.wear.companion.phoneswitching;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/phoneswitching/PhoneSwitchingDataSyncError;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", zza.zzb.zzh, "TARGET_NODE_NOT_CONNECTED", "INVALID_TARGET_NODE", "java.com.google.android.libraries.wear.companion.phoneswitching_phoneswitching"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PhoneSwitchingDataSyncError {
    public static final PhoneSwitchingDataSyncError INVALID_TARGET_NODE;
    public static final PhoneSwitchingDataSyncError TARGET_NODE_NOT_CONNECTED;
    public static final PhoneSwitchingDataSyncError TIMEOUT;
    public static final PhoneSwitchingDataSyncError UNKNOWN;
    private static final /* synthetic */ PhoneSwitchingDataSyncError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        PhoneSwitchingDataSyncError phoneSwitchingDataSyncError = new PhoneSwitchingDataSyncError("UNKNOWN", 0);
        UNKNOWN = phoneSwitchingDataSyncError;
        PhoneSwitchingDataSyncError phoneSwitchingDataSyncError2 = new PhoneSwitchingDataSyncError(zza.zzb.zzh, 1);
        TIMEOUT = phoneSwitchingDataSyncError2;
        PhoneSwitchingDataSyncError phoneSwitchingDataSyncError3 = new PhoneSwitchingDataSyncError("TARGET_NODE_NOT_CONNECTED", 2);
        TARGET_NODE_NOT_CONNECTED = phoneSwitchingDataSyncError3;
        PhoneSwitchingDataSyncError phoneSwitchingDataSyncError4 = new PhoneSwitchingDataSyncError("INVALID_TARGET_NODE", 3);
        INVALID_TARGET_NODE = phoneSwitchingDataSyncError4;
        PhoneSwitchingDataSyncError[] phoneSwitchingDataSyncErrorArr = {phoneSwitchingDataSyncError, phoneSwitchingDataSyncError2, phoneSwitchingDataSyncError3, phoneSwitchingDataSyncError4};
        zza = phoneSwitchingDataSyncErrorArr;
        zzb = EnumEntriesKt.enumEntries(phoneSwitchingDataSyncErrorArr);
    }

    private PhoneSwitchingDataSyncError(String str, int i) {
    }

    public static EnumEntries<PhoneSwitchingDataSyncError> getEntries() {
        return zzb;
    }

    public static PhoneSwitchingDataSyncError valueOf(String str) {
        return (PhoneSwitchingDataSyncError) Enum.valueOf(PhoneSwitchingDataSyncError.class, str);
    }

    public static PhoneSwitchingDataSyncError[] values() {
        return (PhoneSwitchingDataSyncError[]) zza.clone();
    }
}
