package com.heytap.health.base.ui;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.f2b;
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
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.base.ui.ViewPager2Helper$relayout$1", f = "ViewPager2Helper.kt", i = {0}, l = {34}, m = "invokeSuspend", n = {"temp"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class ViewPager2Helper$relayout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ViewPager2Helper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2Helper$relayout$1(ViewPager2Helper viewPager2Helper, Continuation<? super ViewPager2Helper$relayout$1> continuation) {
        super(2, continuation);
        this.this$0 = viewPager2Helper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewPager2Helper$relayout$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewPager2 viewPager2 = (ViewPager2) this.this$0.viewPager2.get();
            Integer numBoxInt = viewPager2 != null ? Boxing.boxInt(viewPager2.getCurrentItem()) : null;
            if (numBoxInt == null || numBoxInt.intValue() == 0) {
                f2b.o("ViewPager2Helper", "relayout: page = 0");
                return Unit.INSTANCE;
            }
            ViewPager2 viewPager22 = (ViewPager2) this.this$0.viewPager2.get();
            if (viewPager22 != null) {
                viewPager22.setCurrentItem(0);
            }
            f2b.o("ViewPager2Helper", "relayout: page " + numBoxInt + " to 0");
            this.L$0 = numBoxInt;
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            num = numBoxInt;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ViewPager2 viewPager23 = (ViewPager2) this.this$0.viewPager2.get();
        if (viewPager23 != null) {
            viewPager23.setCurrentItem(num.intValue(), false);
        }
        f2b.o("ViewPager2Helper", "relayout: page 0 to " + num);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ViewPager2Helper$relayout$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
