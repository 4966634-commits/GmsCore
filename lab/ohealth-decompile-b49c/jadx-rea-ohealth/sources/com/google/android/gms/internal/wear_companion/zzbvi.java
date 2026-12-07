package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbvi extends SuspendLambda implements Function1 {
    final /* synthetic */ zzbvt zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvi(zzbvt zzbvtVar, Continuation continuation) {
        super(1, continuation);
        this.zza = zzbvtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzbvi(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzbvi) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbvt zzbvtVar = this.zza;
        String[] strArrZzg = zzbvtVar.zzg();
        if (Log.isLoggable(strArrZzg[0], 4)) {
            int length = (4063 - strArrZzg[1].length()) - strArrZzg[0].length();
            Object value = zzbvtVar.zzk().getValue();
            new StringBuilder(String.valueOf(value).length() + 46);
            Objects.toString(value);
            for (String str : StringsKt.chunked("ListenToFinish job times out, current status: ".concat(String.valueOf(value)), length)) {
                String str2 = strArrZzg[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArrZzg[0], sb.toString());
            }
        }
        zzbvtVar.zzv();
        return Unit.INSTANCE;
    }
}
