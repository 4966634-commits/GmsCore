package com.lifesense.plugin.ble.device.ancs;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.IBinder;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import com.lifesense.plugin.ble.b.a.a;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.oplus.aiunit.vision.m5q;
import com.oplus.aiunit.vision.n4;
import com.oplus.aiunit.vision.o8q;
import com.oplus.aiunit.vision.s3q;
import com.oplus.aiunit.vision.x5q;
import com.oplus.aiunit.vision.x9q;
import ic0.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
public class NotificationService extends NotificationListenerService {
    public static Map i = new HashMap();
    public static String j = "";
    public static String k = "";
    public static long l = 0;
    public static boolean m;
    public static x9q n;

    public static boolean d() {
        return m;
    }

    public final void a(String str, int i2) {
        i.put(str, Integer.valueOf(i2));
    }

    public final int b() {
        Iterator it = i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    public final synchronized void c(n4 n4Var) {
        int iB;
        if (n4Var != null) {
            try {
                if (n != null && n4Var.a() != null) {
                    String strG = n4Var.g();
                    String strD = n4Var.d();
                    if (k.equals(strD) && j.equals(strG) && System.currentTimeMillis() - l < 500) {
                        x5q.a().d(null, a.Message_Remind, true, "notification message same ; title=" + strG + " ; text=" + strD, n4Var.a().toString());
                        return;
                    }
                    k = strD;
                    j = strG;
                    l = System.currentTimeMillis();
                    LSAppCategory lSAppCategoryA = n4Var.a();
                    LSAppCategory lSAppCategory = LSAppCategory.Wechat;
                    if (lSAppCategoryA == lSAppCategory) {
                        a(strG, c.p(strD));
                        iB = b();
                    } else {
                        iB = 0;
                    }
                    x5q.a().d(null, a.Message_Remind, true, "NLS<< unreadCount=" + iB + " ; sender=" + strG + "; type:" + n4Var.a().toString(), null);
                    String strG2 = n4Var.g();
                    String strD2 = n4Var.d();
                    s3q s3qVar = new s3q(strG2, strD2, n4Var.a().getValue());
                    s3qVar.B(iB);
                    if (s3qVar.G() == lSAppCategory.getValue()) {
                        c.n(strD2);
                        s3qVar.C(c.l(strD2, strG2));
                    }
                    n.a(this, s3qVar);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void e(String str, boolean z) {
        String str2 = "NLS:" + str + "...........";
        m5q.c(this, str2, 1);
        if (z) {
            x5q.a().d(null, a.Notification_Service, true, str2, null);
        }
    }

    public final void f(String str) {
        if (i.containsKey(str)) {
            i.remove(str);
        }
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public IBinder onBind(Intent intent) {
        m = true;
        e("onBind", true);
        return super.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        e("onCreate", true);
        m = false;
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public void onDestroy() {
        m = false;
        e("onDestroy", true);
        super.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification statusBarNotification) {
        m = true;
        try {
            if (n != null && statusBarNotification != null && statusBarNotification.getNotification() != null) {
                String packageName = statusBarNotification.getPackageName();
                LSAppCategory lSAppCategoryD = c.d(getApplicationContext(), statusBarNotification.getPackageName());
                LSAppCategory lSAppCategory = LSAppCategory.Unknown;
                if (lSAppCategoryD == lSAppCategory) {
                    return;
                }
                if (lSAppCategoryD == LSAppCategory.Other && !o8q.t().f0(packageName)) {
                    e("no permission send this app message,undefine:" + packageName, false);
                    return;
                }
                n4 n4VarE = c.e(getApplicationContext(), statusBarNotification.getPackageName(), statusBarNotification.getNotification());
                if (n4VarE == null || n4VarE.a() == lSAppCategory) {
                    return;
                }
                c(n4VarE);
                return;
            }
            x5q.a().d(null, a.Warning_Message, false, "phone message listener is null", null);
        } catch (Exception e) {
            x5q.a().d(null, a.Message_Remind, false, "notification posted message,has exception..., data obj >> " + statusBarNotification.toString() + "; exception obj >> { " + e.toString() + " }", null);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null) {
            try {
                if (statusBarNotification.getNotification() != null && statusBarNotification.getNotification().extras != null) {
                    if (LSAppCategory.Wechat == c.d(this, statusBarNotification.getPackageName())) {
                        f(statusBarNotification.getNotification().extras.getString(NotificationCompat.EXTRA_TITLE));
                    }
                }
            } catch (Exception e) {
                x5q.a().d(null, a.Message_Remind, false, "notification remove message,has exception..., data obj >> " + statusBarNotification.toString() + "; exception obj >> { " + e.toString() + " }", null);
            }
        }
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m = true;
        e("onRebind", true);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        m = false;
        e("onStartCommand", true);
        super.onStartCommand(intent, i2, i3);
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        m = false;
        e("onTaskRemoved", true);
        super.onTaskRemoved(intent);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m = false;
        e("onUnbind", true);
        try {
            startService(intent);
            return super.onUnbind(intent);
        } catch (Exception unused) {
            e("failed to start notifiation service,has exception....", true);
            return super.onUnbind(intent);
        }
    }
}
