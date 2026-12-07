package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.List;

/* loaded from: classes4.dex */
public class DeviceInstance {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "device-name")
    private String deviceName;

    @zzjbp(zza = "device-owner-id")
    private String deviceOwnerId;

    @zzjbp(zza = "device-type")
    private int deviceType;

    @zzjbp(zza = "service-instances")
    private List<ServiceInstance> serviceInstances;

    public List<ServiceInstance> getServiceInstances() {
        return this.serviceInstances;
    }
}
