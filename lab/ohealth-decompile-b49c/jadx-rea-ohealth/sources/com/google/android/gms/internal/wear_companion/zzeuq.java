package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzeuq extends zzeuz {
    public static final zzeuq zza = new zzeuq();
    private static final String zzb = "FilterLocalOnlyNotifications";
    private static final Set zzc = SetsKt.setOf("com.google.android.apps.messaging");

    private zzeuq() {
        super(null);
    }

    private final zzeuu zze(StatusBarNotification statusBarNotification) {
        if ((statusBarNotification.getNotification().flags & 256) != 0) {
            return zzeuu.zzd;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zzeuq);
    }

    public final int hashCode() {
        return -2066585839;
    }

    public final String toString() {
        return "FilterLocalOnlyNotifications";
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        throw r1;
     */
    @Override // com.google.android.gms.internal.wear_companion.zzeuz, com.google.android.gms.internal.wear_companion.zzdbl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.zza(writer);
        writer.zzb(writer.zza() + 1);
        try {
            writer.println("Non dismissible apps: [");
            writer.zzb(writer.zza() + 1);
            Iterator it = zzc.iterator();
            while (it.hasNext()) {
                writer.println((String) it.next());
            }
            writer.zzb(writer.zza() - 1);
            writer.println(AbstractJsonLexerKt.END_LIST);
        } finally {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final String zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz
    public final zzeuu zzc(StatusBarNotification notification, NotificationListenerService.RankingMap rankingMap, ParsedNotification parsedNotification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        return zze(notification);
    }

    public final boolean zzd(StatusBarNotification statusBarNotification) {
        Intrinsics.checkNotNullParameter(statusBarNotification, "statusBarNotification");
        return (zze(statusBarNotification) == null || zzc.contains(statusBarNotification.getPackageName())) ? false : true;
    }
}
