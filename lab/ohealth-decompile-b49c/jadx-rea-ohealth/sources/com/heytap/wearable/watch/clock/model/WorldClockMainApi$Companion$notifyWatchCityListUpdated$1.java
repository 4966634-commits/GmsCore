package com.heytap.wearable.watch.clock.model;

import com.heytap.health.base.text.GsonUtil;
import com.heytap.wearable.watch.clock.IWorldClockMainApi;
import com.oplus.aiunit.vision.o75;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.model.WorldClockMainApi$Companion$notifyWatchCityListUpdated$1", f = "WorldClockMainApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class WorldClockMainApi$Companion$notifyWatchCityListUpdated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<WorldClockCityData> $cities;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorldClockMainApi$Companion$notifyWatchCityListUpdated$1(List<WorldClockCityData> list, Continuation<? super WorldClockMainApi$Companion$notifyWatchCityListUpdated$1> continuation) {
        super(2, continuation);
        this.$cities = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorldClockMainApi$Companion$notifyWatchCityListUpdated$1(this.$cities, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            String strE = GsonUtil.e(this.$cities);
            IWorldClockMainApi iWorldClockMainApiC = WorldClockMainApi.INSTANCE.c();
            o75.c("WorldClockMainApi", "api=" + iWorldClockMainApiC);
            if (iWorldClockMainApiC != null) {
                iWorldClockMainApiC.notifyWatchCityListUpdated(strE);
            }
        } catch (Exception e) {
            o75.b("WorldClockMainApi", "notifyWatchCityListUpdated " + e.getMessage());
            WorldClockMainApi.INSTANCE.f();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorldClockMainApi$Companion$notifyWatchCityListUpdated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
