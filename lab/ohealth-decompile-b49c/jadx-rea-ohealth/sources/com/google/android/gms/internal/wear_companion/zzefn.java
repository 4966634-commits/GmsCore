package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzefn extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzegc zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzefn(zzegc zzegcVar, int i, String str, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzegcVar;
        this.zzc = i;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzefn(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzefn) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzegc zzegcVar = this.zzb;
            Drawable drawableZzN = zzegcVar.zzN(this.zzc);
            if (drawableZzN == null) {
                return null;
            }
            String str = this.zzd;
            zzeec zzeecVar = zzegcVar.zzi;
            this.zza = 1;
            obj = zzeec.zza(zzeecVar, drawableZzN, str, 0, 0, null, this, 28, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return (zzedv) obj;
    }
}
