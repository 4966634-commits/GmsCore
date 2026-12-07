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
public final class zzeun extends zzeuz {
    public static final zzeun zza = new zzeun();
    private static final String zzb = "FilterDefaultBlockedApps";
    private static final Set zzc = SetsKt.setOf((Object[]) new String[]{"android", "com.android.systemui", "com.android.vending", "com.android.phone", "com.google.android.dialer"});

    private zzeun() {
        super(null);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zzeun);
    }

    public final int hashCode() {
        return 1671024669;
    }

    public final String toString() {
        return "FilterDefaultBlockedApps";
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
            writer.println("Blocked apps: [");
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
        if (zzc.contains(notification.getPackageName())) {
            return zzeuu.zzb;
        }
        return null;
    }
}
