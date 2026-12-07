package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhvj extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhwf zzc;
    final /* synthetic */ List zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhvj(zzhwf zzhwfVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzhwfVar;
        this.zzd = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhvj(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhvj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzhwf zzhwfVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            zzhwfVar = (zzhwf) this.zza;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            zzhwf zzhwfVar2 = this.zzc;
            List list = this.zzd;
            zzhty zzhtyVar = zzhwfVar2.zzc;
            String str = zzhwfVar2.zzb;
            this.zza = zzhwfVar2;
            this.zzb = 1;
            Object objZzf = zzhtyVar.zzf(str, list, this);
            if (objZzf == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objZzf;
            zzhwfVar = zzhwfVar2;
        }
        zzhwfVar.zzH((zzhtv) obj);
        return Unit.INSTANCE;
    }
}
