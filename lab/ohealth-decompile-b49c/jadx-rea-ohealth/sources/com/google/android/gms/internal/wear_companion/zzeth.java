package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeth {
    public static final NotificationListenerService.Ranking zza(NotificationListenerService.RankingMap rankingMap, String key) {
        Intrinsics.checkNotNullParameter(rankingMap, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        NotificationListenerService.Ranking ranking = new NotificationListenerService.Ranking();
        if (rankingMap.getRanking(key, ranking)) {
            return ranking;
        }
        return null;
    }
}
