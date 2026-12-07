package com.google.android.libraries.wear.companion.notification.handler;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.Deprecated;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0003H'J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\u0003H'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH'J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H'J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0010H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;", "", "onCreate", "", "onDestroy", "onListenerConnected", "processor", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationProcessor;", "onListenerDisconnected", "onListenerHintsChanged", "hints", "", "onNotificationParsed", "parsedNotification", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;", "onNotificationPosted", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationBridgeBehavior;", "sbn", "Landroid/service/notification/StatusBarNotification;", "rankingMap", "Landroid/service/notification/NotificationListenerService$RankingMap;", "metadata", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationMetadata;", "onNotificationRemoved", "onNotificationSend", "Lcom/google/android/libraries/wear/companion/notification/handler/ExtraNotificationData;", "notificationBridgeBehavior", "java.com.google.android.libraries.wear.companion.notification.handler_handler"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NotificationHandler {
    @WorkerThread
    void onCreate();

    @WorkerThread
    void onDestroy();

    @WorkerThread
    void onListenerConnected(NotificationProcessor processor);

    @WorkerThread
    void onListenerDisconnected();

    @WorkerThread
    void onListenerHintsChanged(int hints);

    @Deprecated(message = "Use NotificationProcessor::offloadingModel.attachHandler")
    @WorkerThread
    void onNotificationParsed(ParsedNotification parsedNotification);

    @WorkerThread
    NotificationBridgeBehavior onNotificationPosted(StatusBarNotification sbn, NotificationListenerService.RankingMap rankingMap, NotificationMetadata metadata);

    @WorkerThread
    void onNotificationRemoved(StatusBarNotification sbn);

    @WorkerThread
    ExtraNotificationData onNotificationSend(StatusBarNotification sbn, NotificationListenerService.RankingMap rankingMap, NotificationBridgeBehavior notificationBridgeBehavior);
}
