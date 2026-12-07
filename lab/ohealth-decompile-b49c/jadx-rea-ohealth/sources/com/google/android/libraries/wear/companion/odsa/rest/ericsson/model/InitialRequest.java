package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import android.os.Build;
import androidx.annotation.Nullable;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjbp;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class InitialRequest {

    @zzjbp(zza = "device-id")
    private String deviceId;

    @zzjbp(zza = "imsi-eap")
    private String imsiEap;

    @zzjbp(zza = "message-id")
    private int messageId;

    @zzjbp(zza = HttpHeaders.METHOD)
    private String method = zzfjm.zzg;

    @zzjbp(zza = "device-type")
    private int deviceType = 32;

    @zzjbp(zza = "os-type")
    private int osType = 0;

    @zzjbp(zza = "device-name")
    private String deviceName = Build.MODEL;

    private InitialRequest(int i, String str, String str2) {
        this.messageId = i;
        this.deviceId = zzfkj.zzf(str);
        this.imsiEap = str2;
    }

    public static List<InitialRequest> make(int i, @Nullable String str, @Nullable String str2) {
        if (i < 0) {
            throw new IllegalArgumentException("messageId is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("imsiEap is null");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InitialRequest(i, str, str2));
        return arrayList;
    }
}
