package com.heytap.wearable.watch.clock;

import com.heytap.wearable.watch.clock.model.WorldClockCityData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.wearable.watch.clock.ThirdWorldClockViewModel$reorderCities$1", f = "ThirdWorldClockViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nThirdWorldClockViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$reorderCities$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n1573#2:347\n1604#2,4:348\n*S KotlinDebug\n*F\n+ 1 ThirdWorldClockViewModel.kt\ncom/heytap/wearable/watch/clock/ThirdWorldClockViewModel$reorderCities$1\n*L\n301#1:347\n301#1:348,4\n*E\n"})
/* loaded from: classes7.dex */
public final class ThirdWorldClockViewModel$reorderCities$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<WorldClockCityData> $reorderedList;
    int label;
    final /* synthetic */ ThirdWorldClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdWorldClockViewModel$reorderCities$1(List<WorldClockCityData> list, ThirdWorldClockViewModel thirdWorldClockViewModel, Continuation<? super ThirdWorldClockViewModel$reorderCities$1> continuation) {
        super(2, continuation);
        this.$reorderedList = list;
        this.this$0 = thirdWorldClockViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdWorldClockViewModel$reorderCities$1(this.$reorderedList, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<WorldClockCityData> list = this.$reorderedList;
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
        this.this$0.pendingList = arrayList;
        this.this$0.A();
        this.this$0.M(arrayList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThirdWorldClockViewModel$reorderCities$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
