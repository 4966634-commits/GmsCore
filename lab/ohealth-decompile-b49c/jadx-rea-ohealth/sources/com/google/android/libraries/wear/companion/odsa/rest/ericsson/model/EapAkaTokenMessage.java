package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import android.os.Build;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.nio.charset.StandardCharsets;

/* loaded from: classes4.dex */
public class EapAkaTokenMessage extends RequestBase {

    @zzjbp(zza = "aka-token")
    private String akaToken;

    @zzjbp(zza = "app-token")
    private String appToken;

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "imsi-eap")
    private String imsiEap;

    @zzjbp(zza = "message-id")
    private int messageId;

    @zzjbp(zza = "device-name")
    private String deviceName = Build.MODEL;

    @zzjbp(zza = "device-type")
    private int deviceType = 32;

    @zzjbp(zza = "os-type")
    private int osType = 0;

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzg;

    public EapAkaTokenMessage(EapPayldResponse eapPayldResponse, String str, String str2) {
        this.akaToken = eapPayldResponse.getAkaToken();
        this.imsiEap = str;
        this.deviceId = zzfkj.zzd(zzfkj.zza(str2.getBytes(StandardCharsets.UTF_8)));
        this.messageId = eapPayldResponse.getMessageId();
    }

    public String getAkaToken() {
        return this.akaToken;
    }

    public String getAppToken() {
        return this.appToken;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public String getImsiEap() {
        return this.imsiEap;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public String getMethod() {
        return this.method;
    }

    public int getOsType() {
        return this.osType;
    }
}
