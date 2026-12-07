package com.google.android.gms.internal.wear_companion;

import androidx.datastore.core.DataStore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgzp extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzgzq zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgzp(zzgzq zzgzqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzgzqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgzp(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgzp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzgzq zzgzqVar = this.zzb;
            if (!zzgzqVar.zzas()) {
                return Unit.INSTANCE;
            }
            zzbzc zzbzcVarZzao = zzgzqVar.zzao();
            zzbyb zzbybVarZza = zzbzcVarZzao != null ? zzbzcVarZzao.zza() : null;
            if (zzbybVarZza == null) {
                throw new IllegalStateException("Null MAC Address even after checking");
            }
            DataStore dataStore = zzgzqVar.zze;
            zzgzo zzgzoVar = new zzgzo(zzbybVarZza, zzgzqVar, null);
            this.zza = 1;
            if (dataStore.updateData(zzgzoVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
