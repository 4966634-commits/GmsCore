package com.google.android.libraries.wear.companion.wificonnection.common;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/common/ConnectedWifiSyncingState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "IN_PROGRESS", "FAILURE", "SUCCESS", "java.com.google.android.libraries.wear.companion.wificonnection.common_common"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ConnectedWifiSyncingState {
    public static final ConnectedWifiSyncingState FAILURE;
    public static final ConnectedWifiSyncingState IN_PROGRESS;
    public static final ConnectedWifiSyncingState NOT_STARTED;
    public static final ConnectedWifiSyncingState SUCCESS;
    private static final /* synthetic */ ConnectedWifiSyncingState[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ConnectedWifiSyncingState connectedWifiSyncingState = new ConnectedWifiSyncingState("NOT_STARTED", 0);
        NOT_STARTED = connectedWifiSyncingState;
        ConnectedWifiSyncingState connectedWifiSyncingState2 = new ConnectedWifiSyncingState("IN_PROGRESS", 1);
        IN_PROGRESS = connectedWifiSyncingState2;
        ConnectedWifiSyncingState connectedWifiSyncingState3 = new ConnectedWifiSyncingState("FAILURE", 2);
        FAILURE = connectedWifiSyncingState3;
        ConnectedWifiSyncingState connectedWifiSyncingState4 = new ConnectedWifiSyncingState("SUCCESS", 3);
        SUCCESS = connectedWifiSyncingState4;
        ConnectedWifiSyncingState[] connectedWifiSyncingStateArr = {connectedWifiSyncingState, connectedWifiSyncingState2, connectedWifiSyncingState3, connectedWifiSyncingState4};
        zza = connectedWifiSyncingStateArr;
        zzb = EnumEntriesKt.enumEntries(connectedWifiSyncingStateArr);
    }

    private ConnectedWifiSyncingState(String str, int i) {
    }

    public static EnumEntries<ConnectedWifiSyncingState> getEntries() {
        return zzb;
    }

    public static ConnectedWifiSyncingState valueOf(String str) {
        return (ConnectedWifiSyncingState) Enum.valueOf(ConnectedWifiSyncingState.class, str);
    }

    public static ConnectedWifiSyncingState[] values() {
        return (ConnectedWifiSyncingState[]) zza.clone();
    }
}
