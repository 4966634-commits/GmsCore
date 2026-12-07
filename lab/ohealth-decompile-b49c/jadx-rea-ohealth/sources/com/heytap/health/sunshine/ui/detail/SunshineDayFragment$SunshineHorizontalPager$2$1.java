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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.detail.SunshineDayFragment$SunshineHorizontalPager$2$1", f = "SunshineDayFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSunshineDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineDayFragment.kt\ncom/heytap/health/sunshine/ui/detail/SunshineDayFragment$SunshineHorizontalPager$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineDayFragment$SunshineHorizontalPager$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $pageCount;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ List<SunshineStat> $stats;
    int label;
    final /* synthetic */ SunshineDayFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineDayFragment$SunshineHorizontalPager$2$1(List<SunshineStat> list, PagerState pagerState, int i, SunshineDayFragment sunshineDayFragment, Continuation<? super SunshineDayFragment$SunshineHorizontalPager$2$1> continuation) {
        super(2, continuation);
        this.$stats = list;
        this.$pagerState = pagerState;
        this.$pageCount = i;
        this.this$0 = sunshineDayFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SunshineDayFragment$SunshineHorizontalPager$2$1(this.$stats, this.$pagerState, this.$pageCount, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$stats.isEmpty()) {
            return Unit.INSTANCE;
        }
        int iCoerceIn = RangesKt.coerceIn(this.$pagerState.getSettledPage(), 0, RangesKt.coerceAtLeast(this.$pageCount - 1, 0));
        if (((Number) this.this$0.mCurrentPageIndex.getValue()).intValue() != iCoerceIn) {
            this.this$0.mCurrentPageIndex.setValue(Boxing.boxInt(iCoerceIn));
        }
        this.this$0.mLocalDate = z45.t(h55.a(((SunshineStat) CollectionsKt.first((List) this.$stats)).getDate())).plusDays(iCoerceIn);
        MutableState mutableState = this.this$0.mDateTitle;
        String strS = i55.s(this.this$0.mLocalDate);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        mutableState.setValue(strS);
        this.this$0.mDateStepPair.setValue(new Pair(Boxing.boxBoolean(iCoerceIn > 0), Boxing.boxBoolean(iCoerceIn < this.$pageCount - 1)));
        SunshineStat sunshineStat = (SunshineStat) CollectionsKt.getOrNull(this.$stats, iCoerceIn);
        if (sunshineStat != null) {
            this.this$0.mCurrentStat.setValue(sunshineStat);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SunshineDayFragment$SunshineHorizontalPager$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
