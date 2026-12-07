package com.google.android.gms.internal.wear_companion;

import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep;
import com.google.android.libraries.wear.companion.wificonnection.WifiAddingState;
import com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel;
import com.google.android.libraries.wear.companion.wificonnection.WifiNetworkInfo;
import com.google.android.libraries.wear.companion.wificonnection.WifiScanningState;
import com.google.android.libraries.wear.companion.wificonnection.WifiSyncingState;
import com.google.android.libraries.wear.companion.wificonnection.common.ConnectedWifiSyncingState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzhrp extends WifiConnectionSetupStep {
    public ValueStream zza;
    public ValueStream zzb;
    private final zzgzz zzc;
    private final zzgnx zzd;
    private final Object zze;

    @GuardedBy("stepStateChangeLock")
    private StepCompletionProvider zzf;
    private WifiConnectionModel zzg;
    private final CoroutineScope zzh;
    private final zzbpg zzi;
    private final ValueStream zzj;
    private StreamDisposable zzk;
    private final zzbpg zzl;
    private final ValueStream zzm;

    @GuardedBy("stepStateChangeLock")
    private boolean zzn;

    public zzhrp(zzgzz setupState, zzgnx setupLogger, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzc = setupState;
        this.zzd = setupLogger;
        this.zze = new Object();
        this.zzh = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(WifiConnectionSetupStep.Status.DISCONNECTED);
        this.zzi = zzbpgVar;
        this.zzj = zzbpgVar.zzc();
        zzbpg zzbpgVar2 = new zzbpg(null);
        this.zzl = zzbpgVar2;
        this.zzm = zzbpgVar2.zzc();
        this.zzn = true;
    }

    public static /* synthetic */ Unit zzc(zzhrp zzhrpVar, WifiAddingState wifiAddingState) {
        Intrinsics.checkNotNullParameter(wifiAddingState, "wifiAddingState");
        if (wifiAddingState instanceof WifiAddingState.Added) {
            zzhrpVar.zzi.zzb(WifiConnectionSetupStep.Status.CONNECTED);
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final void addWifiNetwork(WifiNetworkInfo networkInfo, String str) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        synchronized (this.zze) {
            try {
                if (!this.zzn) {
                    this.zzd.zze(this, zzbpm.zzQ, true);
                    throw new IllegalStateException("Wifi Connection step already skipped or finished");
                }
                StreamDisposable streamDisposable = this.zzk;
                if (streamDisposable != null) {
                    streamDisposable.dispose();
                }
                WifiConnectionModel wifiConnectionModel = this.zzg;
                if (wifiConnectionModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wifiConnectionModel");
                    wifiConnectionModel = null;
                }
                wifiConnectionModel.addWifiNetwork(networkInfo, str);
                this.zzk = getWifiAddingState().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhrl
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        return zzhrp.zzc(this.zza, (WifiAddingState) obj);
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final void finish() {
        synchronized (this.zze) {
            try {
                this.zzn = false;
                if (this.zzi.zza() != WifiConnectionSetupStep.Status.CONNECTED) {
                    this.zzd.zze(this, zzbpm.zzf, true);
                    throw new IllegalStateException("Add network in progress, cannot be finished yet");
                }
                zzhrq.zza.zzg(zzhrk.zza);
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final ValueStream<ConnectedWifiSyncingState> getConnectedWifiSyncingState() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final ValueStream<WifiConnectionSetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final ValueStream<WifiAddingState> getWifiAddingState() {
        ValueStream<WifiAddingState> valueStream = this.zzb;
        if (valueStream != null) {
            return valueStream;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wifiAddingState");
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final ValueStream<WifiScanningState> getWifiScanningState() {
        ValueStream<WifiScanningState> valueStream = this.zza;
        if (valueStream != null) {
            return valueStream;
        }
        Intrinsics.throwUninitializedPropertyAccessException("wifiScanningState");
        return null;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        if (this.zzi.zza() == WifiConnectionSetupStep.Status.CONNECTED) {
            return false;
        }
        zzgzz zzgzzVar = this.zzc;
        return (zzgzzVar.isPhoneSwitching() || zzgzzVar.zzC().getValue() == ConnectedWifiSyncingState.SUCCESS) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        synchronized (this.zze) {
            try {
                zzhrq.zza.zzg(zzhrm.zza);
                this.zzf = stepCompletionProvider;
                this.zzn = true;
                zzgzz zzgzzVar = this.zzc;
                zzimw zzimwVarZzb = zzgzzVar.zzaq().zzb();
                this.zzg = zzimwVarZzb;
                if (zzimwVarZzb == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wifiConnectionModel");
                    zzimwVarZzb = null;
                }
                ValueStream<WifiScanningState> wifiScanningState = zzimwVarZzb.getWifiScanningState();
                Intrinsics.checkNotNullParameter(wifiScanningState, "<set-?>");
                this.zza = wifiScanningState;
                WifiConnectionModel wifiConnectionModel = this.zzg;
                if (wifiConnectionModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("wifiConnectionModel");
                    wifiConnectionModel = null;
                }
                ValueStream<WifiAddingState> wifiAddingState = wifiConnectionModel.getWifiAddingState();
                Intrinsics.checkNotNullParameter(wifiAddingState, "<set-?>");
                this.zzb = wifiAddingState;
                FlowKt.launchIn(FlowKt.onEach(zzgzzVar.zzC(), new zzhrn(this, null)), this.zzh);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        zzhrq.zza.zzg(zzhrj.zza);
        StreamDisposable streamDisposable = this.zzk;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final void retryScanningNetworks() {
        WifiConnectionModel wifiConnectionModel = this.zzg;
        if (wifiConnectionModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiConnectionModel");
            wifiConnectionModel = null;
        }
        wifiConnectionModel.retryScanningNetwork();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final void skip() {
        synchronized (this.zze) {
            try {
                this.zzn = false;
                if (getWifiAddingState().getCurrentValue() instanceof WifiAddingState.Adding) {
                    throw new IllegalStateException("Adding Wifi network to the watch");
                }
                this.zzd.zzc(this, zzbpo.zzb, zzbpp.zzc);
                StepCompletionProvider stepCompletionProvider = this.zzf;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.wificonnection.WifiConnectionSetupStep
    public final ValueStream<WifiSyncingState> syncWifiCredential(WifiNetworkInfo networkInfo) {
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        WifiConnectionModel wifiConnectionModel = this.zzg;
        if (wifiConnectionModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wifiConnectionModel");
            wifiConnectionModel = null;
        }
        ValueStream<WifiSyncingState> valueStreamSyncWifiCredential = wifiConnectionModel.syncWifiCredential(networkInfo);
        FlowKt.launchIn(FlowKt.onEach(valueStreamSyncWifiCredential.toFlow(), new zzhro(this, null)), this.zzh);
        return valueStreamSyncWifiCredential;
    }

    public final String toString() {
        zzbpg zzbpgVar = this.zzi;
        boolean zIsAvailable = isAvailable();
        Object objZza = zzbpgVar.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 43 + String.valueOf(objZza).length() + 1);
        sb.append("WifiConnectionSetupStep(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }
}
