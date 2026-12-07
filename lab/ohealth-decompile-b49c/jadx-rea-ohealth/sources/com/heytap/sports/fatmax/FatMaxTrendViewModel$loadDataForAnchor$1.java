package com.heytap.sports.fatmax;

import com.oplus.aiunit.vision.FatMaxTrendPageData;
import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxTrendViewModel$loadDataForAnchor$1", f = "FatMaxTrendViewModel.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class FatMaxTrendViewModel$loadDataForAnchor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $anchor;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FatMaxTrendViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxTrendViewModel$loadDataForAnchor$1(FatMaxTrendViewModel fatMaxTrendViewModel, LocalDate localDate, Continuation<? super FatMaxTrendViewModel$loadDataForAnchor$1> continuation) {
        super(2, continuation);
        this.this$0 = fatMaxTrendViewModel;
        this.$anchor = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FatMaxTrendViewModel$loadDataForAnchor$1 fatMaxTrendViewModel$loadDataForAnchor$1 = new FatMaxTrendViewModel$loadDataForAnchor$1(this.this$0, this.$anchor, continuation);
        fatMaxTrendViewModel$loadDataForAnchor$1.L$0 = obj;
        return fatMaxTrendViewModel$loadDataForAnchor$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FatMaxRepository fatMaxRepository = this.this$0.repository;
            FatMaxTrendPage page = this.this$0.getPage();
            LocalDate localDate = this.$anchor;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = fatMaxRepository.o(page, localDate, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FatMaxTrendPageData fatMaxTrendPageData = (FatMaxTrendPageData) obj;
        if (!CoroutineScopeKt.isActive(coroutineScope) || !Intrinsics.areEqual(this.this$0._anchorDate.getValue(), this.$anchor)) {
            return Unit.INSTANCE;
        }
        this.this$0._pageData.postValue(fatMaxTrendPageData);
        f2b.o("FatMaxTrendViewModel", "loadData page=" + this.this$0.getPage() + " anchor=" + this.$anchor + " chartSize=" + fatMaxTrendPageData.a().size() + " current=" + fatMaxTrendPageData.getEvaluateCurrentHr() + " compare=" + fatMaxTrendPageData.getEvaluateCompareHr());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FatMaxTrendViewModel$loadDataForAnchor$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
