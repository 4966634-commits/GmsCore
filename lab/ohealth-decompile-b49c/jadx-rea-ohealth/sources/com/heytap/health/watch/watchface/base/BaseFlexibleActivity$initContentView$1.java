package com.heytap.health.watch.watchface.base;

import android.view.View;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.base.BaseFlexibleActivity$initContentView$1", f = "BaseFlexibleActivity.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBaseFlexibleActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFlexibleActivity.kt\ncom/heytap/health/watch/watchface/base/BaseFlexibleActivity$initContentView$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,506:1\n1869#2,2:507\n*S KotlinDebug\n*F\n+ 1 BaseFlexibleActivity.kt\ncom/heytap/health/watch/watchface/base/BaseFlexibleActivity$initContentView$1\n*L\n148#1:507,2\n*E\n"})
/* loaded from: classes2.dex */
public final class BaseFlexibleActivity$initContentView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseFlexibleActivity<V, P> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFlexibleActivity$initContentView$1(BaseFlexibleActivity<V, P> baseFlexibleActivity, Continuation<? super BaseFlexibleActivity$initContentView$1> continuation) {
        super(2, continuation);
        this.this$0 = baseFlexibleActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseFlexibleActivity$initContentView$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            BaseFlexibleActivity$initContentView$1$dataListBean$1 baseFlexibleActivity$initContentView$1$dataListBean$1 = new BaseFlexibleActivity$initContentView$1$dataListBean$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, baseFlexibleActivity$initContentView$1$dataListBean$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<b> list = (List) obj;
        if (!list.isEmpty()) {
            this.this$0.kb().removeAllViews();
            BaseFlexibleActivity<V, P> baseFlexibleActivity = this.this$0;
            for (b bVar : list) {
                View viewJb = baseFlexibleActivity.jb(bVar);
                if (viewJb != null) {
                    baseFlexibleActivity.kb().addView(viewJb);
                    baseFlexibleActivity.ob().put(bVar.getTag(), viewJb);
                } else {
                    View viewFb = baseFlexibleActivity.fb(bVar);
                    if (viewFb != null) {
                        baseFlexibleActivity.kb().addView(viewFb);
                        baseFlexibleActivity.ob().put(bVar.getTag(), viewFb);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseFlexibleActivity$initContentView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
