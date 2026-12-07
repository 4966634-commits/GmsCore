package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataItemBuffer;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbjq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbjt zzb;
    final /* synthetic */ Function2 zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbjq(zzbjt zzbjtVar, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbjtVar;
        this.zzc = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbjq(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbjq) create((DataItemBuffer) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        DataItem dataItem = (DataItem) CollectionsKt.firstOrNull(this.zzb.zzb);
        if (dataItem != null) {
            Function2 function2 = this.zzc;
            this.zza = 1;
            Object objInvoke = function2.invoke(dataItem, this);
            if (objInvoke != coroutine_suspended) {
                return objInvoke;
            }
        } else {
            String str = zzbkc.zzd;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("No DataItem was found", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            Function2 function22 = this.zzc;
            this.zza = 2;
            Object objInvoke2 = function22.invoke(null, this);
            if (objInvoke2 != coroutine_suspended) {
                return objInvoke2;
            }
        }
        return coroutine_suspended;
    }
}
