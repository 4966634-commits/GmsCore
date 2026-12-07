package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceDiscoveryCallback;", "", "onDeviceFound", "", "device", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "onDeviceLost", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface GlobalDeviceDiscoveryCallback {
    void onDeviceFound(@NotNull DisplayDevice device);

    void onDeviceLost(@NotNull DisplayDevice device);
}
