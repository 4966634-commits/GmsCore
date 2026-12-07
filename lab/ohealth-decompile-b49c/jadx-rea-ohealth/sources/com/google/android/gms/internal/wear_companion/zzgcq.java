package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationFilteringModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationListenerModel;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationSettingsApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgcq implements NotificationSettingsApi {
    private final NotificationListenerModel zza;
    private final NotificationFilteringModel zzb;

    public zzgcq(NotificationListenerModel notificationListenerModel, NotificationFilteringModel notificationFilteringModel) {
        Intrinsics.checkNotNullParameter(notificationListenerModel, "notificationListenerModel");
        Intrinsics.checkNotNullParameter(notificationFilteringModel, "notificationFilteringModel");
        this.zza = notificationListenerModel;
        this.zzb = notificationFilteringModel;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationSettingsApi
    public final NotificationFilteringModel getNotificationFilteringModel() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationSettingsApi
    public final NotificationListenerModel getNotificationListenerModel() {
        return this.zza;
    }
}
