package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.notification.handler.NotificationBridgeBehavior;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import com.google.android.libraries.wear.companion.notification.handler.NotificationMetadata;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.axa;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExecutorsKt;

/* loaded from: classes3.dex */
public final class zzepk implements zzdbl {
    private final zzepi zzA;
    private final Context zza;
    private final axa zzb;
    private final Context zzc;
    private final zzbgf zzd;
    private final zzetg zze;
    private final zzeva zzf;
    private final zzeop zzg;
    private final zzeoo zzh;
    private final zzesr zzi;
    private final NotificationHandler zzj;
    private final zzdty zzk;
    private final com.google.android.libraries.wear.companion.notification.handler.zza zzl;
    private final com.google.android.libraries.wear.companion.notification.handler.zzb zzm;
    private final zzeqn zzn;
    private final zzeqp zzo;
    private final zzepw zzp;
    private final zzetm zzq;
    private final zzfcg zzr;
    private final zzezr zzs;
    private final com.google.android.libraries.wear.companion.dumplogger.writer.zzd zzt;
    private final zzept zzu;
    private final zzeol zzv;
    private zzeon zzw;
    private final AtomicBoolean zzx;
    private final Map zzy;
    private final CoroutineScope zzz;

    public zzepk(Context context, axa backgroundExecutor, Context appContext, zzbgf notificationDebugLogger, zzetg communicator, zzeva filterModel, zzeop notificationParser, zzeoo gmsDismissalHandler, zzesr notificationActionCache, NotificationHandler notificationHandler, zzdty mediaControlNotificationHandler, com.google.android.libraries.wear.companion.notification.handler.zza gmsNotificationActionHandler, com.google.android.libraries.wear.companion.notification.handler.zzb notificationActionHandler, zzeqn bridgeModeModel, zzeqp phoneLocalNotificationDismissalSyncer, zzepw suspendedAppsModel, zzexi dataItemDeletionHandler, zzepu mutedAppsModel, zzetm dynamicRingerController, zzfcg screenLockNotificationSilencingModel, zzevb silentNotificationFilterModel, zzeqq watchLocalNotificationDismissalSyncer, zzeqo phoneLocalNotificationDismissalCleaner, zzezr metricLogger, com.google.android.libraries.wear.companion.dumplogger.writer.zzd dumpLogWriter, zzept offloadingModelImpl, zzeol globalNotificationRevision, zzeon notificationContextGenerator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(filterModel, "filterModel");
        Intrinsics.checkNotNullParameter(notificationParser, "notificationParser");
        Intrinsics.checkNotNullParameter(gmsDismissalHandler, "gmsDismissalHandler");
        Intrinsics.checkNotNullParameter(notificationActionCache, "notificationActionCache");
        Intrinsics.checkNotNullParameter(mediaControlNotificationHandler, "mediaControlNotificationHandler");
        Intrinsics.checkNotNullParameter(gmsNotificationActionHandler, "gmsNotificationActionHandler");
        Intrinsics.checkNotNullParameter(notificationActionHandler, "notificationActionHandler");
        Intrinsics.checkNotNullParameter(bridgeModeModel, "bridgeModeModel");
        Intrinsics.checkNotNullParameter(phoneLocalNotificationDismissalSyncer, "phoneLocalNotificationDismissalSyncer");
        Intrinsics.checkNotNullParameter(suspendedAppsModel, "suspendedAppsModel");
        Intrinsics.checkNotNullParameter(dataItemDeletionHandler, "dataItemDeletionHandler");
        Intrinsics.checkNotNullParameter(mutedAppsModel, "mutedAppsModel");
        Intrinsics.checkNotNullParameter(dynamicRingerController, "dynamicRingerController");
        Intrinsics.checkNotNullParameter(screenLockNotificationSilencingModel, "screenLockNotificationSilencingModel");
        Intrinsics.checkNotNullParameter(silentNotificationFilterModel, "silentNotificationFilterModel");
        Intrinsics.checkNotNullParameter(watchLocalNotificationDismissalSyncer, "watchLocalNotificationDismissalSyncer");
        Intrinsics.checkNotNullParameter(phoneLocalNotificationDismissalCleaner, "phoneLocalNotificationDismissalCleaner");
        Intrinsics.checkNotNullParameter(metricLogger, "metricLogger");
        Intrinsics.checkNotNullParameter(dumpLogWriter, "dumpLogWriter");
        Intrinsics.checkNotNullParameter(offloadingModelImpl, "offloadingModelImpl");
        Intrinsics.checkNotNullParameter(globalNotificationRevision, "globalNotificationRevision");
        Intrinsics.checkNotNullParameter(notificationContextGenerator, "notificationContextGenerator");
        this.zza = context;
        this.zzb = backgroundExecutor;
        this.zzc = appContext;
        this.zzd = notificationDebugLogger;
        this.zze = communicator;
        this.zzf = filterModel;
        this.zzg = notificationParser;
        this.zzh = gmsDismissalHandler;
        this.zzi = notificationActionCache;
        this.zzj = notificationHandler;
        this.zzk = mediaControlNotificationHandler;
        this.zzl = gmsNotificationActionHandler;
        this.zzm = notificationActionHandler;
        this.zzn = bridgeModeModel;
        this.zzo = phoneLocalNotificationDismissalSyncer;
        this.zzp = suspendedAppsModel;
        this.zzq = dynamicRingerController;
        this.zzr = screenLockNotificationSilencingModel;
        this.zzs = metricLogger;
        this.zzt = dumpLogWriter;
        this.zzu = offloadingModelImpl;
        this.zzv = globalNotificationRevision;
        this.zzw = notificationContextGenerator;
        this.zzx = new AtomicBoolean(false);
        this.zzy = new LinkedHashMap();
        this.zzz = CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((ExecutorService) backgroundExecutor));
        this.zzA = new zzepi(this);
        String str = zzepl.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(TtmlNode.START, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        dataItemDeletionHandler.zzc();
        this.zzl.zzb();
        this.zzr.zzc();
        mutedAppsModel.zzb();
        this.zzq.zzb();
        silentNotificationFilterModel.zzb();
        this.zzn.zzb();
        watchLocalNotificationDismissalSyncer.zza();
        phoneLocalNotificationDismissalCleaner.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void zzA() {
        String str = zzepl.zza;
        if (Log.isLoggable(str, 4)) {
            int size = this.zzy.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 36);
            sb.append("Flushing notifications queue, size: ");
            sb.append(size);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Map map = this.zzy;
        Iterator it2 = CollectionsKt.reversed(map.values()).iterator();
        while (it2.hasNext()) {
            zzB((zzeoy) it2.next());
        }
        map.clear();
    }

    @SuppressLint({"MissingPermission"})
    @WorkerThread
    private final void zzB(zzeoy zzeoyVar) {
        String str = zzepl.zza;
        if (Log.isLoggable(str, 4)) {
            String key = zzeoyVar.zza().getKey();
            NotificationBridgeBehavior notificationBridgeBehaviorZzd = zzeoyVar.zzd();
            StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 37 + String.valueOf(notificationBridgeBehaviorZzd).length());
            sb.append("parseAndSendNotification: ");
            sb.append(key);
            sb.append(", behavior=");
            sb.append(notificationBridgeBehaviorZzd);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzo.zza(zzeoyVar.zza());
        NotificationListenerService.RankingMap rankingMapZzb = zzeoyVar.zzb();
        String key2 = zzeoyVar.zza().getKey();
        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
        zzfbl zzfblVarZzb = zzeop.zzb(this.zzg, zzeoyVar.zza(), zzeth.zza(rankingMapZzb, key2), zzeoyVar.zze(), false, 8, null);
        if (zzeoyVar.zzd() == NotificationBridgeBehavior.DEFAULT) {
            StatusBarNotification sbn = zzeoyVar.zza();
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            if (zzeuq.zza.zzd(sbn)) {
                zzciw.zzb(zzciw.zza, this.zzd, zzezs.zzd, zzeoyVar.zza(), null, null, 12, null);
                String str2 = zzepl.zza;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Filtering notification: ".concat(String.valueOf(zzeoyVar.zza().getKey())), 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str2, it2.next());
                    }
                }
                zzz(zzeoyVar.zza(), false, false);
            }
        }
        this.zzs.zzc(zzfblVarZzb);
        Set setZzd = this.zzw.zzd();
        if (setZzd.isEmpty()) {
            String str3 = zzepl.zza;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("No watch context available to process notification: ".concat(String.valueOf(zzeoyVar.zza().getKey())), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next());
                }
            }
        }
        Iterator it4 = setZzd.iterator();
        while (it4.hasNext()) {
            ((zzeom) it4.next()).zzb(zzfblVarZzb, zzeoyVar);
        }
    }

    public static /* synthetic */ void zzq(zzepk zzepkVar, StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, boolean z) {
        zzepkVar.zzy(statusBarNotification, rankingMap, zzepkVar.zzv.zza(), z, false);
        zzepkVar.zzk.zzd(statusBarNotification);
    }

    public static /* synthetic */ void zzr(zzepk zzepkVar, StatusBarNotification statusBarNotification) {
        zzepkVar.zzz(statusBarNotification, true, false);
        zzepkVar.zzk.zze(statusBarNotification);
    }

    public static /* synthetic */ void zzs(zzepk zzepkVar, NotificationListenerService.RankingMap rankingMap) {
        zzeol zzeolVar = zzepkVar.zzv;
        zzepv zzepvVarZzb = zzepkVar.zzp.zzb(rankingMap);
        long jZza = zzeolVar.zza();
        Iterator it = zzepvVarZzb.zzb().iterator();
        while (it.hasNext()) {
            zzepkVar.zzy((StatusBarNotification) it.next(), rankingMap, jZza, false, true);
        }
        Iterator it2 = zzepvVarZzb.zza().iterator();
        while (it2.hasNext()) {
            zzepkVar.zzz((StatusBarNotification) it2.next(), false, true);
        }
    }

    public static /* synthetic */ void zzt(zzepk zzepkVar) {
        NotificationHandler notificationHandler = zzepkVar.zzj;
        if (notificationHandler != null) {
            notificationHandler.onCreate();
        }
    }

    public static /* synthetic */ void zzu(zzepk zzepkVar) {
        NotificationHandler notificationHandler = zzepkVar.zzj;
        if (notificationHandler != null) {
            notificationHandler.onDestroy();
        }
    }

    public static /* synthetic */ void zzv(zzepk zzepkVar) {
        zzepkVar.zzh.zzc();
        NotificationHandler notificationHandler = zzepkVar.zzj;
        if (notificationHandler != null) {
            notificationHandler.onListenerConnected(zzepkVar.zzA);
        }
        zzepkVar.zzx.set(true);
    }

    public static /* synthetic */ void zzw(zzepk zzepkVar) {
        NotificationHandler notificationHandler = zzepkVar.zzj;
        if (notificationHandler != null) {
            notificationHandler.onListenerDisconnected();
        }
        zzepkVar.zzx.set(false);
    }

    public static /* synthetic */ void zzx(zzepk zzepkVar, int i) {
        NotificationHandler notificationHandler = zzepkVar.zzj;
        if (notificationHandler != null) {
            notificationHandler.onListenerHintsChanged(i);
        }
    }

    @WorkerThread
    private final void zzy(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, long j, boolean z, boolean z2) {
        String str = zzepl.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Processing new notification: ".concat(String.valueOf(statusBarNotification.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        NotificationHandler notificationHandler = this.zzj;
        if (notificationHandler == null) {
            zzB(new zzeoy(statusBarNotification, rankingMap, z, NotificationBridgeBehavior.DEFAULT, z2, j));
            return;
        }
        zzciw.zzb(zzciw.zza, this.zzd, zzezs.zzf, statusBarNotification, null, null, 12, null);
        int i = zzeoz.zza[notificationHandler.onNotificationPosted(statusBarNotification, rankingMap, new NotificationMetadata(this.zzn.zzc(statusBarNotification))).ordinal()];
        if (i == 1) {
            String str2 = zzepl.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Adding notification to the queue: ".concat(String.valueOf(statusBarNotification.getKey())), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            Map map = this.zzy;
            map.remove(statusBarNotification.getKey());
            map.put(statusBarNotification.getKey(), new zzeoy(statusBarNotification, rankingMap, z, NotificationBridgeBehavior.QUEUE, z2, j));
            return;
        }
        if (i == 2) {
            Map map2 = this.zzy;
            map2.remove(statusBarNotification.getKey());
            map2.put(statusBarNotification.getKey(), new zzeoy(statusBarNotification, rankingMap, z, NotificationBridgeBehavior.SEND, z2, j));
            zzA();
            return;
        }
        if (i == 3) {
            this.zzy.put(statusBarNotification.getKey(), new zzeoy(statusBarNotification, rankingMap, z, NotificationBridgeBehavior.DEFAULT, z2, j));
            zzA();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            String str3 = zzepl.zza;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Discarding notification: ".concat(String.valueOf(statusBarNotification.getKey())), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str3, it3.next());
                }
            }
        }
    }

    @WorkerThread
    private final void zzz(StatusBarNotification statusBarNotification, boolean z, boolean z2) {
        String str = zzepl.zza;
        if (Log.isLoggable(str, 4)) {
            String str2 = true != z2 ? "dismissal" : "suspension";
            String key = statusBarNotification.getKey();
            StringBuilder sb = new StringBuilder(str2.length() + 35 + String.valueOf(key).length());
            sb.append("Processing notification ");
            sb.append(str2);
            sb.append(" on phone: ");
            sb.append(key);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        if (!z2) {
            this.zzo.zzb(statusBarNotification);
        }
        NotificationHandler notificationHandler = this.zzj;
        if (notificationHandler != null) {
            notificationHandler.onNotificationRemoved(statusBarNotification);
        }
        this.zzy.remove(statusBarNotification.getKey());
        this.zzh.zza(statusBarNotification);
        if (z) {
            this.zzs.zzd(zzeop.zzb(this.zzg, statusBarNotification, null, 0L, false, 14, null));
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.print("Notification action handler running: ");
        writer.println(this.zzl.zza());
        writer.print("Notification handler provided: ");
        writer.println(this.zzj != null);
        writer.print("Listener connected: ");
        writer.println(this.zzx);
        writer.write(10);
        this.zzq.zza(writer);
        writer.write(10);
        this.zzr.zza(writer);
        writer.write(10);
        this.zzf.zza(writer);
        writer.write(10);
        this.zzw.zza(writer);
        writer.write(10);
        this.zzi.zza(writer);
        writer.write(10);
        this.zzk.zza(writer);
        writer.write(10);
        this.zzu.zza(writer);
        writer.write(10);
        this.zzt.zza(writer);
    }

    public final void zzb(StatusBarNotification[] activeNotifications, NotificationListenerService.RankingMap currentRanking, Deferred deferred) {
        Intrinsics.checkNotNullParameter(activeNotifications, "activeNotifications");
        Intrinsics.checkNotNullParameter(currentRanking, "currentRanking");
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Refreshing active notifications", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzz, null, null, new zzepj(deferred, activeNotifications, this, currentRanking, null), 3, null);
    }

    @AnyThread
    public final void zzc(final StatusBarNotification sbn, final NotificationListenerService.RankingMap rankingMap, final boolean z) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            String key = sbn.getKey();
            Notification notification = sbn.getNotification();
            StringBuilder sb = new StringBuilder(String.valueOf(key).length() + 38 + String.valueOf(z).length() + 2 + String.valueOf(notification).length());
            sb.append("Notification added: ");
            sb.append(key);
            sb.append(", receivedOnStart=");
            sb.append(z);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(notification);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeox
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzq(this.zza, sbn, rankingMap, z);
            }
        });
    }

    @AnyThread
    public final void zzd(final StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeoq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzr(this.zza, sbn);
            }
        });
    }

    @AnyThread
    public final void zze(final NotificationListenerService.RankingMap rankingMap) {
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeor
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzs(this.zza, rankingMap);
            }
        });
    }

    @AnyThread
    public final void zzf() {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeos
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzt(this.zza);
            }
        });
    }

    @AnyThread
    public final void zzg() {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeot
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzu(this.zza);
            }
        });
    }

    @AnyThread
    public final Deferred zzh() {
        this.zzk.zzb();
        Deferred deferredZzb = this.zzw.zzb();
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeou
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzv(this.zza);
            }
        });
        return deferredZzb;
    }

    @AnyThread
    public final void zzi() {
        this.zzk.zzc();
        this.zzw.zzc();
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeov
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzw(this.zza);
            }
        });
    }

    @AnyThread
    public final void zzj(final int i) {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeow
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepk.zzx(this.zza, i);
            }
        });
    }
}
