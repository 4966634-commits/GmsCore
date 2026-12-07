package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzexr implements zzetg {
    public static final zzexq zza = new zzexq(null);
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("NLSCommunicator");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final StatusBarNotification[] zza() {
        StatusBarNotification[] activeNotifications;
        CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
        return (companionNotificationListenerService == null || (activeNotifications = companionNotificationListenerService.getActiveNotifications()) == null) ? new StatusBarNotification[0] : activeNotifications;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final StatusBarNotification zzb(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
        if (companionNotificationListenerService != null) {
            return (StatusBarNotification) ArraysKt.getOrNull(companionNotificationListenerService.getActiveNotifications(new String[]{key}), 0);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final SuccessOrFailure zzc(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
        if (companionNotificationListenerService == null) {
            return SuccessOrFailure.FAILURE;
        }
        companionNotificationListenerService.cancelNotification(key);
        return SuccessOrFailure.SUCCESS;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final SuccessOrFailure zzd() {
        CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
        return (companionNotificationListenerService == null || !companionNotificationListenerService.zzd()) ? SuccessOrFailure.FAILURE : SuccessOrFailure.SUCCESS;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final SuccessOrFailure zze(int i) {
        try {
            CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
            if (companionNotificationListenerService != null) {
                companionNotificationListenerService.requestListenerHints(0);
            }
            CompanionNotificationListenerService companionNotificationListenerService2 = CompanionNotificationListenerService.zzk;
            if (companionNotificationListenerService2 == null) {
                return SuccessOrFailure.FAILURE;
            }
            companionNotificationListenerService2.requestListenerHints(i);
            return SuccessOrFailure.SUCCESS;
        } catch (SecurityException e) {
            String str = zzb;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Missing notification permission", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
            return SuccessOrFailure.FAILURE;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final Integer zzf() {
        CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
        if (companionNotificationListenerService != null) {
            return Integer.valueOf(companionNotificationListenerService.getCurrentListenerHints());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetg
    public final SuccessOrFailure zzg() {
        CompanionNotificationListenerService companionNotificationListenerService = CompanionNotificationListenerService.zzk;
        if (companionNotificationListenerService == null) {
            return SuccessOrFailure.FAILURE;
        }
        companionNotificationListenerService.zzc(null);
        return SuccessOrFailure.SUCCESS;
    }
}
