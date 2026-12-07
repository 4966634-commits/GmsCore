package com.heytap.health.homev4.cards.timeline;

import com.heytap.databaseengine.model.snore.OsaResultBean;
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

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineSleep$fetchData$2$snoreResultAsync$1", f = "TimelineSleep.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TimelineSleep$fetchData$2$snoreResultAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends OsaResultBean>>, Object> {
    int label;
    final /* synthetic */ TimelineSleep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineSleep$fetchData$2$snoreResultAsync$1(TimelineSleep timelineSleep, Continuation<? super TimelineSleep$fetchData$2$snoreResultAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = timelineSleep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimelineSleep$fetchData$2$snoreResultAsync$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TimelineSleep timelineSleep = this.this$0;
        this.label = 1;
        Object objP = timelineSleep.p(this);
        return objP == coroutine_suspended ? coroutine_suspended : objP;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends OsaResultBean>> continuation) {
        return ((TimelineSleep$fetchData$2$snoreResultAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
