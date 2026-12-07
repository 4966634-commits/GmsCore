package com.heytap.sports.record.stat.vm;

import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.record.stat.model.SportStatRepository;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.xpk;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.vm.SportStatisticsViewModel$loadHighOrderStatData$1", f = "SportStatisticsViewModel.kt", i = {}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportStatisticsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel$loadHighOrderStatData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,461:1\n1869#2:462\n1056#2:463\n1870#2:464\n*S KotlinDebug\n*F\n+ 1 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel$loadHighOrderStatData$1\n*L\n246#1:462\n247#1:463\n246#1:464\n*E\n"})
/* loaded from: classes7.dex */
public final class SportStatisticsViewModel$loadHighOrderStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $groupBy;
    final /* synthetic */ xpk $readConfig;
    final /* synthetic */ int $sportType;
    int label;
    final /* synthetic */ SportStatisticsViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SportStatisticsViewModel.kt\ncom/heytap/sports/record/stat/vm/SportStatisticsViewModel$loadHighOrderStatData$1\n*L\n1#1,328:1\n248#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Long) ((Pair) t).getFirst(), (Long) ((Pair) t2).getFirst());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportStatisticsViewModel$loadHighOrderStatData$1(SportStatisticsViewModel sportStatisticsViewModel, int i, xpk xpkVar, int i2, Continuation<? super SportStatisticsViewModel$loadHighOrderStatData$1> continuation) {
        super(2, continuation);
        this.this$0 = sportStatisticsViewModel;
        this.$sportType = i;
        this.$readConfig = xpkVar;
        this.$groupBy = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportStatisticsViewModel$loadHighOrderStatData$1(this.this$0, this.$sportType, this.$readConfig, this.$groupBy, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportStatRepository sportStatRepositoryW = this.this$0.w();
            int i2 = this.$sportType;
            long jCurrentTimeMillis = System.currentTimeMillis();
            LinkedHashMap<Integer, Integer> linkedHashMapA = this.$readConfig.a();
            int i3 = this.$groupBy;
            this.label = 1;
            objC = sportStatRepositoryW.c(i2, SlicePageUtil.CHART_DETAILS_START_TIME, jCurrentTimeMillis, linkedHashMapA, i3, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? 0 : 7, (32 & 128) != 0 ? false : true, (32 & 256) != 0 ? 1 : 1, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        NetResult netResult = (NetResult) objC;
        if (netResult.isSucceed()) {
            SportStatisticsViewModel sportStatisticsViewModel = this.this$0;
            int i4 = this.$sportType;
            LinkedHashMap<Integer, Integer> linkedHashMapA2 = this.$readConfig.a();
            D body = netResult.body;
            Intrinsics.checkNotNullExpressionValue(body, "body");
            List<SportStatCardBean> listV = sportStatisticsViewModel.v(i4, linkedHashMapA2, 0L, (List) body, null);
            for (SportStatCardBean sportStatCardBean : listV) {
                sportStatCardBean.h(CollectionsKt.sortedWith(sportStatCardBean.b(), new a()));
            }
            this.this$0.mSportHighOrderData.postValue(listV);
        } else {
            this.this$0.mSportHighOrderData.postValue(this.this$0.v(this.$sportType, this.$readConfig.a(), 0L, new ArrayList(), null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportStatisticsViewModel$loadHighOrderStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
