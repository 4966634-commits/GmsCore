package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgul extends CompanionDeviceManagerSetupStep {
    public static final /* synthetic */ int zza = 0;
    private static final zzgty zzb = new zzgty(null);
    private static final zzdbp zzk = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[CdmSetupStep]");
    private final Context zzc;
    private final CdmAssociationManager zzd;
    private final zzgzz zze;
    private final zzgnx zzf;
    private boolean zzg;
    private StepCompletionProvider zzh;
    private final zzbpg zzi;
    private final ValueStream zzj;

    public zzgul(Context context, CdmAssociationManager cdmAssociationManager, zzgzz setupStateInternal, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cdmAssociationManager, "cdmAssociationManager");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zzc = context;
        this.zzd = cdmAssociationManager;
        this.zze = setupStateInternal;
        this.zzf = setupLogger;
        zzbpg zzbpgVar = new zzbpg(CompanionDeviceManagerSetupStep.Status.NotStarted.INSTANCE);
        this.zzi = zzbpgVar;
        this.zzj = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zza(zzgul zzgulVar, com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd status) {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (zzguk.zza[status.ordinal()]) {
            case 1:
                zzdbp zzdbpVar = zzk;
                zzdbpVar.zzg(zzguc.zza);
                Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zzb(zzgulVar.zzc, true));
                if (objM4798errorOrNullimpl != null) {
                    zzdbpVar.zzf((Exception) objM4798errorOrNullimpl, zzgui.zza);
                }
                zzgulVar.zzi.zzb(CompanionDeviceManagerSetupStep.Status.Success.INSTANCE);
                break;
            case 2:
                zzk.zze(zzgud.zza);
                zzgulVar.zzf.zze(zzgulVar, zzbpm.zzi, false);
                zzgulVar.zzi.zzb(new CompanionDeviceManagerSetupStep.Status.Failed(CompanionDeviceManagerSetupStep.Error.ERROR_CDM_ASSOCIATE_USER_DENIED));
                break;
            case 3:
                zzk.zze(zzgue.zza);
                zzgulVar.zzf.zze(zzgulVar, zzbpm.zzh, false);
                zzgulVar.zzi.zzb(new CompanionDeviceManagerSetupStep.Status.Failed(CompanionDeviceManagerSetupStep.Error.ERROR_CDM_ASSOCIATE_FAILED));
                break;
            case 4:
                zzk.zzg(zzguf.zza);
                zzgulVar.zzf.zze(zzgulVar, zzbpm.zzn, false);
                zzgulVar.zzi.zzb(CompanionDeviceManagerSetupStep.Status.Success.INSTANCE);
                break;
            case 5:
                zzk.zzg(zzgug.zza);
                zzgulVar.zzf.zze(zzgulVar, zzbpm.zzk, false);
                zzgulVar.zzi.zzb(new CompanionDeviceManagerSetupStep.Status.Failed(CompanionDeviceManagerSetupStep.Error.ERROR_CDM_ASSOCIATE_FAILED));
                break;
            case 6:
                zzk.zzg(zzguh.zza);
                zzgulVar.zzf.zze(zzgulVar, zzbpm.zzo, false);
                zzgulVar.zzi.zzb(new CompanionDeviceManagerSetupStep.Status.Failed(CompanionDeviceManagerSetupStep.Error.ERROR_CDM_ASSOCIATE_FAILED));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep
    public final void finish() {
        if (!(this.zzi.zza() instanceof CompanionDeviceManagerSetupStep.Status.Success)) {
            this.zzf.zze(this, zzbpm.zzx, true);
            throw new IllegalStateException("CDM association not in success state yet, cannot be finished");
        }
        this.zzg = true;
        StepCompletionProvider stepCompletionProvider = this.zzh;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep
    public final ValueStream<CompanionDeviceManagerSetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return !this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep
    public final boolean navigateBack() {
        zzbpg zzbpgVar = this.zzi;
        if ((zzbpgVar.zza() instanceof CompanionDeviceManagerSetupStep.Status.InProgress) || (zzbpgVar.zza() instanceof CompanionDeviceManagerSetupStep.Status.Success)) {
            return false;
        }
        StepCompletionProvider stepCompletionProvider = this.zzh;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzh = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep
    public final void skip() {
        if (this.zzi.zza() instanceof CompanionDeviceManagerSetupStep.Status.InProgress) {
            this.zzf.zze(this, zzbpm.zzF, true);
            throw new IllegalStateException("CDM association already in progress");
        }
        zzk.zzg(zzgua.zza);
        this.zzf.zzc(this, zzbpo.zzb, zzbpp.zzc);
        StepCompletionProvider stepCompletionProvider = this.zzh;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep
    public final void startAssociation() {
        zzbpg zzbpgVar = this.zzi;
        if (zzbpgVar.zza() instanceof CompanionDeviceManagerSetupStep.Status.InProgress) {
            this.zzf.zze(this, zzbpm.zzF, true);
            throw new IllegalStateException("CDM association already in progress");
        }
        zzbpgVar.zzb(CompanionDeviceManagerSetupStep.Status.InProgress.INSTANCE);
        zzk.zzg(zzgtz.zza);
        try {
            CdmAssociationManager cdmAssociationManager = this.zzd;
            zzgzz zzgzzVar = this.zze;
            zzbzc zzbzcVarZzao = zzgzzVar.zzao();
            Intrinsics.checkNotNull(zzbzcVarZzao);
            cdmAssociationManager.zza(zzbzcVarZzao.zza().zza(), zzgzzVar.zzF(), zzgzzVar.getConnectionUserType().getZzb()).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgub
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzgul.zza(this.zza, (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd) obj);
                }
            });
        } catch (RuntimeException e) {
            this.zzf.zze(this, zzbpm.zzm, true);
            zzk.zzd(e, zzguj.zza);
            throw e;
        }
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzi;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 51 + String.valueOf(objZza).length() + 1);
        sb.append("CompanionDeviceManagerSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
