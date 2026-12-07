package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingHandler;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeph implements NotificationOffloadingHandler {
    final /* synthetic */ zzepk zza;

    public zzeph(zzepk zzepkVar) {
        this.zza = zzepkVar;
    }

    @Override // com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingHandler
    public final void onNotificationParsed(ParsedNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        NotificationHandler notificationHandler = this.zza.zzj;
        if (notificationHandler != null) {
            notificationHandler.onNotificationParsed(notification);
        }
    }
}
