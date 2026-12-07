package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.model.CompanionDeviceData;
import com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgww extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzgwz zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgww(zzgwz zzgwzVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgwzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgww(this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgww) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
    
        if (r1.zzh(r10) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ConnectionConfiguration connectionConfiguration;
        Object objZzb;
        Object obj2;
        Object objM4798errorOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzgwz zzgwzVar = this.zzc;
            ConnectionClient connectionClient = zzgwzVar.zzb;
            CompanionDeviceData.EmulatorData emulatorDataZzh = zzgwzVar.zze.zzh();
            if (emulatorDataZzh == null) {
                connectionConfiguration = ConnectionConfiguration.createNetworkServerConfig();
                Intrinsics.checkNotNullExpressionValue(connectionConfiguration, "createNetworkServerConfig(...)");
            } else {
                connectionConfiguration = new ConnectionConfiguration(emulatorDataZzh.getName(), emulatorDataZzh.getZzc(), 2, 2, true);
            }
            nkm<Void> nkmVarPutConfig = connectionClient.putConfig(connectionConfiguration);
            Intrinsics.checkNotNullExpressionValue(nkmVarPutConfig, "putConfig(...)");
            this.zzb = 1;
            objZzb = zzbiy.zzb(nkmVarPutConfig, this);
            if (objZzb != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            obj2 = this.zza;
            ResultKt.throwOnFailure(obj);
            zzgwz zzgwzVar2 = this.zzc;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj2);
            if (objM4798errorOrNullimpl != null) {
                return Unit.INSTANCE;
            }
            zzgxa.zza.zzd((Exception) objM4798errorOrNullimpl, zzgwu.zza);
            zzgwzVar2.zzj(EmulatorConnectionSetupStep.Status.API_ERROR);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objZzb = ((Result) obj).getZza();
        zzgwz zzgwzVar3 = this.zzc;
        if (Result.m4803isSuccessimpl(objZzb)) {
            zzgxa.zza.zzg(zzgwv.zza);
            this.zza = objZzb;
            this.zzb = 2;
        }
        obj2 = objZzb;
        zzgwz zzgwzVar22 = this.zzc;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj2);
        if (objM4798errorOrNullimpl != null) {
        }
    }
}
