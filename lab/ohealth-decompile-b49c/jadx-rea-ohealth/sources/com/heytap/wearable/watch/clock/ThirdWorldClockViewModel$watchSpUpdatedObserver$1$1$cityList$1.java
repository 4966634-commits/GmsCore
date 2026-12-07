package com.heytap.wearable.watch.clock;

import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1$cityList$1", f = "ThirdWorldClockViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1$cityList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WorldClockCityData>>, Object> {
    int label;

    public ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1$cityList$1(Continuation<? super ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1$cityList$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1$cityList$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends WorldClockCityData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<WorldClockCityData>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return WorldClockRepository.a.d();
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<WorldClockCityData>> continuation) {
        return ((ThirdWorldClockViewModel$watchSpUpdatedObserver$1$1$cityList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
