package com.heytap.health.devicelog.feedback;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a;", "<anonymous>", "()Lcom/heytap/health/devicelog/feedback/a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.Feedback$submit$2", f = "DeviceFeedBack.kt", i = {}, l = {282, 284}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class Feedback$submit$2 extends SuspendLambda implements Function1<Continuation<? super a>, Object> {
    final /* synthetic */ FeedbackOption $fbOption;
    int label;
    final /* synthetic */ Feedback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Feedback$submit$2(FeedbackOption feedbackOption, Feedback feedback, Continuation<? super Feedback$submit$2> continuation) {
        super(1, continuation);
        this.$fbOption = feedbackOption;
        this.this$0 = feedback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Feedback$submit$2(this.$fbOption, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r5 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (a) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (a) obj;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$fbOption.getCollectLog()) {
            Feedback feedback = this.this$0;
            FeedbackOption feedbackOption = this.$fbOption;
            this.label = 2;
            obj = feedback.n(feedbackOption, this);
        } else {
            Feedback feedback2 = this.this$0;
            FeedbackOption feedbackOption2 = this.$fbOption;
            this.label = 1;
            obj = feedback2.v(feedbackOption2, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super a> continuation) {
        return ((Feedback$submit$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
