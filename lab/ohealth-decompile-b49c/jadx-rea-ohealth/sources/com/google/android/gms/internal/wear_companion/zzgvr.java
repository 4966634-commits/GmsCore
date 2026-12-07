package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.pm.PackageManager;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes3.dex */
public final class zzgvr extends WatchDiscoverySetupStep {
    public static final zzgvi zza = new zzgvi(null);
    private final zzgvw zzb;
    private final BluetoothAdapter zzc;
    private final zzgzz zzd;
    private final zzgnx zze;
    private final zzcpx zzf;
    private final PackageManager zzg;
    private StepCompletionProvider zzh;
    private final zzbpg zzi;
    private final ValueStream zzj;

    public zzgvr(zzgvw discoveryScanner, BluetoothAdapter bluetoothAdapter, zzgzz setupStateInternal, zzgnx setupLogger, zzcpx connectionManager, PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(discoveryScanner, "discoveryScanner");
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.zzb = discoveryScanner;
        this.zzc = bluetoothAdapter;
        this.zzd = setupStateInternal;
        this.zze = setupLogger;
        this.zzf = connectionManager;
        this.zzg = packageManager;
        zzbpg zzbpgVar = new zzbpg(WatchDiscoverySetupStep.Status.NotStarted.INSTANCE);
        this.zzi = zzbpgVar;
        this.zzj = zzbpgVar.zzc();
    }

    private final void zzc(DiscoveryFilter discoveryFilter) throws Exception {
        zzbpg zzbpgVar = this.zzi;
        if (zzbpgVar.zza() instanceof WatchDiscoverySetupStep.Status.Scanning) {
            zzgvs.zza.zze(zzgvj.zza);
            return;
        }
        zzbpgVar.zzb(new WatchDiscoverySetupStep.Status.Scanning(CollectionsKt.emptyList()));
        try {
            this.zzb.zza(discoveryFilter).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgvk
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    return zzgvr.zze(this.zza, (zzgvv) obj);
                }
            });
        } catch (RuntimeException e) {
            zzgvs.zza.zzd(e, zzgvp.zza);
            zzd(zzbpm.zzt, e);
        }
    }

    private final void zzd(zzbpn zzbpnVar, Exception exc) throws Exception {
        this.zze.zze(this, zzbpnVar, false);
        throw exc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zze(zzgvr zzgvrVar, zzgvv scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (scanResult instanceof zzgvu) {
            zzgvrVar.zzi.zzb(new WatchDiscoverySetupStep.Status.Scanning(CollectionsKt.toList(((zzgvu) scanResult).zza())));
        } else {
            if (!(scanResult instanceof zzgvt)) {
                throw new NoWhenBranchMatchedException();
            }
            final WatchDiscoverySetupStep.Error errorZza = ((zzgvt) scanResult).zza();
            zzgvs.zza.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgvl
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    WatchDiscoverySetupStep.Error error = errorZza;
                    new StringBuilder(String.valueOf(error).length() + 43);
                    Objects.toString(error);
                    return "Error occurred while scanning for devices: ".concat(String.valueOf(error));
                }
            });
            zzgvrVar.zzb.zzb();
            zzgvrVar.zzi.zzb(new WatchDiscoverySetupStep.Status.Failed(errorZza));
            zzgvrVar.zze.zze(zzgvrVar, zzbpm.zzr, false);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep
    public final ValueStream<WatchDiscoverySetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep
    public final boolean navigateBack() {
        if (this.zzi.zza() instanceof WatchDiscoverySetupStep.Status.Scanning) {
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

    @Override // com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep
    public final void selectDevice(final WatchDiscoverySetupStep.DiscoveredDevice discoveredDevice) throws Exception {
        Intrinsics.checkNotNullParameter(discoveredDevice, "discoveredDevice");
        this.zzb.zzb();
        this.zzi.zzb(WatchDiscoverySetupStep.Status.NotStarted.INSTANCE);
        zzgvs.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgvm
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                WatchDiscoverySetupStep.DiscoveredDevice discoveredDevice2 = discoveredDevice;
                String name = discoveredDevice2.getName();
                String address = discoveredDevice2.getAddress();
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 39 + String.valueOf(address).length());
                sb.append("Selected device with name ");
                sb.append(name);
                sb.append(" and address ");
                sb.append(address);
                return sb.toString();
            }
        });
        try {
            zzgzz zzgzzVar = this.zzd;
            BluetoothDevice remoteDevice = this.zzc.getRemoteDevice(discoveredDevice.getAddress());
            Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
            zzgzzVar.zzap(zzbzd.zza(remoteDevice));
        } catch (IllegalArgumentException e) {
            zzgvs.zza.zzd(e, zzgvn.zza);
            zzd(zzbpm.zzu, e);
        }
        boolean z = false;
        StepCompletionProvider stepCompletionProvider = null;
        if (zzcpw.zza(this.zzg, 231200000L) && ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new zzgvq(this, null), 1, null)).booleanValue()) {
            z = true;
        }
        if (discoveredDevice.getWatchPreviousPairingStatus() instanceof com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzh) {
            if (z) {
                this.zzd.zza(true);
                zzgnx zzgnxVar = this.zze;
                zzgnxVar.zzg(zzgvo.zza);
                zzgnxVar.zzd(zzcol.zza);
            } else {
                this.zzi.zzb(new WatchDiscoverySetupStep.Status.Failed(WatchDiscoverySetupStep.Error.ERROR_PHONE_SWITCHING_UNSUPPORTED));
            }
        }
        this.zzd.zzaj(discoveredDevice.getDeviceSetupExperience());
        StepCompletionProvider stepCompletionProvider2 = this.zzh;
        if (stepCompletionProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
        } else {
            stepCompletionProvider = stepCompletionProvider2;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep
    public final void startDiscovery() throws Exception {
        zzc(null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep
    public final void stopDiscovery() {
        this.zzb.zzb();
        this.zzi.zzb(WatchDiscoverySetupStep.Status.NotStarted.INSTANCE);
    }

    public final String toString() {
        Object objZza = this.zzi.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(objZza).length() + 48);
        sb.append("WatchDiscoverySetupStep(available=true, status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep
    public final void startDiscovery(DiscoveryFilter discoveryFilter) throws Exception {
        Intrinsics.checkNotNullParameter(discoveryFilter, "discoveryFilter");
        zzc(discoveryFilter);
    }
}
