package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbvs extends SuspendLambda implements Function2 {
    final /* synthetic */ zzbvt zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbvs(zzbvt zzbvtVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzbvtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbvs(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((zzbvs) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbvt zzbvtVar = this.zza;
        String[] strArrZzg = zzbvtVar.zzg();
        if (Log.isLoggable(strArrZzg[0], 4)) {
            for (String str : StringsKt.chunked("Received restore finished from GMS.", (4063 - strArrZzg[1].length()) - strArrZzg[0].length())) {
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
