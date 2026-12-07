package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.WorkManager;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzgvg extends CompanionDeviceManagerDiscoverySetupStep {
    public static final /* synthetic */ int zza = 0;
    private static final zzgum zzb = new zzgum(null);
    private static final zzdbp zzr = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[CdmDiscoverySetupStep]");
    private final Context zzc;
    private final CdmAssociationManager zzd;
    private final BluetoothAdapter zze;
    private final zzgzz zzf;
    private final zzgnx zzg;
    private final zzcpx zzh;
    private final PackageManager zzi;
    private final CoroutineDispatcher zzj;
    private final zzbnv zzk;
    private final WorkManager zzl;
    private final CoroutineScope zzm;
    private boolean zzn;
    private StepCompletionProvider zzo;
    private final zzbpg zzp;
    private final ValueStream zzq;
    private final zzdrl zzs;

    public zzgvg(Context context, CdmAssociationManager cdmAssociationManager, BluetoothAdapter bluetoothAdapter, zzgzz setupStateInternal, zzgnx setupLogger, zzcpx connectionManager, PackageManager packageManager, CoroutineDispatcher ioCoroutineDispatcher, zzbnv appUpdatePauser, zzdrl featureFlags, WorkManager workManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cdmAssociationManager, "cdmAssociationManager");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(appUpdatePauser, "appUpdatePauser");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        this.zzc = context;
        this.zzd = cdmAssociationManager;
        this.zze = bluetoothAdapter;
        this.zzf = setupStateInternal;
        this.zzg = setupLogger;
        this.zzh = connectionManager;
        this.zzi = packageManager;
        this.zzj = ioCoroutineDispatcher;
        this.zzk = appUpdatePauser;
        this.zzs = featureFlags;
        this.zzl = workManager;
        this.zzm = CoroutineScopeKt.CoroutineScope(ioCoroutineDispatcher);
        zzbpg zzbpgVar = new zzbpg(CompanionDeviceManagerDiscoverySetupStep.Status.NotStarted.INSTANCE);
        this.zzp = zzbpgVar;
        this.zzq = zzbpgVar.zzc();
    }

    public static final /* synthetic */ Object zzd(zzgvg zzgvgVar, Continuation continuation) {
        return zzcpw.zza(zzgvgVar.zzi, 231200000L) ? zzgvgVar.zzh.zzg(continuation) : Boxing.boxBoolean(false);
    }

    public static final /* synthetic */ void zze(zzgvg zzgvgVar, com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze zzeVar) {
        int i = zzgvc.zzb[zzeVar.ordinal()];
        if (i == 1) {
            zzgvgVar.zzg.zzg(zzguz.zza);
        } else if (i == 2) {
            zzr.zzi(zzgva.zza);
            zzgnx zzgnxVar = zzgvgVar.zzg;
            zzgnxVar.zzg(zzguo.zza);
            zzgnxVar.zzd(zzcol.zzi);
        } else if (i == 3) {
            zzr.zzi(zzgup.zza);
            zzgnx zzgnxVar2 = zzgvgVar.zzg;
            zzgnxVar2.zzg(zzguq.zza);
            zzgnxVar2.zzd(zzcol.zzj);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            zzr.zzi(zzgur.zza);
            zzgnx zzgnxVar3 = zzgvgVar.zzg;
            zzgnxVar3.zzg(zzgus.zza);
            zzgnxVar3.zzd(zzcol.zzk);
        }
        zzgvgVar.zzg.zzd(zzcol.zzb);
    }

    public static final /* synthetic */ CompanionDeviceManagerDiscoverySetupStep.Error zzh(zzgvg zzgvgVar, com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza zzaVar) {
        int i = zzgvc.zza[zzaVar.zza().ordinal()];
        if (i == 1) {
            zzr.zze(zzguu.zza);
            zzgvgVar.zzg.zze(zzgvgVar, zzbpm.zzh, false);
            return CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_CDM_ASSOCIATE_FAILED;
        }
        if (i == 2) {
            zzr.zze(zzguv.zza);
            zzgvgVar.zzg.zze(zzgvgVar, zzbpm.zzi, false);
            return CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_CDM_ASSOCIATE_USER_DENIED;
        }
        if (i == 3) {
            zzr.zzg(zzguw.zza);
            zzgvgVar.zzg.zze(zzgvgVar, zzbpm.zzj, false);
            return CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_CDM_NOT_AVAILABLE;
        }
        if (i == 4) {
            zzr.zzg(zzgux.zza);
            zzgvgVar.zzg.zze(zzgvgVar, zzbpm.zzk, false);
            return CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_CDM_ASSOCIATE_CANCELED;
        }
        if (i == 5) {
            zzr.zzg(zzguy.zza);
            zzgvgVar.zzg.zze(zzgvgVar, zzbpm.zzo, false);
            return CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_CDM_DISCOVERY_TIMEOUT;
        }
        final String str = "CDM association succeeded but using wrong data class.";
        zzr.zzc(new Function0(str) { // from class: com.google.android.gms.internal.wear_companion.zzgut
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i2 = zzgvg.zza;
                return "CDM association succeeded but using wrong data class.";
            }
        });
        zzgvgVar.zzg.zze(zzgvgVar, zzbpm.zzl, false);
        throw new RuntimeException("CDM association succeeded but using wrong data class.");
    }

    private final void zzj(final DiscoveryFilter discoveryFilter) {
        zzdbp zzdbpVar = zzr;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgvb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgvg.zza;
                Object obj = discoveryFilter;
                if (obj == null) {
                    obj = "no filter";
                }
                new StringBuilder(obj.toString().length() + 28);
                obj.toString();
                return "Starting discovery. Filter: ".concat(obj.toString());
            }
        });
        zzbpg zzbpgVar = this.zzp;
        if (zzbpgVar.zza() instanceof CompanionDeviceManagerDiscoverySetupStep.Status.InProgress) {
            throw new IllegalStateException("CDM association already in progress");
        }
        if (this.zze.isEnabled()) {
            zzbpgVar.zzb(CompanionDeviceManagerDiscoverySetupStep.Status.InProgress.INSTANCE);
            BuildersKt__Builders_commonKt.launch$default(this.zzm, null, null, new zzgvf(this, discoveryFilter, null), 3, null);
        } else {
            zzdbpVar.zze(zzgun.zza);
            zzbpgVar.zzb(new CompanionDeviceManagerDiscoverySetupStep.Status.Failed(CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_BLUETOOTH_ADAPTER_OFF));
            this.zzg.zze(this, zzbpm.zzg, false);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep
    public final void finish() {
        if (!(this.zzp.zza() instanceof CompanionDeviceManagerDiscoverySetupStep.Status.Success)) {
            throw new IllegalStateException("CDM association not in success state yet, cannot be finished");
        }
        this.zzn = true;
        StepCompletionProvider stepCompletionProvider = this.zzo;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep
    public final ValueStream<CompanionDeviceManagerDiscoverySetupStep.Status> getStatus() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return !this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep
    public final boolean navigateBack() {
        if (this.zzp.zza() instanceof CompanionDeviceManagerDiscoverySetupStep.Status.Success) {
            return false;
        }
        StepCompletionProvider stepCompletionProvider = this.zzo;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzo = stepCompletionProvider;
        this.zzp.zzb(CompanionDeviceManagerDiscoverySetupStep.Status.NotStarted.INSTANCE);
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep
    public final void startDiscovery() {
        zzj(null);
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzp;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 60 + String.valueOf(objZza).length() + 1);
        sb.append("CompanionDeviceManagerDiscoverySetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep
    public final void startDiscovery(DiscoveryFilter discoveryFilter) {
        Intrinsics.checkNotNullParameter(discoveryFilter, "discoveryFilter");
        zzj(discoveryFilter);
    }
}
