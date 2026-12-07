package com.heytap.health.menstrual_period.net;

import com.google.gson.Gson;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.oplus.aiunit.vision.fl4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.net.CycleNetRepository$syncCycleSetting$1", f = "CycleNetRepository.kt", i = {0}, l = {167}, m = "invokeSuspend", n = {"gson"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class CycleNetRepository$syncCycleSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ CycleNetRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleNetRepository$syncCycleSetting$1(CycleNetRepository cycleNetRepository, Continuation<? super CycleNetRepository$syncCycleSetting$1> continuation) {
        super(2, continuation);
        this.this$0 = cycleNetRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleNetRepository$syncCycleSetting$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String json = new Gson().toJson(fl4.INSTANCE.q());
            CycleNetRepository cycleNetRepository = this.this$0;
            CycleNetRepository.SyncDataType syncDataType = CycleNetRepository.SyncDataType.SETTING;
            Intrinsics.checkNotNull(json);
            this.L$0 = SpillingKt.nullOutSpilledVariable(json);
            this.label = 1;
            if (cycleNetRepository.s(syncDataType, json, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CycleNetRepository$syncCycleSetting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
