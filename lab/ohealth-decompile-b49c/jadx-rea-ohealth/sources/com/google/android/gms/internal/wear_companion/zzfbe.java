package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationChannelCompat;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfbe implements zzfcf {
    private final Context zza;
    private final zzfcg zzb;
    private final Set zzc;

    public zzfbe(Context context, zzfcg screenLockNotificationSilencingModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenLockNotificationSilencingModel, "screenLockNotificationSilencingModel");
        this.zza = context;
        this.zzb = screenLockNotificationSilencingModel;
        this.zzc = SetsKt.setOf((Object[]) new String[]{"com.android.cellbroadcastreceiver", "com.google.android.cellbroadcastreceiver"});
    }

    private final boolean zzc(StatusBarNotification statusBarNotification, NotificationChannel notificationChannel) {
        if (Intrinsics.areEqual(notificationChannel.getId(), NotificationChannelCompat.DEFAULT_CHANNEL_ID)) {
            try {
                ApplicationInfo applicationInfo = this.zza.getPackageManager().getPackageInfo(statusBarNotification.getPackageName(), 0).applicationInfo;
                if (applicationInfo != null) {
                    return applicationInfo.targetSdkVersion < 26;
                }
                return false;
            } catch (PackageManager.NameNotFoundException e) {
                String str = zzfbf.zza;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("Failed to get targetSdk version of ".concat(String.valueOf(statusBarNotification.getPackageName())), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next(), e);
                    }
                }
            }
        }
        return false;
    }

    private final boolean zzd(Notification notification) {
        return ((notification.defaults & 2) == 0 && notification.vibrate == null && notification.sound == null) ? false : true;
    }

    private final boolean zze(NotificationListenerService.Ranking ranking) {
        return ranking.getImportance() > 2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcf
    public final boolean zza(StatusBarNotification sbn, NotificationListenerService.Ranking ranking) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        String str = zzfbf.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("shouldVibrate: ".concat(String.valueOf(sbn.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (((Boolean) this.zzb.zze().getValue()).booleanValue()) {
            String str2 = zzfbf.zza;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Silencing notification while using phone", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            return false;
        }
        if (ranking == null) {
            String str3 = zzfbf.zza;
            if (Log.isLoggable(str3, 4)) {
                Iterator<String> it3 = StringsKt.chunked("Falling back to notification fields", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str3, it3.next());
                }
            }
            Notification notification = sbn.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
            return zzd(notification);
        }
        if (!zze(ranking)) {
            return false;
        }
        NotificationChannel channel = ranking.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
        if (!zzc(sbn, channel)) {
            NotificationChannel channel2 = ranking.getChannel();
            Intrinsics.checkNotNullExpressionValue(channel2, "getChannel(...)");
            return channel2.shouldVibrate() || channel2.getSound() != null;
        }
        String str4 = zzfbf.zza;
        if (Log.isLoggable(str4, 4)) {
            Iterator<String> it4 = StringsKt.chunked("Notification is pre-channels", 4064 - str4.length()).iterator();
            while (it4.hasNext()) {
                Log.i(str4, it4.next());
            }
        }
        Notification notification2 = sbn.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
        return zzd(notification2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcf
    public final boolean zzb(StatusBarNotification sbn, NotificationListenerService.Ranking ranking) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        String str = zzfbf.zza;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("isSelectedAsSilent: ".concat(String.valueOf(sbn.getKey())), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (this.zzc.contains(sbn.getPackageName())) {
            return false;
        }
        if (ranking != null) {
            return !zze(ranking);
        }
        String str2 = zzfbf.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Falling back to notification fields", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        Notification notification = sbn.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        return !zzd(notification);
    }
}
