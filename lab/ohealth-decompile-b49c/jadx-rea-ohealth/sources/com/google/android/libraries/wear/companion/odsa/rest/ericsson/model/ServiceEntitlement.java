package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class ServiceEntitlement {

    @zzjbp(zza = "direct-transfer")
    private boolean directTransfer;

    @zzjbp(zza = "display-name")
    private String displayName;

    @zzjbp(zza = "entitlement-status")
    private int entitlementStatus;

    @zzjbp(zza = "management-websheet")
    private boolean managementWebsheet;

    @zzjbp(zza = "management-websheet-url")
    private String managementWebsheetUrl;

    @zzjbp(zza = zzfjm.zzW)
    private String serviceName;

    @zzjbp(zza = "tc-url")
    private String tcUrl;

    @zzjbp(zza = "visible")
    private boolean visible;

    @zzjbp(zza = "websheet-pre-activation")
    private boolean webSheetPreActivation;

    @zzjbp(zza = "websheet-pre-activation-url")
    private String websheetPreActivationUrl;

    public int getEntitlementStatus() {
        return this.entitlementStatus;
    }

    public String getManagementWebsheetUrl() {
        return this.managementWebsheetUrl;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public String getTcUrl() {
        return this.tcUrl;
    }

    public String getWebsheetPreActivationUrl() {
        return this.websheetPreActivationUrl;
    }

    public boolean isManagementWebsheet() {
        return this.managementWebsheet;
    }

    public boolean isWebSheetPreActivation() {
        return this.webSheetPreActivation;
    }
}
