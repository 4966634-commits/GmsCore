package com.heytap.health.base.sp;

import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.base.sp.MultiProgressDataStoreRepository$runBlockingInner$2", f = "MultiProgressDataStoreRepository.kt", i = {0}, l = {654}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class MultiProgressDataStoreRepository$runBlockingInner$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<CoroutineScope, Continuation<? super T>, Object> $block;
    final /* synthetic */ Object $lock;
    final /* synthetic */ Ref.ObjectRef<T> $result;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiProgressDataStoreRepository$runBlockingInner$2(Ref.ObjectRef<T> objectRef, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, Object obj, Continuation<? super MultiProgressDataStoreRepository$runBlockingInner$2> continuation) {
        super(2, continuation);
        this.$result = objectRef;
        this.$block = function2;
        this.$lock = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiProgressDataStoreRepository$runBlockingInner$2 multiProgressDataStoreRepository$runBlockingInner$2 = new MultiProgressDataStoreRepository$runBlockingInner$2(this.$result, this.$block, this.$lock, continuation);
        multiProgressDataStoreRepository$runBlockingInner$2.L$0 = obj;
        return multiProgressDataStoreRepository$runBlockingInner$2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        T t;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.o("DataStoreRepository", "block executing");
                Ref.ObjectRef objectRef2 = this.$result;
                Function2<CoroutineScope, Continuation<? super T>, Object> function2 = this.$block;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = objectRef2;
                this.label = 1;
                Object objInvoke = function2.invoke(coroutineScope, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                t = objInvoke;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$1;
                ResultKt.throwOnFailure(obj);
                t = obj;
            }
            objectRef.element = t;
            Object obj2 = this.$lock;
            synchronized (obj2) {
                obj2.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
            f2b.c("DataStoreRepository", "coroutineScope result " + this.$result.element);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Object obj3 = this.$lock;
            synchronized (obj3) {
                obj3.notifyAll();
                Unit unit2 = Unit.INSTANCE;
                throw th;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MultiProgressDataStoreRepository$runBlockingInner$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
