package com.heytap.health.hrv.viewmodel;

import com.heytap.health.hrv.model.StressDetailRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressDataAnalyzeVM$queryAndUpdateRank$1", f = "StressDataAnalyzeVM.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StressDataAnalyzeVM$queryAndUpdateRank$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $avgStatus;
    int label;
    final /* synthetic */ StressDataAnalyzeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDataAnalyzeVM$queryAndUpdateRank$1(StressDataAnalyzeVM stressDataAnalyzeVM, int i, Continuation<? super StressDataAnalyzeVM$queryAndUpdateRank$1> continuation) {
        super(2, continuation);
        this.this$0 = stressDataAnalyzeVM;
        this.$avgStatus = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressDataAnalyzeVM$queryAndUpdateRank$1(this.this$0, this.$avgStatus, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StressDetailRepository stressDetailRepository = this.this$0.mRepository;
            int i2 = this.$avgStatus;
            this.label = 1;
            obj = stressDetailRepository.h(i2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0._statusPercent.postValue(Boxing.boxInt(((Number) obj).intValue()));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressDataAnalyzeVM$queryAndUpdateRank$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
