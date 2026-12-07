package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzeio implements FlowCollector {
    final /* synthetic */ FlowCollector zza;

    public zzeio(FlowCollector flowCollector) {
        this.zza = flowCollector;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) throws zzjkj {
        zzein zzeinVar;
        if (continuation instanceof zzein) {
            zzeinVar = (zzein) continuation;
            int i = zzeinVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeinVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzeinVar = new zzein(this, continuation);
            }
        }
        Object obj2 = zzeinVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeinVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            MessageEvent messageEvent = (MessageEvent) obj;
            zzaac zzaacVarZze = zzaac.zze(messageEvent.getData());
            Intrinsics.checkNotNullExpressionValue(zzaacVarZze, "parseFrom(...)");
            String sourceNodeId = messageEvent.getSourceNodeId();
            Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
            zzeim zzeimVar = new zzeim(zzaacVarZze, sourceNodeId, messageEvent.getRequestId());
            zzeinVar.zzb = 1;
            if (flowCollector.emit(zzeimVar, zzeinVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
