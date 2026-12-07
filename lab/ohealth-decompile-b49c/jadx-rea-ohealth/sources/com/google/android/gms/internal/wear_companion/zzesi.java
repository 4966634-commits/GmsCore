package com.google.android.gms.internal.wear_companion;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzesi implements zzeqq {
    private final zzbgf zza;
    private final zzblv zzb;
    private final zzetg zzc;
    private final zzbjd zzd;
    private final zzbjj zze;
    private final CoroutineScope zzf;
    private final zzesg zzg;

    public zzesi(zzbgf notificationDebugLogger, zzblv localNodeIdProvider, zzetg communicator, zzbjd dataClientReader, zzbjj registerableDataClient, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(notificationDebugLogger, "notificationDebugLogger");
        Intrinsics.checkNotNullParameter(localNodeIdProvider, "localNodeIdProvider");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(dataClientReader, "dataClientReader");
        Intrinsics.checkNotNullParameter(registerableDataClient, "registerableDataClient");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = notificationDebugLogger;
        this.zzb = localNodeIdProvider;
        this.zzc = communicator;
        this.zzd = dataClientReader;
        this.zze = registerableDataClient;
        this.zzf = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        this.zzg = new zzesg(this);
    }

    public static final /* synthetic */ List zzd(zzesi zzesiVar, String str) {
        zzesf zzesfVar;
        StatusBarNotification[] statusBarNotificationArrZza = zzesiVar.zzc.zza();
        ArrayList<StatusBarNotification> arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : statusBarNotificationArrZza) {
            if (Intrinsics.areEqual(statusBarNotification.getPackageName(), str)) {
                arrayList.add(statusBarNotification);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (StatusBarNotification statusBarNotification2 : arrayList) {
            String dismissalId = new NotificationCompat.WearableExtender(statusBarNotification2.getNotification()).getDismissalId();
            if (dismissalId == null) {
                zzesfVar = null;
            } else {
                String key = statusBarNotification2.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                zzesfVar = new zzesf(dismissalId, key);
            }
            if (zzesfVar != null) {
                arrayList2.add(zzesfVar);
            }
        }
        return arrayList2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqq
    public final void zza() {
        String str = zzesj.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Initializing WatchLocalNotificationDismissal", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zze.zza("*", "/bridge_mode/dismissal/", this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeqq
    public final void zzb() {
        String str = zzesj.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Stopping WatchLocalNotificationDismissal", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zze.zzf("*", "/bridge_mode/dismissal/", this.zzg);
    }
}
