package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.List;

/* loaded from: classes4.dex */
public class ServiceEntitlementStatusResponse extends ResponseBase {

    @zzjbp(zza = "enable-notifications")
    private boolean enableNotifications;

    @zzjbp(zza = "service-entitlement")
    private List<ServiceEntitlement> serviceEntitlements;

    public List<ServiceEntitlement> getServiceEntitlements() {
        return this.serviceEntitlements;
    }

    public boolean isEnableNotifications() {
        return this.enableNotifications;
    }
}
