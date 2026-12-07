package com.heytap.sports.record.stat.vm;

import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.record.stat.model.SportStatRepository;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.ypk;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.vm.SportStatisticsViewModel$loadBadmintonHighOrderStatData$1", f = "SportStatisticsViewModel.kt", i = {1, 1}, l = {265, 272}, m = "invokeSuspend", n = {"startTime", "readConfig"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nSportStatisticsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel$loadBadmintonHighOrderStatData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n774#2:462\n865#2,2:463\n1869#2:465\n1056#2:466\n1870#2:467\n*S KotlinDebug\n*F\n+ 1 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel$loadBadmintonHighOrderStatData$1\n*L\n286#1:462\n286#1:463,2\n289#1:465\n290#1:466\n289#1:467\n*E\n"})
/* loaded from: classes7.dex */
public final class SportStatisticsViewModel$loadBadmintonHighOrderStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SportStatisticsViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel$loadBadmintonHighOrderStatData$1\n*L\n1#1,328:1\n291#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportStatisticsViewModel$loadBadmintonHighOrderStatData$1(SportStatisticsViewModel sportStatisticsViewModel, Continuation<? super SportStatisticsViewModel$loadBadmintonHighOrderStatData$1> continuation) {
        super(2, continuation);
        this.this$0 = sportStatisticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportStatisticsViewModel$loadBadmintonHighOrderStatData$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objC;
        LinkedHashMap<Integer, Integer> linkedHashMap;
        List list;
        NetResult netResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportStatisticsViewModel sportStatisticsViewModel = this.this$0;
            this.label = 1;
            objA = sportStatisticsViewModel.A(this);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LinkedHashMap<Integer, Integer> linkedHashMap2 = (LinkedHashMap) this.L$1;
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            linkedHashMap = linkedHashMap2;
            objC = obj;
            netResult = (NetResult) objC;
            if (netResult.isSucceed()) {
                this.this$0.mSportHighOrderData.postValue(this.this$0.v(31, linkedHashMap, 0L, new ArrayList(), null));
            } else {
                SportStatisticsViewModel sportStatisticsViewModel2 = this.this$0;
                D body = netResult.body;
                Intrinsics.checkNotNullExpressionValue(body, "body");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (Iterable) body) {
                    if (list.contains(Boxing.boxLong(((MetadataUnit) obj2).getStartTimestamp()))) {
                        arrayList.add(obj2);
                    }
                }
                List<SportStatCardBean> listV = sportStatisticsViewModel2.v(31, linkedHashMap, 0L, arrayList, null);
                for (SportStatCardBean sportStatCardBean : listV) {
                    sportStatCardBean.h(CollectionsKt.sortedWith(sportStatCardBean.b(), new a()));
                }
                this.this$0.mSportHighOrderData.postValue(listV);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objA = obj;
        List list2 = (List) objA;
        LinkedHashMap<Integer, Integer> linkedHashMapA = ypk.a(31).a();
        if (list2.isEmpty()) {
            this.this$0.mSportHighOrderData.postValue(this.this$0.v(31, linkedHashMapA, 0L, new ArrayList(), null));
            return Unit.INSTANCE;
        }
        SportStatRepository sportStatRepositoryW = this.this$0.w();
        long jLongValue = ((Number) CollectionsKt.first(list2)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.L$0 = list2;
        this.L$1 = linkedHashMapA;
        this.label = 2;
        objC = sportStatRepositoryW.c(31, jLongValue, jCurrentTimeMillis, linkedHashMapA, 1, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 0, (32 & 128) != 0 ? false : true, (32 & 256) != 0 ? 1 : 1, this);
        if (objC != coroutine_suspended) {
            linkedHashMap = linkedHashMapA;
            list = list2;
            netResult = (NetResult) objC;
            if (netResult.isSucceed()) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportStatisticsViewModel$loadBadmintonHighOrderStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
