package com.heytap.health.receiver;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.heytap.health.SportHealthApplication;
import com.heytap.health.base.base.BaseClickBroadcast;
import com.heytap.health.main.MainActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k48;
import java.util.List;

/* loaded from: classes11.dex */
public class StartAppReceiver extends BaseClickBroadcast {
    public static final String a = SportHealthApplication.b().getPackageName();

    @Override // android.content.BroadcastReceiver
    @SuppressLint({"NewApi"})
    public void onReceive(Context context, Intent intent) throws SecurityException {
        int i;
        Intent intent2 = new Intent("android.intent.action.MAIN");
        if (k48.k().l()) {
            return;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(20);
            boolean z = false;
            if (runningTasks != null) {
                i = 0;
                for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                    String packageName = runningTaskInfo.topActivity.getPackageName();
                    String str = a;
                    if (packageName.equals(str) || runningTaskInfo.baseActivity.getPackageName().equals(str)) {
                        z = true;
                        break;
                    }
                    i++;
                }
            } else {
                i = 0;
            }
            if (z) {
                String className = runningTasks.get(i).topActivity.getClassName();
                f2b.c("StartAppReceiver", "className : " + className);
                try {
                    intent2.setClass(context, Class.forName(className));
                } catch (ClassNotFoundException e) {
                    intent2.setClass(context, MainActivity.class);
                    f2b.g("StartAppReceiver", e.getMessage());
                }
            } else {
                intent2.setClass(context, MainActivity.class);
            }
        } else {
            intent2.setClass(context, MainActivity.class);
        }
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setFlags(270532608);
        context.startActivity(intent2);
    }
}
