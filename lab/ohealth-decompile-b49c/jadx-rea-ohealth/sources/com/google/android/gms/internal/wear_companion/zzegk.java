package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzegk extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;

    public zzegk(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzegk zzegkVar = new zzegk(continuation);
        zzegkVar.zza = obj;
        return zzegkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzegk) create((zzegc) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzegc zzegcVar = (zzegc) this.zza;
        zzegcVar.zzz();
        String str = zzehb.zzf;
        if (Log.isLoggable(str, 4)) {
            String strZzb = zzegcVar.zzb();
            String strZza = zzegcVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 25 + String.valueOf(strZza).length() + 2);
            sb.append("Released controller ID=");
            sb.append(strZzb);
            sb.append(" (");
            sb.append(strZza);
            sb.append(").");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return Unit.INSTANCE;
    }
}
