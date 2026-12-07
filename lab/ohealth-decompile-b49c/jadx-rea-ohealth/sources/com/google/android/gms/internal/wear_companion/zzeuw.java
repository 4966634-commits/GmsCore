package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeuw extends zzeuz {
    private final zzevb zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeuw(zzevb silentNotificationFilterModel) {
        super(null);
        Intrinsics.checkNotNullParameter(silentNotificationFilterModel, "silentNotificationFilterModel");
        this.zza = silentNotificationFilterModel;
        this.zzb = "FilterSilentNotifications";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz, com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.zza(writer);
        writer.zzb(writer.zza() + 1);
        try {
            this.zza.zza(writer);
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final zzeuu zzc(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        NotificationListenerService.Ranking rankingZza;
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        if (rankingMap != null) {
            String key = notification.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            rankingZza = zzeth.zza(rankingMap, key);
        } else {
            rankingZza = null;
        }
        if (this.zza.zzd(notification, rankingZza)) {
            return zzeuu.zzi;
        }
        return null;
    }
}
