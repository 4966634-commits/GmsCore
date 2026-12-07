package com.google.android.libraries.wear.companion.odsa.flow.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.List;

/* loaded from: classes4.dex */
public class EsimDeviceActive {

    @zzjbp(zza = "device-name")
    private String deviceName;

    @zzjbp(zza = "device-type")
    private String deviceType;

    @zzjbp(zza = "eid")
    private String eid;

    @zzjbp(zza = "serial-number")
    private String imei;

    @zzjbp(zza = "installed-iccids")
    private List<String> installedIccids;

    public EsimDeviceActive(String str, String str2, String str3, List<String> list, String str4) {
        this.eid = str;
        this.deviceType = str2;
        this.imei = str3;
        this.installedIccids = list;
        this.deviceName = str4;
    }
}
