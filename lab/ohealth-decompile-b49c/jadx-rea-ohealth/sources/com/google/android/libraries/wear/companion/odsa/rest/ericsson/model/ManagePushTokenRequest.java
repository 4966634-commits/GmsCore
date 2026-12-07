package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import androidx.annotation.Nullable;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzffr;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ManagePushTokenRequest extends RequestBase {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "message-id")
    private int messageId;

    @zzjbp(zza = zzfjs.zzaD)
    private int operation;

    @zzjbp(zza = "push-token")
    private String pushToken;

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzl;

    @zzjbp(zza = zzfjm.zzW)
    private String serviceName = "esim";

    public ManagePushTokenRequest(int i, String str, int i2, String str2) {
        this.messageId = i;
        this.deviceId = zzfkj.zzd(zzfkj.zza(str.getBytes(StandardCharsets.UTF_8)));
        this.operation = i2;
        this.pushToken = str2;
    }

    public static List<RequestBase> make(int i, @Nullable RequestBase requestBase, int i2, @Nullable String str, int i3, @Nullable String str2) throws IllegalArgumentException {
        if (i2 <= 0) {
            throw new IllegalArgumentException("messageId is " + i2);
        }
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        if (i3 < 0 || i3 > 1) {
            throw new IllegalArgumentException("operation is " + i3);
        }
        if (str2 == null) {
            throw new IllegalArgumentException("pushToken is null");
        }
        ArrayList arrayList = new ArrayList();
        if (i == zzffr.AUTH_TOKEN.ordinal() || i == zzffr.OAUTH_2.ordinal()) {
            arrayList.add(requestBase);
        }
        arrayList.add(new ManagePushTokenRequest(i2, str, i3, str2));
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

    public String getPushToken() {
        return this.pushToken;
    }

    public String getServiceName() {
        return this.serviceName;
    }
}
