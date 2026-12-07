package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzict extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzidf zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzict(zzidf zzidfVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzidfVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzict zzictVar = new zzict(this.zzc, continuation);
        zzictVar.zzb = obj;
        return zzictVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzict) create((zziaz) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zziaz zziazVar = (zziaz) this.zzb;
            zzidf zzidfVar = this.zzc;
            String[] strArr = zzidfVar.zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(String.valueOf(zziazVar).length() + 21);
                Objects.toString(zziazVar);
                for (String str : StringsKt.chunked("Channel ended due to ".concat(String.valueOf(zziazVar)), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
            zzidfVar.zzm.zzb(new zzibd(zzibc.zza));
            zzidi zzidiVar = zzidfVar.zzf;
            zzibw zzibwVar = zzibw.zza;
            this.zza = 1;
            if (zzidiVar.zzb(zzibwVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
