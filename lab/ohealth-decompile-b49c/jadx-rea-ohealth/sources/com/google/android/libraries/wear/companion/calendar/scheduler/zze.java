package com.google.android.libraries.wear.companion.calendar.scheduler;

import android.util.Log;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbmh;
import com.google.android.gms.internal.wear_companion.zzcdk;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zze implements zza {
    public static final zzb zza = new zzb(null);
    private final zzcdk zzb;
    private final zzbmh zzc;
    private final WorkManager zzd;

    public zze(zzcdk calendarSyncer, zzbmh ioCoroutineDispatcher, WorkManager workManager) {
        Intrinsics.checkNotNullParameter(calendarSyncer, "calendarSyncer");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        this.zzb = calendarSyncer;
        this.zzc = ioCoroutineDispatcher;
        this.zzd = workManager;
    }

    @Override // com.google.android.libraries.wear.companion.calendar.scheduler.zza
    public final void zza() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzc(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.calendar.scheduler.zza
    public final void zzb() {
        String str = zzf.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Scheduling calendar sync.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.enqueueUniquePeriodicWork("CALENDAR_SYNC_PERIODIC_WORK", ExistingPeriodicWorkPolicy.KEEP, new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) CalendarSyncWorker.class, 1L, TimeUnit.DAYS).build());
    }

    @Override // com.google.android.libraries.wear.companion.calendar.scheduler.zza
    public final void zzc() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzd(this, null), 3, null);
    }
}
