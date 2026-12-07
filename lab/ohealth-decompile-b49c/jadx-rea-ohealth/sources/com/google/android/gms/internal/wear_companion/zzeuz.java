package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class zzeuz implements zzdbl {
    private zzeuz() {
        throw null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.print("Notification Filter [");
        writer.print(zzb());
        writer.println("]");
    }

    public abstract String zzb();

    public abstract zzeuu zzc(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification);

    public /* synthetic */ zzeuz(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
