package com.heytap.wearable.watch.clock;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.heytap.wearable.watch.clock.ThirdWorldClockViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$loadWorldClockList$1", f = "ThirdWorldClockViewModel.kt", i = {}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel$loadWorldClockList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThirdWorldClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdWorldClockViewModel$loadWorldClockList$1(ThirdWorldClockViewModel thirdWorldClockViewModel, Continuation<? super ThirdWorldClockViewModel$loadWorldClockList$1> continuation) {
        super(2, continuation);
        this.this$0 = thirdWorldClockViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldClockViewModel$loadWorldClockList$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ThirdWorldClockViewModel$loadWorldClockList$1$cityList$1 thirdWorldClockViewModel$loadWorldClockList$1$cityList$1 = new ThirdWorldClockViewModel$loadWorldClockList$1$cityList$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(io2, thirdWorldClockViewModel$loadWorldClockList$1$cityList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        if (Intrinsics.areEqual(this.this$0.clockInstalled, Boxing.boxBoolean(false)) || this.this$0.E()) {
            this.this$0._uiState.setValue(ThirdWorldClockViewModel.c.i.a);
            return Unit.INSTANCE;
        }
        this.this$0._uiState.setValue(list.isEmpty() ? ThirdWorldClockViewModel.c.e.a : new ThirdWorldClockViewModel.c.Content(list));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThirdWorldClockViewModel$loadWorldClockList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
