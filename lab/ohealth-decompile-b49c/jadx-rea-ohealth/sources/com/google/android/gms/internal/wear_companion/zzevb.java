package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public interface zzevb extends zzdbl {
    void zzb();

    void zzc();

    @WorkerThread
    boolean zzd(StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking);
}
