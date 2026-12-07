package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhzq extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zziaq zzb;
    final /* synthetic */ Map zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzq(zziaq zziaqVar, Map map, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziaqVar;
        this.zzc = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzq zzhzqVar = new zzhzq(this.zzb, this.zzc, continuation);
        zzhzqVar.zza = obj;
        return zzhzqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzq) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzjkj {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        if (dataItem.getUri().getPath() != null) {
            zziaq zziaqVar = this.zzb;
            Object objFreeze = dataItem.freeze();
            Intrinsics.checkNotNullExpressionValue(objFreeze, "freeze(...)");
            zzhyr zzhyrVarZzQ = zziaqVar.zzQ((DataItem) objFreeze);
            this.zzc.put(Boxing.boxInt(zzhyrVarZzQ.zza()), zzhyrVarZzQ);
        } else {
            String str = zziar.zza;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(String.valueOf(dataItem).length() + 24);
                dataItem.toString();
                Iterator<String> it = StringsKt.chunked("Null path for dataItem: ".concat(String.valueOf(dataItem)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
