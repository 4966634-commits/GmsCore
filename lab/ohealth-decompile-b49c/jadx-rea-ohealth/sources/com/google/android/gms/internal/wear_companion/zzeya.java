package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.notification.handler.NotificationBridgeBehavior;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotification;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeya implements zzeom {
    public static final zzexz zza = new zzexz(null);
    private static final String zzi;
    private final List zzb;
    private final zzbgf zzc;
    private final zzesr zzd;
    private final zzfck zze;
    private final zzezr zzf;
    private final zzept zzg;
    private final zzeva zzh;

    static {
        String strZzb = zzbne.zzb("OffloadingContext");
        zzbni.zzb(strZzb);
        zzi = strZzb;
    }

    public zzeya(List filters, zzbgf crossStackLogger, zzesr notificationActionCache, zzfck notificationTimeTracker, zzezr metricLogger, zzept offloadingNotificationSender, zzeva notificationFilterModel) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        Intrinsics.checkNotNullParameter(notificationActionCache, "notificationActionCache");
        Intrinsics.checkNotNullParameter(notificationTimeTracker, "notificationTimeTracker");
        Intrinsics.checkNotNullParameter(metricLogger, "metricLogger");
        Intrinsics.checkNotNullParameter(offloadingNotificationSender, "offloadingNotificationSender");
        Intrinsics.checkNotNullParameter(notificationFilterModel, "notificationFilterModel");
        this.zzb = filters;
        this.zzc = crossStackLogger;
        this.zzd = notificationActionCache;
        this.zze = notificationTimeTracker;
        this.zzf = metricLogger;
        this.zzg = offloadingNotificationSender;
        this.zzh = notificationFilterModel;
    }

    private final boolean zzc(ParsedNotification parsedNotification, zzeoy zzeoyVar) {
        zzeuu zzeuuVarZzb;
        String str = zzi;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Applying filtering to notification: ".concat(String.valueOf(parsedNotification.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (zzeoyVar.zzd() != NotificationBridgeBehavior.DEFAULT || (zzeuuVarZzb = this.zzh.zzb(zzeoyVar.zza(), this.zzb, zzeoyVar.zzb(), parsedNotification)) == null) {
            return false;
        }
        zzciw.zzb(zzciw.zza, this.zzc, zzezs.zzh, zzeoyVar.zza(), null, "FilterReason: ".concat(String.valueOf(zzeuuVarZzb.name())), 4, null);
        if (zzeuuVarZzb != zzeuu.zzc) {
            return true;
        }
        this.zzf.zzb(parsedNotification);
        return true;
    }

    private final void zzd(zzfbl zzfblVar) {
        String str = zzi;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Applying caching to notification: ".concat(String.valueOf(zzfblVar.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzfbi zzfbiVarZza = zzfblVar.zza();
        if (zzfbiVarZza != null) {
            this.zzd.zzd(zzfblVar.getKey(), zzfbiVarZza);
        }
        zzesr zzesrVar = this.zzd;
        zzf(zzesrVar, zzfblVar.getKey(), zzfblVar.getActions());
        zzf(zzesrVar, zzfblVar.getKey(), zzfblVar.getWearableActions());
    }

    private final void zze(zzfbl zzfblVar, zzeoy zzeoyVar) {
        String str = zzi;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Sending notification via data item: ".concat(String.valueOf(zzfblVar.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (!zzeoyVar.zzc()) {
            this.zze.zza(zzfblVar);
        }
        zzciw.zzb(zzciw.zza, this.zzc, zzezs.zze, zzeoyVar.zza(), null, null, 12, null);
        this.zzg.zzb(zzfblVar, zzeoyVar.zzc(), null);
    }

    private final void zzf(zzesr zzesrVar, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzesrVar.zzc(str, (zzfbj) it.next());
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("OffloadingNotificationContext:");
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

    @Override // com.google.android.gms.internal.wear_companion.zzeom
    public final void zzb(zzfbl parsedNotification, zzeoy pendingNotification) {
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        Intrinsics.checkNotNullParameter(pendingNotification, "pendingNotification");
        if (zzc(parsedNotification, pendingNotification)) {
            return;
        }
        zzd(parsedNotification);
        zze(parsedNotification, pendingNotification);
    }
}
