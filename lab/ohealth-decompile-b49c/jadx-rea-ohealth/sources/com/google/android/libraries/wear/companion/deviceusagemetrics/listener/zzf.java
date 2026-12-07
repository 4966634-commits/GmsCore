package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import android.util.Log;
import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdbh;
import com.google.android.gms.internal.wear_companion.zzdbi;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.init.configuration.DeviceUsageMetricsSyncConfiguration;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzf implements zzdsr {
    private static final zza zza = new zza(null);
    private static final String zzi;
    private final WorkManager zzb;
    private final CoroutineDispatcher zzc;
    private final DeviceUsageMetricsSyncConfiguration zzd;
    private final zzdbh zze;
    private final zzdbi zzf;
    private final WatchApi zzg;
    private StreamDisposable zzh;

    static {
        String strZzb = zzbne.zzb("DevMetricsStartup");
        zzbni.zzb(strZzb);
        zzi = strZzb;
    }

    public zzf(WorkManager workManager, CoroutineDispatcher mainCoroutineDispatcher, DeviceUsageMetricsSyncConfiguration deviceUsageMetricsSyncConfiguration, zzdbh deviceUsageMetricsDatabaseSyncManager, zzdbi deviceUsageMetricsSyncRequestSender, WatchApi watchApi) {
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsSyncConfiguration, "deviceUsageMetricsSyncConfiguration");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsDatabaseSyncManager, "deviceUsageMetricsDatabaseSyncManager");
        Intrinsics.checkNotNullParameter(deviceUsageMetricsSyncRequestSender, "deviceUsageMetricsSyncRequestSender");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        this.zzb = workManager;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = deviceUsageMetricsSyncConfiguration;
        this.zze = deviceUsageMetricsDatabaseSyncManager;
        this.zzf = deviceUsageMetricsSyncRequestSender;
        this.zzg = watchApi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        if (this.zzd.getDeviceUsageMetricsSyncEnabled()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzd(this, null), 3, null);
            return;
        }
        String str = zzi;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Device usage metrics sync disabled", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
    }
}
