package com.google.android.libraries.wear.companion.setup.steps.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import com.google.android.libraries.wear.companion.wificonnection.WifiScanningState;
import com.google.android.libraries.wear.companion.wificonnection.WifiSyncingState;
import com.google.android.libraries.wear.companion.wificonnection.common.ConnectedWifiSyncingState;
import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H&J\u001a\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u001b\u001a\u00020\u0013H&J\b\u0010\u001c\u001a\u00020\u0013H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/wificonnection/WifiConnectionSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/wificonnection/WifiConnectionSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "wifiScanningState", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "getWifiScanningState", "wifiAddingState", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", "getWifiAddingState", "connectedWifiSyncingState", "Lcom/google/android/libraries/wear/companion/wificonnection/common/ConnectedWifiSyncingState;", "getConnectedWifiSyncingState", "finish", "", "addWifiNetwork", "networkInfo", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "key", "", "syncWifiCredential", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "skip", "retryScanningNetworks", "Status", "java.com.google.android.libraries.wear.companion.setup.steps.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WifiConnectionSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/wificonnection/WifiConnectionSetupStep$Status;", "", "<init>", "(Ljava/lang/String;I)V", "CONNECTED", LanConstants.STATE_DISCONNECTED, "java.com.google.android.libraries.wear.companion.setup.steps.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status CONNECTED;
        public static final Status DISCONNECTED;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("CONNECTED", 0);
            CONNECTED = status;
            Status status2 = new Status(LanConstants.STATE_DISCONNECTED, 1);
            DISCONNECTED = status2;
            Status[] statusArr = {status, status2};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    public abstract void addWifiNetwork(WifiNetworkInfo networkInfo, String key);

    public abstract void finish();

    public abstract ValueStream<ConnectedWifiSyncingState> getConnectedWifiSyncingState();

    public abstract ValueStream<Status> getStatus();

    public abstract ValueStream<WifiAddingState> getWifiAddingState();

    public abstract ValueStream<WifiScanningState> getWifiScanningState();

    public abstract void retryScanningNetworks();

    public abstract void skip();

    public abstract ValueStream<WifiSyncingState> syncWifiCredential(WifiNetworkInfo networkInfo);
}
