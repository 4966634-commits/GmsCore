package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import androidx.annotation.Nullable;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzffr;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ManageServiceRequest extends RequestBase {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "message-id")
    private int messageId;

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzj;

    @zzjbp(zza = zzfjs.zzaD)
    private int operation = 0;

    @zzjbp(zza = "service-item")
    private ServiceItem serviceItem;

    private ManageServiceRequest(int i, String str, ServiceItem serviceItem) {
        this.messageId = i;
        this.deviceId = zzfkj.zzd(zzfkj.zza(str.getBytes(StandardCharsets.UTF_8)));
        this.serviceItem = serviceItem;
    }

    public static List<RequestBase> make(int i, @Nullable RequestBase requestBase, int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list, @Nullable ServiceItem serviceItem) {
        if (i2 < 0) {
            throw new IllegalArgumentException("messageId is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("eid is null");
        }
        if (str3 == null) {
            throw new IllegalArgumentException("imei is null");
        }
        serviceItem.setEsimDevice(new EsimDevice(str2, zzfhd.zza().zzE(), zzfhd.zza().zzH(), str3, list, 1));
        ArrayList arrayList = new ArrayList();
        if (i == zzffr.AUTH_TOKEN.ordinal() || i == zzffr.OAUTH_2.ordinal()) {
            arrayList.add(requestBase);
        }
        arrayList.add(new ManageServiceRequest(i2, str, serviceItem));
        return arrayList;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public String getMethod() {
        return this.method;
    }

    public int getOperation() {
        return this.operation;
    }

    public ServiceItem getServiceItem() {
        return this.serviceItem;
    }
}
