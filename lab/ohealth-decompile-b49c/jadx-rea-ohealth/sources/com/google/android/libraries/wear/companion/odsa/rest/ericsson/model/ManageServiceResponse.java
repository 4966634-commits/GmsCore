package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class ManageServiceResponse extends ResponseBase {

    @zzjbp(zza = "service-instance")
    private ServiceInstance serviceInstance;

    @zzjbp(zza = "websheet-session-token")
    private String webSheetSessionToken;

    public ServiceInstance getServiceInstance() {
        return this.serviceInstance;
    }

    public String getWebSheetSessionToken() {
        return this.webSheetSessionToken;
    }

    public boolean hasWebSheetSessionToken() {
        String str = this.webSheetSessionToken;
        return (str == null || str.isEmpty()) ? false : true;
    }
}
