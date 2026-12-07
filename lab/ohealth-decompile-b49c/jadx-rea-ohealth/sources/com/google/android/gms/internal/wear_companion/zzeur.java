package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeur extends zzeuz {
    public static final zzeur zza = new zzeur();

    private zzeur() {
        super(null);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zzeur);
    }

    public final int hashCode() {
        return 1558691332;
    }

    public final String toString() {
        return "FilterMediaNotifications";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final String zzb() {
        return "FilterMediaNotifications";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final zzeuu zzc(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        if (Intrinsics.areEqual(notification.getNotification().extras.getString(NotificationCompat.EXTRA_TEMPLATE), Notification.MediaStyle.class.getName())) {
            return zzeuu.zze;
        }
        return null;
    }
}
