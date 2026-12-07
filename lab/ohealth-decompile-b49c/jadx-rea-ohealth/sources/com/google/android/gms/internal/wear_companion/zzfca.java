package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzfca implements zzfcg {
    private final a zza;
    private final zzbmi zzb;
    private final Context zzc;
    private final KeyguardManager zzd;
    private final PowerManager zze;

    @SuppressLint({"UnprotectedReceiver"})
    private final Flow zzf;
    private Job zzg;
    private final MutableStateFlow zzh;

    public zzfca(a settingManager, zzbmi mainCoroutineDispatcher, Context context) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = settingManager;
        this.zzb = mainCoroutineDispatcher;
        this.zzc = context;
        Object systemService = context.getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        this.zzd = (KeyguardManager) systemService;
        Object systemService2 = context.getSystemService("power");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        this.zze = (PowerManager) systemService2;
        this.zzf = FlowKt.callbackFlow(new zzfbt(this, null));
        this.zzh = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        SharedSetting<Boolean> sharedSetting = NotificationSettingsApi.SETTING_SILENCE_WATCH_NOTIFICATION_WHILE_USING_PHONE;
        Intrinsics.checkNotNullExpressionValue(sharedSetting, "SETTING_SILENCE_WATCH_NO…ICATION_WHILE_USING_PHONE");
        boolean zAreEqual = Intrinsics.areEqual(((SettingResult) this.zza.zzb(sharedSetting).awaitBlocking()).getValue(), Boolean.TRUE);
        writer.println("ScreenLockFilterModel");
        writer.zzb(writer.zza() + 1);
        try {
            String str = ((Boolean) this.zzh.getValue()).booleanValue() ? "silencing" : "alerting";
            StringBuilder sb = new StringBuilder(str.length() + 8);
            sb.append("Status: ");
            sb.append(str);
            writer.println(sb.toString());
            StringBuilder sb2 = new StringBuilder(String.valueOf(zAreEqual).length() + 41);
            sb2.append("SilenceWatchNotificationWhileUsingPhone: ");
            sb2.append(zAreEqual);
            writer.println(sb2.toString());
            writer.zzb(writer.zza() - 1);
        } catch (Throwable th) {
            writer.zzb(writer.zza() - 1);
            throw th;
        }
    }

    public final MutableStateFlow zzb() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcg
    public final void zzc() {
        if (this.zzg != null) {
            String str = zzfcb.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("already started", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzfcb.zza;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Starting", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        this.zzg = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfbz(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcg
    public final void zzd() {
        String str = zzfcb.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("Stopping", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Job job = this.zzg;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzg = null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfcg
    public final /* synthetic */ StateFlow zze() {
        return this.zzh;
    }
}
