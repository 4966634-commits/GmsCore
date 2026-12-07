package com.google.android.libraries.wear.companion.contacts.impl;

import android.database.ContentObserver;
import android.net.Uri;
import androidx.work.BackoffPolicy;
import androidx.work.ListenableWorker;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbhg;
import com.google.android.gms.internal.wear_companion.zzbmh;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcyc;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes4.dex */
public final class zzv extends ContentObserver {
    public static final zzt zza = new zzt(null);
    private static final String zzl;
    private static final long zzm;
    private final zzbmh zzb;
    private final zzcxc zzc;
    private final zzcyc zzd;
    private final WorkManager zze;
    private final ContactSyncConfiguration zzf;
    private long zzg;
    private Job zzh;
    private final AtomicBoolean zzi;
    private final CoroutineScope zzj;
    private final OneTimeWorkRequest zzk;
    private final zzbhg zzn;

    static {
        String strZzb = zzbne.zzb("ContactsObserver");
        zzbni.zzb(strZzb);
        zzl = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzm = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzv(zzbmh ioCoroutineDispatcher, zzcxc contactsSyncer, zzbhg clock, zzcyc watchSyncEligibilityChecker, WorkManager workManager, ContactSyncConfiguration contactSyncConfiguration) {
        super(null);
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(contactsSyncer, "contactsSyncer");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(watchSyncEligibilityChecker, "watchSyncEligibilityChecker");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        this.zzb = ioCoroutineDispatcher;
        this.zzc = contactsSyncer;
        this.zzn = clock;
        this.zzd = watchSyncEligibilityChecker;
        this.zze = workManager;
        this.zzf = contactSyncConfiguration;
        this.zzi = new AtomicBoolean(false);
        this.zzj = CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher.zza().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
        OneTimeWorkRequest.Builder backoffCriteria = new OneTimeWorkRequest.Builder((Class<? extends ListenableWorker>) ContactsSyncOneTimeWorker.class).addTag("ContactsSyncOneTimeWorker").setBackoffCriteria(BackoffPolicy.LINEAR, contactSyncConfiguration.getIncrementalSyncRetryIntervalMinutes(), TimeUnit.MINUTES);
        java.time.Duration durationOfMinutes = java.time.Duration.ofMinutes(contactSyncConfiguration.getIncrementalSyncRetryIntervalMinutes());
        Intrinsics.checkNotNullExpressionValue(durationOfMinutes, "ofMinutes(...)");
        backoffCriteria.setInitialDelay(durationOfMinutes);
        this.zzk = backoffCriteria.build();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        long epochMilli = Instant.now().toEpochMilli();
        Job job = this.zzh;
        if (job == null || !job.isActive()) {
            this.zzh = BuildersKt__Builders_commonKt.launch$default(this.zzj, null, null, new zzu(epochMilli, this, null), 3, null);
        } else {
            this.zzi.getAndSet(true);
        }
    }
}
