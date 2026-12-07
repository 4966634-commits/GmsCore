package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzhep extends DayZeroOtaSetupStep {
    public static final /* synthetic */ int zza = 0;
    private static final zzhdm zzb = new zzhdm(null);
    private static final long zzs;
    private static final long zzt;
    private static final zzdbp zzu;
    private final zzbla zzc;
    private final zzbkz zzd;
    private final CoroutineDispatcher zze;
    private final zzgzz zzf;
    private final zzgnx zzg;
    private final zzgja zzh;
    private StepCompletionProvider zzi;
    private String zzj;
    private zzhxk zzk;
    private final CompletableJob zzl;
    private final zzbpg zzm;
    private final ValueStream zzn;
    private final AtomicBoolean zzo;
    private StreamDisposable zzp;
    private Job zzq;
    private final Lazy zzr;
    private final zzdrl zzv;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzs = DurationKt.toDuration(60, DurationUnit.SECONDS);
        zzt = DurationKt.toDuration(1, DurationUnit.MINUTES);
        zzu = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[DayZeroOtaSetupStep]");
    }

    public zzhep(zzbla messageClientSender, zzbkz messageClientReceiver, CoroutineDispatcher mainDispatcher, zzgzz setupState, zzgnx setupLogger, zzgja exitSetupManager, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(exitSetupManager, "exitSetupManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzc = messageClientSender;
        this.zzd = messageClientReceiver;
        this.zze = mainDispatcher;
        this.zzf = setupState;
        this.zzg = setupLogger;
        this.zzh = exitSetupManager;
        this.zzv = featureFlags;
        this.zzl = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        zzbpg zzbpgVar = new zzbpg(DayZeroOtaSetupStep.Status.NotStarted.INSTANCE);
        this.zzm = zzbpgVar;
        this.zzn = zzbpgVar.zzc();
        this.zzo = new AtomicBoolean(false);
        this.zzr = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhdx
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzhep.zzl(this.zza);
            }
        });
    }

    public static final /* synthetic */ void zze(zzhep zzhepVar, byte[] bArr) {
        Object updateInProgress;
        try {
            final zzamo zzamoVarZzb = zzamo.zzb(bArr);
            Intrinsics.checkNotNullExpressionValue(zzamoVarZzb, "parseFrom(...)");
            zzu.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhdr
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzhep.zza;
                    int iZze = zzamoVarZzb.zza().zze();
                    String strZza = zzamg.zza(iZze);
                    if (iZze == 0) {
                        throw null;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 40);
                    sb.append("Got initial status response from watch ");
                    sb.append(strZza);
                    sb.append(" ");
                    return sb.toString();
                }
            });
            zzbpg zzbpgVar = zzhepVar.zzm;
            int iZze = zzamoVarZzb.zza().zze();
            int[] iArr = zzhdy.zza;
            int i = iZze - 1;
            zzhxk zzhxkVar = null;
            try {
                if (iZze == 0) {
                    throw null;
                }
                switch (iArr[i]) {
                    case 1:
                    case 2:
                        updateInProgress = DayZeroOtaSetupStep.Status.NoUpdateAvailable.INSTANCE;
                        zzbpgVar.zzb(updateInProgress);
                        return;
                    case 3:
                        zzhxk zzhxkVar2 = zzhepVar.zzk;
                        if (zzhxkVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watch");
                        } else {
                            zzhxkVar = zzhxkVar2;
                        }
                        if (zzhxkVar.zzb().zze()) {
                            String strZza = zzamoVarZzb.zza().zza().zza();
                            Intrinsics.checkNotNullExpressionValue(strZza, "getTargetBuildNumber(...)");
                            updateInProgress = new DayZeroOtaSetupStep.Status.UpdateInProgress(strZza);
                        } else {
                            updateInProgress = DayZeroOtaSetupStep.Status.ConnectToWifi.INSTANCE;
                        }
                        zzbpgVar.zzb(updateInProgress);
                        return;
                    case 4:
                        zzhxk zzhxkVar3 = zzhepVar.zzk;
                        if (zzhxkVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watch");
                        } else {
                            zzhxkVar = zzhxkVar3;
                        }
                        updateInProgress = zzhxkVar.zzb().zze() ? DayZeroOtaSetupStep.Status.WaitingInstall.INSTANCE : DayZeroOtaSetupStep.Status.ConnectToWifi.INSTANCE;
                        zzbpgVar.zzb(updateInProgress);
                        return;
                    case 5:
                        zzhxk zzhxkVar4 = zzhepVar.zzk;
                        if (zzhxkVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("watch");
                        } else {
                            zzhxkVar = zzhxkVar4;
                        }
                        updateInProgress = zzhxkVar.zzb().zze() ? DayZeroOtaSetupStep.Status.WaitingReboot.INSTANCE : DayZeroOtaSetupStep.Status.ConnectToWifi.INSTANCE;
                        zzbpgVar.zzb(updateInProgress);
                        return;
                    case 6:
                        updateInProgress = DayZeroOtaSetupStep.Status.Success.INSTANCE;
                        zzbpgVar.zzb(updateInProgress);
                        return;
                    case 7:
                        if (zzamoVarZzb.zza().zzb().zza()) {
                            zzhepVar.zzg.zze(zzhepVar, zzbpm.zzV, true);
                            updateInProgress = new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNRECOVERABLE);
                        } else {
                            zzhepVar.zzg.zze(zzhepVar, zzbpm.zzU, true);
                            updateInProgress = new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.RECOVERABLE);
                        }
                        zzbpgVar.zzb(updateInProgress);
                        return;
                    default:
                        zzhepVar.zzg.zze(zzhepVar, zzbpm.zzx, false);
                        updateInProgress = new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNKNOWN);
                        zzbpgVar.zzb(updateInProgress);
                        return;
                }
            } catch (zzjkj e) {
                e = e;
                zzu.zzd(e, zzhdq.zza);
                zzhepVar.zzm.zzb(new DayZeroOtaSetupStep.Status.Failed(DayZeroOtaSetupStep.Error.UNKNOWN));
            }
        } catch (zzjkj e2) {
            e = e2;
        }
    }

    public static /* synthetic */ zzhef zzl(final zzhep zzhepVar) {
        String str = zzhepVar.zzj;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        return new zzhef(str, zzhepVar, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhdu
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhep.zzn(this.zza, (DayZeroOtaSetupStep.Status) obj);
            }
        }, zzhepVar.zze);
    }

    public static /* synthetic */ Unit zzm(final zzhep zzhepVar, Ref.BooleanRef booleanRef, ConnectionState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getZza()) {
            zzu.zze(zzhdv.zza);
            zzhepVar.zzq = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzhepVar.zze), null, null, new zzhen(zzhepVar, null), 3, null);
            booleanRef.element = true;
        } else if (booleanRef.element && it.getZza()) {
            zzu.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhdw
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhep.zzo(this.zza);
                }
            });
            Job job = zzhepVar.zzq;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            if (zzhepVar.zzo.get()) {
                zzhepVar.zzq();
            } else {
                zzhepVar.requestUpdate();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzn(zzhep zzhepVar, final DayZeroOtaSetupStep.Status resultState) {
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        zzu.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhdt
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzhep.zza;
                DayZeroOtaSetupStep.Status status = resultState;
                StringBuilder sb = new StringBuilder(String.valueOf(status).length() + 34);
                sb.append("Received status result ");
                sb.append(status);
                sb.append(" from watch");
                return sb.toString();
            }
        });
        zzhepVar.zzm.zzb(resultState);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String zzo(zzhep zzhepVar) {
        boolean z = zzhepVar.zzo.get();
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 55);
        sb.append("watch has reconnected during OTA, re-requesting status ");
        sb.append(z);
        return sb.toString();
    }

    private final zzhef zzp() {
        return (zzhef) this.zzr.getValue();
    }

    private final void zzq() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), this.zzl, null, new zzhel(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(Continuation continuation) {
        zzheo zzheoVar;
        if (continuation instanceof zzheo) {
            zzheoVar = (zzheo) continuation;
            int i = zzheoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzheoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzheoVar = new zzheo(this, continuation);
            }
        }
        Object obj = zzheoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzheoVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzu.zzg(zzhds.zza);
            zzgja zzgjaVar = this.zzh;
            zzheoVar.zzc = 1;
            if (zzgjaVar.zzc(zzheoVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zzbkz zzbkzVar = this.zzd;
        String strZza = zzalt.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzc(strZza, zzp(), null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzs() {
        Job job;
        Job.DefaultImpls.cancel$default((Job) this.zzl, (CancellationException) null, 1, (Object) null);
        String strZza = zzalt.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        this.zzd.zzd(strZza, zzp(), null);
        Job job2 = this.zzq;
        if (job2 != null && job2.isActive() && (job = this.zzq) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        StreamDisposable streamDisposable = this.zzp;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void finish() {
        zzbpg zzbpgVar = this.zzm;
        Object objZza = zzbpgVar.zza();
        DayZeroOtaSetupStep.Status.Success success = DayZeroOtaSetupStep.Status.Success.INSTANCE;
        if (!Intrinsics.areEqual(objZza, success)) {
            if (zzbpgVar.zza() instanceof DayZeroOtaSetupStep.Status.Failed) {
                Object objZza2 = zzbpgVar.zza();
                Intrinsics.checkNotNull(objZza2, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep.Status.Failed");
                if (((DayZeroOtaSetupStep.Status.Failed) objZza2).getError() == DayZeroOtaSetupStep.Error.UNRECOVERABLE) {
                    if (!(zzbpgVar.zza() instanceof DayZeroOtaSetupStep.Status.NoUpdateAvailable)) {
                        throw new IllegalStateException("OTA install is still in progress");
                    }
                }
            }
        }
        StepCompletionProvider stepCompletionProvider = this.zzi;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
        zzs();
        if (Intrinsics.areEqual(zzbpgVar.zza(), success)) {
            this.zzf.zzS(true);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep
    public final DayZeroOtaSetupStep.WifiConnectionManager getConnectionManager() {
        return new zzhdz(this);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep
    public final ValueStream<DayZeroOtaSetupStep.Status> getStatus() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzgzz zzgzzVar = this.zzf;
        return !zzgzzVar.zzA() && zzgzzVar.zzX().contains(zzakr.DAY0_OTA);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzu.zzg(zzhdn.zza);
        this.zzi = stepCompletionProvider;
        zzhxk zzhxkVarZzaq = this.zzf.zzaq();
        this.zzk = zzhxkVarZzaq;
        zzhxk zzhxkVar = null;
        if (zzhxkVarZzaq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVarZzaq = null;
        }
        this.zzj = zzhxkVarZzaq.getPeerId();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        zzhxk zzhxkVar2 = this.zzk;
        if (zzhxkVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
        } else {
            zzhxkVar = zzhxkVar2;
        }
        this.zzp = zzhxkVar.isConnected().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhdo
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhep.zzm(this.zza, booleanRef, (ConnectionState) obj);
            }
        });
        zzq();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep
    public final void requestUpdate() {
        if (this.zzo.getAndSet(true)) {
            zzu.zze(zzhdp.zza);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), this.zzl, null, new zzheg(this, null), 2, null);
        }
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzm;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 39 + String.valueOf(objZza).length() + 1);
        sb.append("DayZeroOtaSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
