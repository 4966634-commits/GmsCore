package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.R$mipmap;

/* loaded from: classes8.dex */
public final class bh0 {

    public class a implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public static final class b {
        public static boolean a(@NonNull String str, long j) {
            hnh hnhVarM = hnh.m("sp_name_time_interval");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jR = hnhVarM.r(str, 0L);
            hnhVarM.A(str, jCurrentTimeMillis);
            return jCurrentTimeMillis - jR < j;
        }
    }

    public static /* synthetic */ void a(Activity activity, String str, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        activity.startActivity(oea.a(str));
    }

    public static boolean b(String str, String str2) {
        return c(str, str2, false);
    }

    public static boolean c(final String str, String str2, boolean z) {
        if (e(str)) {
            return true;
        }
        f2b.o("AppEnableUtil", "enableApp packageName " + str + " showNotification " + z);
        if (z) {
            if (b.a(str + str2, 172800000L)) {
                f2b.o("AppEnableUtil", "enableApp intercept");
                return false;
            }
            Context contextA = jf8.a();
            int i = com.heytap.health.base.R$string.lib_base_default_notification_name;
            String string = contextA.getString(i);
            String string2 = contextA.getString(com.heytap.health.base.R$string.lib_base_enable_notification_title, d(contextA, str));
            String string3 = contextA.getString(com.heytap.health.base.R$string.lib_base_enable_content, d(contextA, str), str2);
            NotificationManager notificationManager = (NotificationManager) contextA.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("com.heytap.health.base.appdetail", string, 4));
            notificationManager.notify(i, new NotificationCompat.Builder(contextA, "com.heytap.health.base.appdetail").setSmallIcon(R$mipmap.icon_notifycation).setContentTitle(string2).setContentText(string3).setWhen(System.currentTimeMillis()).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(contextA, 0, oea.a(str), BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE)).build());
        } else {
            final Activity activityL = bt.j().l();
            if (activityL != null) {
                new COUIAlertDialogBuilder(activityL).setTitle(activityL.getString(com.heytap.health.base.R$string.lib_base_enable_dialog_title, d(activityL, str))).setMessage(activityL.getString(com.heytap.health.base.R$string.lib_base_enable_content, d(activityL, str), str2)).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new a()).setPositiveButton(com.heytap.health.base.R$string.lib_base_enable_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ah0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        bh0.a(activityL, str, dialogInterface, i2);
                    }
                }).create().show();
            }
        }
        return false;
    }

    public static String d(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 128)).toString();
        } catch (Exception e) {
            f2b.g("AppEnableUtil", "getPackageLabel error " + e.getMessage());
            return "";
        }
    }

    public static boolean e(String str) throws PackageManager.NameNotFoundException {
        if (TextUtils.isEmpty(str)) {
            f2b.o("AppEnableUtil", "isAppEnable false packageName is empty");
            return false;
        }
        try {
            ApplicationInfo applicationInfo = jf8.a().getPackageManager().getApplicationInfo(str, 512);
            if (applicationInfo != null && !applicationInfo.enabled) {
                if ((applicationInfo.flags & 1) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            f2b.g("AppEnableUtil", "isAppEnable error " + e.getMessage());
            f2b.o("AppEnableUtil", "isAppEnable false");
            return false;
        }
    }
}
