package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import com.google.android.gms.wearable.PutDataRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbiz {
    public static final zzbiz zza = new zzbiz();

    private zzbiz() {
    }

    public final Uri zza(String node, String path) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        Uri uriBuild = new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority(node).path(path).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final String zzb(String node, String pathPrefix) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        String strRemovePrefix = StringsKt.removePrefix(pathPrefix, (CharSequence) "/");
        StringBuilder sb = new StringBuilder(String.valueOf(node).length() + 1 + String.valueOf(strRemovePrefix).length());
        sb.append(node);
        sb.append("/");
        sb.append(strRemovePrefix);
        return sb.toString();
    }

    public final String zzc(String pathPrefix) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        return "*/".concat(String.valueOf(StringsKt.removePrefix(pathPrefix, (CharSequence) "/")));
    }
}
