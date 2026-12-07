package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzesv implements zzdbl {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("NotificationDataCache:");
        writer.zzb(writer.zza() + 1);
        try {
            writer.print("Cache entries: ");
            writer.println(this.zza.size());
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    public final void zzb(ParsedNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.zza.put(notification.getKey(), zzesn.zza.zza(notification));
    }

    public final void zzc(String notificationKey) {
        Intrinsics.checkNotNullParameter(notificationKey, "notificationKey");
        this.zza.remove(notificationKey);
    }

    public final boolean zzd(ParsedNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        zzesn zzesnVar = (zzesn) this.zza.get(notification.getKey());
        if (zzesnVar == null) {
            return false;
        }
        return Intrinsics.areEqual(zzesnVar, zzesn.zza.zza(notification));
    }
}
