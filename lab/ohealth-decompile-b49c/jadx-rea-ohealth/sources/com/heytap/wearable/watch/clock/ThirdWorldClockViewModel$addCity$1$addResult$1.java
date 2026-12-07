package com.heytap.wearable.watch.clock;

import com.heytap.wearable.watch.clock.ThirdWorldClockViewModel;
import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$a;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$addCity$1$addResult$1", f = "ThirdWorldClockViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nThirdWorldClockViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$addCity$1$addResult$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1761#2,3:347\n*S KotlinDebug\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$addCity$1$addResult$1\n*L\n248#1:347,3\n*E\n"})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel$addCity$1$addResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ThirdWorldClockViewModel.a>, Object> {
    final /* synthetic */ WorldClockCityData $city;
    int label;
    final /* synthetic */ ThirdWorldClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdWorldClockViewModel$addCity$1$addResult$1(WorldClockCityData worldClockCityData, ThirdWorldClockViewModel thirdWorldClockViewModel, Continuation<? super ThirdWorldClockViewModel$addCity$1$addResult$1> continuation) {
        super(2, continuation);
        this.$city = worldClockCityData;
        this.this$0 = thirdWorldClockViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldClockViewModel$addCity$1$addResult$1(this.$city, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<WorldClockCityData> listD = WorldClockRepository.a.d();
        List<WorldClockCityData> list = listD;
        ThirdWorldClockViewModel thirdWorldClockViewModel = this.this$0;
        WorldClockCityData worldClockCityData = this.$city;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (thirdWorldClockViewModel.D((WorldClockCityData) it.next(), worldClockCityData)) {
                    return ThirdWorldClockViewModel.a.C0499a.a;
                }
            }
        }
        return listD.size() >= 30 ? ThirdWorldClockViewModel.a.b.a : new ThirdWorldClockViewModel.a.Success(WorldClockRepository.a.b(this.$city));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ThirdWorldClockViewModel.a> continuation) {
        return ((ThirdWorldClockViewModel$addCity$1$addResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
