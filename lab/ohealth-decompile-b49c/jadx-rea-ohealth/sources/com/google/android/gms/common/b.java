package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.PendingIntentCompat;
import androidx.media3.common.C;
import com.oplus.aiunit.vision.gwp;
import com.oplus.aiunit.vision.j26;

/* loaded from: classes3.dex */
public class b {
    public static final int a = c.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    public static final b b = new b();

    @NonNull
    public static b f() {
        return b;
    }

    public int a(@NonNull Context context) {
        return c.getApkVersion(context);
    }

    @Nullable
    public Intent b(@Nullable Context context, int i, @Nullable String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && j26.g(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(gwp.a(context).e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    @Nullable
    public PendingIntent c(@NonNull Context context, int i, int i2) {
        return d(context, i, i2, null);
    }

    @Nullable
    public PendingIntent d(@NonNull Context context, int i, int i2, @Nullable String str) {
        Intent intentB = b(context, i, str);
        if (intentB == null) {
            return null;
        }
        return PendingIntentCompat.getActivity(context, i2, intentB, C.BUFFER_FLAG_FIRST_SAMPLE, false);
    }

    @NonNull
    public String e(int i) {
        return c.getErrorString(i);
    }

    public int g(@NonNull Context context) {
        return h(context, a);
    }

    public int h(@NonNull Context context, int i) {
        int iIsGooglePlayServicesAvailable = c.isGooglePlayServicesAvailable(context, i);
        if (c.isPlayServicesPossiblyUpdating(context, iIsGooglePlayServicesAvailable)) {
            return 18;
        }
        return iIsGooglePlayServicesAvailable;
    }

    public boolean i(@NonNull Context context, @NonNull String str) {
        return c.zza(context, str);
    }

    public boolean j(int i) {
        return c.isUserRecoverableError(i);
    }
}
