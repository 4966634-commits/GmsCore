package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzewk extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzewo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzewk(zzewo zzewoVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzewoVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzewk zzewkVar = new zzewk(this.zzb, continuation);
        zzewkVar.zza = obj;
        return zzewkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzewk) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        if (dataItem != null) {
            try {
                return this.zzb.zza.zzh(dataItem);
            } catch (RuntimeException e) {
                String str = zzewp.zza;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("Failed to parse data item", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next(), e);
                    }
                }
            }
        }
        return null;
    }
}
