package com.heytap.sports.record.list.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.ISportHealthDataAPI;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.account.IAccount;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00122\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jf\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/sports/record/list/model/SportRecordListRepository;", "", "<init>", "()V", "", "sportType", "", "startTime", "endTime", "", "readConfigMap", "groupBy", "", "dataReadType", "sortOrder", "Lcom/heytap/sporthealth/blib/data/NetResult;", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", "c", "(IJJLjava/util/Map;ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trainType", "anchor", DataCollection.COUNT, "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "b", "(IJJIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/option/DataReadOption;", "e", "()Lcom/heytap/databaseengine/option/DataReadOption;", "Lcom/heytap/health/account/IAccount;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/account/IAccount;", "mAccountManager", "Lcom/heytap/databaseengine/api/ISportHealthDataAPI;", "Lcom/heytap/databaseengine/api/ISportHealthDataAPI;", "mSportHealthDataAPI", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public class SportRecordListRepository {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IAccount mAccountManager;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ISportHealthDataAPI mSportHealthDataAPI;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/record/list/model/SportRecordListRepository$a;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/CommonBackBean;", "commonBackBean", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/CommonBackBean;)Z", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.list.model.SportRecordListRepository$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(@Nullable CommonBackBean commonBackBean) {
            f2b.c("SportRecordListRep", "read db error , errorCode ：" + (commonBackBean != null ? Integer.valueOf(commonBackBean.getErrorCode()) : null));
            return (commonBackBean == null || commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? false : true;
        }

        public Companion() {
        }
    }

    public SportRecordListRepository() {
        IAccount iAccountA = bm.a();
        Intrinsics.checkNotNullExpressionValue(iAccountA, "getAccountManager(...)");
        this.mAccountManager = iAccountA;
        ISportHealthDataAPI sportHealthDataAPI = SportHealthDataAPI.getInstance();
        Intrinsics.checkNotNullExpressionValue(sportHealthDataAPI, "getInstance(...)");
        this.mSportHealthDataAPI = sportHealthDataAPI;
    }

    public static /* synthetic */ Object d(SportRecordListRepository sportRecordListRepository, int i, long j, long j2, Map map, int i2, String str, int i3, Continuation continuation, int i4, Object obj) {
        if (obj == null) {
            return sportRecordListRepository.c(i, j, j2, map, i2, (i4 & 32) != 0 ? null : str, (i4 & 64) != 0 ? 1 : i3, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findSportStatistic");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, long j, long j2, int i2, int i3, int i4, @NotNull Continuation<? super NetResult<List<TrackMetadataStat>>> continuation) {
        SportRecordListRepository$findHistoryRecords$1 sportRecordListRepository$findHistoryRecords$1;
        if (continuation instanceof SportRecordListRepository$findHistoryRecords$1) {
            sportRecordListRepository$findHistoryRecords$1 = (SportRecordListRepository$findHistoryRecords$1) continuation;
            int i5 = sportRecordListRepository$findHistoryRecords$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                sportRecordListRepository$findHistoryRecords$1.label = i5 - Integer.MIN_VALUE;
            } else {
                sportRecordListRepository$findHistoryRecords$1 = new SportRecordListRepository$findHistoryRecords$1(this, continuation);
            }
        }
        Object objWithContext = sportRecordListRepository$findHistoryRecords$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = sportRecordListRepository$findHistoryRecords$1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            f2b.c("SportRecordListRep", "findHistoryRecords：trainType ->" + i);
            DataReadOption dataReadOptionE = e();
            dataReadOptionE.setDataTable(1041);
            dataReadOptionE.setReadSportMode(i);
            dataReadOptionE.setStartTime(j);
            dataReadOptionE.setEndTime(j2);
            dataReadOptionE.setGroupUnitType(0);
            dataReadOptionE.setSortOrder(i2);
            if (i4 > 0) {
                dataReadOptionE.setCount(i4);
            }
            dataReadOptionE.setAnchor(i3);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            SportRecordListRepository$findHistoryRecords$result$1 sportRecordListRepository$findHistoryRecords$result$1 = new SportRecordListRepository$findHistoryRecords$result$1(this, dataReadOptionE, null);
            sportRecordListRepository$findHistoryRecords$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOptionE);
            sportRecordListRepository$findHistoryRecords$1.I$0 = i;
            sportRecordListRepository$findHistoryRecords$1.J$0 = j;
            sportRecordListRepository$findHistoryRecords$1.J$1 = j2;
            sportRecordListRepository$findHistoryRecords$1.I$1 = i2;
            sportRecordListRepository$findHistoryRecords$1.I$2 = i3;
            sportRecordListRepository$findHistoryRecords$1.I$3 = i4;
            sportRecordListRepository$findHistoryRecords$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, sportRecordListRepository$findHistoryRecords$result$1, sportRecordListRepository$findHistoryRecords$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objWithContext;
        if (!INSTANCE.a(commonBackBean)) {
            NetResult netResultNewNetResultError = NetResult.newNetResultError("err:" + commonBackBean.getErrorCode());
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultError, "newNetResultError(...)");
            return netResultNewNetResultError;
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.TrackMetadataStat>");
        List list = (List) obj;
        if (list.isEmpty()) {
            NetResult netResultNewNetResultEmpty = NetResult.newNetResultEmpty();
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultEmpty, "newNetResultEmpty(...)");
            return netResultNewNetResultEmpty;
        }
        NetResult netResultNewNetResultSuccess = NetResult.newNetResultSuccess(list);
        Intrinsics.checkNotNullExpressionValue(netResultNewNetResultSuccess, "newNetResultSuccess(...)");
        return netResultNewNetResultSuccess;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, long j, long j2, @NotNull Map<Integer, Integer> map, int i2, @Nullable String str, int i3, @NotNull Continuation<? super NetResult<List<MetadataUnit>>> continuation) {
        SportRecordListRepository$findSportStatistic$1 sportRecordListRepository$findSportStatistic$1;
        if (continuation instanceof SportRecordListRepository$findSportStatistic$1) {
            sportRecordListRepository$findSportStatistic$1 = (SportRecordListRepository$findSportStatistic$1) continuation;
            int i4 = sportRecordListRepository$findSportStatistic$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                sportRecordListRepository$findSportStatistic$1.label = i4 - Integer.MIN_VALUE;
            } else {
                sportRecordListRepository$findSportStatistic$1 = new SportRecordListRepository$findSportStatistic$1(this, continuation);
            }
        }
        Object objWithContext = sportRecordListRepository$findSportStatistic$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = sportRecordListRepository$findSportStatistic$1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            f2b.c("SportRecordListRep", "findSportStatistic：sportType ->" + i);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(this.mAccountManager.getSsoid());
            dataReadOptionV2.setDataTable(1065);
            dataReadOptionV2.setReadConfig(map);
            dataReadOptionV2.setReadSportMode(i);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setGroupUnitType(i2);
            dataReadOptionV2.setSortOrder(i3);
            if (str != null) {
                dataReadOptionV2.setDataReadType(str);
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            SportRecordListRepository$findSportStatistic$result$1 sportRecordListRepository$findSportStatistic$result$1 = new SportRecordListRepository$findSportStatistic$result$1(this, dataReadOptionV2, null);
            sportRecordListRepository$findSportStatistic$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
            sportRecordListRepository$findSportStatistic$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            sportRecordListRepository$findSportStatistic$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportRecordListRepository$findSportStatistic$1.I$0 = i;
            sportRecordListRepository$findSportStatistic$1.J$0 = j;
            sportRecordListRepository$findSportStatistic$1.J$1 = j2;
            sportRecordListRepository$findSportStatistic$1.I$1 = i2;
            sportRecordListRepository$findSportStatistic$1.I$2 = i3;
            sportRecordListRepository$findSportStatistic$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, sportRecordListRepository$findSportStatistic$result$1, sportRecordListRepository$findSportStatistic$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objWithContext;
        if (!INSTANCE.a(commonBackBean)) {
            NetResult netResultNewNetResultError = NetResult.newNetResultError("err:" + commonBackBean.getErrorCode());
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultError, "newNetResultError(...)");
            return netResultNewNetResultError;
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        if (list == null || list.isEmpty()) {
            NetResult netResultNewNetResultEmpty = NetResult.newNetResultEmpty();
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultEmpty, "newNetResultEmpty(...)");
            return netResultNewNetResultEmpty;
        }
        f2b.c("SportRecordListRep", "findSportStatistic() data from db：" + list);
        NetResult netResultNewNetResultSuccess = NetResult.newNetResultSuccess(list);
        Intrinsics.checkNotNullExpressionValue(netResultNewNetResultSuccess, "newNetResultSuccess(...)");
        return netResultNewNetResultSuccess;
    }

    public final DataReadOption e() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.mAccountManager.getSsoid());
        return dataReadOption;
    }
}
