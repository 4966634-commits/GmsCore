package com.heytap.sports.record.stat.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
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
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jz\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016JL\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/sports/record/stat/model/SportStatRepository;", "", "<init>", "()V", "", "sportType", "", "startTime", "endTime", "", "readConfigMap", "groupBy", "", "dataReadType", DataCollection.COUNT, "", "readValidCountData", "sortOrder", "Lcom/heytap/sporthealth/blib/data/NetResult;", "", "Lcom/heytap/databaseengine/model/MetadataUnit;", "c", "(IJJLjava/util/Map;ILjava/lang/String;IZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trainType", "anchor", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IJJIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(IJJILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/account/IAccount;", "Lcom/heytap/health/account/IAccount;", "mAccountManager", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportStatRepository {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IAccount mAccountManager;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/record/stat/model/SportStatRepository$a;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/CommonBackBean;", "commonBackBean", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/CommonBackBean;)Z", "", "TAG", "Ljava/lang/String;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.stat.model.SportStatRepository$a, reason: from kotlin metadata */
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

    public SportStatRepository() {
        IAccount iAccountA = bm.a();
        Intrinsics.checkNotNullExpressionValue(iAccountA, "getAccountManager(...)");
        this.mAccountManager = iAccountA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, long j, long j2, int i2, int i3, int i4, @NotNull Continuation<? super NetResult<List<TrackMetadataStat>>> continuation) {
        SportStatRepository$findHistoryRecords$1 sportStatRepository$findHistoryRecords$1;
        if (continuation instanceof SportStatRepository$findHistoryRecords$1) {
            sportStatRepository$findHistoryRecords$1 = (SportStatRepository$findHistoryRecords$1) continuation;
            int i5 = sportStatRepository$findHistoryRecords$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                sportStatRepository$findHistoryRecords$1.label = i5 - Integer.MIN_VALUE;
            } else {
                sportStatRepository$findHistoryRecords$1 = new SportStatRepository$findHistoryRecords$1(this, continuation);
            }
        }
        Object objC = sportStatRepository$findHistoryRecords$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = sportStatRepository$findHistoryRecords$1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.c("SportRecordListRep", "findHistoryRecords：trainType ->" + i);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mAccountManager.getSsoid());
            dataReadOption.setDataTable(1041);
            dataReadOption.setReadSportMode(i);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setGroupUnitType(0);
            dataReadOption.setSortOrder(i2);
            if (i4 > 0) {
                dataReadOption.setCount(i4);
            }
            dataReadOption.setAnchor(i3);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportStatRepository$findHistoryRecords$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            sportStatRepository$findHistoryRecords$1.I$0 = i;
            sportStatRepository$findHistoryRecords$1.J$0 = j;
            sportStatRepository$findHistoryRecords$1.J$1 = j2;
            sportStatRepository$findHistoryRecords$1.I$1 = i2;
            sportStatRepository$findHistoryRecords$1.I$2 = i3;
            sportStatRepository$findHistoryRecords$1.I$3 = i4;
            sportStatRepository$findHistoryRecords$1.label = 1;
            objC = qeh.c(sportHealthData, sportStatRepository$findHistoryRecords$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, long j, long j2, int i2, @Nullable String str, @NotNull Continuation<? super NetResult<TrackMetadataStat>> continuation) {
        SportStatRepository$findRunBestRecord$1 sportStatRepository$findRunBestRecord$1;
        List listEmptyList;
        if (continuation instanceof SportStatRepository$findRunBestRecord$1) {
            sportStatRepository$findRunBestRecord$1 = (SportStatRepository$findRunBestRecord$1) continuation;
            int i3 = sportStatRepository$findRunBestRecord$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sportStatRepository$findRunBestRecord$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sportStatRepository$findRunBestRecord$1 = new SportStatRepository$findRunBestRecord$1(this, continuation);
            }
        }
        Object objC = sportStatRepository$findRunBestRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sportStatRepository$findRunBestRecord$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.c("SportRecordListRep", "findRunBestRecord：trainType ->" + i);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.mAccountManager.getSsoid());
            dataReadOption.setDataTable(1041);
            dataReadOption.setReadSportMode(i);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setGroupUnitType(i2);
            dataReadOption.setSortOrder(1);
            dataReadOption.setCount(1);
            if (str != null && StringsKt.trim((CharSequence) str).toString().length() > 0) {
                dataReadOption.setDataReadType(str);
            }
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportStatRepository$findRunBestRecord$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            sportStatRepository$findRunBestRecord$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            sportStatRepository$findRunBestRecord$1.I$0 = i;
            sportStatRepository$findRunBestRecord$1.J$0 = j;
            sportStatRepository$findRunBestRecord$1.J$1 = j2;
            sportStatRepository$findRunBestRecord$1.I$1 = i2;
            sportStatRepository$findRunBestRecord$1.label = 1;
            objC = qeh.c(sportHealthData, sportStatRepository$findRunBestRecord$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (!INSTANCE.a(commonBackBean)) {
            NetResult netResultNewNetResultError = NetResult.newNetResultError("err:" + commonBackBean.getErrorCode());
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultError, "newNetResultError(...)");
            return netResultNewNetResultError;
        }
        if (commonBackBean.getObj() instanceof List) {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            listEmptyList = (List) obj;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            NetResult netResultNewNetResultEmpty = NetResult.newNetResultEmpty();
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultEmpty, "newNetResultEmpty(...)");
            return netResultNewNetResultEmpty;
        }
        Object obj2 = listEmptyList.get(0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.heytap.databaseengine.model.TrackMetadataStat");
        TrackMetadataStat trackMetadataStat = (TrackMetadataStat) obj2;
        f2b.c("SportRecordListRep", "TrackMetadataStat data from db：" + trackMetadataStat);
        NetResult netResultNewNetResultSuccess = NetResult.newNetResultSuccess(trackMetadataStat);
        Intrinsics.checkNotNullExpressionValue(netResultNewNetResultSuccess, "newNetResultSuccess(...)");
        return netResultNewNetResultSuccess;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, long j, long j2, @NotNull Map<Integer, Integer> map, int i2, @Nullable String str, int i3, boolean z, int i4, @NotNull Continuation<? super NetResult<List<MetadataUnit>>> continuation) {
        SportStatRepository$findSportStatistic$1 sportStatRepository$findSportStatistic$1;
        Object objC;
        if (continuation instanceof SportStatRepository$findSportStatistic$1) {
            sportStatRepository$findSportStatistic$1 = (SportStatRepository$findSportStatistic$1) continuation;
            int i5 = sportStatRepository$findSportStatistic$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                sportStatRepository$findSportStatistic$1.label = i5 - Integer.MIN_VALUE;
            } else {
                sportStatRepository$findSportStatistic$1 = new SportStatRepository$findSportStatistic$1(this, continuation);
            }
        }
        Object obj = sportStatRepository$findSportStatistic$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = sportStatRepository$findSportStatistic$1.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c("SportRecordListRep", "findHistoryStatistic：sportType ->" + i);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(this.mAccountManager.getSsoid());
            dataReadOptionV2.setDataTable(1065);
            dataReadOptionV2.setReadConfig(map);
            dataReadOptionV2.setReadSportMode(i);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setGroupUnitType(i2);
            dataReadOptionV2.setSortOrder(i4);
            if (i3 > 0) {
                dataReadOptionV2.setCount(i3);
            }
            if (str != null) {
                dataReadOptionV2.setDataReadType(str);
            }
            dataReadOptionV2.setReadValidCountData(z);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportStatRepository$findSportStatistic$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
            sportStatRepository$findSportStatistic$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            sportStatRepository$findSportStatistic$1.L$2 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportStatRepository$findSportStatistic$1.I$0 = i;
            sportStatRepository$findSportStatistic$1.J$0 = j;
            sportStatRepository$findSportStatistic$1.J$1 = j2;
            sportStatRepository$findSportStatistic$1.I$1 = i2;
            sportStatRepository$findSportStatistic$1.I$2 = i3;
            sportStatRepository$findSportStatistic$1.Z$0 = z;
            sportStatRepository$findSportStatistic$1.I$3 = i4;
            sportStatRepository$findSportStatistic$1.label = 1;
            objC = qeh.c(sportHealthData, sportStatRepository$findSportStatistic$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (!INSTANCE.a(commonBackBean)) {
            NetResult netResultNewNetResultError = NetResult.newNetResultError("err:" + commonBackBean.getErrorCode());
            Intrinsics.checkNotNullExpressionValue(netResultNewNetResultError, "newNetResultError(...)");
            return netResultNewNetResultError;
        }
        Object obj2 = commonBackBean.getObj();
        List list = obj2 instanceof List ? (List) obj2 : null;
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
}
