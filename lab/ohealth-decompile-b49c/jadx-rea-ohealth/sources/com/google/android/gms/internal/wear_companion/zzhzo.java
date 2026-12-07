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
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhzo extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ Ref.ObjectRef zzc;
    final /* synthetic */ zziaq zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzo(Ref.ObjectRef objectRef, zziaq zziaqVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = objectRef;
        this.zzd = zziaqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzo zzhzoVar = new zzhzo(this.zzc, this.zzd, continuation);
        zzhzoVar.zzb = obj;
        return zzhzoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzo) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            objectRef = (Ref.ObjectRef) this.zzb;
            ResultKt.throwOnFailure(obj);
            t = obj;
        } else {
            ResultKt.throwOnFailure(obj);
            DataItem dataItem = (DataItem) this.zzb;
            if (dataItem == null) {
                String str = zziar.zza;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Default watch face data item value = null", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next());
                    }
                }
                return Unit.INSTANCE;
            }
            Ref.ObjectRef objectRef2 = this.zzc;
            zziaq zziaqVar = this.zzd;
            this.zzb = objectRef2;
            this.zza = 1;
            Object objZzS = zziaqVar.zzS(dataItem, this);
            if (objZzS == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            t = objZzS;
        }
        objectRef.element = t;
        return Unit.INSTANCE;
    }
}
