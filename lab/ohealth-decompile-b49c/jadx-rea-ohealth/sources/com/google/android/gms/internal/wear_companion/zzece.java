package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
final class zzece extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Flow zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzece(Flow flow, Continuation continuation) {
        super(2, continuation);
        this.zzb = flow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Duration zzb(Ref.ObjectRef objectRef, zzedq zzedqVar) {
        long jZzf;
        zzedq old = (zzedq) objectRef.element;
        if (old != null) {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(zzedqVar, "new");
            jZzf = (Intrinsics.areEqual(old.zzd(), zzedqVar.zzd()) && old.zza() == zzedqVar.zza()) ? zzedqVar.zzf() : Duration.INSTANCE.m6304getZEROUwyO8pc();
        }
        objectRef.element = zzedqVar;
        String str = zzedm.zzn;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Debouncing for ".concat(String.valueOf(Duration.m6253toStringimpl(jZzf))), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        return Duration.m6211boximpl(jZzf);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzece zzeceVar = new zzece(this.zzb, continuation);
        zzeceVar.zzc = obj;
        return zzeceVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzece) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            FlowCollector flowCollector = (FlowCollector) this.zzc;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Flow flowDebounceDuration = FlowKt.debounceDuration(this.zzb, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzecd
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    return zzece.zzb(objectRef, (zzedq) obj2);
                }
            });
            this.zza = 1;
            if (FlowKt.emitAll(flowCollector, flowDebounceDuration, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
