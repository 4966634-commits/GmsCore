package com.heytap.health.base.notification;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.f2b;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class ClickNotificationReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws SecurityException {
        ComponentName componentName;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (it.next().processName.equals(context.getPackageName())) {
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0 && (componentName = runningTasks.get(0).topActivity) != null) {
                    String packageName = componentName.getPackageName();
                    String className = componentName.getClassName();
                    if (packageName.equals(context.getPackageName())) {
                        f2b.c("ClickNotificationReceiver", "process running activityName:" + className);
                        try {
                            context.startActivity(new Intent(context, Class.forName(className)).addFlags(270532608));
                            return;
                        } catch (ClassNotFoundException e) {
                            f2b.g("ClickNotificationReceiver", e.getMessage());
                        }
                    }
                }
            }
        }
        f2b.c("ClickNotificationReceiver", "process dead activityName");
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        launchIntentForPackage.setFlags(270532608);
        context.startActivity(launchIntentForPackage);
    }
}
