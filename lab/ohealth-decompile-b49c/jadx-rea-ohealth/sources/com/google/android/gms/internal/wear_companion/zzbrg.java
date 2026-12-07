package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbrg extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbrh zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrg(zzbrh zzbrhVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbrhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbrg zzbrgVar = new zzbrg(this.zzb, continuation);
        zzbrgVar.zza = ((Result) obj).getZza();
        return zzbrgVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrg) create(Result.m4794boximpl(((Result) obj).getZza()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Object obj2 = this.zza;
        String str = zzbri.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onEach called, result: ".concat(Result.m4810toStringimpl(obj2)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzb.zzg.zzb(Result.m4794boximpl(obj2));
        return Unit.INSTANCE;
    }
}
