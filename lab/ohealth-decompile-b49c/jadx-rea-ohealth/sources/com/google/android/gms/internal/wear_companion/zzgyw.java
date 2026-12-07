package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzgyw extends ExitSetupStep implements MessageClient.OnMessageReceivedListener {
    private static final long zzA;
    private static final long zzB;
    public static final zzgxc zza = new zzgxc(null);
    private final zzdrl zzC;
    private final zzgfy zzb;
    private final CoroutineDispatcher zzc;
    private final zzgzz zzd;
    private final zzbla zze;
    private final zzbkz zzf;
    private final zzgja zzg;
    private final zzcyr zzh;
    private final com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzi;
    private final zzghr zzj;
    private final zzijd zzk;
    private final CoroutineDispatcher zzl;
    private final zzgnx zzm;
    private final zzdbp zzn;
    private Job zzo;
    private Job zzp;
    private Job zzq;
    private Job zzr;
    private final List zzs;
    private StepCompletionProvider zzt;
    private final zzbpg zzu;
    private final ValueStream zzv;
    private final zzbpe zzw;
    private final SingleValueStream zzx;
    private final CompletableDeferred zzy;
    private boolean zzz;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzA = DurationKt.toDuration(10, durationUnit);
        zzB = DurationKt.toDuration(60, durationUnit);
    }

    public zzgyw(zzgfy setupChannelController, CoroutineDispatcher mainDispatcher, zzgzz setupState, zzbla messageClientSender, zzbkz messageClientReceiver, zzgja exitSetupManager, zzcyr dataSyncCompletionManager, zzdrl featureFlags, com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb watchSetupStatusModel, zzghr connectionRestrictionsManager, zzijd photoSyncManager, CoroutineDispatcher backgroundDispatcher, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(exitSetupManager, "exitSetupManager");
        Intrinsics.checkNotNullParameter(dataSyncCompletionManager, "dataSyncCompletionManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(watchSetupStatusModel, "watchSetupStatusModel");
        Intrinsics.checkNotNullParameter(connectionRestrictionsManager, "connectionRestrictionsManager");
        Intrinsics.checkNotNullParameter(photoSyncManager, "photoSyncManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zzb = setupChannelController;
        this.zzc = mainDispatcher;
        this.zzd = setupState;
        this.zze = messageClientSender;
        this.zzf = messageClientReceiver;
        this.zzg = exitSetupManager;
        this.zzh = dataSyncCompletionManager;
        this.zzC = featureFlags;
        this.zzi = watchSetupStatusModel;
        this.zzj = connectionRestrictionsManager;
        this.zzk = photoSyncManager;
        this.zzl = backgroundDispatcher;
        this.zzm = setupLogger;
        this.zzn = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[ExitSetupStep]");
        this.zzs = new ArrayList();
        zzbpg zzbpgVar = new zzbpg(ExitSetupStep.Status.NotStarted.INSTANCE);
        this.zzu = zzbpgVar;
        this.zzv = zzbpgVar.zzc().map(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgxq
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                ExitSetupStep.Status status = (ExitSetupStep.Status) obj;
                zzgyw.zzx(this.zza, status);
                return status;
            }
        });
        zzbpe zzbpeVar = new zzbpe(null);
        this.zzw = zzbpeVar;
        this.zzx = zzbpeVar.zzc();
        this.zzy = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.zzz = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzA(Continuation continuation) {
        zzgyg zzgygVar;
        Object objZza;
        if (continuation instanceof zzgyg) {
            zzgygVar = (zzgyg) continuation;
            int i = zzgygVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgygVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgygVar = new zzgyg(this, continuation);
            }
        }
        Object obj = zzgygVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgygVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzghr zzghrVar = this.zzj;
            zzgygVar.zzc = 1;
            objZza = zzghrVar.zza(zzgygVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
        }
        if (Result.m4803isSuccessimpl(objZza)) {
            this.zzn.zzg(zzgxp.zza);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl == null) {
            return objZza;
        }
        zzdbp zzdbpVar = this.zzn;
        final zzghj zzghjVar = (zzghj) objM4798errorOrNullimpl;
        zzdbpVar.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgxe
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgxc zzgxcVar = zzgyw.zza;
                zzghj zzghjVar2 = zzghjVar;
                new StringBuilder(zzghjVar2.toString().length() + 53);
                zzghjVar2.toString();
                return "Error while trying to update ConnectionRestrictions: ".concat(zzghjVar2.toString());
            }
        });
        if (zzghjVar != zzghj.zze) {
            return Unit.INSTANCE;
        }
        zzdbpVar.zzc(zzgxf.zza);
        this.zzm.zze(this, zzbpm.zzam, false);
        return Result.INSTANCE.createFailure(ExitSetupStep.Error.UNKNOWN);
    }

    public static /* synthetic */ ExitSetupStep.Status zzx(zzgyw zzgywVar, final ExitSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        zzgywVar.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgxg
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgxc zzgxcVar = zzgyw.zza;
                ExitSetupStep.Status status2 = status;
                new StringBuilder(String.valueOf(status2).length() + 19);
                Objects.toString(status2);
                return "Exit setup status: ".concat(String.valueOf(status2));
            }
        });
        return status;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzy() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzgxy(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r9.zzag(r2, r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(Continuation continuation) {
        zzgyv zzgyvVar;
        zzbyb zzbybVarZza;
        if (continuation instanceof zzgyv) {
            zzgyvVar = (zzgyv) continuation;
            int i = zzgyvVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgyvVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgyvVar = new zzgyv(this, continuation);
            }
        }
        Object obj = zzgyvVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgyvVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbzc zzbzcVarZzao = this.zzd.zzao();
            zzbybVarZza = zzbzcVarZzao != null ? zzbzcVarZzao.zza() : null;
            if (zzbybVarZza != null) {
                this.zzn.zzg(zzgxn.zza);
                com.google.android.libraries.wear.companion.setup.watchsetupstatus.zzb zzbVar = this.zzi;
                String strZza = zzbybVarZza.zza();
                WatchSetupStatus watchSetupStatus = WatchSetupStatus.FINISHED;
                zzgyvVar.zzd = zzbybVarZza;
                zzgyvVar.zzc = 1;
                if (zzbVar.zzd(strZza, watchSetupStatus, zzgyvVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.zzk.zza(this.zzd.zzaq().getPeerId());
            return Unit.INSTANCE;
        }
        zzbybVarZza = zzgyvVar.zzd;
        ResultKt.throwOnFailure(obj);
        this.zzn.zzg(zzgxo.zza);
        zzgzz zzgzzVar = this.zzd;
        zzgyvVar.zzd = null;
        zzgyvVar.zzc = 2;
    }

    @Override // com.google.android.libraries.wear.companion.setup.ExitSetupStep
    public final void finish() {
        this.zzn.zzj(zzgxj.zza);
        if (!Intrinsics.areEqual(this.zzu.zza(), ExitSetupStep.Status.Success.INSTANCE)) {
            throw new IllegalStateException("Check failed.");
        }
        this.zzz = false;
        StepCompletionProvider stepCompletionProvider = this.zzt;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.ExitSetupStep
    public final ValueStream<ExitSetupStep.Status> getStatus() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.wear.companion.setup.ExitSetupStep
    public final SingleValueStream<Boolean> getTalkbackTurnedOff() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.wear.companion.setup.ExitSetupStep
    public final void notifyDataItemsWritten() {
        if (!com.google.android.libraries.wear.companion.setup.model.zzb.zza(this.zzd.getConnectionUserType())) {
            throw new IllegalStateException("Can not notify DataItems written for an unsupervised user ");
        }
        this.zzn.zzi(zzgxm.zza);
        this.zzy.complete(Unit.INSTANCE);
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(final MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!Intrinsics.areEqual(messageEvent.getPath(), zzahh.zzb.zza())) {
            this.zzn.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgxl
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzgxc zzgxcVar = zzgyw.zza;
                    return "Unknown message event path: ".concat(String.valueOf(messageEvent.getPath()));
                }
            });
            return;
        }
        this.zzn.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgxk
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgxc zzgxcVar = zzgyw.zza;
                String path = messageEvent.getPath();
                StringBuilder sb = new StringBuilder(String.valueOf(path).length() + 33);
                sb.append("Received message(");
                sb.append(path);
                sb.append(") to finish OOBE");
                return sb.toString();
            }
        });
        Job job = this.zzr;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        zzy();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Job jobLaunch$default;
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzgzz zzgzzVar = this.zzd;
        String str = true != zzgzzVar.isPhoneSwitching() ? "OOBE" : "PS";
        StringBuilder sb = new StringBuilder(str.length() + 17);
        sb.append("[ExitSetupStep](");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        zzdbp zzdbpVar = this.zzn;
        zzdbpVar.zza(string);
        zzdbpVar.zzj(zzgxd.zza);
        this.zzt = stepCompletionProvider;
        if (zzgzzVar.zzX().contains(zzakr.TALKBACK_MISTRIGGER)) {
            String peerId = zzgzzVar.zzaq().getPeerId();
            if (!zzgzzVar.zzy()) {
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzgyf(this, peerId, null), 3, null);
                this.zzp = jobLaunch$default;
                List list = this.zzs;
                list.add(jobLaunch$default);
                Job jobLaunch$default2 = !zzgzzVar.isPhoneSwitching() ? BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzgxu(this, null), 3, null) : (zzgps.zzb(this.zzC, zzgzzVar) && zzgzzVar.zzA() && !zzgzzVar.zzJ()) ? BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzgxw(this, null), 3, null) : BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzgys(this, null), 3, null);
                this.zzo = jobLaunch$default2;
                list.add(jobLaunch$default2);
            }
            this.zzw.zzb(Boolean.FALSE);
        } else {
            zzdbpVar.zzj(zzgxh.zza);
        }
        jobLaunch$default = null;
        this.zzp = jobLaunch$default;
        List list2 = this.zzs;
        list2.add(jobLaunch$default);
        if (!zzgzzVar.isPhoneSwitching()) {
        }
        this.zzo = jobLaunch$default2;
        list2.add(jobLaunch$default2);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        this.zzn.zzj(zzgxi.zza);
        String strZza = zzahh.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zzf.zzb(strZza, this);
        for (Job job : this.zzs) {
            if (job != null && job.isActive()) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    public final String toString() {
        boolean z = this.zzz;
        Object objZza = this.zzu.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 33 + String.valueOf(objZza).length() + 1);
        sb.append("ExitSetupStep(available=");
        sb.append(z);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    public final Job zza() {
        return this.zzr;
    }

    public final void zzb(Job job) {
        this.zzr = job;
    }
}
