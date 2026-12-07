package com.heytap.health.devicemanagerimpl.manager;

import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.manager.ConScope$launchWithCancelPrevious$1", f = "ConScope.kt", i = {0, 0}, l = {38}, m = "invokeSuspend", n = {"$this$launch", "$i$a$-runCatching-ConScope$launchWithCancelPrevious$1$1"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class ConScope$launchWithCancelPrevious$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ String $reason;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ConScope$launchWithCancelPrevious$1(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, String str, Continuation<? super ConScope$launchWithCancelPrevious$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ConScope$launchWithCancelPrevious$1 conScope$launchWithCancelPrevious$1 = new ConScope$launchWithCancelPrevious$1(this.$block, this.$reason, continuation);
        conScope$launchWithCancelPrevious$1.L$0 = obj;
        return conScope$launchWithCancelPrevious$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = this.$block;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        String str = this.$reason;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b("ConScope", "launchWithCancelPrevious faile " + thM4892exceptionOrNullimpl.getMessage() + ",reason:" + str);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConScope$launchWithCancelPrevious$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
