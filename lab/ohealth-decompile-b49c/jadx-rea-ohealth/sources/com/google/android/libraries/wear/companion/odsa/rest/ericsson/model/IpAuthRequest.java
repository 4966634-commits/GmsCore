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
public class IpAuthRequest {

    @zzjbp(zza = "device-id")
    private String deviceId;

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

    private IpAuthRequest(int i, String str) {
        this.messageId = i;
        this.deviceId = zzfkj.zzf(str);
    }

    public static List<IpAuthRequest> make(int i, @Nullable String str) {
        if (i < 0) {
            throw new IllegalArgumentException("messageId is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("deviceId is null");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IpAuthRequest(i, str));
        return arrayList;
    }
}
