package com.heytap.health.insight.singledimen.hrv;

import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.health.hrv.HrvService;
import com.oplus.aiunit.vision.HrvDateRangeStat;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.singledimen.hrv.HrvModuleLogic$countContentLogic$monthJob$1", f = "HrvModuleLogic.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HrvModuleLogic$countContentLogic$monthJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RelativeDateRange $monthDateRange;
    final /* synthetic */ Ref.ObjectRef<HrvDateRangeStat> $monthStat;
    Object L$0;
    int label;
    final /* synthetic */ HrvModuleLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvModuleLogic$countContentLogic$monthJob$1(Ref.ObjectRef<HrvDateRangeStat> objectRef, HrvModuleLogic hrvModuleLogic, RelativeDateRange relativeDateRange, Continuation<? super HrvModuleLogic$countContentLogic$monthJob$1> continuation) {
        super(2, continuation);
        this.$monthStat = objectRef;
        this.this$0 = hrvModuleLogic;
        this.$monthDateRange = relativeDateRange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HrvModuleLogic$countContentLogic$monthJob$1(this.$monthStat, this.this$0, this.$monthDateRange, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref.ObjectRef<HrvDateRangeStat> objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<HrvDateRangeStat> objectRef2 = this.$monthStat;
            HrvService hrvServiceE = this.this$0.e();
            RelativeDateRange relativeDateRange = this.$monthDateRange;
            this.L$0 = objectRef2;
            this.label = 1;
            Object objY2 = hrvServiceE.Y2(relativeDateRange, this);
            if (objY2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = objY2;
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            t = obj;
        }
        objectRef.element = t;
        f2b.c("HrvModuleLogic", "monthDateRange " + ThreadUtils.getName());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HrvModuleLogic$countContentLogic$monthJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
