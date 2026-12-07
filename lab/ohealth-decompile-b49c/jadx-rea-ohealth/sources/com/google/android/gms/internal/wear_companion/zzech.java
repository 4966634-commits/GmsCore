package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function7;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzech extends SuspendLambda implements Function7 {
    int zza;
    /* synthetic */ Object zzb;
    /* synthetic */ Object zzc;
    /* synthetic */ Object zzd;
    private /* synthetic */ Object zze;

    public zzech(Continuation continuation) {
        super(7, continuation);
    }

    @Override // kotlin.jvm.functions.Function7
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        zzech zzechVar = new zzech((Continuation) obj7);
        zzechVar.zze = (FlowCollector) obj;
        zzechVar.zzb = (IndexedValue) obj2;
        zzechVar.zzc = (List) obj3;
        zzechVar.zzd = (zzebx) obj4;
        return zzechVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zze;
            IndexedValue indexedValue = (IndexedValue) this.zzb;
            List list = (List) this.zzc;
            zzebx zzebxVar = (zzebx) this.zzd;
            int index = indexedValue.getIndex();
            zzzs zzzsVar = (zzzs) indexedValue.component2();
            if (!(zzebxVar instanceof zzebw)) {
                return Unit.INSTANCE;
            }
            zzebz zzebzVar = new zzebz(index, zzzsVar, list, (zzebw) zzebxVar);
            this.zze = null;
            this.zzb = null;
            this.zzc = null;
            this.zza = 1;
            if (flowCollector.emit(zzebzVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
