package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhxc extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhxe zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhxc(zzhxe zzhxeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhxeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhxc zzhxcVar = new zzhxc(this.zzb, continuation);
        zzhxcVar.zzc = obj;
        return zzhxcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhxc) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            ProducerScope producerScope = (ProducerScope) this.zzc;
            Set setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
            Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
            zzhxe zzhxeVar = this.zzb;
            zzhxb zzhxbVar = new zzhxb(zzhxeVar.zzb.getPairedWatches().toFlow());
            zzhwy zzhwyVar = new zzhwy(new Ref.ObjectRef(), setSynchronizedSet, producerScope, zzhxeVar);
            this.zza = 1;
            if (zzhxbVar.collect(zzhwyVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
