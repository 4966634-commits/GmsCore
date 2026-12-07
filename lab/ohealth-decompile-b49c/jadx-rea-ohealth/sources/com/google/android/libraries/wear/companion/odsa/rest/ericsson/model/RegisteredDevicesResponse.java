package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.List;

/* loaded from: classes4.dex */
public class RegisteredDevicesResponse extends ResponseBase {

    @zzjbp(zza = "device-info")
    private List<DeviceInstance> deviceInfos;

    public List<DeviceInstance> getDeviceInfos() {
        return this.deviceInfos;
    }
}
