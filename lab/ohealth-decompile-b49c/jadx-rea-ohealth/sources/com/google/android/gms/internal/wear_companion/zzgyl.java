package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgyl extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgyw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgyl(zzgyw zzgywVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgyl(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgyl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0060, code lost:
    
        if (r6 == r0) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZza;
        ExitSetupStep.Error error;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgyw zzgywVar = this.zzb;
            zzgywVar.zzn.zzg(zzgyk.zza);
            zzgywVar.zzu.zzb(ExitSetupStep.Status.AwaitingDataItemsWrittenNotification.INSTANCE);
            CompletableDeferred completableDeferred = zzgywVar.zzy;
            this.zza = 1;
            if (completableDeferred.await(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            objZza = ((Result) obj).getZza();
        }
        zzgyw zzgywVar2 = this.zzb;
        if (Result.m4803isSuccessimpl(objZza)) {
            zzgywVar2.zzn.zzi(zzgyi.zza);
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            Result.Companion companion = Result.INSTANCE;
            final zzcyq zzcyqVar = (zzcyq) objM4798errorOrNullimpl;
            zzgywVar2.zzn.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgyj
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzcyq zzcyqVar2 = zzcyqVar;
                    new StringBuilder(zzcyqVar2.toString().length() + 29);
                    zzcyqVar2.toString();
                    return "DataSync failed to complete: ".concat(zzcyqVar2.toString());
                }
            });
            int i2 = zzgxr.zza[zzcyqVar.ordinal()];
            if (i2 == 1) {
                error = ExitSetupStep.Error.TIMEOUT;
            } else if (i2 == 2) {
                error = ExitSetupStep.Error.TARGET_NODE_NOT_CONNECTED;
            } else if (i2 == 3) {
                error = ExitSetupStep.Error.DATASYNC_INVALID_TARGET_NODE;
            } else if (i2 == 4) {
                error = ExitSetupStep.Error.DATASYNC_CANCELLED;
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                error = ExitSetupStep.Error.UNKNOWN;
            }
            objZza = companion.createFailure(error);
        }
        return Result.m4794boximpl(objZza);
        zzgyw zzgywVar3 = this.zzb;
        zzgywVar3.zzn.zzg(zzgyh.zza);
        zzgywVar3.zzu.zzb(ExitSetupStep.Status.AwaitingDataSyncCompletion.INSTANCE);
        zzcyr zzcyrVar = zzgywVar3.zzh;
        String peerId = zzgywVar3.zzd.zzaq().getPeerId();
        this.zza = 2;
        objZza = zzcyrVar.zza(peerId, this);
    }
}
