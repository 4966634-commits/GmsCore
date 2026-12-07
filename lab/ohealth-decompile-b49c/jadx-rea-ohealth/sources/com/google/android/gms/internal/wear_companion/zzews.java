package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.notification.handler.ExtraNotificationData;
import com.google.android.libraries.wear.companion.notification.handler.NotificationBridgeBehavior;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzews implements zzeom {
    public static final zzewr zza = new zzewr(null);
    private static final String zzl;
    private final List zzb;
    private final zzbgf zzc;
    private final zzesr zzd;
    private final zzete zze;
    private final NotificationHandler zzf;
    private final zzepm zzg;
    private final zzesv zzh;
    private final zzfck zzi;
    private final zzezr zzj;
    private final zzeva zzk;

    static {
        String strZzb = zzbne.zzb("LegacyContext");
        zzbni.zzb(strZzb);
        zzl = strZzb;
    }

    public zzews(List filters, zzbgf crossStackLogger, zzesr notificationActionCache, zzete notificationImageProcessor, NotificationHandler notificationHandler, zzepm gmsNotificationSender, zzesv parsedNotificationCache, zzfck notificationTimeTracker, zzezr metricLogger, zzeva notificationFilterModel) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        Intrinsics.checkNotNullParameter(notificationActionCache, "notificationActionCache");
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        Intrinsics.checkNotNullParameter(gmsNotificationSender, "gmsNotificationSender");
        Intrinsics.checkNotNullParameter(parsedNotificationCache, "parsedNotificationCache");
        Intrinsics.checkNotNullParameter(notificationTimeTracker, "notificationTimeTracker");
        Intrinsics.checkNotNullParameter(metricLogger, "metricLogger");
        Intrinsics.checkNotNullParameter(notificationFilterModel, "notificationFilterModel");
        this.zzb = filters;
        this.zzc = crossStackLogger;
        this.zzd = notificationActionCache;
        this.zze = notificationImageProcessor;
        this.zzf = notificationHandler;
        this.zzg = gmsNotificationSender;
        this.zzh = parsedNotificationCache;
        this.zzi = notificationTimeTracker;
        this.zzj = metricLogger;
        this.zzk = notificationFilterModel;
    }

    private final boolean zzc(zzfbl zzfblVar, zzeoy zzeoyVar) {
        zzeuu zzeuuVarZzb;
        String str = zzl;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Applying filtering to notification: ".concat(String.valueOf(zzfblVar.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (zzeoyVar.zzd() != NotificationBridgeBehavior.DEFAULT || (zzeuuVarZzb = this.zzk.zzb(zzeoyVar.zza(), this.zzb, zzeoyVar.zzb(), zzfblVar)) == null) {
            return false;
        }
        zzciw.zzb(zzciw.zza, this.zzc, zzezs.zzh, zzeoyVar.zza(), null, "FilterReason: ".concat(String.valueOf(zzeuuVarZzb.name())), 4, null);
        if (zzeuuVarZzb != zzeuu.zzc) {
            return true;
        }
        this.zzj.zzb(zzfblVar);
        return true;
    }

    private final void zzd(zzfbl zzfblVar, zzeoy zzeoyVar) {
        String str = zzl;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Sending notification: ".concat(String.valueOf(zzfblVar.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (!zzeoyVar.zzc()) {
            this.zzi.zza(zzfblVar);
        }
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Fetching ExtraNotificationData", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str, it2.next());
            }
        }
        NotificationHandler notificationHandler = this.zzf;
        ExtraNotificationData extraNotificationDataOnNotificationSend = notificationHandler != null ? notificationHandler.onNotificationSend(zzeoyVar.zza(), zzeoyVar.zzb(), zzeoyVar.zzd()) : null;
        if (extraNotificationDataOnNotificationSend != null && !extraNotificationDataOnNotificationSend.isEmpty() && Log.isLoggable(str, 3)) {
            String key = zzeoyVar.zza().getKey();
            StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 42);
            sb.append("Received non-empty supplemental payload: ");
            sb.append(key);
            sb.append("}");
            Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str, it3.next());
            }
        }
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it4 = StringsKt.chunked("Sending notification via data item: ".concat(String.valueOf(zzfblVar.getKey())), 4064 - str.length()).iterator();
            while (it4.hasNext()) {
                Log.d(str, it4.next());
            }
        }
        this.zzg.zzb(zzfblVar, zzeoyVar.zzc(), extraNotificationDataOnNotificationSend);
        this.zzj.zza(zzfblVar);
    }

    private final void zze(zzfbl zzfblVar) {
        String str = zzl;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Applying caching to notification: ".concat(String.valueOf(zzfblVar.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzh.zzb(zzfblVar);
        zzfbi zzfbiVarZza = zzfblVar.zza();
        if (zzfbiVarZza != null) {
            this.zzd.zzd(zzfblVar.getKey(), zzfbiVarZza);
        }
        zzesr zzesrVar = this.zzd;
        zzf(zzesrVar, zzfblVar.getKey(), zzfblVar.getActions());
        zzf(zzesrVar, zzfblVar.getKey(), zzfblVar.getWearableActions());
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
        writer.println("LegacyContext:");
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
        zze(parsedNotification);
        zzd(parsedNotification, pendingNotification);
    }
}
