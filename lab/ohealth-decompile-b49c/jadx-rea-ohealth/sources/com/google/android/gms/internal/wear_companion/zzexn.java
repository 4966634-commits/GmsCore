package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.WorkerThread;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes3.dex */
public final class zzexn implements zzeoo {
    private final zzbgf zza;
    private final zzetg zzb;
    private final zzbji zzc;
    private final zzblv zzd;
    private final zzesr zze;
    private final zzbjd zzf;
    private final zzeva zzg;
    private final zzesv zzh;

    public zzexn(zzbgf notificationDebugLogger, zzetg communicator, zzbji dataClientWriter, zzblv localNodeIdProvider, zzesr notificationActionCache, zzbjd dataClientReader, zzeva filterModel, zzesv notificationDataCache) {
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(localNodeIdProvider, "localNodeIdProvider");
        Intrinsics.checkNotNullParameter(notificationActionCache, "notificationActionCache");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(filterModel, "filterModel");
        Intrinsics.checkNotNullParameter(notificationDataCache, "notificationDataCache");
        this.zza = notificationDebugLogger;
        this.zzb = communicator;
        this.zzc = dataClientWriter;
        this.zzd = localNodeIdProvider;
        this.zze = notificationActionCache;
        this.zzf = dataClientReader;
        this.zzg = filterModel;
        this.zzh = notificationDataCache;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeoo
    @WorkerThread
    public final void zza(StatusBarNotification sbn) throws InterruptedException {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        BuildersKt__BuildersKt.runBlocking$default(null, new zzexm(this, sbn, null), 1, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeoo
    public final void zzb(String notifKey) {
        Intrinsics.checkNotNullParameter(notifKey, "notifKey");
        String str = zzexo.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Received dismissal from watch, now dismissing on phone ".concat(String.valueOf(notifKey)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzetg zzetgVar = this.zzb;
        StatusBarNotification statusBarNotificationZzb = zzetgVar.zzb(notifKey);
        if (statusBarNotificationZzb == null) {
            return;
        }
        if (zzeuq.zza.zzd(statusBarNotificationZzb)) {
            String str2 = zzexo.zza;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Ignoring dismissal for local only notification", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            zzciw.zzb(zzciw.zza, this.zza, zzezs.zzl, statusBarNotificationZzb, null, null, 12, null);
            return;
        }
        if (zzetgVar.zzc(notifKey).isSuccess()) {
            return;
        }
        String str3 = zzexo.zza;
        if (Log.isLoggable(str3, 6)) {
            Iterator<String> it3 = StringsKt.chunked("Failed to dismiss notification on phone, notification listener not available", 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.e(str3, it3.next());
            }
        }
        zzciw.zzb(zzciw.zza, this.zza, zzezs.zzn, statusBarNotificationZzb, null, null, 12, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeoo
    @WorkerThread
    public final void zzc() throws InterruptedException {
        BuildersKt__BuildersKt.runBlocking$default(null, new zzexl(this, null), 1, null);
    }
}
