package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzgdp extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ ProducerScope zzc;
    final /* synthetic */ zzbib zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ Set zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgdp(boolean z, ProducerScope producerScope, zzbib zzbibVar, String str, Set set, Continuation continuation) {
        super(2, continuation);
        this.zzc = producerScope;
        this.zzd = zzbibVar;
        this.zze = str;
        this.zzf = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgdp(true, this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgdp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        if (r1.send(r5, r4) == r0) goto L14;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = this.zzc;
            zzbib zzbibVar = this.zzd;
            String str = this.zze;
            this.zza = producerScope;
            this.zzb = 1;
            obj = zzbibVar.zzc(str, true, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        producerScope = (ProducerScope) this.zza;
        ResultKt.throwOnFailure(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
