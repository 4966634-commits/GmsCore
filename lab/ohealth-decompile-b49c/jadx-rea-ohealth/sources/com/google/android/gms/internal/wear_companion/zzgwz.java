package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.GuardedBy;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.companion.watch.impl.PairedWatchesBroadcastReceiver;
import com.oplus.aiunit.vision.nkm;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzgwz extends EmulatorConnectionSetupStep {
    private final Context zza;
    private final ConnectionClient zzb;
    private final zzhxi zzc;
    private final CoroutineDispatcher zzd;
    private final zzgzz zze;
    private final Object zzf;
    private CoroutineScope zzg;
    private StepCompletionProvider zzh;

    @GuardedBy("lock")
    private final zzbpg zzi;
    private final ValueStream zzj;

    public zzgwz(Context appContext, ConnectionClient connectionClient, zzhxi watchApi, CoroutineDispatcher mainDispatcher, zzgzz setupState) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(connectionClient, "connectionClient");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        this.zza = appContext;
        this.zzb = connectionClient;
        this.zzc = watchApi;
        this.zzd = mainDispatcher;
        this.zze = setupState;
        this.zzf = new Object();
        zzbpg zzbpgVar = new zzbpg(EmulatorConnectionSetupStep.Status.NOT_STARTED);
        this.zzi = zzbpgVar;
        this.zzj = zzbpgVar.zzc();
    }

    public static /* synthetic */ Unit zzf(zzgwz zzgwzVar, Throwable th) {
        if (th instanceof CancellationException) {
            zzgxa.zza.zzg(zzgws.zza);
            zzgwzVar.zzj(EmulatorConnectionSetupStep.Status.CANCELED);
        } else if (th != null) {
            zzgxa.zza.zzf(th, zzgwj.zza);
            zzgwzVar.zzj(EmulatorConnectionSetupStep.Status.API_ERROR);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f1, code lost:
    
        if (zzi(r2) == r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0113, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(androidx.media3.common.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, r2) != r3) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009c -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0113 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(Continuation continuation) {
        zzgwx zzgwxVar;
        int i;
        int i2;
        int i3;
        Object objCreateFailure;
        Object obj;
        final ConnectionConfiguration connectionConfiguration;
        Object objM4798errorOrNullimpl;
        if (continuation instanceof zzgwx) {
            zzgwxVar = (zzgwx) continuation;
            int i4 = zzgwxVar.zzf;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zzgwxVar.zzf = i4 - Integer.MIN_VALUE;
            } else {
                zzgwxVar = new zzgwx(this, continuation);
            }
        }
        Object obj2 = zzgwxVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = zzgwxVar.zzf;
        String str = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj2);
            i = 30;
            i2 = 0;
            if (i2 >= i) {
            }
        } else if (i5 == 1) {
            i2 = zzgwxVar.zzb;
            i3 = zzgwxVar.zza;
            ResultKt.throwOnFailure(obj2);
            objCreateFailure = ((Result) obj2).getZza();
            if (objCreateFailure == null) {
            }
            obj = objCreateFailure;
            if (Result.m4803isSuccessimpl(obj)) {
            }
            i = i3;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
            if (objM4798errorOrNullimpl != null) {
            }
            i2++;
            str = null;
            if (i2 >= i) {
            }
        } else {
            if (i5 == 2) {
                ResultKt.throwOnFailure(obj2);
                zzj(EmulatorConnectionSetupStep.Status.SUCCESS);
                return Unit.INSTANCE;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzgwxVar.zzb;
            i3 = zzgwxVar.zza;
            obj = zzgwxVar.zzc;
            ResultKt.throwOnFailure(obj2);
            i = i3;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
            if (objM4798errorOrNullimpl != null) {
                zzgxa.zza.zzd((Exception) objM4798errorOrNullimpl, zzgwp.zza);
            }
            i2++;
            str = null;
            if (i2 >= i) {
                zzgxa.zza.zzi(zzgwm.zza);
                nkm<ConnectionConfiguration[]> configs = this.zzb.getConfigs();
                Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
                zzgwxVar.zzc = str;
                zzgwxVar.zza = i;
                zzgwxVar.zzb = i2;
                zzgwxVar.zzf = 1;
                Object objZzc = zzbiy.zzc(configs, zzgwxVar);
                if (objZzc != coroutine_suspended) {
                    i3 = i;
                    objCreateFailure = objZzc;
                    if (objCreateFailure == null) {
                        objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
                    }
                    obj = objCreateFailure;
                    if (Result.m4803isSuccessimpl(obj)) {
                        ConnectionConfiguration[] configs2 = (ConnectionConfiguration[]) obj;
                        CompanionDeviceData.EmulatorData emulatorDataZzh = this.zze.zzh();
                        Intrinsics.checkNotNullParameter(configs2, "configs");
                        int length = configs2.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= length) {
                                connectionConfiguration = null;
                                break;
                            }
                            connectionConfiguration = configs2[i6];
                            if (zzcpv.zza(connectionConfiguration) && connectionConfiguration.isConnected()) {
                                if ((emulatorDataZzh != null ? emulatorDataZzh.getZzc() : str) == null || Intrinsics.areEqual(connectionConfiguration.getAddress(), emulatorDataZzh.getZzc())) {
                                    break;
                                }
                            }
                            i6++;
                            str = null;
                        }
                        if (connectionConfiguration != null) {
                            zzgxa.zza.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgwo
                                @Override // kotlin.jvm.functions.Function0
                                public final /* synthetic */ Object invoke() {
                                    ConnectionConfiguration connectionConfiguration2 = connectionConfiguration;
                                    new StringBuilder(connectionConfiguration2.toString().length() + 40);
                                    connectionConfiguration2.toString();
                                    return "Found connected emulator configuration: ".concat(connectionConfiguration2.toString());
                                }
                            });
                            zzgwxVar.zzf = 2;
                        } else {
                            zzgxa.zza.zzg(zzgwn.zza);
                            zzgwxVar.zzc = obj;
                            zzgwxVar.zza = i3;
                            zzgwxVar.zzb = i2;
                            zzgwxVar.zzf = 3;
                        }
                    }
                    i = i3;
                    objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj);
                    if (objM4798errorOrNullimpl != null) {
                    }
                    i2++;
                    str = null;
                    if (i2 >= i) {
                        zzgxa.zza.zzc(zzgwl.zza);
                        zzj(EmulatorConnectionSetupStep.Status.EMULATOR_NOT_FOUND);
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(Continuation continuation) {
        zzgwy zzgwyVar;
        Object objCreateFailure;
        if (continuation instanceof zzgwy) {
            zzgwyVar = (zzgwy) continuation;
            int i = zzgwyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgwyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzgwyVar = new zzgwy(this, continuation);
            }
        }
        Object obj = zzgwyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgwyVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzgxa.zza.zzi(zzgwq.zza);
            zzhxi zzhxiVar = this.zzc;
            zzgwyVar.zzc = 1;
            if (zzhxiVar.zzb(zzgwyVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PairedWatchesBroadcastReceiver.zza.zza(this.zza);
        zzgxa.zza.zzi(zzgwr.zza);
        zzgzz zzgzzVar = this.zze;
        zzhxi zzhxiVar2 = this.zzc;
        final CompanionDeviceData.EmulatorData emulatorDataZzh = zzgzzVar.zzh();
        Result<List<zzhxk>, WatchApi.PairedWatchesError> currentValue = zzhxiVar2.getPairedWatches().getCurrentValue();
        if (currentValue != null) {
            objCreateFailure = currentValue.getZza();
            Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objCreateFailure);
            if (objM4798errorOrNullimpl != null) {
                objCreateFailure = Result.INSTANCE.createFailure(((WatchApi.PairedWatchesError) objM4798errorOrNullimpl).toString());
            }
        } else {
            objCreateFailure = Result.INSTANCE.createFailure("UNINITIALIZED");
        }
        Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objCreateFailure);
        zzhxk zzhxkVar = null;
        if (objM4798errorOrNullimpl2 == null) {
            final List list = (List) objCreateFailure;
            for (Object obj2 : list) {
                zzhxk zzhxkVar2 = (zzhxk) obj2;
                if (zzhxkVar2.isEmulator()) {
                    if ((emulatorDataZzh != null ? emulatorDataZzh.getZzc() : null) == null || Intrinsics.areEqual(zzhxkVar2.getMacAddress().get(), emulatorDataZzh.getZzc())) {
                        zzhxkVar = obj2;
                        break;
                    }
                }
            }
            zzhxkVar = zzhxkVar;
            if (zzhxkVar == null) {
                zzgxa.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgwk
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return zzgwz.zzk(list, emulatorDataZzh);
                    }
                });
            }
        } else {
            final String str = (String) objM4798errorOrNullimpl2;
            zzgxa.zza.zze(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgwi
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return "Watch list not available: ".concat(str);
                }
            });
        }
        if (zzhxkVar == null) {
            throw new IllegalStateException("Could not find a matching watch emulator");
        }
        zzgzzVar.zze(zzhxkVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(EmulatorConnectionSetupStep.Status status) {
        synchronized (this.zzf) {
            this.zzi.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzk(List list, CompanionDeviceData.EmulatorData emulatorData) {
        List<zzhxk> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (zzhxk zzhxkVar : list2) {
            String str = true != zzhxkVar.isEmulator() ? "w" : "e";
            String str2 = zzhxkVar.getMacAddress().get();
            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
            sb.append(str);
            sb.append(":");
            sb.append((Object) str2);
            arrayList.add(sb.toString());
        }
        String zzc = emulatorData != null ? emulatorData.getZzc() : null;
        StringBuilder sb2 = new StringBuilder(String.valueOf(zzc).length() + 46 + arrayList.toString().length());
        sb2.append("No paired watch with emulator id ");
        sb2.append(zzc);
        sb2.append(". Found only ");
        sb2.append(arrayList);
        return sb2.toString();
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep
    public final void cancel() {
        synchronized (this.zzf) {
            try {
                CoroutineScope coroutineScope = this.zzg;
                if (coroutineScope != null) {
                    CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep
    @SuppressLint({"RestrictedApi"})
    public final void connectToEmulator() {
        CoroutineScope CoroutineScope;
        CoroutineScope coroutineScope;
        synchronized (this.zzf) {
            zzbpg zzbpgVar = this.zzi;
            Object objZza = zzbpgVar.zza();
            EmulatorConnectionSetupStep.Status status = EmulatorConnectionSetupStep.Status.CONNECTING;
            if (objZza == status) {
                throw new IllegalStateException("Emulator Connection in progress");
            }
            zzbpgVar.zzb(status);
            CoroutineScope = CoroutineScopeKt.CoroutineScope(this.zzd);
            this.zzg = CoroutineScope;
            Unit unit = Unit.INSTANCE;
        }
        if (CoroutineScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectScope");
            coroutineScope = null;
        } else {
            coroutineScope = CoroutineScope;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new zzgww(this, null), 3, null).invokeOnCompletion(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgwt
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzgwz.zzf(this.zza, (Throwable) obj);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep
    public final String finish() {
        String peerId;
        synchronized (this.zzf) {
            try {
                if (this.zzi.zza() != EmulatorConnectionSetupStep.Status.SUCCESS) {
                    throw new IllegalStateException("Emulator connection hasn't succeeded");
                }
                StepCompletionProvider stepCompletionProvider = this.zzh;
                if (stepCompletionProvider == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                    stepCompletionProvider = null;
                }
                stepCompletionProvider.finish();
                zzhxk zzhxkVarZzd = this.zze.zzd();
                peerId = zzhxkVarZzd != null ? zzhxkVarZzd.getPeerId() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return peerId;
    }

    @Override // com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep
    public final ValueStream<EmulatorConnectionSetupStep.Status> getStatus() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        this.zzh = stepCompletionProvider;
    }

    public final String toString() {
        String string;
        synchronized (this.zzf) {
            Object objZza = this.zzi.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(objZza).length() + 52);
            sb.append("EmulatorConnectionSetupStep(available=");
            sb.append(true);
            sb.append(", status=");
            sb.append(objZza);
            sb.append(")");
            string = sb.toString();
        }
        return string;
    }
}
