package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import androidx.annotation.Nullable;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzffr;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class RegisteredDevicesRequest extends RequestBase {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "eid-list")
    private List<String> eidList;

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzi;

    @zzjbp(zza = "message-id")
    private int messageId = zzfjm.zzq;

    private RegisteredDevicesRequest(@Nullable String str, @Nullable List<String> list) {
        this.eidList = new ArrayList();
        this.deviceId = zzfkj.zzf(str);
        this.eidList = list;
    }

    public static List<RequestBase> make(int i, @Nullable RequestBase requestBase, @Nullable String str, @Nullable List<String> list) {
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        ArrayList arrayList = new ArrayList();
        if (i == zzffr.AUTH_TOKEN.ordinal() || i == zzffr.OAUTH_2.ordinal()) {
            arrayList.add(requestBase);
        }
        arrayList.add(new RegisteredDevicesRequest(str, list));
        return arrayList;
    }
}
