package com.heytap.device.sleep;

import com.heytap.health.protocol.dnd.DNDProto$DoNotDisturb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/protocol/dnd/DNDProto$DoNotDisturb;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.sleep.DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1", f = "DoNotDisturbManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DNDProto$DoNotDisturb>, Object> {
    int label;

    public DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1(Continuation<? super DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return DoNotDisturbRepository.INSTANCE.h();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DNDProto$DoNotDisturb> continuation) {
        return ((DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
