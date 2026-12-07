package com.heytap.wearable.watch.clock.model;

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

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/wearable/watch/clock/model/TimeZoneCityItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.model.ThirdWorldAddCityActivity$loadCities$1$refreshed$1", f = "ThirdWorldAddCityActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ThirdWorldAddCityActivity$loadCities$1$refreshed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TimeZoneCityItem>>, Object> {
    int label;

    public ThirdWorldAddCityActivity$loadCities$1$refreshed$1(Continuation<? super ThirdWorldAddCityActivity$loadCities$1$refreshed$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldAddCityActivity$loadCities$1$refreshed$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TimeZoneCityItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TimeZoneCityItem>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return TimeZoneCityProvider.u(TimeZoneCityProvider.a, null, 1, null);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TimeZoneCityItem>> continuation) {
        return ((ThirdWorldAddCityActivity$loadCities$1$refreshed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
