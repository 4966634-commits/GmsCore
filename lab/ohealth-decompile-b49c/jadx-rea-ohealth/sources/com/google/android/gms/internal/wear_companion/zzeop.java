package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public interface zzeop {
    static /* synthetic */ zzfbl zzb(zzeop zzeopVar, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            ranking = null;
        }
        NotificationListenerService.Ranking ranking2 = ranking;
        if ((i & 4) != 0) {
            j = 0;
        }
        return zzeopVar.zza(statusBarNotification, ranking2, j, false);
    }

    @WorkerThread
    zzfbl zza(StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, long j, boolean z);
}
