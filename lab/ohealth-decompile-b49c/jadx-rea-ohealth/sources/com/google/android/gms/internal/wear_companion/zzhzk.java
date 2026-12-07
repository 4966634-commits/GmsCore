package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhzk extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ zziaq zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzk(Map map, zziaq zziaqVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = map;
        this.zzc = zziaqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzk zzhzkVar = new zzhzk(this.zzb, this.zzc, continuation);
        zzhzkVar.zza = obj;
        return zzhzkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzk) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        String path = dataItem.getUri().getPath();
        if (path != null) {
            this.zzb.put(path, this.zzc.zzO(dataItem));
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
