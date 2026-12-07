package com.google.android.gms.internal.wear_companion;

import android.content.IntentSender;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzgto extends CdmPermissionSyncConsentStep {
    private final zzgzz zza;
    private final zzcte zzb;
    private final zzdsw zzc;
    private final zzbib zzd;
    private final CoroutineDispatcher zze;
    private final CdmPermissionSyncApi zzf;

    @GuardedBy("statusStream")
    private final zzbpg zzg;

    @GuardedBy("statusStream")
    private StepCompletionProvider zzh;
    private final CompletableJob zzi;
    private final Lazy zzj;
    private final ValueStream zzk;
    private final zzdrl zzl;

    public zzgto(CdmConfiguration cdmConfiguration, zzgzz setupState, zzcte cdmPermissionSyncer, zzdsw invisibleActivityProvider, zzbib capabilityManager, CoroutineDispatcher mainDispatcher, zzdrl featureFlags) {
        ValueStream valueStreamZzc;
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(cdmPermissionSyncer, "cdmPermissionSyncer");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = setupState;
        this.zzb = cdmPermissionSyncer;
        this.zzc = invisibleActivityProvider;
        this.zzd = capabilityManager;
        this.zze = mainDispatcher;
        this.zzl = featureFlags;
        this.zzf = cdmConfiguration.getZza();
        zzbpg zzbpgVar = new zzbpg(CdmPermissionSyncConsentStep.ConsentStatus.INITIALIZING);
        this.zzg = zzbpgVar;
        this.zzi = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzj = LazyKt.lazy(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgtd
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgto.zzh(this.zza);
            }
        });
        synchronized (zzbpgVar) {
            valueStreamZzc = zzbpgVar.zzc();
        }
        this.zzk = valueStreamZzc;
    }

    private final CdmPermissionSyncApi.CdmAssociationInfo zzf() {
        return (CdmPermissionSyncApi.CdmAssociationInfo) this.zzj.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(IntentSender intentSender, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.zzc.zza(new zzgth(intentSender, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CdmPermissionSyncApi.CdmAssociationInfo zzh(zzgto zzgtoVar) {
        List<CdmPermissionSyncApi.CdmAssociationInfo> associatedDeviceInfo;
        Optional<String> macAddress;
        zzhxk zzhxkVarZzd = zzgtoVar.zza.zzd();
        Object next = null;
        String strOrNull = (zzhxkVarZzd == null || (macAddress = zzhxkVarZzd.getMacAddress()) == null) ? null : macAddress.orNull();
        CdmPermissionSyncApi cdmPermissionSyncApi = zzgtoVar.zzf;
        if (cdmPermissionSyncApi == null || (associatedDeviceInfo = cdmPermissionSyncApi.getAssociatedDeviceInfo()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : associatedDeviceInfo) {
            if (StringsKt.equals(String.valueOf(((CdmPermissionSyncApi.CdmAssociationInfo) obj).getAddress()), strOrNull, true)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int id = ((CdmPermissionSyncApi.CdmAssociationInfo) next).getId();
                while (true) {
                    Object next2 = it.next();
                    int id2 = ((CdmPermissionSyncApi.CdmAssociationInfo) next2).getId();
                    int i = id < id2 ? id2 : id;
                    if (id < id2) {
                        next = next2;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    id = i;
                }
            }
        }
        return (CdmPermissionSyncApi.CdmAssociationInfo) next;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep
    public final void finish() {
        CdmPermissionSyncConsentStep.ConsentStatus consentStatus;
        zzbpg zzbpgVar = this.zzg;
        synchronized (zzbpgVar) {
            consentStatus = (CdmPermissionSyncConsentStep.ConsentStatus) zzbpgVar.zza();
        }
        if (consentStatus == CdmPermissionSyncConsentStep.ConsentStatus.SKIP) {
            throw new IllegalStateException("skip() must be called when status is ConsentStatus.SKIP");
        }
        CdmPermissionSyncApi.CdmAssociationInfo cdmAssociationInfoZzf = zzf();
        if (cdmAssociationInfoZzf == null) {
            throw new IllegalStateException("AssociationInfo is null");
        }
        this.zza.zzaq().getPeerId();
        zzbpg zzbpgVar2 = this.zzg;
        synchronized (zzbpgVar2) {
            try {
                final CdmPermissionSyncConsentStep.ConsentStatus consentStatus2 = (CdmPermissionSyncConsentStep.ConsentStatus) zzbpgVar2.zza();
                if (consentStatus2 != null) {
                    int i = zzgte.zza[consentStatus2.ordinal()];
                    StepCompletionProvider stepCompletionProvider = null;
                    if (i == 1) {
                        this.zzb.zza(cdmAssociationInfoZzf.getId());
                        StepCompletionProvider stepCompletionProvider2 = this.zzh;
                        if (stepCompletionProvider2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                        } else {
                            stepCompletionProvider = stepCompletionProvider2;
                        }
                        stepCompletionProvider.finish();
                    } else if (i == 2) {
                        StepCompletionProvider stepCompletionProvider3 = this.zzh;
                        if (stepCompletionProvider3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                        } else {
                            stepCompletionProvider = stepCompletionProvider3;
                        }
                        stepCompletionProvider.finish();
                    }
                    Unit unit = Unit.INSTANCE;
                }
                zzgtp.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgtc
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        CdmPermissionSyncConsentStep.ConsentStatus consentStatus3 = consentStatus2;
                        new StringBuilder(String.valueOf(consentStatus3).length() + 39);
                        Objects.toString(consentStatus3);
                        return "Can't finish the step, current status: ".concat(String.valueOf(consentStatus3));
                    }
                });
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep
    public final ValueStream<CdmPermissionSyncConsentStep.ConsentStatus> getStatus() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzgzz zzgzzVar = this.zza;
        final boolean z = false;
        if (com.google.android.libraries.wear.companion.setup.model.zzb.zza(zzgzzVar.getConnectionUserType())) {
            zzgtp.zza.zzg(zzgsw.zza);
            return false;
        }
        CdmPermissionSyncApi cdmPermissionSyncApi = this.zzf;
        if (cdmPermissionSyncApi != null && cdmPermissionSyncApi.isApiAvailable() && zzf() != null && !zzgzzVar.isPhoneSwitching() && !zzbuz.zza((zzbuv) zzgzzVar.zzaq().zzc().zzf().getValue())) {
            z = true;
        }
        zzgtp.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgsx
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                boolean z2 = z;
                StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 43);
                sb.append("CdmPermissionSyncConsentStep is available: ");
                sb.append(z2);
                return sb.toString();
            }
        });
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzgtp.zza.zzi(zzgsy.zza);
        synchronized (this.zzg) {
            this.zzh = stepCompletionProvider;
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.plus(this.zzi)), null, null, new zzgtk(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep
    public final void requestUserConsent() {
        CdmPermissionSyncApi.CdmAssociationInfo cdmAssociationInfoZzf = zzf();
        if (cdmAssociationInfoZzf == null) {
            throw new IllegalStateException("AssociationInfo is null");
        }
        zzbpg zzbpgVar = this.zzg;
        synchronized (zzbpgVar) {
            CdmPermissionSyncConsentStep.ConsentStatus consentStatus = (CdmPermissionSyncConsentStep.ConsentStatus) zzbpgVar.zza();
            if (consentStatus != CdmPermissionSyncConsentStep.ConsentStatus.INITIALIZED) {
                StringBuilder sb = new StringBuilder(String.valueOf(consentStatus).length() + 19);
                sb.append("Not a valid state: ");
                sb.append(consentStatus);
                throw new IllegalStateException(sb.toString());
            }
            zzbpgVar.zzb(CdmPermissionSyncConsentStep.ConsentStatus.IN_PROGRESS);
            Unit unit = Unit.INSTANCE;
        }
        try {
            CdmPermissionSyncApi cdmPermissionSyncApi = this.zzf;
            IntentSender intentSenderBuildPermissionTransferUserConsentIntent = cdmPermissionSyncApi != null ? cdmPermissionSyncApi.buildPermissionTransferUserConsentIntent(cdmAssociationInfoZzf.getId()) : null;
            if (intentSenderBuildPermissionTransferUserConsentIntent != null) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.plus(this.zzi)), null, null, new zzgtn(this, intentSenderBuildPermissionTransferUserConsentIntent, null), 3, null);
                return;
            }
            zzgtp.zza.zzg(zzgtb.zza);
            zzbpg zzbpgVar2 = this.zzg;
            synchronized (zzbpgVar2) {
                zzbpgVar2.zzb(CdmPermissionSyncConsentStep.ConsentStatus.APPROVED);
            }
        } catch (Exception e) {
            zzgtp.zza.zzd(e, zzgta.zza);
            zzbpg zzbpgVar3 = this.zzg;
            synchronized (zzbpgVar3) {
                zzbpgVar3.zzb(CdmPermissionSyncConsentStep.ConsentStatus.SKIP);
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep
    public final void skip() {
        zzgtp.zza.zzg(zzgsz.zza);
        StepCompletionProvider stepCompletionProvider = null;
        JobKt__JobKt.cancel$default(this.zzi, "Skipping the CdmPermissionSyncConsent step", null, 2, null);
        synchronized (this.zzg) {
            try {
                StepCompletionProvider stepCompletionProvider2 = this.zzh;
                if (stepCompletionProvider2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                } else {
                    stepCompletionProvider = stepCompletionProvider2;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
