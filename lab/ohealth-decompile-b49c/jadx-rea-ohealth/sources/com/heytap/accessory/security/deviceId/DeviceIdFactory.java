package com.heytap.accessory.security.deviceId;

/* loaded from: classes8.dex */
public class DeviceIdFactory {
    private static IDeviceIdFetcher sIDeviceIdFetcher;

    public static IDeviceIdFetcher getIDeviceIdFetcher() {
        if (sIDeviceIdFetcher == null) {
            sIDeviceIdFetcher = new b();
        }
        return sIDeviceIdFetcher;
    }

    public static void setIDeviceIdFetcher(IDeviceIdFetcher iDeviceIdFetcher) {
        sIDeviceIdFetcher = iDeviceIdFetcher;
    }
}
