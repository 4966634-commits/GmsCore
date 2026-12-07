package com.google.android.libraries.wear.companion.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\u000bH&J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0006\u0010\u0013\u001a\u00020\rH&J\b\u0010\u0014\u001a\u00020\u000bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "", "wifiScanningState", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "getWifiScanningState", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "wifiAddingState", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiAddingState;", "getWifiAddingState", "addWifiNetwork", "", "networkInfo", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkInfo;", "key", "", "cancelAddingWifiNetwork", "syncWifiCredential", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiSyncingState;", "wifiNetworkInfo", "retryScanningNetwork", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface WifiConnectionModel {
    void addWifiNetwork(WifiNetworkInfo networkInfo, String key);

    void cancelAddingWifiNetwork();

    ValueStream<WifiAddingState> getWifiAddingState();

    ValueStream<WifiScanningState> getWifiScanningState();

    void retryScanningNetwork();

    ValueStream<WifiSyncingState> syncWifiCredential(WifiNetworkInfo wifiNetworkInfo);
}
