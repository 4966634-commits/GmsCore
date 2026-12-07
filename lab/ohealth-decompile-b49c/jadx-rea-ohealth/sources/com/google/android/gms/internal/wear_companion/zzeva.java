package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import java.util.List;

/* loaded from: classes3.dex */
public interface zzeva extends zzdbl {
    @WorkerThread
    zzeuu zzb(StatusBarNotification statusBarNotification, List list, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification);
}
