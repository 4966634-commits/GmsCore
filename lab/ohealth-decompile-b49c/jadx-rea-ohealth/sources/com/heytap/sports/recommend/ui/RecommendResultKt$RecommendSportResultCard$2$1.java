package com.heytap.sports.recommend.ui;

import androidx.compose.runtime.State;
import com.oplus.aiunit.vision.RecommendSportResultBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.ui.RecommendResultKt$RecommendSportResultCard$2$1", f = "RecommendResult.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RecommendResultKt$RecommendSportResultCard$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<RecommendSportResultBean> $curBean$delegate;
    final /* synthetic */ Function1<RecommendSportResultBean, Unit> $onCurrentSportChanged;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendResultKt$RecommendSportResultCard$2$1(Function1<? super RecommendSportResultBean, Unit> function1, State<RecommendSportResultBean> state, Continuation<? super RecommendResultKt$RecommendSportResultCard$2$1> continuation) {
        super(2, continuation);
        this.$onCurrentSportChanged = function1;
        this.$curBean$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendResultKt$RecommendSportResultCard$2$1(this.$onCurrentSportChanged, this.$curBean$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1<RecommendSportResultBean, Unit> function1 = this.$onCurrentSportChanged;
        if (function1 != null) {
            function1.invoke(RecommendResultKt.H(this.$curBean$delegate));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendResultKt$RecommendSportResultCard$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
