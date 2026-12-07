package com.heytap.health.watchface.business.creation.category.template.preview;

import com.oplus.aiunit.vision.SmartTimeStyleMatchRequest;
import com.oplus.aiunit.vision.SmartTimeStyleMatchResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/nhj;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/nhj;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.DefaultSmartTimeStyleMatcher$match$2", f = "TemplateSmartTimeStyleCoordinator.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DefaultSmartTimeStyleMatcher$match$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SmartTimeStyleMatchResult>, Object> {
    final /* synthetic */ SmartTimeStyleMatchRequest $request;
    int label;
    final /* synthetic */ DefaultSmartTimeStyleMatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSmartTimeStyleMatcher$match$2(DefaultSmartTimeStyleMatcher defaultSmartTimeStyleMatcher, SmartTimeStyleMatchRequest smartTimeStyleMatchRequest, Continuation<? super DefaultSmartTimeStyleMatcher$match$2> continuation) {
        super(2, continuation);
        this.this$0 = defaultSmartTimeStyleMatcher;
        this.$request = smartTimeStyleMatchRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultSmartTimeStyleMatcher$match$2(this.this$0, this.$request, continuation);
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
        DefaultSmartTimeStyleMatcher defaultSmartTimeStyleMatcher = this.this$0;
        SmartTimeStyleMatchRequest smartTimeStyleMatchRequest = this.$request;
        this.label = 1;
        Object objF = defaultSmartTimeStyleMatcher.f(smartTimeStyleMatchRequest, this);
        return objF == coroutine_suspended ? coroutine_suspended : objF;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SmartTimeStyleMatchResult> continuation) {
        return ((DefaultSmartTimeStyleMatcher$match$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
