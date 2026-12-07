package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.Context;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.VisibleForTesting;
import com.google.android.clockwork.api.common.settings.LocationApi;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.consent.ConsentInfo;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.settings.SettingsModel;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.oplus.aiunit.vision.nkm;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public abstract class zzhnz extends TermsOfServiceSetupStep {
    protected StepCompletionProvider zza;
    private final Context zzb;
    private final zzgzz zzc;
    private final zzfyj zzd;
    private final zzflr zze;
    private final zzcwp zzf;
    private final zzfld zzg;
    private final zzfkk zzh;
    private final zzbuo zzi;
    private final zzdsw zzj;
    private final CoroutineDispatcher zzk;
    private final ConnectionClient zzl;
    private final StyleConfiguration zzm;
    private final zzbib zzn;
    private final zzgnx zzo;
    private final Object zzp;
    private ComponentActivity zzq;
    private Boolean zzr;
    private final zzbpg zzs;
    private final ValueStream zzt;
    private final zzdrl zzu;

    public zzhnz(Context appContext, zzgzz setupStateInternal, zzfyj rowLe, zzflr loggingConsentApi, zzcwp consentManager, zzfld cloudSyncManager, zzfkk wifiSyncManager, zzbuo auditRecording, zzdsw invisibleActivityProvider, CoroutineDispatcher mainDispatcher, ConnectionClient connectionClient, StyleConfiguration styleConfiguration, zzbib capabilityManager, zzgnx setupLogger, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        Intrinsics.checkNotNullParameter(loggingConsentApi, "loggingConsentApi");
        Intrinsics.checkNotNullParameter(consentManager, "consentManager");
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(wifiSyncManager, "wifiSyncManager");
        Intrinsics.checkNotNullParameter(auditRecording, "auditRecording");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = appContext;
        this.zzc = setupStateInternal;
        this.zzd = rowLe;
        this.zze = loggingConsentApi;
        this.zzf = consentManager;
        this.zzg = cloudSyncManager;
        this.zzh = wifiSyncManager;
        this.zzi = auditRecording;
        this.zzj = invisibleActivityProvider;
        this.zzk = mainDispatcher;
        this.zzl = connectionClient;
        this.zzm = styleConfiguration;
        this.zzn = capabilityManager;
        this.zzo = setupLogger;
        this.zzu = featureFlags;
        this.zzp = new Object();
        zzbpg zzbpgVar = new zzbpg(TermsOfServiceSetupStep.Status.NotStarted.INSTANCE);
        this.zzs = zzbpgVar;
        this.zzt = zzbpgVar.zzc();
    }

    public static /* synthetic */ void zzr(ComponentActivity componentActivity, zzhnz zzhnzVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        componentActivity.finish();
        final boolean z = activityResult.getResultCode() == -1;
        zzhoa.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhnb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 40);
                sb.append("TOS activity reports consents accepted: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        if (z) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzhnzVar.zzk), null, null, new zzhny(zzhnzVar, null), 3, null);
            return;
        }
        zzhnzVar.zzg(TermsOfServiceSetupStep.Status.InProgress.INSTANCE, "declineGms()");
        zzhoa.zza.zzg(zzhng.zza);
        zzhnzVar.zzf(TermsOfServiceSetupStep.Status.Declined.INSTANCE);
        zzhnzVar.zzu();
        zzhnzVar.zzc().abortSetup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzt(Continuation continuation) {
        zzhns zzhnsVar;
        Object objCreateFailure;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof zzhns) {
            zzhnsVar = (zzhns) continuation;
            int i = zzhnsVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhnsVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhnsVar = new zzhns(this, continuation);
            }
        }
        Object obj = zzhnsVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhnsVar.zzc;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            nkm<ConnectionConfiguration[]> configs = this.zzl.getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            zzhnsVar.zzd = booleanRef2;
            zzhnsVar.zzc = 1;
            Object objZzc = zzbiy.zzc(configs, zzhnsVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
            objCreateFailure = objZzc;
            booleanRef = booleanRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = zzhnsVar.zzd;
            ResultKt.throwOnFailure(obj);
            objCreateFailure = ((Result) obj).getZza();
        }
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        if (Result.m4803isSuccessimpl(objCreateFailure)) {
            ConnectionConfiguration[] connectionConfigurationArr = (ConnectionConfiguration[]) objCreateFailure;
            int length = connectionConfigurationArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = false;
                    break;
                }
                ConnectionConfiguration connectionConfiguration = connectionConfigurationArr[i3];
                Intrinsics.checkNotNull(connectionConfiguration);
                if (zzcpv.zza(connectionConfiguration)) {
                    break;
                }
                i3++;
            }
            booleanRef.element = z;
        }
        return Boxing.boxBoolean(booleanRef.element);
    }

    private final void zzu() {
        zzhoa.zza.zzi(zzhnk.zza);
        ComponentActivity componentActivity = this.zzq;
        if (componentActivity != null) {
            componentActivity.finish();
        }
        this.zzq = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzv(Continuation continuation) {
        zzhnr zzhnrVar;
        Object objZza;
        if (continuation instanceof zzhnr) {
            zzhnrVar = (zzhnr) continuation;
            int i = zzhnrVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhnrVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhnrVar = new zzhnr(this, continuation);
            }
        }
        Object obj = zzhnrVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhnrVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbib zzbibVar = this.zzn;
            String strZza = zzanj.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            zzhnrVar.zzc = 1;
            objZza = zzbibVar.zza(strZza, zzhnrVar);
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
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            zzhoa.zza.zzf((Exception) objM4798errorOrNullimpl, zzhmz.zza);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzw(final zzhnz zzhnzVar, StyleConfiguration styleConfiguration, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        zzhnzVar.zzq = activity;
        try {
            registry.zza("GMS_TOS_KEY", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzhnc
                @Override // androidx.activity.result.ActivityResultCallback
                public final /* synthetic */ void onActivityResult(Object obj) {
                    zzhnz.zzr(activity, zzhnzVar, (ActivityResult) obj);
                }
            }).launch(zzcwx.zzb(zzhnzVar.zzd.zza(), styleConfiguration, zzhnzVar.zzc, zzhnzVar.zzu));
        } catch (ActivityNotFoundException e) {
            zzhoa.zza.zzd(e, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhna
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return "Unable to launch TOS page! ".concat(String.valueOf(e.getMessage()));
                }
            });
            zzhnzVar.zzo.zze(zzhnzVar, zzbpm.zzac, false);
            zzhnzVar.zzf(TermsOfServiceSetupStep.Status.Failed.INSTANCE);
            zzhnzVar.zzu();
            zzhnzVar.zzc().abortSetup();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public void accept(List<? extends TermsOfServiceSetupStep.ExplicitTerm> acceptedTerms) {
        Intrinsics.checkNotNullParameter(acceptedTerms, "acceptedTerms");
        throw new NotImplementedError("TOS accept is a legacy API");
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        zzu();
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public void decline() {
        throw new NotImplementedError("TOS decline is a legacy API");
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public final void finish() {
        zzhoa.zza.zzg(zzhnh.zza);
        synchronized (this.zzp) {
            try {
                TermsOfServiceSetupStep.Status status = (TermsOfServiceSetupStep.Status) this.zzs.zza();
                if (!(status instanceof TermsOfServiceSetupStep.Status.TermsAccepted) && !Intrinsics.areEqual(status, TermsOfServiceSetupStep.Status.Accepted.INSTANCE)) {
                    this.zzo.zze(this, zzbpm.zzy, true);
                    StringBuilder sb = new StringBuilder(String.valueOf(status).length() + 53);
                    sb.append("finish() called before TOS accepted. Current status: ");
                    sb.append(status);
                    throw new IllegalStateException(sb.toString());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        zzu();
        zzc().finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public final ValueStream<TermsOfServiceSetupStep.Status> getStatus() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public List<TermsOfServiceSetupStep.TermInfo> getTermsOfService() {
        throw new NotImplementedError("TOS getTermsOfService is a legacy API");
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public final boolean navigateBack() {
        final boolean z;
        zzhoa.zza.zzg(zzhni.zza);
        zzu();
        synchronized (this.zzp) {
            try {
                z = false;
                if (!Intrinsics.areEqual(this.zzs.zza(), TermsOfServiceSetupStep.Status.InProgress.INSTANCE) && zzc().navigateBack()) {
                    z = true;
                }
                zzhoa.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhnj
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        boolean z2 = z;
                        StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 16);
                        sb.append("navigateBack(): ");
                        sb.append(z2);
                        return sb.toString();
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzhoa.zza.zzi(zzhnn.zza);
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "<set-?>");
        this.zza = stepCompletionProvider;
        zzf(TermsOfServiceSetupStep.Status.Initializing.INSTANCE);
        this.zzc.zzI(true);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzhnt(this, stepCompletionProvider, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep
    public final void showTerms() {
        final StyleConfiguration styleConfiguration;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzk), null, null, new zzhnv(this, null), 3, null);
        synchronized (this.zzp) {
            TermsOfServiceSetupStep.Status.InProgress inProgress = TermsOfServiceSetupStep.Status.InProgress.INSTANCE;
            zzh(inProgress, "showTerms()");
            zzf(inProgress);
            Unit unit = Unit.INSTANCE;
            styleConfiguration = this.zzm;
        }
        this.zzj.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzhmy
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzhnz.zzw(this.zza, styleConfiguration, componentActivity, zzeVar);
            }
        });
    }

    public final Boolean zza() {
        return this.zzr;
    }

    public final void zzb(Boolean bool) {
        this.zzr = bool;
    }

    public final StepCompletionProvider zzc() {
        StepCompletionProvider stepCompletionProvider = this.zza;
        if (stepCompletionProvider != null) {
            return stepCompletionProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
        return null;
    }

    public final zzbpg zzd() {
        return this.zzs;
    }

    @VisibleForTesting
    public final void zze(ConsentInfo consentInfo) {
        SettingsModel settingsModel;
        WatchSettingsModel watchSettingsModel;
        Intrinsics.checkNotNullParameter(consentInfo, "consentInfo");
        zzg(TermsOfServiceSetupStep.Status.InProgress.INSTANCE, "acceptGms()");
        zzgzz zzgzzVar = this.zzc;
        zzgzzVar.zzg(consentInfo.getLocationAccepted());
        final TermsOfServiceSetupStep.Status.TermsAccepted termsAccepted = new TermsOfServiceSetupStep.Status.TermsAccepted(consentInfo.getCloudSyncAccepted(), consentInfo.getLoggingAccepted(), consentInfo.getLocationAccepted());
        zzhoa.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhne
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                TermsOfServiceSetupStep.Status.TermsAccepted termsAccepted2 = termsAccepted;
                new StringBuilder(termsAccepted2.toString().length() + 27);
                termsAccepted2.toString();
                return "Terms of service accepted: ".concat(termsAccepted2.toString());
            }
        });
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        completableJobJob$default.invokeOnCompletion(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhnf
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                zzhoa.zza.zzg(zzhnd.zza);
                this.zza.zzf(termsAccepted);
                return Unit.INSTANCE;
            }
        });
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(this.zzk.plus(completableJobJob$default));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhno(this, null), 3, null);
        if (!this.zzd.zza() && (zzgzzVar.isPhoneSwitching() || !this.zzh.zza())) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new zzhnq(this, null), 3, null);
        }
        zzhxk zzhxkVarZzd = zzgzzVar.zzd();
        boolean zZzf = zzgzzVar.zzf();
        int i = zzcwx.zza;
        if (zzhxkVarZzd != null && (settingsModel = zzhxkVarZzd.getSettingsModel()) != null && (watchSettingsModel = settingsModel.getWatchSettingsModel()) != null) {
            WatchSpecificSetting SETTING_NETWORK_LOCATION_OPT_IN = LocationApi.zza;
            Intrinsics.checkNotNullExpressionValue(SETTING_NETWORK_LOCATION_OPT_IN, "SETTING_NETWORK_LOCATION_OPT_IN");
            watchSettingsModel.set(SETTING_NETWORK_LOCATION_OPT_IN, Boolean.valueOf(zZzf));
        }
        completableJobJob$default.complete();
    }

    @VisibleForTesting
    public final void zzf(TermsOfServiceSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        synchronized (this.zzp) {
            this.zzs.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void zzg(TermsOfServiceSetupStep.Status status, final String name) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(name, "name");
        synchronized (this.zzp) {
            TermsOfServiceSetupStep.Status status2 = (TermsOfServiceSetupStep.Status) this.zzs.zza();
            if (!Intrinsics.areEqual(status2, status)) {
                this.zzo.zze(this, zzbpm.zzx, true);
                StringBuilder sb = new StringBuilder(name.length() + 21 + String.valueOf(status2).length() + 12 + String.valueOf(status).length() + 1);
                sb.append(name);
                sb.append(" called when step is ");
                sb.append(status2);
                sb.append(" instead of ");
                sb.append(status);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
            Unit unit = Unit.INSTANCE;
        }
        zzhoa.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhnl
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return name;
            }
        });
    }

    public final void zzh(TermsOfServiceSetupStep.Status status, final String name) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(name, "name");
        synchronized (this.zzp) {
            if (Intrinsics.areEqual(this.zzs.zza(), status)) {
                this.zzo.zze(this, zzbpm.zzx, true);
                StringBuilder sb = new StringBuilder(name.length() + 21 + String.valueOf(status).length() + 1);
                sb.append(name);
                sb.append(" called when step is ");
                sb.append(status);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
            Unit unit = Unit.INSTANCE;
        }
        zzhoa.zza.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhnm
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return name;
            }
        });
    }
}
