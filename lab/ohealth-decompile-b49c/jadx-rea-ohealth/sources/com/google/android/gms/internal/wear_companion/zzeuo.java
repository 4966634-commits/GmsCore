package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import com.google.common.collect.Sets;
import com.heytap.sporthealth.blib.Consistents;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeuo extends zzeuz {
    private final zzesv zza;
    private final String zzb;
    private final Set zzc;
    private final zzdrl zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeuo(zzdrl featureFlags, zzesv notificationDataCache) {
        super(null);
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(notificationDataCache, "notificationDataCache");
        this.zzd = featureFlags;
        this.zza = notificationDataCache;
        this.zzb = "FilterDuplicateNotificationUpdates";
        Set setF = Sets.f();
        Intrinsics.checkNotNullExpressionValue(setF, "newConcurrentHashSet(...)");
        this.zzc = setF;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeuz, com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) throws Throwable {
        zzbnc zzbncVar;
        Throwable th;
        List list;
        zzbnc zzbncVar2;
        Intrinsics.checkNotNullParameter(writer, "writer");
        super.zza(writer);
        writer.zzb(writer.zza() + 1);
        try {
            writer.print("Duplicate Notification Update Feature: ");
            writer.println("enabled");
            this.zza.zza(writer);
            writer.print("DuplicateNotificationKeys:");
            Set set = this.zzc;
            synchronized (set) {
                try {
                    list = CollectionsKt.toList(set);
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    zzbncVar.zzb(zzbncVar.zza() - 1);
                    throw th;
                }
            }
            if (list.isEmpty()) {
                try {
                    writer.println(" none");
                    zzbncVar2 = writer;
                } catch (Throwable th3) {
                    th = th3;
                    zzbncVar = writer;
                    zzbncVar.zzb(zzbncVar.zza() - 1);
                    throw th;
                }
            } else {
                writer.write(10);
                writer.zzb(writer.zza() + 1);
                try {
                    zzbncVar2 = writer;
                    try {
                        CollectionsKt___CollectionsKt.joinTo(list, zzbncVar2, (124 & 2) != 0 ? Consistents.SPLIT_DOS : null, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
                        zzbncVar2.zzb(zzbncVar2.zza() - 1);
                        zzbncVar2.write(10);
                    } catch (Throwable th4) {
                        th = th4;
                        Throwable th5 = th;
                        zzbncVar2.zzb(zzbncVar2.zza() - 1);
                        throw th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    zzbncVar2 = writer;
                }
            }
            zzbncVar2.zzb(zzbncVar2.zza() - 1);
        } catch (Throwable th7) {
            th = th7;
            zzbncVar = writer;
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
        if (!this.zza.zzd(parsedNotification)) {
            return null;
        }
        this.zzc.add(notification.getKey());
        return zzeuu.zzc;
    }
}
