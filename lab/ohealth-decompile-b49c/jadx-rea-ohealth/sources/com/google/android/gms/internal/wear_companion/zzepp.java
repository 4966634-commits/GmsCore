package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzepp {
    private final WatchApi zza;
    private final com.google.android.libraries.wear.companion.notification.handler.zza zzb;
    private final zzetg zzc;
    private final zzepu zzd;
    private final zzetm zze;
    private final zzfcg zzf;
    private final zzevb zzg;
    private final zzeqn zzh;
    private final zzeqq zzi;
    private final zzeqo zzj;
    private final CoroutineScope zzk;
    private boolean zzl;
    private final zzexi zzm;

    public zzepp(WatchApi watchApi, zzexi dataItemDeletionHandler, com.google.android.libraries.wear.companion.notification.handler.zza notificationActionHandler, zzetg communicator, zzepu mutedAppsModel, zzetm dynamicRingerController, zzfcg screenLockNotificationSilencingModel, zzevb silentNotificationFilterModel, zzeqn bridgeModeModel, zzeqq watchLocalNotificationDismissalSyncer, zzeqo phoneLocalNotificationDismissalCleaner, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(dataItemDeletionHandler, "dataItemDeletionHandler");
        Intrinsics.checkNotNullParameter(notificationActionHandler, "notificationActionHandler");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(mutedAppsModel, "mutedAppsModel");
        Intrinsics.checkNotNullParameter(dynamicRingerController, "dynamicRingerController");
        Intrinsics.checkNotNullParameter(screenLockNotificationSilencingModel, "screenLockNotificationSilencingModel");
        Intrinsics.checkNotNullParameter(silentNotificationFilterModel, "silentNotificationFilterModel");
        Intrinsics.checkNotNullParameter(bridgeModeModel, "bridgeModeModel");
        Intrinsics.checkNotNullParameter(watchLocalNotificationDismissalSyncer, "watchLocalNotificationDismissalSyncer");
        Intrinsics.checkNotNullParameter(phoneLocalNotificationDismissalCleaner, "phoneLocalNotificationDismissalCleaner");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = watchApi;
        this.zzm = dataItemDeletionHandler;
        this.zzb = notificationActionHandler;
        this.zzc = communicator;
        this.zzd = mutedAppsModel;
        this.zze = dynamicRingerController;
        this.zzf = screenLockNotificationSilencingModel;
        this.zzg = silentNotificationFilterModel;
        this.zzh = bridgeModeModel;
        this.zzi = watchLocalNotificationDismissalSyncer;
        this.zzj = phoneLocalNotificationDismissalCleaner;
        this.zzk = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
    }

    public static /* synthetic */ Unit zzc(zzepp zzeppVar, Result result) {
        Object zza = result.getZza();
        if (Result.m4803isSuccessimpl(zza) && ((List) zza).isEmpty()) {
            zzeppVar.zzd();
        }
        return Unit.INSTANCE;
    }

    private final void zzd() {
        String str = zzepq.zza;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("No watch paired, shutting down notification listener", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (!this.zzc.zzd().isSuccess()) {
            String str2 = zzepq.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Failed to unbind notification listener", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
        }
        this.zzm.zzd();
        this.zzb.zzc();
        this.zzd.zzc();
        this.zze.zzc();
        this.zzf.zzd();
        this.zzg.zzc();
        this.zzh.zzd();
        this.zzi.zzb();
        this.zzj.zzb();
    }

    public final void zza() {
        if (this.zzl) {
            String str = zzepq.zza;
            if (Log.isLoggable(str, 3)) {
                Iterator<String> it = StringsKt.chunked("Not starting service shutdown manager. Already running", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzepq.zza;
        if (Log.isLoggable(str2, 3)) {
            Iterator<String> it2 = StringsKt.chunked("Starting service shutdown manager", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zzk, null, null, new zzepo(this, null), 3, null);
        this.zzl = true;
    }
}
