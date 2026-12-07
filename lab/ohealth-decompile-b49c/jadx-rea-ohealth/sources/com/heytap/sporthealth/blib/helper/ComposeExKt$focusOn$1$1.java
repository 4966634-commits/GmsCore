package com.heytap.sporthealth.blib.helper;

import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "R", "Landroidx/compose/runtime/ProduceStateScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.helper.ComposeExKt$focusOn$1$1", f = "ComposeEx.kt", i = {0, 1}, l = {24, 25}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
final class ComposeExKt$focusOn$1$1 extends SuspendLambda implements Function2<ProduceStateScope<Object>, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineContext $context;
    final /* synthetic */ Flow<Object> $this_focusOn;
    final /* synthetic */ Function1<Object, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sporthealth.blib.helper.ComposeExKt$focusOn$1$1$2", f = "ComposeEx.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sporthealth.blib.helper.ComposeExKt$focusOn$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProduceStateScope<Object> $$this$produceState;
        final /* synthetic */ Flow<Object> $this_focusOn;
        final /* synthetic */ Function1<Object, Object> $transform;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sporthealth.blib.helper.ComposeExKt$focusOn$1$1$2$a */
        public static final class a<T> implements FlowCollector {
            public final /* synthetic */ ProduceStateScope<Object> i;
            public final /* synthetic */ Function1<T, Object> j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ProduceStateScope<Object> produceStateScope, Function1<? super T, Object> function1) {
                this.i = produceStateScope;
                this.j = function1;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                this.i.setValue(this.j.invoke(t));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow<Object> flow, ProduceStateScope<Object> produceStateScope, Function1<Object, Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_focusOn = flow;
            this.$$this$produceState = produceStateScope;
            this.$transform = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_focusOn, this.$$this$produceState, this.$transform, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Object> flow = this.$this_focusOn;
                a aVar = new a(this.$$this$produceState, this.$transform);
                this.label = 1;
                if (flow.collect(aVar, this) == coroutine_suspended) {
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ ProduceStateScope<Object> i;
        public final /* synthetic */ Function1<T, Object> j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ProduceStateScope<Object> produceStateScope, Function1<? super T, Object> function1) {
            this.i = produceStateScope;
            this.j = function1;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            this.i.setValue(this.j.invoke(t));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeExKt$focusOn$1$1(CoroutineContext coroutineContext, Flow<Object> flow, Function1<Object, Object> function1, Continuation<? super ComposeExKt$focusOn$1$1> continuation) {
        super(2, continuation);
        this.$context = coroutineContext;
        this.$this_focusOn = flow;
        this.$transform = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComposeExKt$focusOn$1$1 composeExKt$focusOn$1$1 = new ComposeExKt$focusOn$1$1(this.$context, this.$this_focusOn, this.$transform, continuation);
        composeExKt$focusOn$1$1.L$0 = obj;
        return composeExKt$focusOn$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Object> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ComposeExKt$focusOn$1$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r8.collect(r2, r7) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r2, r7) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$context, EmptyCoroutineContext.INSTANCE)) {
                Flow<Object> flow = this.$this_focusOn;
                a aVar = new a(produceStateScope, this.$transform);
                this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
                this.label = 1;
            } else {
                CoroutineContext coroutineContext = this.$context;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_focusOn, produceStateScope, this.$transform, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(produceStateScope);
                this.label = 2;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
