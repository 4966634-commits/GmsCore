package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbry extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbse zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbry(zzbse zzbseVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbseVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbry(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbry) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream singleValueStreamZza = this.zzb.zzk.zza();
            this.zza = 1;
            obj = singleValueStreamZza.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object value = ((Result) obj).getValue();
        if (Result.m4896isSuccessimpl(value)) {
            if (true == Result.m4895isFailureimpl(value)) {
                value = null;
            }
            return (StyleConfiguration) value;
        }
        String str = zzbsf.zza;
        if (Log.isLoggable(str, 5)) {
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(value);
            StringBuilder sb = new StringBuilder(String.valueOf(thM4892exceptionOrNullimpl).length() + 52);
            sb.append("received failure retrieving app theme ");
            sb.append(thM4892exceptionOrNullimpl);
            sb.append(" using default");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        return null;
    }
}
