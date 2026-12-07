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
final class zzigy extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zziic zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigy(zziic zziicVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzigy zzigyVar = new zzigy(this.zzb, continuation);
        zzigyVar.zza = obj;
        return zzigyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigy) create((zziby) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zziby zzibyVar = (zziby) this.zza;
        zziic zziicVar = this.zzb;
        String[] strArr = zziicVar.zzs;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            zziby zzibyVar2 = zziicVar.zzu;
            StringBuilder sb = new StringBuilder(String.valueOf(zzibyVar2).length() + 27 + String.valueOf(zzibyVar).length());
            sb.append("Editing state changed: ");
            sb.append(zzibyVar2);
            sb.append(" -> ");
            sb.append(zzibyVar);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zziicVar.zzu = zzibyVar;
        return Unit.INSTANCE;
    }
}
