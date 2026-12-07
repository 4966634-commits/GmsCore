package com.heytap.sports.home;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.udd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\r\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\b\u0003*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1", f = "SportsHomeRepository.kt", i = {0, 0}, l = {130}, m = "invokeSuspend", n = {"dataTypeMap", "option"}, s = {"L$0", "L$1"})
/* loaded from: classes7.dex */
public final class SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MetadataUnit>>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ int $sportMode;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<MetadataUnit> apply(CommonBackBean commonBackBean) {
            Object obj;
            List<MetadataUnit> arrayList = new ArrayList<>();
            if (commonBackBean != null && (obj = commonBackBean.getObj()) != null && commonBackBean.getErrorCode() == 0) {
                arrayList = (List) obj;
            }
            return arrayList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1(int i, long j, long j2, Continuation<? super SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1> continuation) {
        super(2, continuation);
        this.$sportMode = i;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1(this.$sportMode, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MetadataUnit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<MetadataUnit>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        HashMap map = new HashMap();
        map.put(Boxing.boxInt(600030), Boxing.boxInt(1));
        map.put(Boxing.boxInt(600028), Boxing.boxInt(1));
        map.put(Boxing.boxInt(600032), Boxing.boxInt(1));
        map.put(Boxing.boxInt(600027), Boxing.boxInt(1));
        DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
        int i2 = this.$sportMode;
        long j = this.$startTime;
        long j2 = this.$endTime;
        dataReadOptionV2.setSsoid(bm.a().getSsoid());
        dataReadOptionV2.setDataTable(1065);
        dataReadOptionV2.setReadSportMode(i2);
        dataReadOptionV2.setGroupUnitType(8);
        dataReadOptionV2.setStartTime(j);
        dataReadOptionV2.setEndTime(j2);
        dataReadOptionV2.setSortOrder(1);
        dataReadOptionV2.setReadConfig(map);
        udd uddVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2).e0(a.i);
        Intrinsics.checkNotNullExpressionValue(uddVarE0, "map(...)");
        this.L$0 = SpillingKt.nullOutSpilledVariable(map);
        this.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
        this.label = 1;
        Object objC = qeh.c(uddVarE0, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MetadataUnit>> continuation) {
        return ((SportsHomeRepository$queryCommonSportTotalStatByTimeRange$dataList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
