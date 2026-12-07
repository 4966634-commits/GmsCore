package com.google.android.libraries.wear.companion.notification.offloading;

import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/offloading/NotificationOffloadingHandler;", "", "onNotificationParsed", "", "notification", "Lcom/google/android/libraries/wear/companion/notification/parser/ParsedNotification;", "java.com.google.android.libraries.wear.companion.notification.offloading_offloading"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface NotificationOffloadingHandler {
    @WorkerThread
    void onNotificationParsed(ParsedNotification notification);
}
