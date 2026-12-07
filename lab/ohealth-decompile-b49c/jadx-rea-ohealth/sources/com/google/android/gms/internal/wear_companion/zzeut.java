package com.google.android.gms.internal.wear_companion;

import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeut extends zzeuz {
    private final zzenj zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeut(zzenj userProfileHelper) {
        super(null);
        Intrinsics.checkNotNullParameter(userProfileHelper, "userProfileHelper");
        this.zza = userProfileHelper;
        this.zzb = "FilterPrivateSpaceNotifications";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final zzeuu zzc(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        UserHandle user = notification.getUser();
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        if (this.zza.zza(user)) {
            return zzeuu.zzh;
        }
        return null;
    }
}
