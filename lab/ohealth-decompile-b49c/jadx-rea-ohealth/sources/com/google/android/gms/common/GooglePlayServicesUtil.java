package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.oplus.aiunit.vision.sg8;
import com.oplus.aiunit.vision.uh8;
import com.oplus.aiunit.vision.yeq;

/* loaded from: classes3.dex */
public final class GooglePlayServicesUtil extends c {

    @NonNull
    public static final String GMS_ERROR_DIALOG = "GooglePlayServicesErrorDialog";

    @NonNull
    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = c.GOOGLE_PLAY_SERVICES_VERSION_CODE;

    @NonNull
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";

    private GooglePlayServicesUtil() {
    }

    @Nullable
    @Deprecated
    public static Dialog getErrorDialog(int i, @NonNull Activity activity, int i2) {
        return getErrorDialog(i, activity, i2, null);
    }

    @NonNull
    @Deprecated
    public static PendingIntent getErrorPendingIntent(int i, @NonNull Context context, int i2) {
        return b.f().c(context, i, i2);
    }

    @NonNull
    @Deprecated
    public static String getErrorString(int i) {
        return c.getErrorString(i);
    }

    @NonNull
    public static Context getRemoteContext(@NonNull Context context) {
        return c.getRemoteContext(context);
    }

    @NonNull
    public static Resources getRemoteResource(@NonNull Context context) {
        return c.getRemoteResource(context);
    }

    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context context) {
        return c.isGooglePlayServicesAvailable(context);
    }

    @Deprecated
    public static boolean isUserRecoverableError(int i) {
        return c.isUserRecoverableError(i);
    }

    public static boolean isUsingBackgroundThreadExecutorForBindService() {
        return uh8.E();
    }

    @Deprecated
    public static boolean showErrorDialogFragment(int i, @NonNull Activity activity, int i2) {
        return showErrorDialogFragment(i, activity, i2, null);
    }

    @Deprecated
    public static void showErrorNotification(int i, @NonNull Context context) throws Resources.NotFoundException {
        a aVarM = a.m();
        if (c.isPlayServicesPossiblyUpdating(context, i) || c.isPlayStorePossiblyUpdating(context, i)) {
            aVarM.w(context);
        } else {
            aVarM.o(context, i);
        }
    }

    public static boolean useBackgroundThreadExecutorForBindService() {
        return uh8.D();
    }

    public static void useBackgroundThreadForConnectionCallback() {
        sg8.d();
    }

    @Nullable
    @Deprecated
    public static Dialog getErrorDialog(int i, @NonNull Activity activity, int i2, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        if (true == c.isPlayServicesPossiblyUpdating(activity, i)) {
            i = 18;
        }
        return a.m().k(activity, i, i2, onCancelListener);
    }

    @Deprecated
    public static int isGooglePlayServicesAvailable(@NonNull Context context, int i) {
        return c.isGooglePlayServicesAvailable(context, i);
    }

    @Deprecated
    public static boolean showErrorDialogFragment(int i, @NonNull Activity activity, int i2, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        return showErrorDialogFragment(i, activity, null, i2, onCancelListener);
    }

    public static boolean showErrorDialogFragment(int i, @NonNull Activity activity, @Nullable Fragment fragment, int i2, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        if (true == c.isPlayServicesPossiblyUpdating(activity, i)) {
            i = 18;
        }
        int i3 = i;
        a aVarM = a.m();
        if (fragment == null) {
            return aVarM.n(activity, i3, i2, onCancelListener);
        }
        Dialog dialogP = aVarM.p(activity, i3, yeq.c(fragment, a.m().b(activity, i3, "d"), i2), onCancelListener, null);
        if (dialogP == null) {
            return false;
        }
        aVarM.v(activity, dialogP, GMS_ERROR_DIALOG, onCancelListener);
        return true;
    }
}
