package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhzu extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zziaq zzc;
    final /* synthetic */ List zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzu(zziaq zziaqVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzc = zziaqVar;
        this.zzd = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzu zzhzuVar = new zzhzu(this.zzc, this.zzd, continuation);
        zzhzuVar.zzb = obj;
        return zzhzuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzu) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhys zzhysVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzhysVar = (zzhys) obj;
            if (zzhysVar != null) {
                this.zzd.add(zzhysVar);
            }
        } else {
            zzbjb zzbjbVar = (zzbjb) this.zzb;
            if (zzbjbVar.zza().getPath() != null) {
                zziaq zziaqVar = this.zzc;
                this.zza = 1;
                obj = zziaqVar.zzP(zzbjbVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzhysVar = (zzhys) obj;
                if (zzhysVar != null) {
                }
            } else {
                String str = zziar.zza;
                if (Log.isLoggable(str, 6)) {
                    new StringBuilder(String.valueOf(zzbjbVar).length() + 24);
                    zzbjbVar.toString();
                    Iterator<String> it = StringsKt.chunked("Null path for dataItem: ".concat(String.valueOf(zzbjbVar)), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next());
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
