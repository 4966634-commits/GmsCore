package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeuv extends zzeuz {
    private final zzeqn zza;
    private final String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeuv(zzeqn bridgeModeModel) {
        super(null);
        Intrinsics.checkNotNullParameter(bridgeModeModel, "bridgeModeModel");
        this.zza = bridgeModeModel;
        this.zzb = "FilterRequestingApps";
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
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        if (this.zza.zzc(notification)) {
            return null;
        }
        return zzeuu.zza;
    }
}
