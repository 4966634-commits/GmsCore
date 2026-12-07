package com.heytap.health.menstrual_period.viewmodel;

import com.oplus.aiunit.vision.zzd;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.CycleRepository$flushPendingOvulationDeletions$1", f = "CycleRepository.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CycleRepository$flushPendingOvulationDeletions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<zzd> $distinctDeletions;
    int label;
    final /* synthetic */ CycleRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleRepository$flushPendingOvulationDeletions$1(CycleRepository cycleRepository, List<zzd> list, Continuation<? super CycleRepository$flushPendingOvulationDeletions$1> continuation) {
        super(2, continuation);
        this.this$0 = cycleRepository;
        this.$distinctDeletions = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleRepository$flushPendingOvulationDeletions$1(this.this$0, this.$distinctDeletions, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CycleRepository cycleRepository = this.this$0;
            List<zzd> list = this.$distinctDeletions;
            this.label = 1;
            if (cycleRepository.s(list, this) == coroutine_suspended) {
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
        return ((CycleRepository$flushPendingOvulationDeletions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
