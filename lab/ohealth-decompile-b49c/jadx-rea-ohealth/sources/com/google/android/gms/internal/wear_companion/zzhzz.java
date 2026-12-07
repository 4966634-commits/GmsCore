package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.BitmapDrawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
final class zzhzz extends SuspendLambda implements Function1 {
    final /* synthetic */ BitmapDrawable zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzz(BitmapDrawable bitmapDrawable, Continuation continuation) {
        super(1, continuation);
        this.zza = bitmapDrawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzhzz(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzhzz) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        return this.zza;
    }
}
