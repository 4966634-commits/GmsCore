package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzffr;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ServiceEntitlementStatusRequest extends RequestBase {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "service-list")
    private List<String> serviceList = new ArrayList();

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzk;

    @zzjbp(zza = "message-id")
    private int messageId = zzfjm.zzp;

    private ServiceEntitlementStatusRequest(@NonNull String str) {
        this.deviceId = zzfkj.zzd(zzfkj.zza(str.getBytes(StandardCharsets.UTF_8)));
        this.serviceList.add("esim");
    }

    public static List<RequestBase> make(int i, @Nullable RequestBase requestBase, @Nullable String str) {
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        ArrayList arrayList = new ArrayList();
        if (i == zzffr.AUTH_TOKEN.ordinal() || i == zzffr.OAUTH_2.ordinal()) {
            arrayList.add(requestBase);
        }
        arrayList.add(new ServiceEntitlementStatusRequest(str));
        return arrayList;
    }
}
