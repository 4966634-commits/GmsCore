package com.heytap.health.sunshine.ui.detail;

import androidx.compose.foundation.pager.PagerState;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.detail.VitaminDRouteActivity$VitaminHorizontalPager$1$1", f = "VitaminDRouteActivity.kt", i = {0}, l = {265}, m = "invokeSuspend", n = {TypedValues.AttributesType.S_TARGET}, s = {"I$0"})
/* loaded from: classes11.dex */
public final class VitaminDRouteActivity$VitaminHorizontalPager$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $pageCount;
    final /* synthetic */ PagerState $pagerState;
    int I$0;
    int label;
    final /* synthetic */ VitaminDRouteActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VitaminDRouteActivity$VitaminHorizontalPager$1$1(VitaminDRouteActivity vitaminDRouteActivity, int i, PagerState pagerState, Continuation<? super VitaminDRouteActivity$VitaminHorizontalPager$1$1> continuation) {
        super(2, continuation);
        this.this$0 = vitaminDRouteActivity;
        this.$pageCount = i;
        this.$pagerState = pagerState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VitaminDRouteActivity$VitaminHorizontalPager$1$1(this.this$0, this.$pageCount, this.$pagerState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iCoerceIn = RangesKt.coerceIn(((Number) this.this$0.mCurrentPageIndex.getValue()).intValue(), 0, this.$pageCount - 1);
            if (this.$pagerState.getCurrentPage() != iCoerceIn) {
                PagerState pagerState = this.$pagerState;
                this.I$0 = iCoerceIn;
                this.label = 1;
                if (PagerState.scrollToPage$default(pagerState, iCoerceIn, 0.0f, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
        return ((VitaminDRouteActivity$VitaminHorizontalPager$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
