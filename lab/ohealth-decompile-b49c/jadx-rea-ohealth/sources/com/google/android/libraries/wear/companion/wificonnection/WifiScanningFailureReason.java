package com.google.android.libraries.wear.companion.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "START_SCAN_FAILED", "FETCH_ACCESS_POINTS_FAILED", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WifiScanningFailureReason {
    public static final WifiScanningFailureReason FETCH_ACCESS_POINTS_FAILED;
    public static final WifiScanningFailureReason START_SCAN_FAILED;
    private static final /* synthetic */ WifiScanningFailureReason[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        WifiScanningFailureReason wifiScanningFailureReason = new WifiScanningFailureReason("START_SCAN_FAILED", 0);
        START_SCAN_FAILED = wifiScanningFailureReason;
        WifiScanningFailureReason wifiScanningFailureReason2 = new WifiScanningFailureReason("FETCH_ACCESS_POINTS_FAILED", 1);
        FETCH_ACCESS_POINTS_FAILED = wifiScanningFailureReason2;
        WifiScanningFailureReason[] wifiScanningFailureReasonArr = {wifiScanningFailureReason, wifiScanningFailureReason2};
        zza = wifiScanningFailureReasonArr;
        zzb = EnumEntriesKt.enumEntries(wifiScanningFailureReasonArr);
    }

    private WifiScanningFailureReason(String str, int i) {
    }

    public static EnumEntries<WifiScanningFailureReason> getEntries() {
        return zzb;
    }

    public static WifiScanningFailureReason valueOf(String str) {
        return (WifiScanningFailureReason) Enum.valueOf(WifiScanningFailureReason.class, str);
    }

    public static WifiScanningFailureReason[] values() {
        return (WifiScanningFailureReason[]) zza.clone();
    }
}
