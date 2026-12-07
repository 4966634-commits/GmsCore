package com.lifesense.plugin.ble.device.ancs;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Intent;
import android.os.Parcelable;
import android.view.accessibility.AccessibilityEvent;
import com.lifesense.plugin.ble.b.a.a;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.oplus.aiunit.vision.m5q;
import com.oplus.aiunit.vision.n4;
import com.oplus.aiunit.vision.o8q;
import com.oplus.aiunit.vision.s3q;
import com.oplus.aiunit.vision.s6q;
import com.oplus.aiunit.vision.x5q;
import com.oplus.aiunit.vision.x9q;
import ic0.c;

@TargetApi(14)
/* loaded from: classes7.dex */
public class NAccessService extends AccessibilityService {
    public static boolean i;
    public static x9q j;

    public static boolean b() {
        return i;
    }

    public final synchronized void a(n4 n4Var) {
        if (n4Var != null) {
            try {
                if (j != null && n4Var.a() != null) {
                    String strG = n4Var.g();
                    String strD = n4Var.d();
                    if (NotificationService.k.equals(strD) && NotificationService.j.equals(strG) && System.currentTimeMillis() - NotificationService.l < 500) {
                        x5q.a().d(null, a.Message_Remind, true, "notification message same ; title=" + strG + " ; text=" + strD, n4Var.a().toString());
                        return;
                    }
                    NotificationService.k = strD;
                    NotificationService.j = strG;
                    NotificationService.l = System.currentTimeMillis();
                    x5q.a().d(null, a.Message_Remind, true, "NAS<< sender=" + strG + "; type:" + n4Var.a().toString(), null);
                    String strG2 = n4Var.g();
                    String strD2 = n4Var.d();
                    s3q s3qVar = new s3q(strG2, strD2, n4Var.a().getValue());
                    s3qVar.B(0);
                    if (s3qVar.G() == LSAppCategory.Wechat.getValue()) {
                        c.n(strD2);
                        s3qVar.C(c.l(strD2, strG2));
                    }
                    j.a(NAccessService.class, s3qVar);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void c(String str, boolean z) {
        String str2 = "NAS:" + str + "...........";
        m5q.c(this, str2, 1);
        if (z) {
            x5q.a().d(null, a.Access_Service, true, str2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: Exception -> 0x0092, TryCatch #0 {Exception -> 0x0092, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x000f, B:11:0x0014, B:13:0x001c, B:16:0x0025, B:19:0x0030, B:22:0x0045, B:24:0x0049, B:26:0x0053, B:35:0x008f, B:27:0x0065, B:29:0x0071, B:32:0x0078, B:34:0x007c), top: B:38:0x0003 }] */
    @Override // android.accessibilityservice.AccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String string;
        LSAppCategory lSAppCategoryD;
        LSAppCategory lSAppCategory;
        String str;
        if (accessibilityEvent != null) {
            try {
                if (accessibilityEvent.getParcelableData() != null && accessibilityEvent.getPackageName() != null && j != null) {
                    Parcelable parcelableData = accessibilityEvent.getParcelableData();
                    if ((parcelableData instanceof Notification) && 64 == accessibilityEvent.getEventType() && !s6q.g(getApplicationContext()) && (lSAppCategoryD = c.d(getApplicationContext(), (string = accessibilityEvent.getPackageName().toString()))) != (lSAppCategory = LSAppCategory.Unknown)) {
                        if (lSAppCategoryD != LSAppCategory.Other || o8q.t().f0(string)) {
                            n4 n4VarE = c.e(getApplicationContext(), string, (Notification) parcelableData);
                            if (n4VarE != null && n4VarE.a() != lSAppCategory) {
                                a(n4VarE);
                                return;
                            }
                            return;
                        }
                        str = "no permission to send this app message,undefine:" + string;
                    }
                    return;
                }
                str = "failed to get parcelable data,is null : " + j;
            } catch (Exception unused) {
                return;
            }
        }
        c(str, false);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        c("onCreate", true);
        i = false;
    }

    @Override // android.app.Service
    public void onDestroy() {
        i = false;
        c("onDestroy", true);
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        c("onInterrupt", true);
        i = false;
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        i = false;
        c("onRebind", true);
        super.onRebind(intent);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onServiceConnected() {
        i = true;
        super.onServiceConnected();
        c("onServiceConnected", true);
        AccessibilityServiceInfo accessibilityServiceInfo = new AccessibilityServiceInfo();
        accessibilityServiceInfo.eventTypes = 64;
        accessibilityServiceInfo.feedbackType = -1;
        accessibilityServiceInfo.notificationTimeout = 100L;
        setServiceInfo(accessibilityServiceInfo);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        c("onStartCommand", true);
        super.onStartCommand(intent, i2, i3);
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        i = false;
        c("onTaskRemoved", true);
        super.onTaskRemoved(intent);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        i = false;
        c("onUnbind", true);
        return super.onUnbind(intent);
    }
}
