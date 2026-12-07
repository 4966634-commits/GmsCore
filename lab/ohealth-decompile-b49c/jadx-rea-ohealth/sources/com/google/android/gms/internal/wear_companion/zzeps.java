package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;

/* loaded from: classes3.dex */
public interface zzeps {
    @WorkerThread
    NotificationStyle zza(StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking);

    String zzb(Notification notification);
}
