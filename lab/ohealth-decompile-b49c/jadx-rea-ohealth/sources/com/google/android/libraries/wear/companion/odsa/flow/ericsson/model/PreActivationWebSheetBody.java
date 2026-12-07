package com.google.android.libraries.wear.companion.odsa.flow.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.List;

/* loaded from: classes4.dex */
public class PreActivationWebSheetBody {

    @zzjbp(zza = "esim-device-active")
    private EsimDeviceActive esimDeviceActive;

    @zzjbp(zza = "websheet-session-token")
    private String mWebSheetToken;

    public PreActivationWebSheetBody(String str, String str2, String str3, String str4, List<String> list, String str5) {
        this.mWebSheetToken = str;
        this.esimDeviceActive = new EsimDeviceActive(str2, str3, str4, list, str5);
    }
}
