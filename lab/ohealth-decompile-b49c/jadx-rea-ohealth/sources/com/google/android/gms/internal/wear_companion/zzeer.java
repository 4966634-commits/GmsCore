package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzeer extends SuspendLambda implements Function1 {
    int zza;
    final /* synthetic */ zzeez zzb;
    final /* synthetic */ zzegc zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeer(zzeez zzeezVar, zzegc zzegcVar, Continuation continuation) {
        super(1, continuation);
        this.zzb = zzeezVar;
        this.zzc = zzegcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzeer(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzeer) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if (r8 == r0) goto L17;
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
            return (zzedv) obj;
        }
        zzeez zzeezVar = this.zzb;
        this.zza = 1;
        obj = zzeezVar.zza(this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            return null;
        }
        zzeec zzeecVar = this.zzc.zzi;
        this.zza = 2;
        int i2 = zzeec.zza;
        obj = zzeecVar.zzb(bitmap, "artwork", 198, 80, this);
    }
}
