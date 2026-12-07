package com.heytap.sports.home.frag.badminton;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a!\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00030\u0001j\r\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0003`\u0004¢\u0006\u0002\b\u0003*\u00020\u0005H\n"}, d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlin/collections/ArrayList;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeRepo$getLatestRecord$dataList$1", f = "BadmintonHomeRepo.kt", i = {0}, l = {100}, m = "invokeSuspend", n = {"option"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class BadmintonHomeRepo$getLatestRecord$dataList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<TrackMetadataStat>>, Object> {
    Object L$0;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadmintonHomeRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestRecord$dataList$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1869#2,2:188\n*S KotlinDebug\n*F\n+ 1 BadmintonHomeRepo.kt\ncom/heytap/sports/home/frag/badminton/BadmintonHomeRepo$getLatestRecord$dataList$1$1\n*L\n91#1:188,2\n*E\n"})
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<TrackMetadataStat> apply(CommonBackBean commonBackBean) {
            ArrayList<TrackMetadataStat> arrayList = new ArrayList<>();
            if (commonBackBean != null && commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                for (T t : (List) obj) {
                    if (t instanceof TrackMetadataStat) {
                        arrayList.add(t);
                    }
                }
            }
            f2b.o("SportsBadminton_Repo", "getLatestRecord dataList " + arrayList);
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayList<TrackMetadataStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new ArrayList<>();
        }
    }

    public BadmintonHomeRepo$getLatestRecord$dataList$1(Continuation<? super BadmintonHomeRepo$getLatestRecord$dataList$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadmintonHomeRepo$getLatestRecord$dataList$1(continuation);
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
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(31);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(1);
        ocd ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(a.i).n0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        this.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
        this.label = 1;
        Object objC = qeh.c(ocdVarN0, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<TrackMetadataStat>> continuation) {
        return ((BadmintonHomeRepo$getLatestRecord$dataList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
