package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzepi implements NotificationProcessor {
    final /* synthetic */ zzepk zza;
    private final zzept zzb;
    private final ValueStream zzc;

    public zzepi(zzepk zzepkVar) {
        this.zza = zzepkVar;
        this.zzb = zzepkVar.zzu;
        this.zzc = zzepkVar.zzu.isOffloading();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final SingleValueStream<SuccessOrFailure> cancelAllNotifications() {
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("cancelAllNotifications", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepe
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                SuccessOrFailure successOrFailure;
                CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
                if (companionNotificationListenerService == null) {
                    successOrFailure = SuccessOrFailure.FAILURE;
                } else {
                    companionNotificationListenerService.cancelAllNotifications();
                    successOrFailure = SuccessOrFailure.SUCCESS;
                }
                zzbpeVar.zzb(successOrFailure);
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final SingleValueStream<SuccessOrFailure> cancelNotification(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("cancelNotification: ".concat(String.valueOf(key)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepd
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbpeVar.zzb(zzepkVar.zze.zzc(key));
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final SingleValueStream<SuccessOrFailure> clearRequestedListenerHints() {
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("clearRequestedListenerHints", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                SuccessOrFailure successOrFailure;
                CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
                if (companionNotificationListenerService != null) {
                    companionNotificationListenerService.clearRequestedListenerHints();
                    successOrFailure = SuccessOrFailure.SUCCESS;
                } else {
                    successOrFailure = SuccessOrFailure.FAILURE;
                }
                zzbpeVar.zzb(successOrFailure);
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final void flushNotificationsQueue() {
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Notifications queue flush requested", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzepkVar.zzA();
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final SingleValueStream<StatusBarNotification[]> getActiveNotifications() {
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("getActiveNotifications", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbpeVar.zzb(zzepkVar.zze.zza());
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final ValueStream<Boolean> getNotificationOffloading() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final /* synthetic */ NotificationOffloadingModel getOffloadingModel() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final SingleValueStream<SuccessOrFailure> requestListenerHints(final int i) {
        String str = zzepl.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
            sb.append("Requesting listener hints: ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final zzbpe zzbpeVar = new zzbpe(null);
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbpeVar.zzb(zzepkVar.zze.zze(i));
            }
        });
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    @Deprecated(message = "Use offloadingModel.attachHandler instead.")
    public final void shouldOffloadNotification(boolean z) {
        if (!z) {
            this.zza.zzu.detachHandler();
        } else {
            zzepk zzepkVar = this.zza;
            zzepkVar.zzu.attachHandler(new zzeph(zzepkVar));
        }
    }

    @Override // com.google.android.libraries.wear.companion.notification.handler.NotificationProcessor
    public final SingleValueStream<SuccessOrFailure> triggerNotificationAction(final String intentId, final List<NotificationProcessor.WatchReply> replies) {
        Intrinsics.checkNotNullParameter(intentId, "intentId");
        Intrinsics.checkNotNullParameter(replies, "replies");
        final zzbpe zzbpeVar = new zzbpe(null);
        final zzepk zzepkVar = this.zza;
        zzepkVar.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzepc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbpeVar.zzb(zzepkVar.zzm.zzd(intentId, replies) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE);
            }
        });
        return zzbpeVar.zzc();
    }
}
