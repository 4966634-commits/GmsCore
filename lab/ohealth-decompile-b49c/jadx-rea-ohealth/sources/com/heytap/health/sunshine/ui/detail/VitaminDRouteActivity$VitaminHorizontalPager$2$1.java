package com.heytap.health.sunshine.ui.detail;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.z45;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.detail.VitaminDRouteActivity$VitaminHorizontalPager$2$1", f = "VitaminDRouteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VitaminDRouteActivity$VitaminHorizontalPager$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $pageCount;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ List<SunshineStat> $stats;
    int label;
    final /* synthetic */ VitaminDRouteActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VitaminDRouteActivity$VitaminHorizontalPager$2$1(List<SunshineStat> list, VitaminDRouteActivity vitaminDRouteActivity, PagerState pagerState, int i, Continuation<? super VitaminDRouteActivity$VitaminHorizontalPager$2$1> continuation) {
        super(2, continuation);
        this.$stats = list;
        this.this$0 = vitaminDRouteActivity;
        this.$pagerState = pagerState;
        this.$pageCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VitaminDRouteActivity$VitaminHorizontalPager$2$1(this.$stats, this.this$0, this.$pagerState, this.$pageCount, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$stats.isEmpty()) {
            this.this$0.mLocalDate = z45.t(h55.a(((SunshineStat) CollectionsKt.first((List) this.$stats)).getDate())).plusDays(this.$pagerState.getCurrentPage());
            MutableState mutableState = this.this$0.mDateTitle;
            String strS = i55.s(this.this$0.mLocalDate);
            Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
            mutableState.setValue(strS);
            this.this$0.mDateStepPair.setValue(new Pair(Boxing.boxBoolean(this.$pagerState.getCurrentPage() > 0), Boxing.boxBoolean(this.$pagerState.getCurrentPage() < this.$pageCount - 1)));
            this.this$0.mCurrentPageIndex.setValue(Boxing.boxInt(this.$pagerState.getCurrentPage()));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VitaminDRouteActivity$VitaminHorizontalPager$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
