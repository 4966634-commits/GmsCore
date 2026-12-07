package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class ServiceInstance {

    @zzjbp(zza = "config-parameters")
    private String configParameters;

    @zzjbp(zza = "end-time")
    private String endTime;

    @zzjbp(zza = "esim-device")
    private EsimDevice esimDevice;

    @zzjbp(zza = "expiration-time")
    private int expirationTime;

    @zzjbp(zza = "friendly-name")
    private String friendlyName;

    @zzjbp(zza = "is-owner")
    private boolean isOwner;

    @zzjbp(zza = zzfjm.zzV)
    private String msisdn;

    @zzjbp(zza = "service-instance-id")
    private String serviceInstanceId;

    @zzjbp(zza = zzfjm.zzW)
    private String serviceName;

    @zzjbp(zza = "service-owner-id")
    private String serviceOwnerId;

    public String getConfigParameters() {
        return this.configParameters;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public EsimDevice getEsimDevice() {
        return this.esimDevice;
    }

    public int getExpirationTime() {
        return this.expirationTime;
    }

    public String getFriendlyName() {
        return this.friendlyName;
    }

    public String getMsisdn() {
        return this.msisdn;
    }

    public String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public String getServiceOwnerId() {
        return this.serviceOwnerId;
    }

    public boolean isOwner() {
        return this.isOwner;
    }
}
