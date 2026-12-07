package com.heytap.health.base.utils;

import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.z2h;
import kotlin.Metadata;
import kotlin.Result;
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
@DebugMetadata(c = "com.heytap.health.base.utils.AsyncResultCoroutine$toObservable$1$1", f = "AsyncResult.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
final class AsyncResultCoroutine$toObservable$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ add<z2h<Object>> $emitter;
    int label;
    final /* synthetic */ AsyncResultCoroutine<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncResultCoroutine$toObservable$1$1(AsyncResultCoroutine<Object> asyncResultCoroutine, add<z2h<Object>> addVar, Continuation<? super AsyncResultCoroutine$toObservable$1$1> continuation) {
        super(2, continuation);
        this.this$0 = asyncResultCoroutine;
        this.$emitter = addVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(add addVar, Result result) {
        addVar.onNext(new z2h(result.getValue()));
        addVar.onComplete();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncResultCoroutine$toObservable$1$1(this.this$0, this.$emitter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = this.this$0.block;
            final add<z2h<Object>> addVar = this.$emitter;
            Function1 function1 = new Function1() { // from class: com.heytap.health.base.utils.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return AsyncResultCoroutine$toObservable$1$1.invokeSuspend$lambda$0(addVar, (Result) obj2);
                }
            };
            this.label = 1;
            if (function2.invoke(function1, this) == coroutine_suspended) {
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
        return ((AsyncResultCoroutine$toObservable$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
