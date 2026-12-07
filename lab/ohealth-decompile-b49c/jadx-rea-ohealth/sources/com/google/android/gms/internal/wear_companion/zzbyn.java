package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbyn extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;

    public zzbyn(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbyn zzbynVar = new zzbyn(continuation);
        zzbynVar.zza = obj;
        return zzbynVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbyn) create((zzbyc) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbyc zzbycVar = (zzbyc) this.zza;
        String str = zzbyw.zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(zzbycVar).length() + 34);
            Objects.toString(zzbycVar);
            Iterator<String> it = StringsKt.chunked("bondStateReceiver received state: ".concat(String.valueOf(zzbycVar)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
