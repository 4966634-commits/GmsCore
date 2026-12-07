package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import android.os.Build;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.nio.charset.StandardCharsets;

/* loaded from: classes4.dex */
public class AuthorizeDeviceMessage extends RequestBase {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "device-name")
    private String deviceName = Build.MODEL;

    @zzjbp(zza = "device-type")
    private int deviceType = 32;

    @zzjbp(zza = "os-type")
    private int osType = 0;

    @zzjbp(zza = "message-id")
    private int messageId = 1;

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzh;

    public AuthorizeDeviceMessage(String str) {
        this.deviceId = zzfkj.zzd(zzfkj.zza(str.getBytes(StandardCharsets.UTF_8)));
    }
}
