package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzevi implements zzevb {
    private static final zzevf zza = new zzevf(null);
    private static final String zzh;
    private final a zzb;
    private final CoroutineDispatcher zzc;
    private final zzfcf zzd;
    private boolean zze;
    private Job zzf;
    private final CompletableDeferred zzg;

    static {
        String strZzb = zzbne.zzb("SilentNotifFilterModel");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    public zzevi(a settingManager, CoroutineDispatcher mainCoroutineDispatcher, zzfcf notificationImportanceModel) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(notificationImportanceModel, "notificationImportanceModel");
        this.zzb = settingManager;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = notificationImportanceModel;
        this.zzg = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        boolean z = this.zze;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 31);
        sb.append("Blocking silent notifications: ");
        sb.append(z);
        writer.println(sb.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzevb
    public final void zzb() {
        SharedSetting<Boolean> SETTING_BLOCK_SILENT_NOTIFICATIONS = NotificationSettingsApi.SETTING_BLOCK_SILENT_NOTIFICATIONS;
        Intrinsics.checkNotNullExpressionValue(SETTING_BLOCK_SILENT_NOTIFICATIONS, "SETTING_BLOCK_SILENT_NOTIFICATIONS");
        a aVar = this.zzb;
        this.zzf = FlowKt.launchIn(FlowKt.onEach(aVar.zzh(aVar.zzc(SETTING_BLOCK_SILENT_NOTIFICATIONS)), new zzevh(this, SETTING_BLOCK_SILENT_NOTIFICATIONS, null)), CoroutineScopeKt.CoroutineScope(this.zzc));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzevb
    public final void zzc() {
        Job job = this.zzf;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzf = null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzevb
    public final boolean zzd(StatusBarNotification sbn, NotificationListenerService.Ranking ranking) throws InterruptedException {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        BuildersKt__BuildersKt.runBlocking$default(null, new zzevg(this, null), 1, null);
        return this.zze && this.zzd.zzb(sbn, ranking);
    }
}
