package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class ServiceItem {

    @zzjbp(zza = "esim-device")
    private EsimDevice esimDevice;

    @zzjbp(zza = zzfjm.zzW)
    private String serviceName;

    @zzjbp(zza = "t-c-user-ack")
    private Boolean tCAcked;

    public ServiceItem(String str) {
        this.serviceName = str;
    }

    public EsimDevice getEsimDevice() {
        return this.esimDevice;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public boolean getTCAcked() {
        return this.tCAcked.booleanValue();
    }

    public void setEsimDevice(EsimDevice esimDevice) {
        this.esimDevice = esimDevice;
    }

    public ServiceItem(String str, boolean z) {
        this.serviceName = str;
        this.tCAcked = Boolean.valueOf(z);
    }
}
