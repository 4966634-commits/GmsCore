package com.heytap.sports.record.details.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.isn;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.rf0;
import com.oplus.aiunit.vision.v2l;
import com.oplus.aiunit.vision.yv0;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!¨\u0006#"}, d2 = {"Lcom/heytap/sports/record/details/model/SportRecordRepository;", "", "<init>", "()V", "", "isNewRecord", "", "sportRecordId", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "data", "", "b", "(ZLjava/lang/String;Landroidx/lifecycle/MutableLiveData;)V", "oneTimeSport", "", "result", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/databaseengine/model/OneTimeSport;Landroidx/lifecycle/MutableLiveData;)V", "Lcom/heytap/sporthealth/blib/data/NetResult;", "Lcom/oplus/aiunit/vision/v2l$a;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "startTime", "endTime", "deviceUniqueId", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;", "c", "(JJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/v2l;", "Lcom/oplus/aiunit/vision/v2l;", "mDataSource", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportRecordRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordRepository.kt\ncom/heytap/sports/record/details/model/SportRecordRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordRepository {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final v2l mDataSource;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ MutableLiveData<Integer> i;

        public b(MutableLiveData<Integer> mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getErrorCode() == 0) {
                this.i.postValue(0);
            } else {
                this.i.postValue(Integer.valueOf(commonBackBean.getErrorCode()));
            }
            f2b.g("SportRecordRepository", "confirmDelete ErrorCode:" + commonBackBean.getErrorCode());
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/sports/record/details/model/SportRecordRepository$c", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData<OneTimeSport> i;

        public c(MutableLiveData<OneTimeSport> mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.g("SportRecordRepository", "getSportRecord err:" + e.getMessage());
            this.i.postValue(null);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Object obj = result != null ? result.getObj() : null;
            List list = obj instanceof List ? (List) obj : null;
            Object objFirstOrNull = list != null ? CollectionsKt.firstOrNull(list) : null;
            if (result != null && result.getErrorCode() == 0 && (objFirstOrNull instanceof OneTimeSport)) {
                f2b.o("SportRecordRepository", "getSportRecord success");
                this.i.postValue(objFirstOrNull);
                return;
            }
            f2b.o("SportRecordRepository", "getSportRecord code:" + (result != null ? Integer.valueOf(result.getErrorCode()) : null) + " obj(null):" + (objFirstOrNull == null));
            this.i.postValue(null);
        }
    }

    public SportRecordRepository() {
        Object objB = k3h.b(v2l.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        this.mDataSource = (v2l) objB;
    }

    public final void a(@NotNull OneTimeSport oneTimeSport, @NotNull MutableLiveData<Integer> result) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        Intrinsics.checkNotNullParameter(result, "result");
        DataDeleteOption dataDeleteOption = new DataDeleteOption();
        dataDeleteOption.setSsoid(bm.a().getSsoid());
        dataDeleteOption.setClientDataId(oneTimeSport.getClientDataId());
        dataDeleteOption.setStartTime(oneTimeSport.getStartTimestamp());
        dataDeleteOption.setEndTime(oneTimeSport.getEndTimestamp());
        dataDeleteOption.setSportMode(oneTimeSport.getSportMode());
        dataDeleteOption.setDataTable(1003);
        SportHealthDataAPI.getInstance().deleteSportHealthData(dataDeleteOption).h0(oc0.b()).E(new b(result)).c();
    }

    public final void b(boolean isNewRecord, @Nullable String sportRecordId, @NotNull MutableLiveData<OneTimeSport> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (isNewRecord) {
            OneTimeSport oneTimeSportB = isn.a().b();
            f2b.o("SportRecordRepository", "isNewRecord(" + (oneTimeSportB != null) + ")");
            data.postValue(oneTimeSportB);
            return;
        }
        if (sportRecordId == null || sportRecordId.length() == 0) {
            f2b.o("SportRecordRepository", "sportRecordId is null or empty");
            data.postValue(null);
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        f2b.c("SportRecordRepository", "sportRecordId:" + sportRecordId);
        dataReadOption.setDataTable(1004);
        dataReadOption.setDataId(sportRecordId);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(pz8.b("SportRecordRp")).subscribe(new c(data));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, long j2, @Nullable String str, @NotNull Continuation<? super ExerciseIntensity> continuation) {
        SportRecordRepository$queryExerciseIntensity$1 sportRecordRepository$queryExerciseIntensity$1;
        if (continuation instanceof SportRecordRepository$queryExerciseIntensity$1) {
            sportRecordRepository$queryExerciseIntensity$1 = (SportRecordRepository$queryExerciseIntensity$1) continuation;
            int i = sportRecordRepository$queryExerciseIntensity$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportRecordRepository$queryExerciseIntensity$1.label = i - Integer.MIN_VALUE;
            } else {
                sportRecordRepository$queryExerciseIntensity$1 = new SportRecordRepository$queryExerciseIntensity$1(this, continuation);
            }
        }
        Object objC = sportRecordRepository$queryExerciseIntensity$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportRecordRepository$queryExerciseIntensity$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SportRecordRepository", "queryExerciseIntensity:" + j + "-" + j2 + "-" + d7b.a(str));
            if (str == null) {
                return null;
            }
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1079);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setDeviceUniqueId(str);
            dataReadOptionV2.setSortOrder(1);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sportRecordRepository$queryExerciseIntensity$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            sportRecordRepository$queryExerciseIntensity$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportRecordRepository$queryExerciseIntensity$1.J$0 = j;
            sportRecordRepository$queryExerciseIntensity$1.J$1 = j2;
            sportRecordRepository$queryExerciseIntensity$1.label = 1;
            objC = qeh.c(sportHealthData, sportRecordRepository$queryExerciseIntensity$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        f2b.o("SportRecordRepository", "queryExerciseIntensity errCode:" + commonBackBean.getErrorCode() + " " + (list != null ? Boxing.boxInt(list.size()) : null));
        if (commonBackBean.getErrorCode() == 0) {
            Object objFirstOrNull = list != null ? CollectionsKt.firstOrNull(list) : null;
            if (objFirstOrNull instanceof ExerciseIntensity) {
                return (ExerciseIntensity) objFirstOrNull;
            }
        }
        return null;
    }

    @Nullable
    public final Object d(@NotNull Continuation<? super NetResult<v2l.NetConfig>> continuation) {
        v2l v2lVar = this.mDataSource;
        rf0 rf0Var = rf0.a;
        return v2lVar.a(MapsKt.mapOf(TuplesKt.to("switchType", "15")), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(@NotNull ExerciseIntensity exerciseIntensity, @NotNull Continuation<? super Boolean> continuation) {
        SportRecordRepository$updateExerciseIntensity$1 sportRecordRepository$updateExerciseIntensity$1;
        if (continuation instanceof SportRecordRepository$updateExerciseIntensity$1) {
            sportRecordRepository$updateExerciseIntensity$1 = (SportRecordRepository$updateExerciseIntensity$1) continuation;
            int i = sportRecordRepository$updateExerciseIntensity$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportRecordRepository$updateExerciseIntensity$1.label = i - Integer.MIN_VALUE;
            } else {
                sportRecordRepository$updateExerciseIntensity$1 = new SportRecordRepository$updateExerciseIntensity$1(this, continuation);
            }
        }
        Object objC = sportRecordRepository$updateExerciseIntensity$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportRecordRepository$updateExerciseIntensity$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1079);
            dataInsertOption.setDatas(CollectionsKt.listOf(exerciseIntensity));
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            sportRecordRepository$updateExerciseIntensity$1.L$0 = SpillingKt.nullOutSpilledVariable(exerciseIntensity);
            sportRecordRepository$updateExerciseIntensity$1.L$1 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            sportRecordRepository$updateExerciseIntensity$1.label = 1;
            objC = qeh.c(ocdVarInsertSportHealthData, sportRecordRepository$updateExerciseIntensity$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        f2b.o("SportRecordRepository", "updateExerciseIntensity errCode:" + commonBackBean.getErrorCode() + " " + (commonBackBean.getObj() != null));
        return Boxing.boxBoolean(commonBackBean.getErrorCode() == 0);
    }
}
