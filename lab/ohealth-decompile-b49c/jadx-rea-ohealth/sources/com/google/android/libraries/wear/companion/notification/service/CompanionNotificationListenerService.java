package com.google.android.libraries.wear.companion.notification.service;

import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbgf;
import com.google.android.gms.internal.wear_companion.zzbnc;
import com.google.android.gms.internal.wear_companion.zzbng;
import com.google.android.gms.internal.wear_companion.zzciw;
import com.google.android.gms.internal.wear_companion.zzcje;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzdsj;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzdtu;
import com.google.android.gms.internal.wear_companion.zzdtv;
import com.google.android.gms.internal.wear_companion.zzepk;
import com.google.android.gms.internal.wear_companion.zzepp;
import com.google.android.gms.internal.wear_companion.zzeyl;
import com.google.android.gms.internal.wear_companion.zzezs;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.libraries.wear.companion.dumpable.Dumpable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002abB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J'\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00172\u0010\u0010\u0019\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001cJ/\u0010\"\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017H\u0014¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\u00042\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*R(\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b2\u0010\u0003\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010\u0003\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/service/CompanionNotificationListenerService;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "", "onCreate", "onDestroy", "", "hints", "onListenerHintsChanged", "(I)V", "Landroid/service/notification/StatusBarNotification;", "sbn", "Landroid/service/notification/NotificationListenerService$RankingMap;", "rankingMap", "onNotificationPosted", "(Landroid/service/notification/StatusBarNotification;Landroid/service/notification/NotificationListenerService$RankingMap;)V", "onNotificationRemoved", "(Landroid/service/notification/StatusBarNotification;)V", "onNotificationRankingUpdate", "(Landroid/service/notification/NotificationListenerService$RankingMap;)V", "onListenerConnected", "onListenerDisconnected", "", "", "keys", "getActiveNotifications", "([Ljava/lang/String;)[Landroid/service/notification/StatusBarNotification;", "()[Landroid/service/notification/StatusBarNotification;", "Ljava/io/FileDescriptor;", "fd", "Ljava/io/PrintWriter;", "writer", "args", "dump", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Lkotlinx/coroutines/Deferred;", "contextsInitialized", "refreshActiveNotifications", "(Lkotlinx/coroutines/Deferred;)V", "", "unbind", "()Z", "Lcom/google/android/clockwork/common/crossstackloggerlib/CrossStackLogger;", "notificationDebugLogger", "Lcom/google/android/clockwork/common/crossstackloggerlib/CrossStackLogger;", "getNotificationDebugLogger", "()Lcom/google/android/clockwork/common/crossstackloggerlib/CrossStackLogger;", "setNotificationDebugLogger", "(Lcom/google/android/clockwork/common/crossstackloggerlib/CrossStackLogger;)V", "getNotificationDebugLogger$annotations", "Lcom/google/android/libraries/wear/companion/notification/logging/NotificationDebugLogDumper;", "dumpNotificationDebugLogs", "Lcom/google/android/libraries/wear/companion/notification/logging/NotificationDebugLogDumper;", "getDumpNotificationDebugLogs", "()Lcom/google/android/libraries/wear/companion/notification/logging/NotificationDebugLogDumper;", "setDumpNotificationDebugLogs", "(Lcom/google/android/libraries/wear/companion/notification/logging/NotificationDebugLogDumper;)V", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getContext$annotations", "Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "featureFlags", "Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "getFeatureFlags", "()Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;", "setFeatureFlags", "(Lcom/google/android/libraries/wear/companion/flags/FeatureFlags;)V", "Lcom/google/android/libraries/wear/companion/init/configuration/restricted/NotificationConfigurationRestricted;", "notificationConfiguration", "Lcom/google/android/libraries/wear/companion/init/configuration/restricted/NotificationConfigurationRestricted;", "getNotificationConfiguration", "()Lcom/google/android/libraries/wear/companion/init/configuration/restricted/NotificationConfigurationRestricted;", "setNotificationConfiguration", "(Lcom/google/android/libraries/wear/companion/init/configuration/restricted/NotificationConfigurationRestricted;)V", "Lcom/google/android/libraries/wear/companion/notification/NotificationPipeline;", "notificationPipeline", "Lcom/google/android/libraries/wear/companion/notification/NotificationPipeline;", "getNotificationPipeline", "()Lcom/google/android/libraries/wear/companion/notification/NotificationPipeline;", "setNotificationPipeline", "(Lcom/google/android/libraries/wear/companion/notification/NotificationPipeline;)V", "Lcom/google/android/libraries/wear/companion/notification/NotificationServiceShutdownManager;", "shutdownManager", "Lcom/google/android/libraries/wear/companion/notification/NotificationServiceShutdownManager;", "getShutdownManager", "()Lcom/google/android/libraries/wear/companion/notification/NotificationServiceShutdownManager;", "setShutdownManager", "(Lcom/google/android/libraries/wear/companion/notification/NotificationServiceShutdownManager;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isListenerConnected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "ServiceSubcomponent", "java.com.google.android.libraries.wear.companion.notification.service_service"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CompanionNotificationListenerService extends NotificationListenerService {
    public static final zza zza = new zza(null);
    private static final String[] zzj = zzbng.zza.zza("NotificationListener", "[Service]v6.1.9-eap01");
    private static CompanionNotificationListenerService zzk;
    public zzbgf zzb;
    public zzeyl zzc;
    public Context zzd;
    public zzdsj zze;
    public zzepk zzf;
    public zzepp zzg;
    public zzdrl zzh;
    private final AtomicBoolean zzi = new AtomicBoolean(false);

    @Override // android.app.Service
    public final void dump(FileDescriptor fd, PrintWriter writer, String[] args) throws IOException {
        String[] strArr;
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(args, "args");
        String[] strArr2 = zzj;
        if (Log.isLoggable(strArr2[0], 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            strArr = args;
            String strJoinToString$default = ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoinToString$default).length() + 6);
            sb.append("dump(");
            sb.append(strJoinToString$default);
            sb.append(")");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr2[0], sb2.toString());
            }
        } else {
            strArr = args;
        }
        zzbnc zzbncVar = new zzbnc(writer, null, 0, 0, 6, null);
        zzdtu.zza(zzbncVar);
        zzbncVar.print("Service instantiated: ");
        zzbncVar.println(zzk != null);
        zzbncVar.print("Listener connected: ");
        zzbncVar.println(this.zzi);
        zzbncVar.write(10);
        zzbncVar.println("Notification Pipeline State");
        zzbncVar.println("---------------------------");
        zzb().zza(zzbncVar);
        if (this.zzh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureFlags");
        }
        zzdsj zzdsjVar = this.zze;
        if (zzdsjVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("notificationConfiguration");
            zzdsjVar = null;
        }
        Dumpable dumpProvider = zzdsjVar.getZzg();
        if (dumpProvider != null) {
            zzbncVar.write(10);
            zzbncVar.println("Additional Information");
            zzbncVar.println("----------------------");
            dumpProvider.dump(zzbncVar, strArr);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final StatusBarNotification[] getActiveNotifications() {
        try {
            StatusBarNotification[] activeNotifications = super.getActiveNotifications();
            Intrinsics.checkNotNull(activeNotifications);
            return activeNotifications;
        } catch (SecurityException e) {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failed to get active notifications", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
            return new StatusBarNotification[0];
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        try {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("onCreate", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            if (zzcje.zza()) {
                zzbng.zzb(strArr, "[Service]v6.1.9-eap01:".concat(String.valueOf(zzdtv.zza.zza())));
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str3 : StringsKt.chunked("Running in work profile!", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str4 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.e(strArr[0], sb2.toString());
                    }
                }
            }
            super.onCreate();
            zzdsu zzdsuVar = zzdsu.zza;
            zzdsuVar.zzc();
            zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(CompanionNotificationListenerService.class);
            if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
                throw new IllegalArgumentException("Invalid type");
            }
            Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
            zzdssVar.zza(this);
            zzb().zzf();
        } catch (IllegalStateException unused) {
            stopSelf();
        }
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public final void onDestroy() {
        try {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("onDestroy", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzb().zzg();
            super.onDestroy();
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        if (this.zzi.getAndSet(true)) {
            return;
        }
        zzepp zzeppVar = this.zzg;
        if (zzeppVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shutdownManager");
            zzeppVar = null;
        }
        zzeppVar.zza();
        zzk = this;
        String[] strArr = zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Listener connected", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzc(zzb().zzh());
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerDisconnected() {
        if (this.zzi.getAndSet(false)) {
            zzk = null;
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Listener disconnected", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzb().zzi();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerHintsChanged(int hints) {
        zzb().zzj(hints);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification sbn, NotificationListenerService.RankingMap rankingMap) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        String[] strArr = zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("Received new notification", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zza().zze(sbn.getKey());
        zzciw.zza.zza(zza(), zzezs.zza, sbn, "-1", sbn.toString());
        zzb().zzc(sbn, rankingMap, false);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
        Intrinsics.checkNotNullParameter(rankingMap, "rankingMap");
        zzb().zze(rankingMap);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification sbn) {
        if (sbn != null) {
            zza().zze(sbn.getKey());
            zzciw.zzb(zzciw.zza, zza(), zzezs.zzi, sbn, sbn.toString(), null, 8, null);
            zzb().zzd(sbn);
        }
    }

    public final zzbgf zza() {
        zzbgf zzbgfVar = this.zzb;
        if (zzbgfVar != null) {
            return zzbgfVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationDebugLogger");
        return null;
    }

    public final zzepk zzb() {
        zzepk zzepkVar = this.zzf;
        if (zzepkVar != null) {
            return zzepkVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationPipeline");
        return null;
    }

    public final void zzc(Deferred deferred) {
        zzepk zzepkVarZzb = zzb();
        StatusBarNotification[] activeNotifications = getActiveNotifications();
        NotificationListenerService.RankingMap currentRanking = getCurrentRanking();
        Intrinsics.checkNotNullExpressionValue(currentRanking, "getCurrentRanking(...)");
        zzepkVarZzb.zzb(activeNotifications, currentRanking, deferred);
    }

    public final boolean zzd() {
        this.zzi.set(false);
        zzk = null;
        try {
            requestUnbind();
            return true;
        } catch (SecurityException e) {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failed to unbind notification listener", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
            return false;
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final StatusBarNotification[] getActiveNotifications(String[] keys) {
        try {
            StatusBarNotification[] activeNotifications = super.getActiveNotifications(keys);
            return activeNotifications == null ? new StatusBarNotification[0] : activeNotifications;
        } catch (SecurityException e) {
            String[] strArr = zzj;
            if (Log.isLoggable(strArr[0], 6)) {
                for (String str : StringsKt.chunked("Failed to get active notifications", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.e(strArr[0], sb.toString(), e);
                }
            }
            return new StatusBarNotification[0];
        }
    }
}
