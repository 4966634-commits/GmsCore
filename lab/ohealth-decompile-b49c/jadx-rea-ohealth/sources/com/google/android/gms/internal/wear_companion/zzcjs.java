package com.google.android.gms.internal.wear_companion;

import androidx.lifecycle.LiveDataScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
final class zzcjs extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzcjt zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcjs(zzcjt zzcjtVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcjtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzcjs zzcjsVar = new zzcjs(this.zzb, continuation);
        zzcjsVar.zzc = obj;
        return zzcjsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcjs) create((LiveDataScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (r1.emit(r4, r3) == r0) goto L14;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LiveDataScope liveDataScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            liveDataScope = (LiveDataScope) this.zzc;
            Deferred deferredZza = this.zzb.zza();
            this.zzc = liveDataScope;
            this.zza = 1;
            obj = deferredZza.await(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        liveDataScope = (LiveDataScope) this.zzc;
        ResultKt.throwOnFailure(obj);
        this.zzc = null;
        this.zza = 2;
    }
}
