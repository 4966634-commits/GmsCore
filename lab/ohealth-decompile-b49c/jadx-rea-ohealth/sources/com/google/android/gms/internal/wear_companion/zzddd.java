package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzddd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Function1 zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzddd(Function1 function1, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = function1;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzddd(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzddd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
                this = this;
            } else {
                ResultKt.throwOnFailure(obj);
                Function1 function1 = this.zzb;
                this.zza = 1;
                Object objInvoke = function1.invoke(this);
                this = objInvoke;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String str = this.zzc;
            String strZzd = zzdgx.zzd();
            if (Log.isLoggable(strZzd, 6)) {
                Iterator<String> it = StringsKt.chunked("failed to perform database operation ".concat(str), 4064 - strZzd.length()).iterator();
                while (it.hasNext()) {
                    Log.e(strZzd, it.next(), e2);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
