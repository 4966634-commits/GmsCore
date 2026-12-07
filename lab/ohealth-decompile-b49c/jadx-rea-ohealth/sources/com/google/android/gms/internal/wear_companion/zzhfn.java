package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzhfn extends WatchPairingSetupStep {
    public static final zzheq zza = new zzheq(null);
    private static final zzdbp zzo = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[WatchPairingSetupStep]");
    private static final long zzp;
    private static final long zzq;
    public zzbgz zzb;
    private final Context zzc;
    private final zzbyw zzd;
    private final zzbyy zze;
    private final BluetoothAdapter zzf;
    private final zzgzz zzg;
    private final zzgnx zzh;
    private final CoroutineScope zzi;
    private Job zzj;
    private StepCompletionProvider zzk;
    private final zzbpg zzl;
    private final ValueStream zzm;
    private boolean zzn;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zzp = timeUnit.toMillis(60L);
        zzq = timeUnit.toMillis(30L);
    }

    public zzhfn(Context context, zzbyw btBondCreator, zzbyy btBondHelper, BluetoothAdapter btAdapter, zzgzz setupStateInternal, CoroutineDispatcher mainDispatcher, zzgnx setupLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btBondCreator, "btBondCreator");
        Intrinsics.checkNotNullParameter(btBondHelper, "btBondHelper");
        Intrinsics.checkNotNullParameter(btAdapter, "btAdapter");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        this.zzc = context;
        this.zzd = btBondCreator;
        this.zze = btBondHelper;
        this.zzf = btAdapter;
        this.zzg = setupStateInternal;
        this.zzh = setupLogger;
        this.zzi = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        zzbpg zzbpgVar = new zzbpg(WatchPairingSetupStep.Status.NotStarted.INSTANCE);
        this.zzl = zzbpgVar;
        this.zzm = zzbpgVar.zzc();
        this.zzn = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(Continuation continuation) {
        zzhez zzhezVar;
        if (continuation instanceof zzhez) {
            zzhezVar = (zzhez) continuation;
            int i = zzhezVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhezVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhezVar = new zzhez(this, continuation);
            }
        }
        Object objWithTimeoutOrNull = zzhezVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhezVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long j = zzq;
            zzhff zzhffVar = new zzhff(this, null);
            zzhezVar.zzc = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, zzhffVar, zzhezVar);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        SuccessOrFailure successOrFailure = (SuccessOrFailure) objWithTimeoutOrNull;
        return successOrFailure == null ? SuccessOrFailure.FAILURE : successOrFailure;
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep
    public final void cancelPairing() {
        zzbpg zzbpgVar = this.zzl;
        if (!(zzbpgVar.zza() instanceof WatchPairingSetupStep.Status.InProgress)) {
            throw new IllegalStateException("Pairing is not in progress");
        }
        zzdbp zzdbpVar = zzo;
        zzdbpVar.zzg(zzhet.zza);
        zzbyy zzbyyVar = this.zze;
        zzbzc zzbzcVarZzao = this.zzg.zzao();
        Intrinsics.checkNotNull(zzbzcVarZzao);
        if (zzbyyVar.zzd(zzbzcVarZzao.zza().zza())) {
            zzdbpVar.zze(zzheu.zza);
        } else if (!this.zzd.zzb()) {
            zzdbpVar.zze(zzhev.zza);
        } else {
            zzdbpVar.zzg(zzhew.zza);
            zzbpgVar.zzb(WatchPairingSetupStep.Status.Cancelled.INSTANCE);
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void cleanup() {
        this.zzd.zzb();
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep
    public final void finish() {
        if (!(this.zzl.zza() instanceof WatchPairingSetupStep.Status.Success)) {
            this.zzh.zze(this, zzbpm.zzf, false);
            throw new IllegalStateException("Pairing not in success state yet, cannot be finished");
        }
        zzo.zzi(zzhex.zza);
        this.zzn = false;
        StepCompletionProvider stepCompletionProvider = this.zzk;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep
    public final ValueStream<WatchPairingSetupStep.Status> getStatus() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep
    public final boolean navigateBack() {
        zzbpg zzbpgVar = this.zzl;
        if ((zzbpgVar.zza() instanceof WatchPairingSetupStep.Status.InProgress) || (zzbpgVar.zza() instanceof WatchPairingSetupStep.Status.Success)) {
            return false;
        }
        StepCompletionProvider stepCompletionProvider = this.zzk;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        return stepCompletionProvider.navigateBack();
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzk = stepCompletionProvider;
    }

    @Override // com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep
    public final void startPairing() {
        zzbpg zzbpgVar = this.zzl;
        if (zzbpgVar.zza() instanceof WatchPairingSetupStep.Status.InProgress) {
            throw new IllegalStateException("Pairing already in progress");
        }
        BluetoothAdapter bluetoothAdapter = this.zzf;
        if (!bluetoothAdapter.isEnabled()) {
            zzo.zze(zzher.zza);
            zzbpgVar.zzb(new WatchPairingSetupStep.Status.Failed(WatchPairingSetupStep.Error.ERROR_BLUETOOTH_ADAPTER_OFF));
            this.zzh.zze(this, zzbpm.zzg, false);
            return;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zzb(this.zzc, true));
        if (objM4798errorOrNullimpl != null) {
            zzo.zzf((Exception) objM4798errorOrNullimpl, zzhes.zza);
        }
        zzbpgVar.zzb(WatchPairingSetupStep.Status.InProgress.INSTANCE);
        try {
            zzbzc zzbzcVarZzao = this.zzg.zzao();
            Intrinsics.checkNotNull(zzbzcVarZzao);
            zzbyb zzbybVarZza = zzbzcVarZzao.zza();
            zzbgz zzbgzVarZze = zzbgz.zze(bluetoothAdapter.getRemoteDevice(zzbybVarZza.zza()));
            Intrinsics.checkNotNullExpressionValue(zzbgzVarZze, "wrap(...)");
            Intrinsics.checkNotNullParameter(zzbgzVarZze, "<set-?>");
            this.zzb = zzbgzVarZze;
            this.zzj = BuildersKt__Builders_commonKt.launch$default(this.zzi, null, null, new zzhfm(this, zzbybVarZza, null), 3, null);
        } catch (RuntimeException e) {
            zzo.zzd(e, zzhey.zza);
            this.zzh.zze(this, zzbpm.zzs, false);
            throw e;
        }
    }

    public final String toString() {
        boolean z = this.zzn;
        Object objZza = this.zzl.zza();
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 41 + String.valueOf(objZza).length() + 1);
        sb.append("WatchPairingSetupStep(available=");
        sb.append(z);
        sb.append(", status=");
        sb.append(objZza);
        sb.append(")");
        return sb.toString();
    }

    public final zzbgz zza() {
        zzbgz zzbgzVar = this.zzb;
        if (zzbgzVar != null) {
            return zzbgzVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("device");
        return null;
    }
}
