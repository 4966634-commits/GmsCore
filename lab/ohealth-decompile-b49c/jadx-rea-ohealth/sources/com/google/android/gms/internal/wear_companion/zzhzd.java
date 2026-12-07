package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhzg zzb;
    final /* synthetic */ zzbjb zzc;
    final /* synthetic */ ProducerScope zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzd(zzhzg zzhzgVar, zzbjb zzbjbVar, ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhzgVar;
        this.zzc = zzbjbVar;
        this.zzd = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhzd(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if (r4.send(r1, r3) == r0) goto L13;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzhzg zzhzgVar = this.zzb;
        zzbjb zzbjbVar = this.zzc;
        this.zza = 1;
        if (zzhzgVar.zzo(zzbjbVar, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        ProducerScope producerScope = this.zzd;
        List list = CollectionsKt.toList(this.zzb.zzg.values());
        this.zza = 2;
    }
}
