package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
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
final class zzbtm extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbto zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbtm(zzbto zzbtoVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbtoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbtm(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbtm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            SingleValueStream singleValueStreamZza = this.zzb.zza().zza();
            this.zza = 1;
            obj = singleValueStreamZza.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object value = ((Result) obj).getValue();
        if (Result.m4896isSuccessimpl(value)) {
            String[] strArr = this.zzb.zzh;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Successfully retrieved style configuration", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            if (true == Result.m4895isFailureimpl(value)) {
                value = null;
            }
            return (StyleConfiguration) value;
        }
        String[] strArr2 = this.zzb.zzh;
        if (Log.isLoggable(strArr2[0], 5)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(value);
            StringBuilder sb2 = new StringBuilder(String.valueOf(thM4892exceptionOrNullimpl).length() + 52);
            sb2.append("Received failure retrieving app theme ");
            sb2.append(thM4892exceptionOrNullimpl);
            sb2.append(" using default");
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.w(strArr2[0], sb3.toString());
            }
        }
        return null;
    }
}
