package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cql;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
final class zzbhj {
    private static final Pattern zza = Pattern.compile("^data:[-\\w]+/[-+\\w]+;(charset=(utf|UTF)-8;)?base64,");

    public static boolean zza(@NonNull Uri uri) {
        return zza.matcher(uri.toString()).find();
    }

    public static String zzb(@Nullable Uri uri) {
        if (uri == null) {
            return "<NULL>";
        }
        String strTrim = uri.toString().trim();
        if (strTrim.isEmpty()) {
            return "<EMPTY>";
        }
        if (cql.b(uri.getScheme())) {
            return "<REDACTED>";
        }
        if (!URLUtil.isNetworkUrl(strTrim)) {
            return String.format("%s:%s", uri.getScheme(), "<REDACTED>");
        }
        StringBuilder sb = new StringBuilder(64);
        sb.append(uri.getScheme());
        sb.append("://");
        if (!cql.b(uri.getHost())) {
            sb.append(uri.getHost());
        }
        if (uri.getPort() != -1) {
            sb.append(":");
            sb.append(uri.getPort());
        }
        sb.append("/<REDACTED>");
        return sb.toString();
    }
}
