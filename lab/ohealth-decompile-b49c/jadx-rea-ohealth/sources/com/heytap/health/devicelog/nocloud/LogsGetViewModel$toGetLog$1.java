package com.heytap.health.devicelog.nocloud;

import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.oplus.aiunit.vision.tr9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicelog.nocloud.LogsGetViewModel$toGetLog$1", f = "LogsGetViewModel.kt", i = {0}, l = {38}, m = "invokeSuspend", n = {"fbOption"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class LogsGetViewModel$toGetLog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $logName;
    Object L$0;
    int label;
    final /* synthetic */ LogsGetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogsGetViewModel$toGetLog$1(String str, LogsGetViewModel logsGetViewModel, Continuation<? super LogsGetViewModel$toGetLog$1> continuation) {
        super(2, continuation);
        this.$logName = str;
        this.this$0 = logsGetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LogsGetViewModel$toGetLog$1(this.$logName, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FeedbackOption feedbackOption = new FeedbackOption(null, null, null, 0L, null, CollectionsKt.listOf(this.$logName), null, null, null, true, null, null, 3551, null);
            this.this$0.f0().setValue(feedbackOption);
            tr9 tr9VarE0 = this.this$0.e0();
            this.L$0 = SpillingKt.nullOutSpilledVariable(feedbackOption);
            this.label = 1;
            if (tr9VarE0.b(feedbackOption, this) == coroutine_suspended) {
                return coroutine_suspended;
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
        return ((LogsGetViewModel$toGetLog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
