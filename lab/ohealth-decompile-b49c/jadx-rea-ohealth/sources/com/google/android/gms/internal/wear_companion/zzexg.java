package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.oplus.aiunit.vision.axa;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzexg implements zzeon {
    public static final zzexa zza = new zzexa(null);
    private static final String zzj;
    private final axa zzb;
    private final WatchApi zzc;
    private final NotificationOffloadingModel zzd;
    private final zzews zze;
    private final zzeya zzf;
    private final Map zzg;
    private Job zzh;
    private CompletableDeferred zzi;

    static {
        String strZzb = zzbne.zzb("NotifContextGen");
        zzbni.zzb(strZzb);
        zzj = strZzb;
    }

    public zzexg(axa backgroundExecutor, WatchApi watchApi, zzepu mutedAppsModel, zzevb silentNotificationFilterModel, zzeqn bridgeModeModel, zzepw suspendedAppsModel, NotificationOffloadingModel offloadingModel, zzenj userProfileHelper, zzewu legacyContextFactory, zzeyc offloadingContextFactory, zzdrl featureFlags, zzesv notificationDataCache) {
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(mutedAppsModel, "mutedAppsModel");
        Intrinsics.checkNotNullParameter(silentNotificationFilterModel, "silentNotificationFilterModel");
        Intrinsics.checkNotNullParameter(bridgeModeModel, "bridgeModeModel");
        Intrinsics.checkNotNullParameter(suspendedAppsModel, "suspendedAppsModel");
        Intrinsics.checkNotNullParameter(offloadingModel, "offloadingModel");
        Intrinsics.checkNotNullParameter(userProfileHelper, "userProfileHelper");
        Intrinsics.checkNotNullParameter(legacyContextFactory, "legacyContextFactory");
        Intrinsics.checkNotNullParameter(offloadingContextFactory, "offloadingContextFactory");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(notificationDataCache, "notificationDataCache");
        this.zzb = backgroundExecutor;
        this.zzc = watchApi;
        this.zzd = offloadingModel;
        zzeun zzeunVar = zzeun.zza;
        zzeup zzeupVar = zzeup.zza;
        zzeuq zzeuqVar = zzeuq.zza;
        zzeus zzeusVar = new zzeus(featureFlags);
        zzeuy zzeuyVar = new zzeuy(mutedAppsModel);
        zzeur zzeurVar = zzeur.zza;
        this.zze = legacyContextFactory.zza(CollectionsKt.listOf((Object[]) new zzeuz[]{zzeunVar, zzeupVar, zzeuqVar, zzeusVar, zzeuyVar, zzeurVar, new zzeuw(silentNotificationFilterModel), new zzeuv(bridgeModeModel), new zzeux(suspendedAppsModel), new zzeuo(featureFlags, notificationDataCache), new zzeut(userProfileHelper)}));
        this.zzf = offloadingContextFactory.zza(CollectionsKt.listOf((Object[]) new zzeuz[]{zzeunVar, zzeupVar, zzeuqVar, new zzeus(featureFlags), new zzeuy(mutedAppsModel), zzeurVar, new zzeuw(silentNotificationFilterModel), new zzeuv(bridgeModeModel), new zzeux(suspendedAppsModel), new zzeuo(featureFlags, notificationDataCache), new zzeut(userProfileHelper)}));
        this.zzg = new LinkedHashMap();
        this.zzi = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("NotificationContextGeneration");
        writer.zzb(writer.zza() + 1);
        try {
            writer.println("Active context per node id:");
            writer.zzb(writer.zza() + 1);
            for (Map.Entry entry : this.zzg.entrySet()) {
                writer.print((String) entry.getKey());
                writer.print(": ");
                zzeom zzeomVar = (zzeom) entry.getValue();
                writer.println(zzeomVar instanceof zzews ? "LegacyContext" : zzeomVar instanceof zzeya ? "OffloadingNotificationContext" : "Unknown");
            }
            writer.zzb(writer.zza() - 1);
            writer.write(10);
            this.zze.zza(writer);
            writer.write(10);
            this.zzf.zza(writer);
        } catch (Throwable th) {
            throw th;
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeon
    public final Deferred zzb() {
        if (!this.zzi.isActive()) {
            this.zzi = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        }
        this.zzh = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ExecutorsKt.from((ExecutorService) this.zzb)), null, null, new zzexf(new zzexd(this.zzc.getPairedWatches().toFlow()), this.zzd.isOffloading().toFlow(), this, null), 3, null);
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeon
    public final void zzc() {
        Job job = this.zzh;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "Removing connected watches listener.", null, 2, null);
        }
        if (this.zzi.isActive()) {
            String str = zzj;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("First initialization of contexts finished", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            JobKt__JobKt.cancel$default(this.zzi, "Contexts initialization cancelled", null, 2, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeon
    public final Set zzd() {
        return CollectionsKt.toSet(this.zzg.values());
    }
}
