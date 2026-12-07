package com.heytap.sports.home.frag.badminton;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeVM$queryMonthTotalStat$1", f = "BadmintonHomeVM.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class BadmintonHomeVM$queryMonthTotalStat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ BadmintonHomeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadmintonHomeVM$queryMonthTotalStat$1(BadmintonHomeVM badmintonHomeVM, Continuation<? super BadmintonHomeVM$queryMonthTotalStat$1> continuation) {
        super(2, continuation);
        this.this$0 = badmintonHomeVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadmintonHomeVM$queryMonthTotalStat$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<Pair<Integer, Integer>> mutableLiveDataX = this.this$0.x();
            BadmintonHomeRepo badmintonHomeRepo = this.this$0.repository;
            long jR = this.this$0.r(System.currentTimeMillis());
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.L$0 = mutableLiveDataX;
            this.label = 1;
            Object objC = badmintonHomeRepo.c(jR, jCurrentTimeMillis, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objC;
            mutableLiveData = mutableLiveDataX;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData.postValue(obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BadmintonHomeVM$queryMonthTotalStat$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
