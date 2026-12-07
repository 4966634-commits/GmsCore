package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationListenerModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzgcn implements NotificationListenerModel {
    private static final zzgck zza = new zzgck(null);
    private static final String zzh;
    private static final long zzi;
    private static final long zzj;
    private final CoroutineScope zzb;
    private final ComponentName zzc;
    private final PackageManager zzd;
    private final MutableStateFlow zze;
    private Job zzf;
    private final ValueStream zzg;

    static {
        String strZzb = zzbne.zzb("NotifListenerModel");
        zzbni.zzb(strZzb);
        zzh = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzi = DurationKt.toDuration(1, durationUnit);
        zzj = DurationKt.toDuration(3, durationUnit);
    }

    public zzgcn(Context context, zzbmi mainCoroutineDispatcher, zzbmh ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.zzb = CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher.zza());
        this.zzc = new ComponentName(context, "com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService");
        this.zzd = context.getPackageManager();
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(zzh()));
        this.zze = MutableStateFlow;
        this.zzg = zzcjo.zze(MutableStateFlow, mainCoroutineDispatcher.zza());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzh() {
        int componentEnabledSetting = this.zzd.getComponentEnabledSetting(this.zzc);
        return componentEnabledSetting == 0 || componentEnabledSetting == 1;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationListenerModel
    public final ValueStream<Boolean> getEnabled() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationListenerModel
    public final SingleValueStream<SuccessOrFailure> toggleNotificationListener(boolean z) {
        zzbpe zzbpeVar = new zzbpe(null);
        Job job = this.zzf;
        if (job == null || !job.isActive()) {
            this.zzf = BuildersKt__Builders_commonKt.launch$default(this.zzb, null, null, new zzgcm(z, zzbpeVar, this, null), 3, null);
            return zzbpeVar.zzc();
        }
        zzbpeVar.zzb(SuccessOrFailure.FAILURE);
        return zzbpeVar.zzc();
    }

    @VisibleForTesting
    public final void zza() {
        this.zze.setValue(Boolean.valueOf(zzh()));
    }
}
