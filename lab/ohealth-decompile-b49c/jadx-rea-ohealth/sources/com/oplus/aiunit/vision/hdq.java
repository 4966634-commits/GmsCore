package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.ConfigurationCompat;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class hdq {
    public static final SimpleArrayMap a = new SimpleArrayMap();

    @Nullable
    public static Locale b;

    @Nullable
    public static String a(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_install_title);
            case 2:
                return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_update_title);
            case 3:
                return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 22);
                sb.append("Unexpected error code ");
                sb.append(i);
                Log.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    @NonNull
    public static String b(Context context, int i) {
        String strH = i == 6 ? h(context, "common_google_play_services_resolution_required_title") : a(context, i);
        return strH == null ? context.getResources().getString(com.google.android.gms.base.R$string.common_google_play_services_notification_ticker) : strH;
    }

    @NonNull
    public static String c(Context context, int i) {
        Resources resources = context.getResources();
        String strF = f(context);
        if (i == 1) {
            return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_install_text, strF);
        }
        if (i == 2) {
            return j26.g(context) ? resources.getString(com.google.android.gms.base.R$string.common_google_play_services_wear_update_text) : resources.getString(com.google.android.gms.base.R$string.common_google_play_services_update_text, strF);
        }
        if (i == 3) {
            return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_enable_text, strF);
        }
        if (i == 5) {
            return g(context, "common_google_play_services_invalid_account_text", strF);
        }
        if (i == 7) {
            return g(context, "common_google_play_services_network_error_text", strF);
        }
        if (i == 9) {
            return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_unsupported_text, strF);
        }
        if (i == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", strF);
        }
        switch (i) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", strF);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", strF);
            case 18:
                return resources.getString(com.google.android.gms.base.R$string.common_google_play_services_updating_text, strF);
            default:
                return resources.getString(com.google.android.gms.common.R$string.common_google_play_services_unknown_issue, strF);
        }
    }

    @NonNull
    public static String d(Context context, int i) {
        return (i == 6 || i == 19) ? g(context, "common_google_play_services_resolution_required_text", f(context)) : c(context, i);
    }

    @NonNull
    public static String e(Context context, int i) {
        Resources resources = context.getResources();
        return i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(com.google.android.gms.base.R$string.common_google_play_services_enable_button) : resources.getString(com.google.android.gms.base.R$string.common_google_play_services_update_button) : resources.getString(com.google.android.gms.base.R$string.common_google_play_services_install_button);
    }

    public static String f(Context context) {
        String packageName = context.getPackageName();
        try {
            return gwp.a(context).d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String g(Context context, String str, String str2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strH = h(context, str);
        if (strH == null) {
            strH = resources.getString(com.google.android.gms.common.R$string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strH, str2);
    }

    @Nullable
    public static String h(Context context, String str) {
        SimpleArrayMap simpleArrayMap = a;
        synchronized (simpleArrayMap) {
            try {
                Locale locale = ConfigurationCompat.getLocales(context.getResources().getConfiguration()).get(0);
                if (!locale.equals(b)) {
                    simpleArrayMap.clear();
                    b = locale;
                }
                String str2 = (String) simpleArrayMap.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
                if (remoteResource == null) {
                    return null;
                }
                int identifier = remoteResource.getIdentifier(str, TypedValues.Custom.S_STRING, "com.google.android.gms");
                if (identifier == 0) {
                    StringBuilder sb = new StringBuilder(str.length() + 18);
                    sb.append("Missing resource: ");
                    sb.append(str);
                    Log.w("GoogleApiAvailability", sb.toString());
                    return null;
                }
                String string = remoteResource.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    simpleArrayMap.put(str, string);
                    return string;
                }
                StringBuilder sb2 = new StringBuilder(str.length() + 20);
                sb2.append("Got empty resource: ");
                sb2.append(str);
                Log.w("GoogleApiAvailability", sb2.toString());
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
