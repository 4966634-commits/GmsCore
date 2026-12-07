package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzecn extends SuspendLambda implements Function3 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzedm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzecn(zzedm zzedmVar, Continuation continuation) {
        super(3, continuation);
        this.zzb = zzedmVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        zzecn zzecnVar = new zzecn(this.zzb, (Continuation) obj3);
        zzecnVar.zza = (Throwable) obj2;
        return zzecnVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Throwable th = (Throwable) this.zza;
        if (th == null) {
            zzedm zzedmVar = this.zzb;
            String str = zzedm.zzn;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Stopping adaptive bridging for node ".concat(String.valueOf(zzedmVar.zzb.getId())), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
        } else {
            zzedm zzedmVar2 = this.zzb;
            String str2 = zzedm.zzn;
            if (Log.isLoggable(str2, 6)) {
                String id = zzedmVar2.zzb.getId();
                StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 53);
                sb.append("Adaptive bridging terminated unexpectedly for node ");
                sb.append(id);
                sb.append(". ");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), th);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
