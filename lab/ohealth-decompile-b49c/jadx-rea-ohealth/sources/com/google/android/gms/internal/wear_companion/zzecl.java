package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzecl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzedm zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzecl(zzedm zzedmVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzedmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzecl zzeclVar = new zzecl(this.zzb, continuation);
        zzeclVar.zzc = obj;
        return zzeclVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzecl) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzc;
            zzedm zzedmVar = this.zzb;
            String str = zzedm.zzn;
            if (Log.isLoggable(str, 4)) {
                String id = zzedmVar.zzb.getId();
                StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 59);
                sb.append("Starting adaptive bridging for node ");
                sb.append(id);
                sb.append(". Sending empty update.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzwf zzwfVarZza = zzwf.zza.zza(zzwd.zzc());
            zzwfVarZza.zzc(zzyu.zza.zza(zzys.zzb()).zza());
            zzwh builder = zzwi.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.zza(true);
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzwfVarZza.zzf((zzwi) zzjjoVarZzR);
            zzwd zzwdVarZza = zzwfVarZza.zza();
            this.zza = 1;
            if (flowCollector.emit(zzwdVarZza, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
