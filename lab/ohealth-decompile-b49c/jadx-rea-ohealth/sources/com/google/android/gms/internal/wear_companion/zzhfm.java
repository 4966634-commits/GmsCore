package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhfm extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzhfn zzb;
    final /* synthetic */ zzbyb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhfm(zzhfn zzhfnVar, zzbyb zzbybVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhfnVar;
        this.zzc = zzbybVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhfm(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhfm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzhfn zzhfnVar = this.zzb;
            zzbyb zzbybVar = this.zzc;
            if (zzhfnVar.zze.zzd(zzbybVar.zza())) {
                zzhfn.zzo.zzg(zzhfl.zza);
                this.zza = 1;
                obj = zzhfnVar.zzj(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (obj == SuccessOrFailure.FAILURE) {
                }
            } else if (zzhfnVar.zze.zzc(zzbybVar.zza())) {
                zzhfn.zzo.zzg(zzhfi.zza);
                zzhfnVar.zze.zzb(zzhfnVar.zza());
            }
        } else if (obj == SuccessOrFailure.FAILURE) {
            zzhfn.zzo.zze(zzhfh.zza);
            zzhfn zzhfnVar2 = this.zzb;
            zzhfnVar2.zzl.zzb(new WatchPairingSetupStep.Status.Failed(WatchPairingSetupStep.Error.ERROR_PREVIOUS_BLUETOOTH_BOND_REMOVAL_TIMEOUT));
            zzhfnVar2.zzh.zze(zzhfnVar2, zzbpm.zzp, false);
            return Unit.INSTANCE;
        }
        final zzhfn zzhfnVar3 = this.zzb;
        zzhfnVar3.zzd.zza(zzhfnVar3.zza(), zzhfn.zzp).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhfg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj2) {
                SuccessOrFailure successOrFailure = (SuccessOrFailure) obj2;
                SuccessOrFailure successOrFailure2 = SuccessOrFailure.SUCCESS;
                zzhfn zzhfnVar4 = zzhfnVar3;
                if (successOrFailure == successOrFailure2) {
                    zzhfn.zzo.zzg(zzhfk.zza);
                    zzhfnVar4.zzl.zzb(WatchPairingSetupStep.Status.Success.INSTANCE);
                } else {
                    zzhfn.zzo.zze(zzhfj.zza);
                    zzhfnVar4.zzl.zzb(new WatchPairingSetupStep.Status.Failed(WatchPairingSetupStep.Error.ERROR_BLUETOOTH_BOND_FAILED));
                    zzhfnVar4.zzh.zze(zzhfnVar4, zzbpm.zzq, false);
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }
}
