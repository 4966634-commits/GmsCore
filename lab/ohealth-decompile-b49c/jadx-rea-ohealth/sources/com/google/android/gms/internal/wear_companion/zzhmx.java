package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.accounts.GetAccountsError;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.google.android.libraries.wear.companion.accounts.internal.BareAccount;
import com.google.android.libraries.wear.companion.lockscreen.LockScreenType;
import com.google.android.libraries.wear.companion.settings.lockscreen.LockScreenModel;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.resumablesetup.ResumptionInitStep;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.oplus.aiunit.vision.nkm;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhmx extends ResumptionInitStep {
    public static final zzhlj zza = new zzhlj(null);
    private static final zzdbp zzl = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[ResumptionInitStep]");
    private static final long zzm;
    private static final long zzn;
    private static final long zzo;
    private static final Lazy zzp;
    private final zzgzz zzb;
    private final CoroutineDispatcher zzc;
    private final zzhxi zzd;
    private final zzfop zze;
    private final zzgfy zzf;
    private final zzgnx zzg;
    private final com.google.android.libraries.wear.companion.experience.zzk zzh;
    private Job zzi;
    private Job zzj;
    private zzhxk zzk;
    private final zzdrl zzq;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        zzm = DurationKt.toDuration(20, durationUnit);
        zzn = DurationKt.toDuration(10, durationUnit);
        zzo = DurationKt.toDuration(10, durationUnit);
        zzp = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) zzhlt.zza);
    }

    public zzhmx(zzgzz setupStateInternal, CoroutineDispatcher mainDispatcher, zzhxi watchApiInternal, zzdrl featureFlags, zzfop payController, zzgfy setupChannelController, zzgnx setupLogger, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal) {
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(watchApiInternal, "watchApiInternal");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(payController, "payController");
        Intrinsics.checkNotNullParameter(setupChannelController, "setupChannelController");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        this.zzb = setupStateInternal;
        this.zzc = mainDispatcher;
        this.zzd = watchApiInternal;
        this.zzq = featureFlags;
        this.zze = payController;
        this.zzf = setupChannelController;
        this.zzg = setupLogger;
        this.zzh = experienceApiInternal;
    }

    public static final /* synthetic */ void zza(zzhmx zzhmxVar) {
        zzgzz zzgzzVar = zzhmxVar.zzb;
        zzbzc zzbzcVarZzao = zzgzzVar.zzao();
        zzbyb zzbybVarZza = zzbzcVarZzao != null ? zzbzcVarZzao.zza() : null;
        if (zzbybVarZza == null) {
            throw new IllegalStateException("No BT address for resumed OOBE");
        }
        zzhxk zzhxkVarZzd = zzhmxVar.zzd.zzd(zzbybVarZza.zza(), true);
        if (zzhxkVarZzd != null) {
            zzhmxVar.zzk = zzhxkVarZzd;
            zzgzzVar.zze(zzhxkVarZzd);
        } else {
            new StringBuilder(zzbybVarZza.toString().length() + 28);
            zzbybVarZza.toString();
            throw new IllegalStateException("No watch found for address: ".concat(zzbybVarZza.toString()));
        }
    }

    public static final /* synthetic */ void zzb(zzhmx zzhmxVar) {
        zzgfy zzgfyVar = zzhmxVar.zzf;
        zzgfyVar.zzr();
        zzgfyVar.zzh();
        zzhxk zzhxkVar = zzhmxVar.zzk;
        zzhxk zzhxkVar2 = null;
        if (zzhxkVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVar = null;
        }
        String peerId = zzhxkVar.getPeerId();
        zzhxk zzhxkVar3 = zzhmxVar.zzk;
        if (zzhxkVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
        } else {
            zzhxkVar2 = zzhxkVar3;
        }
        zzgfyVar.zzg(peerId, zzhxkVar2.getMacAddress().get(), (zzgfz) zzp.getValue());
    }

    public static final /* synthetic */ void zzf(zzhmx zzhmxVar) {
        final long jZzad = zzhmxVar.zzb.zzad();
        if (jZzad <= 0) {
            zzl.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhly
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhlj zzhljVar = zzhmx.zza;
                    long j = jZzad;
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 40);
                    sb.append("Unexpected original session start time: ");
                    sb.append(j);
                    return sb.toString();
                }
            });
        }
        zzhmxVar.zzg.zzg(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhlx
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zzixx updateDimensions = (zzixx) obj;
                zzhlj zzhljVar = zzhmx.zza;
                Intrinsics.checkNotNullParameter(updateDimensions, "$this$updateDimensions");
                updateDimensions.zzj(zziya.zzd);
                updateDimensions.zzi(jZzad);
                Intrinsics.checkNotNullExpressionValue(updateDimensions, "setOriginalSessionStartTimeMs(...)");
                return updateDimensions;
            }
        });
    }

    public static final /* synthetic */ void zzg(zzhmx zzhmxVar) {
        zzgzz zzgzzVar = zzhmxVar.zzb;
        if (zzgzzVar.zzZ() <= 0) {
            zzl.zzg(zzhlz.zza);
            return;
        }
        Job job = zzhmxVar.zzj;
        if (job != null) {
            Boolean boolValueOf = Boolean.valueOf(job.isActive());
            new StringBuilder(boolValueOf.toString().length() + 56);
            throw new IllegalStateException("Restore status listening job already exists, is active: ".concat(boolValueOf.toString()));
        }
        zzhxk zzhxkVar = zzhmxVar.zzk;
        if (zzhxkVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("watch");
            zzhxkVar = null;
        }
        zzbux zzbuxVarZzc = zzhxkVar.zzc();
        zzbuxVarZzc.zze(zzgzzVar.zzZ());
        zzhmxVar.zzj = FlowKt.launchIn(FlowKt.onEach(zzbuxVarZzc.zzf(), new zzhmm(zzhmxVar, null)), CoroutineScopeKt.CoroutineScope(zzhmxVar.zzc));
    }

    public static /* synthetic */ Unit zzp(StepCompletionProvider stepCompletionProvider, Throwable th) {
        if (th != null) {
            zzl.zzd(th, zzhls.zza);
            return Unit.INSTANCE;
        }
        zzl.zzg(zzhlr.zza);
        stepCompletionProvider.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzq(Continuation continuation) {
        zzhmn zzhmnVar;
        if (continuation instanceof zzhmn) {
            zzhmnVar = (zzhmn) continuation;
            int i = zzhmnVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhmnVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhmnVar = new zzhmn(this, continuation);
            }
        }
        Object objAwait = zzhmnVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhmnVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SingleValueStream singleValueStreamZza = this.zzh.zza();
            zzhmnVar.zzc = 1;
            objAwait = singleValueStreamZza.await(zzhmnVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        Object value = ((Result) objAwait).getValue();
        if (Result.m4896isSuccessimpl(value)) {
            zzl.zzg(zzhlv.zza);
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(value);
        if (thM4892exceptionOrNullimpl != null) {
            zzl.zzf(thM4892exceptionOrNullimpl, zzhlw.zza);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzr() {
        Job job = this.zzj;
        if (job != null && job.isActive()) {
            zzl.zzg(zzhma.zza);
        }
        Job job2 = this.zzj;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzs(Continuation continuation) {
        zzhmg zzhmgVar;
        if (continuation instanceof zzhmg) {
            zzhmgVar = (zzhmg) continuation;
            int i = zzhmgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhmgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhmgVar = new zzhmg(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzhmgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhmgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            long j = zzn;
            zzhmh zzhmhVar = new zzhmh(this, null);
            zzhmgVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzhmhVar, zzhmgVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        ConnectionState connectionState = (ConnectionState) objM6363withTimeoutOrNullKLykuaI;
        if (connectionState != null && connectionState.getZza()) {
            return Unit.INSTANCE;
        }
        new StringBuilder(String.valueOf(connectionState).length() + 59);
        Objects.toString(connectionState);
        throw new IllegalStateException("Watch must be connected to resume setup, connected status: ".concat(String.valueOf(connectionState)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(Continuation continuation) {
        zzhme zzhmeVar;
        if (continuation instanceof zzhme) {
            zzhmeVar = (zzhme) continuation;
            int i = zzhmeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhmeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhmeVar = new zzhme(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzhmeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhmeVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            long j = zzo;
            zzhmf zzhmfVar = new zzhmf(this, null);
            zzhmeVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzhmfVar, zzhmeVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        if (Intrinsics.areEqual((Boolean) objM6363withTimeoutOrNullKLykuaI, Boxing.boxBoolean(true))) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Watch cannot resume setup");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzu(Continuation continuation) {
        Object objZzaf = this.zzb.zzaf(continuation);
        return objZzaf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzaf : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(Continuation continuation) {
        zzhmi zzhmiVar;
        if (continuation instanceof zzhmi) {
            zzhmiVar = (zzhmi) continuation;
            int i = zzhmiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhmiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhmiVar = new zzhmi(this, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzhmiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhmiVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            long j = zzm;
            zzhmj zzhmjVar = new zzhmj(this, null);
            zzhmiVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzhmjVar, zzhmiVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        com.google.android.libraries.wear.common.result.Result result = (com.google.android.libraries.wear.common.result.Result) objM6363withTimeoutOrNullKLykuaI;
        if (result == null) {
            zzl.zze(zzhmb.zza);
            return Unit.INSTANCE;
        }
        Object zza2 = result.getZza();
        if (com.google.android.libraries.wear.common.result.Result.m4803isSuccessimpl(zza2)) {
            final List list = (List) zza2;
            zzl.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhmc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhlj zzhljVar = zzhmx.zza;
                    int size = list.size();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 38);
                    sb.append("Init accounts success, accounts size: ");
                    sb.append(size);
                    return sb.toString();
                }
            });
            zzgzz zzgzzVar = this.zzb;
            List<GoogleAccount> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (GoogleAccount googleAccount : list2) {
                arrayList.add(new BareAccount(new Account(googleAccount.getEmail(), googleAccount.getType())));
            }
            zzgzzVar.zzm(arrayList);
            zzgzzVar.zzM(!list.isEmpty());
        }
        Object objM4798errorOrNullimpl = com.google.android.libraries.wear.common.result.Result.m4798errorOrNullimpl(zza2);
        if (objM4798errorOrNullimpl != null) {
            final GetAccountsError getAccountsError = (GetAccountsError) objM4798errorOrNullimpl;
            zzl.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhll
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzhlj zzhljVar = zzhmx.zza;
                    GetAccountsError getAccountsError2 = getAccountsError;
                    new StringBuilder(getAccountsError2.toString().length() + 22);
                    getAccountsError2.toString();
                    return "Init accounts failed: ".concat(getAccountsError2.toString());
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r7 != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(Continuation continuation) {
        zzhmp zzhmpVar;
        LockScreenModel lockScreenModel;
        if (continuation instanceof zzhmp) {
            zzhmpVar = (zzhmp) continuation;
            int i = zzhmpVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhmpVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzhmpVar = new zzhmp(this, continuation);
            }
        }
        Object objAwait = zzhmpVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhmpVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            zzhxk zzhxkVar = this.zzk;
            if (zzhxkVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watch");
                zzhxkVar = null;
            }
            lockScreenModel = zzhxkVar.getSettingsModel().getLockScreenModel();
            SingleValueStream<Boolean> singleValueStreamIsLockScreenConfigurationSupported = lockScreenModel.isLockScreenConfigurationSupported();
            zzhmpVar.zza = lockScreenModel;
            zzhmpVar.zzd = 1;
            objAwait = singleValueStreamIsLockScreenConfigurationSupported.await(zzhmpVar);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
            Object zza2 = ((com.google.android.libraries.wear.common.result.Result) objAwait).getZza();
            if (com.google.android.libraries.wear.common.result.Result.m4803isSuccessimpl(zza2)) {
                this.zzb.zzQ(((LockScreenType) zza2) != LockScreenType.NONE);
                zzl.zzg(zzhln.zza);
            }
            Object objM4798errorOrNullimpl = com.google.android.libraries.wear.common.result.Result.m4798errorOrNullimpl(zza2);
            if (objM4798errorOrNullimpl != null) {
                zzl.zze(zzhlo.zza);
            }
            return Unit.INSTANCE;
        }
        lockScreenModel = (LockScreenModel) zzhmpVar.zza;
        ResultKt.throwOnFailure(objAwait);
        if (!((Boolean) objAwait).booleanValue()) {
            zzl.zze(zzhlm.zza);
            this.zzb.zzQ(true);
            return Unit.INSTANCE;
        }
        Flow<com.google.android.libraries.wear.common.result.Result<LockScreenType, Unit>> flow = lockScreenModel.getCurrentlyActiveLockScreen().toFlow();
        zzhmpVar.zza = null;
        zzhmpVar.zzd = 2;
        objAwait = FlowKt.first(flow, zzhmpVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzx(Continuation continuation) {
        zzhmo zzhmoVar;
        Object objZzc;
        if (continuation instanceof zzhmo) {
            zzhmoVar = (zzhmo) continuation;
            int i = zzhmoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhmoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhmoVar = new zzhmo(this, continuation);
            }
        }
        Object obj = zzhmoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhmoVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzfop zzfopVar = this.zze;
            zzhxk zzhxkVar = this.zzk;
            if (zzhxkVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("watch");
                zzhxkVar = null;
            }
            nkm nkmVarZzb = zzfopVar.zzb(zzhxkVar.getPeerId(), zzhaa.zza(this.zzb));
            zzhmoVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarZzb, zzhmoVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((com.google.android.libraries.wear.common.result.Result) obj).getZza();
        }
        if (com.google.android.libraries.wear.common.result.Result.m4803isSuccessimpl(objZzc)) {
            zzl.zzg(zzhlp.zza);
        }
        Object objM4798errorOrNullimpl = com.google.android.libraries.wear.common.result.Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl != null) {
            zzl.zzf((Exception) objM4798errorOrNullimpl, zzhlq.zza);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        zzr();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return zzgps.zzb(this.zzq, this.zzb);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(final StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        if (!this.zzb.zzA()) {
            throw new IllegalStateException("Step misplaced for non-resumed flow");
        }
        if (this.zzi != null) {
            zzl.zze(zzhlu.zza);
            return;
        }
        zzl.zzg(zzhmd.zza);
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzi = completableJobJob$default;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.plus(completableJobJob$default).plus(new zzhmq(CoroutineExceptionHandler.INSTANCE, stepCompletionProvider))), null, null, new zzhmv(this, null), 3, null).invokeOnCompletion(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhlk
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzhmx.zzp(stepCompletionProvider, (Throwable) obj);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        Job job = this.zzi;
        if (job != null) {
            JobKt__JobKt.cancel$default(job, "Step stopped", null, 2, null);
        }
        this.zzi = null;
    }
}
