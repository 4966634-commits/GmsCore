package com.heytap.health.devicelog.feedback;

import com.heytap.health.devicelog.feedback.a;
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
@DebugMetadata(c = "com.heytap.health.devicelog.feedback.Feedback$sync$1", f = "DeviceFeedBack.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class Feedback$sync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FeedbackOption $fbOption;
    int label;
    final /* synthetic */ Feedback this$0;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/heytap/health/devicelog/feedback/a;", "<anonymous>", "()Lcom/heytap/health/devicelog/feedback/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.devicelog.feedback.Feedback$sync$1$1", f = "DeviceFeedBack.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.devicelog.feedback.Feedback$sync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super a>, Object> {
        final /* synthetic */ FeedbackOption $fbOption;
        Object L$0;
        int label;
        final /* synthetic */ Feedback this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FeedbackOption feedbackOption, Feedback feedback, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$fbOption = feedbackOption;
            this.this$0 = feedback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$fbOption, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FeedbackOption feedbackOption;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeedbackOption feedbackOption2 = this.$fbOption;
                Feedback feedback = this.this$0;
                this.L$0 = feedbackOption2;
                this.label = 1;
                Object objO = feedback.o(feedbackOption2, this);
                if (objO == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objO;
                feedbackOption = feedbackOption2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feedbackOption = (FeedbackOption) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return new a.LogkitOk(feedbackOption, (String) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super a> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Feedback$sync$1(Feedback feedback, FeedbackOption feedbackOption, Continuation<? super Feedback$sync$1> continuation) {
        super(2, continuation);
        this.this$0 = feedback;
        this.$fbOption = feedbackOption;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Feedback$sync$1(this.this$0, this.$fbOption, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Feedback feedback = this.this$0;
            FeedbackOption feedbackOption = this.$fbOption;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(feedbackOption, feedback, null);
            this.label = 1;
            if (feedback.w(feedbackOption, anonymousClass1, this) == coroutine_suspended) {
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
        return ((Feedback$sync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
