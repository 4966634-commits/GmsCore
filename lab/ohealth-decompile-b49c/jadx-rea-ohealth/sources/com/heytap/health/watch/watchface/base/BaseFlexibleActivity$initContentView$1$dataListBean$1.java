package com.heytap.health.watch.watchface.base;

import com.heytap.health.watch.watchface.business.flexible.bean.b;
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

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watch.watchface.base.BaseFlexibleActivity$initContentView$1$dataListBean$1", f = "BaseFlexibleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseFlexibleActivity$initContentView$1$dataListBean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends b>>, Object> {
    int label;
    final /* synthetic */ BaseFlexibleActivity<V, P> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFlexibleActivity$initContentView$1$dataListBean$1(BaseFlexibleActivity<V, P> baseFlexibleActivity, Continuation<? super BaseFlexibleActivity$initContentView$1$dataListBean$1> continuation) {
        super(2, continuation);
        this.this$0 = baseFlexibleActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseFlexibleActivity$initContentView$1$dataListBean$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return ((BaseFlexiblePresenter) this.this$0.k).i0();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends b>> continuation) {
        return ((BaseFlexibleActivity$initContentView$1$dataListBean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
