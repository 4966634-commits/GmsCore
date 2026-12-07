package com.heytap.health.hrv.ui.achievement;

import androidx.compose.runtime.MutableState;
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
@DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchMonthDetailFragmentV2$initView$1$1$1$4$2$1", f = "AchMonthDetailFragmentV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchMonthDetailFragmentV2$initView$1$1$1$4$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $dataReady;
    final /* synthetic */ MutableState<Boolean> $monthContentMounted$delegate;
    final /* synthetic */ MutableState<Boolean> $monthTabResumed$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchMonthDetailFragmentV2$initView$1$1$1$4$2$1(boolean z, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AchMonthDetailFragmentV2$initView$1$1$1$4$2$1> continuation) {
        super(2, continuation);
        this.$dataReady = z;
        this.$monthTabResumed$delegate = mutableState;
        this.$monthContentMounted$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchMonthDetailFragmentV2$initView$1$1$1$4$2$1(this.$dataReady, this.$monthTabResumed$delegate, this.$monthContentMounted$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$dataReady && AchMonthDetailFragmentV2.V0(this.$monthTabResumed$delegate)) {
            AchMonthDetailFragmentV2.R0(this.$monthContentMounted$delegate, true);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchMonthDetailFragmentV2$initView$1$1$1$4$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
