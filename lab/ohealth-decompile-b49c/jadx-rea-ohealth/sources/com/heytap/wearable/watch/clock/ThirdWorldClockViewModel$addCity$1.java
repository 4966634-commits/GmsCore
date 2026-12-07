package com.heytap.wearable.watch.clock;

import com.heytap.wearable.watch.clock.ThirdWorldClockViewModel;
import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$addCity$1", f = "ThirdWorldClockViewModel.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel$addCity$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WorldClockCityData $city;
    int label;
    final /* synthetic */ ThirdWorldClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdWorldClockViewModel$addCity$1(ThirdWorldClockViewModel thirdWorldClockViewModel, WorldClockCityData worldClockCityData, Continuation<? super ThirdWorldClockViewModel$addCity$1> continuation) {
        super(2, continuation);
        this.this$0 = thirdWorldClockViewModel;
        this.$city = worldClockCityData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldClockViewModel$addCity$1(this.this$0, this.$city, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ThirdWorldClockViewModel$addCity$1$addResult$1 thirdWorldClockViewModel$addCity$1$addResult$1 = new ThirdWorldClockViewModel$addCity$1$addResult$1(this.$city, this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, thirdWorldClockViewModel$addCity$1$addResult$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ThirdWorldClockViewModel.a aVar = (ThirdWorldClockViewModel.a) obj;
        if (aVar instanceof ThirdWorldClockViewModel.a.C0499a) {
            this.this$0._uiState.setValue(ThirdWorldClockViewModel.c.a.a);
        } else if (aVar instanceof ThirdWorldClockViewModel.a.b) {
            this.this$0._uiState.setValue(ThirdWorldClockViewModel.c.b.a);
        } else {
            if (!(aVar instanceof ThirdWorldClockViewModel.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            ThirdWorldClockViewModel.a.Success success = (ThirdWorldClockViewModel.a.Success) aVar;
            this.this$0._uiState.setValue(success.a().isEmpty() ? ThirdWorldClockViewModel.c.e.a : new ThirdWorldClockViewModel.c.SendToWatch(success.a()));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThirdWorldClockViewModel$addCity$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
