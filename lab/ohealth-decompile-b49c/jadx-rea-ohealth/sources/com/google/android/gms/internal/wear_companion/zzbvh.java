package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbvh extends SuspendLambda implements Function1 {
    final /* synthetic */ zzbvt zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvh(zzbvt zzbvtVar, Continuation continuation) {
        super(1, continuation);
        this.zza = zzbvtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzbvh(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzbvh) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String[] strArrZzg = this.zza.zzg();
        if (Log.isLoggable(strArrZzg[0], 4)) {
            for (String str : StringsKt.chunked("ListenToFinish job completes before timeout", (4063 - strArrZzg[1].length()) - strArrZzg[0].length())) {
                String str2 = strArrZzg[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArrZzg[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }
}
