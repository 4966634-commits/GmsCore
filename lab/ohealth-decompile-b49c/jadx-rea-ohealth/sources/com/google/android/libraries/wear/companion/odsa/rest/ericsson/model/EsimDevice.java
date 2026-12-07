package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.List;

/* loaded from: classes4.dex */
public class EsimDevice {

    @zzjbp(zza = "device-name")
    private String deviceName;

    @zzjbp(zza = "device-type")
    private String deviceType;

    @zzjbp(zza = "eid")
    private String eid;

    @zzjbp(zza = "e-uicc")
    private Euicc euicc;

    @zzjbp(zza = "serial-number")
    private String imei;

    @zzjbp(zza = "installed-iccids")
    private List<String> intalledIccids;

    @zzjbp(zza = "mgmt-token")
    private String mgmtToken;

    @zzjbp(zza = "mode")
    private Integer mode;

    public EsimDevice(String str, String str2, String str3, String str4, List<String> list, int i) {
        this.eid = str;
        this.deviceType = str2;
        this.deviceName = str3;
        this.imei = str4;
        this.intalledIccids = list;
        this.mode = Integer.valueOf(i);
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getEid() {
        return this.eid;
    }

    public Euicc getEuicc() {
        return this.euicc;
    }

    public String getImei() {
        return this.imei;
    }

    public List<String> getIntalledIccids() {
        return this.intalledIccids;
    }

    public String getMgmtToken() {
        return this.mgmtToken;
    }

    public Integer getMode() {
        return this.mode;
    }
}
