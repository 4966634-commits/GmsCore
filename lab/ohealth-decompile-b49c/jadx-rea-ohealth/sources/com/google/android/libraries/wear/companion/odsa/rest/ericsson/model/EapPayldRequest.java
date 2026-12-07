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
public class EapPayldRequest {

    @zzjbp(zza = "aka-challenge-rsp")
    private String akaChallengeRsp;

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

    private EapPayldRequest(int i, String str, String str2, String str3) {
        this.messageId = i;
        this.deviceId = zzfkj.zzf(str);
        this.imsiEap = str2;
        this.akaChallengeRsp = str3;
    }

    public static List<EapPayldRequest> make(int i, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (i < 0) {
            throw new IllegalArgumentException("messageId is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("imsiEap is null");
        }
        if (str3 == null) {
            throw new IllegalArgumentException("akaChallengeRsp is null");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EapPayldRequest(i, str, str2, str3));
        return arrayList;
    }
}
