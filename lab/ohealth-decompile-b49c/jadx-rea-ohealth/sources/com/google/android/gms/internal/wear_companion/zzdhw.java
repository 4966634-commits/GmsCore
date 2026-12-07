package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdhw extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;
    final /* synthetic */ List zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhw(zzdic zzdicVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
        this.zzc = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdhw(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String[] strArr = zzdic.zzM;
            if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                for (String str : StringsKt.chunked("profile cache handler triggered, refresh installed profile", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zzdic zzdicVar = this.zzb;
            List list = this.zzc;
            this.zza = 1;
            if (zzdicVar.zzV(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
