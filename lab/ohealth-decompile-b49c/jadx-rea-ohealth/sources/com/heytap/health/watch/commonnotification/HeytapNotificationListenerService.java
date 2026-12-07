package com.heytap.health.watch.commonnotification;

import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.a;
import com.heytap.health.watch.notification.c;
import com.oplus.aiunit.vision.axc;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.rwc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watch/commonnotification/HeytapNotificationListenerService;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "onCreate", "", "onListenerConnected", "onListenerDisconnected", "onNotificationPosted", "sbn", "Landroid/service/notification/StatusBarNotification;", "onNotificationRemoved", "onDestroy", "isWuyiApMode", "", "Companion", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public class HeytapNotificationListenerService extends NotificationListenerService {

    @NotNull
    private static final String TAG = "NTF_ListenerService";

    private final boolean isWuyiApMode() {
        return rwc.a(lo4.managerApi.getCurrActiveMac()).T1();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f2b.o(TAG, "[onCreate] --> " + this);
        a.a.b(this);
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        a.a.onDestroy();
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerConnected() {
        super.onListenerConnected();
        f2b.o(TAG, "[onListenerConnected] --> " + this);
        Bundle bundle = new Bundle();
        bundle.putBoolean("RE_SYNC", true);
        c.a.g(bundle);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerDisconnected() {
        super.onListenerDisconnected();
        f2b.o(TAG, "[onListenerDisconnected] --> " + this);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(@NotNull StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (axc.INSTANCE.a().contains(sbn.getPackageName()) || isWuyiApMode()) {
            return;
        }
        f2b.o(TAG, "onNotificationPosted: key=" + sbn.getKey() + ", flag=" + sbn.getNotification().flags + ",time=" + sbn.getPostTime());
        a.a.c(HealthNotificationBean.INSTANCE.a(sbn));
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(@NotNull StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (axc.INSTANCE.a().contains(sbn.getPackageName()) || isWuyiApMode()) {
            return;
        }
        f2b.o(TAG, "onNotificationRemoved: key=" + sbn.getKey() + ", flag=" + sbn.getNotification().flags);
        a.a.d(HealthNotificationBean.INSTANCE.a(sbn));
    }
}
