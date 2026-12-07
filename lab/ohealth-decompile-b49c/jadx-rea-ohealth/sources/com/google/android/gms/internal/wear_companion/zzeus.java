package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeus extends zzeuz {
    private final String zza;
    private final zzdrl zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeus(zzdrl featureFlags) {
        super(null);
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = featureFlags;
        this.zza = "FilterNonClearableNotifications";
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz, com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.zza(writer);
        writer.zzb(writer.zza() + 1);
        try {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Live Updates bridging: ");
            sb.append("disabled");
            writer.println(sb.toString());
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    @SuppressLint({"FlaggedApi"})
    public final zzeuu zzc(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        if (notification.isClearable()) {
            return null;
        }
        return zzeuu.zzf;
    }
}
