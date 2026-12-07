package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
final class zzgxu extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzgyw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgxu(zzgyw zzgywVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgywVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgxu(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgxu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzgxu zzgxuVar;
        Object objZzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzb = ((Result) obj).getZza();
            zzgxuVar = this;
        } else {
            zzgyw zzgywVar = this.zzb;
            zzdbp zzdbpVar = zzgywVar.zzn;
            zzgxs zzgxsVar = new zzgxs(zzgywVar, null);
            this.zza = 1;
            zzgxuVar = this;
            objZzb = zzcjl.zzb(zzdbpVar, 1000L, 4000L, 2.0d, zzgxsVar, zzgxuVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzgyw zzgywVar2 = zzgxuVar.zzb;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            zzgywVar2.zzm.zze(zzgywVar2, zzbpm.zzak, false);
            zzgywVar2.zzu.zzb(new ExitSetupStep.Status.Failed(ExitSetupStep.Error.UNKNOWN));
        }
        if (Result.m4803isSuccessimpl(objZzb)) {
            zzgywVar2.zzn.zzj(zzgxt.zza);
            zzgywVar2.zzu.zzb(ExitSetupStep.Status.InProgress.INSTANCE);
            zzgywVar2.zzq = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzgywVar2.zzl), null, null, new zzgya(zzgywVar2, zzgywVar2.zzd.zzaq().getPeerId(), null), 3, null);
            zzgywVar2.zzs.add(zzgywVar2.zzq);
            zzgywVar2.zzb(BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzgywVar2.zzl), null, null, new zzgyu(zzgywVar2, null), 3, null));
            zzgywVar2.zzs.add(zzgywVar2.zza());
        }
        return Unit.INSTANCE;
    }
}
