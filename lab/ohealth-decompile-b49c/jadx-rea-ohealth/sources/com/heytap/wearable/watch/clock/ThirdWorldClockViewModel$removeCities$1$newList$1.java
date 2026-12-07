package com.heytap.wearable.watch.clock;

import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$removeCities$1$newList$1", f = "ThirdWorldClockViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nThirdWorldClockViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$removeCities$1$newList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1573#2:347\n1604#2,4:348\n*S KotlinDebug\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$removeCities$1$newList$1\n*L\n288#1:347\n288#1:348,4\n*E\n"})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel$removeCities$1$newList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WorldClockCityData>>, Object> {
    final /* synthetic */ Set<String> $timezoneIds;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdWorldClockViewModel$removeCities$1$newList$1(Set<String> set, Continuation<? super ThirdWorldClockViewModel$removeCities$1$newList$1> continuation) {
        super(2, continuation);
        this.$timezoneIds = set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(Set set, WorldClockCityData worldClockCityData) {
        return set.contains(worldClockCityData.getTimezoneId());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldClockViewModel$removeCities$1$newList$1(this.$timezoneIds, continuation);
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
        List mutableList = CollectionsKt.toMutableList((Collection) WorldClockRepository.a.d());
        final Set<String> set = this.$timezoneIds;
        CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.heytap.wearable.watch.clock.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(ThirdWorldClockViewModel$removeCities$1$newList$1.invokeSuspend$lambda$0(set, (WorldClockCityData) obj2));
            }
        });
        List list = mutableList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(WorldClockCityData.copy$default((WorldClockCityData) obj2, 0, null, null, 0, i, 15, null));
            i = i2;
        }
        return arrayList;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<WorldClockCityData>> continuation) {
        return ((ThirdWorldClockViewModel$removeCities$1$newList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
