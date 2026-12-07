package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbuq {
    private static final String zza;

    static {
        String strZza = zzcx.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zza = strZza;
    }

    public static final /* synthetic */ String zza(zzco zzcoVar) {
        String str = zza;
        String strName = zzcoVar.name();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(strName).length());
        sb.append(str);
        sb.append("/common/");
        sb.append(strName);
        return sb.toString();
    }

    public static final /* synthetic */ String zzb(String str, WatchSpecificSetting watchSpecificSetting) {
        String str2 = zza;
        String featureName = watchSpecificSetting.getFeatureName();
        String name = watchSpecificSetting.getName();
        long jNanoTime = System.nanoTime();
        int length = String.valueOf(str2).length();
        int length2 = String.valueOf(str).length();
        int length3 = String.valueOf(featureName).length();
        StringBuilder sb = new StringBuilder(length + 1 + length2 + 1 + length3 + 1 + String.valueOf(name).length() + 1 + String.valueOf(jNanoTime).length());
        sb.append(str2);
        sb.append("/");
        sb.append(str);
        sb.append("/");
        sb.append(featureName);
        sb.append("/");
        sb.append(name);
        sb.append("/");
        sb.append(jNanoTime);
        return sb.toString();
    }
}
