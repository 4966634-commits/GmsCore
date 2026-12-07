package com.heytap.health.stress.viewmodel;

import com.heytap.databaseengine.model.stress.StressDataStat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.stress.viewmodel.StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1", f = "StressStoreViewModel.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StressDataStat>, Object> {
    int label;
    final /* synthetic */ StressStoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1(StressStoreViewModel stressStoreViewModel, Continuation<? super StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1> continuation) {
        super(2, continuation);
        this.this$0 = stressStoreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1(this.this$0, continuation);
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
        StressStoreViewModel stressStoreViewModel = this.this$0;
        this.label = 1;
        Object objV = stressStoreViewModel.v(this);
        return objV == coroutine_suspended ? coroutine_suspended : objV;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StressDataStat> continuation) {
        return ((StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
