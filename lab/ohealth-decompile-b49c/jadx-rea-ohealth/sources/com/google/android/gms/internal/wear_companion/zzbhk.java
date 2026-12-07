package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.os.Build;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cql;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public abstract class zzbhk {
    private static final zziqo zza = zziqo.zzf("UrlChecker");
    private static final Pattern zzb = Pattern.compile("(\\.|%2e){2,}|%u", 2);

    public abstract boolean zza(@NonNull String str);

    public final boolean zzb(@NonNull Uri uri) {
        if (Build.VERSION.SDK_INT < 30) {
            uri = Uri.parse(uri.toString());
        }
        Uri.Builder builderEncodedFragment = uri.buildUpon().encodedFragment(null);
        if (uri.isHierarchical()) {
            builderEncodedFragment.clearQuery();
        }
        String string = builderEncodedFragment.build().toString();
        if (zzb.matcher(string).find()) {
            ((zziqk) ((zziqk) zza.zze()).zzn("com/google/android/libraries/saferwebview/UrlChecker", "isUrlAllowlisted", 78, "UrlChecker.java")).zzo("'..' and '%%u' are not allowed in '%s'", zzbhj.zzb(uri));
            return false;
        }
        if ((!cql.b(uri.getHost()) && "https".equalsIgnoreCase(uri.getScheme())) || URLUtil.isAssetUrl(string) || URLUtil.isAboutUrl(string) || string.startsWith("file:///android_res/")) {
            return zza(string);
        }
        ((zziqk) ((zziqk) zza.zze()).zzn("com/google/android/libraries/saferwebview/UrlChecker", "isUrlAllowlisted", 88, "UrlChecker.java")).zzo("Url '%s' is not allowed (empty host/non-https or non resource/asset/about url)", zzbhj.zzb(uri));
        return false;
    }
}
