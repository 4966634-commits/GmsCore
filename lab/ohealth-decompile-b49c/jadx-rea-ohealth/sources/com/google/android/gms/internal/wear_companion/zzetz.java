package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.IncomingCallSettingsApi;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzetz implements zzetm {
    public static final /* synthetic */ int zza = 0;
    private static final zzetn zzb = new zzetn(null);
    private static final String zzn;
    private static final long zzo;
    private final a zzc;
    private final zzetg zzd;
    private final zzbji zze;
    private final zzfcg zzf;
    private final Flow zzg;
    private final zzdsj zzh;
    private Job zzi;
    private final CoroutineScope zzj;
    private final zzbmy zzk;
    private final StateFlow zzl;
    private LocalDateTime zzm;

    static {
        String strZzb = zzbne.zzb("DynamicRingerController");
        zzbni.zzb(strZzb);
        zzn = strZzb;
        Duration.Companion companion = Duration.INSTANCE;
        zzo = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    public zzetz(a settingManager, zzetg communicator, zzbji dataClientWriter, CoroutineDispatcher mainCoroutineDispatcher, zzfcg screenLockNotificationSilencingModel, Flow ringerFlow, zzdsj config) {
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(screenLockNotificationSilencingModel, "screenLockNotificationSilencingModel");
        Intrinsics.checkNotNullParameter(ringerFlow, "ringerFlow");
        Intrinsics.checkNotNullParameter(config, "config");
        this.zzc = settingManager;
        this.zzd = communicator;
        this.zze = dataClientWriter;
        this.zzf = screenLockNotificationSilencingModel;
        this.zzg = ringerFlow;
        this.zzh = config;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
        this.zzj = CoroutineScope;
        this.zzk = new zzbmy("History", 5, false, zzeto.zza, 4, null);
        SharedSetting<Boolean> sharedSetting = NotificationSettingsApi.SETTING_SILENCE_PHONE_NOTIFICATIONS_WHILE_WEARING_WATCH;
        Intrinsics.checkNotNullExpressionValue(sharedSetting, "SETTING_SILENCE_PHONE_NO…TIONS_WHILE_WEARING_WATCH");
        zzfsb zzfsbVarZza = zzfsc.zza(settingManager, sharedSetting);
        Boolean bool = Boolean.FALSE;
        zzfrx zzfrxVarZza = zzfsbVarZza.zza(bool);
        SharedSetting<Boolean> SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH = IncomingCallSettingsApi.SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH;
        Intrinsics.checkNotNullExpressionValue(SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH, "SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH");
        this.zzl = FlowKt.stateIn(FlowKt.m6397debounceHG0u8IE(FlowKt.transformLatest(FlowKt.onEach(FlowKt.combine(zzfrxVarZza, zzfsc.zza(settingManager, SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH).zza(bool), zzett.zza), new zzety(this, null)), new zzetv(null, this)), zzo), CoroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 3, null), zzetq.zza);
    }

    public static final /* synthetic */ Flow zzj(zzetz zzetzVar, zzetp zzetpVar) {
        return zzetpVar.zzc() ? FlowKt.combine(zzetzVar.zzg, zzetzVar.zzf.zze(), new zzetu(zzetpVar, null)) : FlowKt.flowOf(zzetq.zza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzl(boolean z, Continuation continuation) {
        com.google.android.clockwork.api.common.settings.zzs zzsVarZzb = com.google.android.clockwork.api.common.settings.zzt.zzb();
        zzsVarZzb.zzb(z);
        byte[] bArrZza = zzsVarZzb.zza().zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        Object objZzb = zzbji.zzb(this.zze, "/dynamic_ringer/enabled", bArrZza, null, false, continuation, 12, null);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzm(zzbnl it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = zzn;
        if (Log.isLoggable(str, 3)) {
            new StringBuilder(String.valueOf(it).length() + 15);
            Objects.toString(it);
            Iterator<String> it2 = StringsKt.chunked("State updated: ".concat(String.valueOf(it)), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str, it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("DynamicRingerController");
        writer.zzb(writer.zza() + 1);
        try {
            Integer numZzf = this.zzd.zzf();
            StringBuilder sb = new StringBuilder(String.valueOf(numZzf).length() + 21);
            sb.append("Currently set hints: ");
            sb.append(numZzf);
            writer.println(sb.toString());
            LocalDateTime localDateTime = this.zzm;
            StringBuilder sb2 = new StringBuilder(String.valueOf(localDateTime).length() + 14);
            sb2.append("Time started: ");
            sb2.append(localDateTime);
            writer.println(sb2.toString());
            this.zzk.zzb(writer);
        } finally {
            writer.zzb(writer.zza() - 1);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetm
    public final void zzb() {
        String str = zzn;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Starting DynamicRingerController", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Job job = this.zzi;
        if (job == null || !job.isActive()) {
            this.zzi = BuildersKt__Builders_commonKt.launch$default(this.zzj, null, null, new zzetx(this, null), 3, null);
        } else if (Log.isLoggable(str, 5)) {
            Iterator<String> it2 = StringsKt.chunked("Start called when already started", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str, it2.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzetm
    public final void zzc() {
        String str = zzn;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Stopping DynamicRingerController", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Job job = this.zzi;
        if ((job == null || !job.isActive()) && Log.isLoggable(str, 5)) {
            Iterator<String> it2 = StringsKt.chunked("Stop called when not started", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str, it2.next());
            }
        }
        Job job2 = this.zzi;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
    }

    public final zzbmy zzd() {
        return this.zzk;
    }

    public final StateFlow zze() {
        return this.zzl;
    }
}
