package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.service.notification.StatusBarNotification;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfbc {
    private zzfbc() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzd(String str, String str2, int i, String str3, String str4) {
        if (str3 == null) {
            str3 = "null_tag";
        }
        String strZze = zze(str3);
        String strZze2 = zze(str4);
        int length = String.valueOf(str).length();
        int length2 = String.valueOf(str2).length();
        int length3 = String.valueOf(i).length();
        StringBuilder sb = new StringBuilder(length + 22 + length2 + 1 + length3 + 1 + String.valueOf(strZze).length() + 1 + String.valueOf(strZze2).length());
        sb.append("/bridger/stream_item:");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        sb.append(":");
        sb.append(i);
        sb.append(":");
        sb.append(strZze);
        sb.append(":");
        sb.append(strZze2);
        return sb.toString();
    }

    private final String zze(String str) {
        String strEncode = Uri.encode(str);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(StringsKt.replace$default(strEncode, "~", "%7E", false, 4, (Object) null), '%', '~', false, 4, (Object) null);
    }

    private final String zzf(String str) {
        String strDecode = Uri.decode(StringsKt.replace$default(str, '~', '%', false, 4, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return strDecode;
    }

    public final String zza(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return zzf(StringsKt.substringAfterLast$default(path, ":", (String) null, 2, (Object) null));
    }

    public final String zzb(String phoneNodeId, StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(phoneNodeId, "phoneNodeId");
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        String packageName = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int id = sbn.getId();
        String tag = sbn.getTag();
        String key = sbn.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        return zzd(phoneNodeId, packageName, id, tag, key);
    }

    public /* synthetic */ zzfbc(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
