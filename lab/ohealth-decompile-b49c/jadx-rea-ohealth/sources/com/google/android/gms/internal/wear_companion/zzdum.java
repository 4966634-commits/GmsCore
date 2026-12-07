package com.google.android.gms.internal.wear_companion;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes3.dex */
final class zzdum extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzduw zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdum(zzduw zzduwVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzduwVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdum zzdumVar = new zzdum(this.zzb, continuation);
        zzdumVar.zza = obj;
        return zzdumVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdum) create((zzeau) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzeau zzeauVar = (zzeau) this.zza;
        if (!zzeauVar.zzb().isEmpty()) {
            zzduw zzduwVar = this.zzb;
            if (!zzduwVar.zzn.getAndSet(true)) {
                BuildersKt__Builders_commonKt.launch$default(zzduwVar.zzj, null, null, new zzdul(zzduwVar, null), 3, null);
            }
        }
        zzduw zzduwVar2 = this.zzb;
        if (zzduwVar2.zzn.get()) {
            ((zzebk) zzduwVar2.zzg.zzb()).zzc(CollectionsKt.toSet(zzeauVar.zzb()));
        }
        return Unit.INSTANCE;
    }
}
