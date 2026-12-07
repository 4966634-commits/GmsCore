package com.heytap.sports.home.frag.badminton;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0017\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0004¢\u0006\u0002\b\u0003*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/heytap/databaseengine/model/MetadataUnit;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlin/collections/ArrayList;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1", f = "BadmintonHomeRepo.kt", i = {0, 0}, l = {55}, m = "invokeSuspend", n = {"dataTypeMap", "option"}, s = {"L$0", "L$1"})
/* loaded from: classes7.dex */
public final class BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<MetadataUnit>>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadmintonHomeRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1$1\n*L\n50#1:188,2\n*E\n"})
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<MetadataUnit> apply(CommonBackBean commonBackBean) {
            Object obj;
            ArrayList<MetadataUnit> arrayList = new ArrayList<>();
            if (commonBackBean != null && (obj = commonBackBean.getObj()) != null && commonBackBean.getErrorCode() == 0) {
                List list = obj instanceof List ? (List) obj : null;
                if (list != null) {
                    for (T t : list) {
                        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.heytap.databaseengine.model.MetadataUnit");
                        arrayList.add((MetadataUnit) t);
                    }
                }
            }
            f2b.o("SportsBadminton_Repo", "queryTotalStatByTimeRange dataList " + arrayList);
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<MetadataUnit> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList<>();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1(long j, long j2, Continuation<? super BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1> continuation) {
        super(2, continuation);
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1(this.$startTime, this.$endTime, continuation);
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
        DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
        dataReadOptionV2.setSsoid(bm.a().getSsoid());
        dataReadOptionV2.setDataTable(1065);
        dataReadOptionV2.setReadSportMode(31);
        dataReadOptionV2.setGroupUnitType(8);
        dataReadOptionV2.setStartTime(this.$startTime);
        dataReadOptionV2.setEndTime(this.$endTime);
        dataReadOptionV2.setSortOrder(1);
        dataReadOptionV2.setReadConfig(map);
        ocd ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2).e0(a.i).n0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        this.L$0 = SpillingKt.nullOutSpilledVariable(map);
        this.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
        this.label = 1;
        Object objC = qeh.c(ocdVarN0, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<MetadataUnit>> continuation) {
        return ((BadmintonHomeRepo$queryTotalStatByTimeRange$dataList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
