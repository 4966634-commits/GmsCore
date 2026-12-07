package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzikt extends SuspendLambda implements Function1 {
    final /* synthetic */ zziky zza;
    final /* synthetic */ Deferred zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzikt(zziky zzikyVar, Deferred deferred, Continuation continuation) {
        super(1, continuation);
        this.zza = zzikyVar;
        this.zzb = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new zzikt(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        return ((zzikt) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String[] strArr = this.zza.zzf;
        if (Log.isLoggable(strArr[0], 6)) {
            for (String str : StringsKt.chunked("Timed out waiting for data item", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.e(strArr[0], sb.toString());
            }
        }
        Job.DefaultImpls.cancel$default((Job) this.zzb, (CancellationException) null, 1, (Object) null);
        return Result.m4794boximpl(Result.INSTANCE.createFailure(Unit.INSTANCE));
    }
}
