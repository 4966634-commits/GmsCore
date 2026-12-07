package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.enterprise.EnterpriseApi;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzgqa extends zzhla {
    private final zzgzz zza;
    private final EnterpriseApi zzb;
    private final CoroutineDispatcher zzc;
    private final zzgnx zzd;
    private final com.google.android.libraries.wear.companion.accounts.internal.zzc zze;
    private StepCompletionProvider zzf;
    private final Object zzg;

    @GuardedBy("statusLock")
    private final zzbpg zzh;
    private final ValueStream zzi;

    public zzgqa(zzgzz setupState, EnterpriseApi enterpriseApi, CoroutineDispatcher mainDispatcher, zzgnx setupLogger, com.google.android.libraries.wear.companion.accounts.internal.zzc accountsTransferController) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(enterpriseApi, "enterpriseApi");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(accountsTransferController, "accountsTransferController");
        this.zza = setupState;
        this.zzb = enterpriseApi;
        this.zzc = mainDispatcher;
        this.zzd = setupLogger;
        this.zze = accountsTransferController;
        this.zzg = new Object();
        zzbpg zzbpgVar = new zzbpg(GoogleAccountsSetupStep.Status.NotStarted.INSTANCE);
        this.zzh = zzbpgVar;
        this.zzi = zzbpgVar.zzc();
    }

    public static final /* synthetic */ void zzg(zzgqa zzgqaVar, GoogleAccountsSetupStep.Status status) {
        synchronized (zzgqaVar.zzg) {
            zzgqaVar.zzh.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void zzh() {
        synchronized (this.zzg) {
            if (Intrinsics.areEqual(this.zzh.zza(), GoogleAccountsSetupStep.Status.InProgress.INSTANCE)) {
                throw new IllegalStateException("Accounts transfer in progress");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(com.google.android.libraries.wear.companion.enterprise.zzb zzbVar, Continuation continuation) {
        zzgpw zzgpwVar;
        if (continuation instanceof zzgpw) {
            zzgpwVar = (zzgpw) continuation;
            int i = zzgpwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgpwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgpwVar = new zzgpw(this, continuation);
            }
        }
        Object objAwait = zzgpwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgpwVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SingleValueStream<EnterpriseApi.SendEnrollmentIntentResult> singleValueStreamSendEnrollmentInfo = this.zzb.sendEnrollmentInfo(zzbVar.toString());
            zzgpwVar.zzc = 1;
            objAwait = singleValueStreamSendEnrollmentInfo.await(zzgpwVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        if (!((EnterpriseApi.SendEnrollmentIntentResult) objAwait).equals(EnterpriseApi.SendEnrollmentIntentResult.SUCCESS)) {
            this.zzd.zzd(zzgvh.zzc);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final void abortTransfer() {
        this.zzd.zzd(zzgvh.zzg);
        this.zze.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final void finish() {
        zzh();
        StepCompletionProvider stepCompletionProvider = this.zzf;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final ValueStream<GoogleAccountsSetupStep.Status> getStatus() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzgzz zzgzzVar = this.zza;
        return (zzgzzVar.zzL() || zzgzzVar.isPhoneSwitching()) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final boolean navigateBack() {
        boolean z;
        this.zzd.zzd(zzgvh.zzh);
        synchronized (this.zzg) {
            try {
                z = false;
                if (!(this.zzh.zza() instanceof GoogleAccountsSetupStep.Status.InProgress)) {
                    StepCompletionProvider stepCompletionProvider = this.zzf;
                    if (stepCompletionProvider == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                        stepCompletionProvider = null;
                    }
                    if (stepCompletionProvider.navigateBack()) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzf = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final void skip() {
        if (com.google.android.libraries.wear.companion.setup.model.zzb.zza(this.zza.getConnectionUserType())) {
            throw new IllegalStateException("Can not skip accounts transfer for setup flow for Supervised Child");
        }
        zzh();
        this.zzd.zzc(this, zzbpo.zzb, zzbpp.zzc);
        StepCompletionProvider stepCompletionProvider = this.zzf;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        GoogleAccountsSetupStep.Status status;
        synchronized (this.zzg) {
            status = (GoogleAccountsSetupStep.Status) this.zzh.zza();
        }
        boolean zIsAvailable = isAvailable();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 43 + String.valueOf(status).length() + 1);
        sb.append("GoogleAccountsSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(status);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final void transferGoogleAccount(Account account) {
        Intrinsics.checkNotNullParameter(account, "account");
        zza(new zzhkz(account, null, null, false, 14, null));
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final void transferGoogleAccounts() {
        zza(new zzhkz(null, null, null, false, 15, null));
    }

    public final void zza(zzhkz params) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Account accountZzb = params.zzb();
        if ((accountZzb != null) != (params.zzc() != null)) {
            Account accountZzb2 = params.zzb();
            String strZzc = params.zzc();
            numValueOf = strZzc != null ? Integer.valueOf(strZzc.length()) : null;
            StringBuilder sb = new StringBuilder(String.valueOf(accountZzb2).length() + 93 + String.valueOf(numValueOf).length());
            sb.append("Both parent account and child ID must be present or absent together, parent: ");
            sb.append(accountZzb2);
            sb.append(", child id len: ");
            sb.append(numValueOf);
            throw new IllegalStateException(sb.toString());
        }
        if (params.zza() == null || accountZzb == null) {
            synchronized (this.zzg) {
                zzbpg zzbpgVar = this.zzh;
                Object objZza = zzbpgVar.zza();
                GoogleAccountsSetupStep.Status.InProgress inProgress = GoogleAccountsSetupStep.Status.InProgress.INSTANCE;
                if (Intrinsics.areEqual(objZza, inProgress)) {
                    throw new IllegalStateException("Accounts transfer in progress");
                }
                zzbpgVar.zzb(inProgress);
                Unit unit = Unit.INSTANCE;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzgpz(this, params, null), 3, null);
            return;
        }
        Account accountZza = params.zza();
        Account accountZzb3 = params.zzb();
        String strZzc2 = params.zzc();
        numValueOf = strZzc2 != null ? Integer.valueOf(strZzc2.length()) : null;
        StringBuilder sb2 = new StringBuilder(String.valueOf(accountZza).length() + 78 + String.valueOf(accountZzb3).length() + 16 + String.valueOf(numValueOf).length());
        sb2.append("Either normal account or child account can be transferred, account: ");
        sb2.append(accountZza);
        sb2.append(", parent: ");
        sb2.append(accountZzb3);
        sb2.append(", child id len: ");
        sb2.append(numValueOf);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep
    public final void transferGoogleAccount(Account parent, String childId) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(childId, "childId");
        zza(new zzhkz(null, parent, childId, false, 9, null));
    }
}
