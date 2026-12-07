package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzevd implements zzeva {
    private static final zzevc zza = new zzevc(null);
    private static final String zzc;
    private final List zzb;

    static {
        String strZzb = zzbne.zzb("NotificationFilterModel");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzevd(zzepu mutedAppsModel, zzevb silentNotificationFilterModel, zzeqn bridgeModeModel, zzepw suspendedAppsModel, zzdrl featureFlags, zzesv notificationDataCache, zzenj userProfileHelper) {
        Intrinsics.checkNotNullParameter(mutedAppsModel, "mutedAppsModel");
        Intrinsics.checkNotNullParameter(silentNotificationFilterModel, "silentNotificationFilterModel");
        Intrinsics.checkNotNullParameter(bridgeModeModel, "bridgeModeModel");
        Intrinsics.checkNotNullParameter(suspendedAppsModel, "suspendedAppsModel");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(notificationDataCache, "notificationDataCache");
        Intrinsics.checkNotNullParameter(userProfileHelper, "userProfileHelper");
        this.zzb = CollectionsKt.listOf((Object[]) new zzeuz[]{zzeun.zza, zzeup.zza, zzeuq.zza, new zzeus(featureFlags), new zzeuy(mutedAppsModel), zzeur.zza, new zzeuw(silentNotificationFilterModel), new zzeuv(bridgeModeModel), new zzeux(suspendedAppsModel), new zzeuo(featureFlags, notificationDataCache), new zzeut(userProfileHelper)});
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("NotificationFilterModel");
        writer.zzb(writer.zza() + 1);
        try {
            Iterator it = this.zzb.iterator();
            while (it.hasNext()) {
                ((zzeuz) it.next()).zza(writer);
            }
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeva
    public final zzeuu zzb(StatusBarNotification notification, List filters, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        zzeuu zzeuuVarZzc;
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        Iterator it = filters.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzeuuVarZzc = null;
                break;
            }
            zzeuz zzeuzVar = (zzeuz) it.next();
            Intrinsics.checkNotNullParameter(notification, "notification");
            Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
            zzeuuVarZzc = zzeuzVar.zzc(notification, rankingMap, parsedNotification);
            if (zzeuuVarZzc != null) {
                break;
            }
        }
        if (zzeuuVarZzc != null) {
            String str = zzc;
            if (Log.isLoggable(str, 4)) {
                String key = notification.getKey();
                StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 22 + zzeuuVarZzc.toString().length());
                sb.append(key);
                sb.append(" filtered for reason: ");
                sb.append(zzeuuVarZzc);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str, it2.next());
                }
            }
        }
        return zzeuuVarZzc;
    }
}
