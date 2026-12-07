package com.heytap.sports.record.details.model;

import android.annotation.SuppressLint;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.health.base.resource.ResourceBean;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wv8;
import java.util.HashMap;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/record/details/model/SportChartDataRepository;", "", "<init>", "()V", "", "type", "Lcom/heytap/health/base/resource/ResourceBean;", "d", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "", "startTime", "Lcom/heytap/databaseengine/model/MetadataUnit;", "b", "(J)Lcom/oplus/aiunit/vision/ocd;", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportChartDataRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TrackMetadataStat apply(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null) {
                return new TrackMetadataStat();
            }
            if (commonBackBean.getErrorCode() != 0) {
                return new TrackMetadataStat();
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object objFirst = CollectionsKt.first((List<? extends Object>) obj);
            TrackMetadataStat trackMetadataStat = objFirst instanceof TrackMetadataStat ? (TrackMetadataStat) objFirst : null;
            return trackMetadataStat == null ? new TrackMetadataStat() : trackMetadataStat;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MetadataUnit apply(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null) {
                return new MetadataUnit(null, null, 0L, 0L, null, null, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, null, 0, null, 4095, null);
            }
            if (commonBackBean.getErrorCode() != 0) {
                return new MetadataUnit(null, null, 0L, 0L, null, null, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, null, 0, null, 4095, null);
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
            Object objFirst = CollectionsKt.first((List<? extends Object>) obj);
            MetadataUnit metadataUnit = objFirst instanceof MetadataUnit ? (MetadataUnit) objFirst : null;
            return metadataUnit == null ? new MetadataUnit(null, null, 0L, 0L, null, null, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, null, 0, null, 4095, null) : metadataUnit;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String apply(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null || commonBackBean.getErrorCode() != 0) {
                return "";
            }
            List list = (List) commonBackBean.getObj();
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.TrackMetadataStat>");
            return ((TrackMetadataStat) list.get(0)).getClientDataId();
        }
    }

    @NotNull
    public final ocd<TrackMetadataStat> a() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(100);
        dataReadOption.setDataTable(1041);
        dataReadOption.setDataReadType("fastest_avg_pace");
        dataReadOption.setGroupUnitType(1);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public final ocd<MetadataUnit> b(long startTime) {
        DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
        dataReadOptionV2.setSsoid(bm.a().getSsoid());
        dataReadOptionV2.setDataTable(1065);
        dataReadOptionV2.setReadConfig(MapsKt.mapOf(TuplesKt.to(600020, 3)));
        dataReadOptionV2.setReadSportMode(100);
        wv8 wv8Var = wv8.a;
        dataReadOptionV2.setStartTime(wv8Var.l(startTime));
        dataReadOptionV2.setEndTime(wv8Var.k(startTime));
        dataReadOptionV2.setGroupUnitType(6);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2).e0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(@NotNull Continuation<? super String> continuation) {
        SportChartDataRepository$getLastedClientId$1 sportChartDataRepository$getLastedClientId$1;
        if (continuation instanceof SportChartDataRepository$getLastedClientId$1) {
            sportChartDataRepository$getLastedClientId$1 = (SportChartDataRepository$getLastedClientId$1) continuation;
            int i = sportChartDataRepository$getLastedClientId$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sportChartDataRepository$getLastedClientId$1.label = i - Integer.MIN_VALUE;
            } else {
                sportChartDataRepository$getLastedClientId$1 = new SportChartDataRepository$getLastedClientId$1(this, continuation);
            }
        }
        Object objC = sportChartDataRepository$getLastedClientId$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sportChartDataRepository$getLastedClientId$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1041);
            dataReadOptionV2.setReadSportMode(100);
            dataReadOptionV2.setStartTime(0L);
            dataReadOptionV2.setEndTime(System.currentTimeMillis());
            dataReadOptionV2.setCount(1);
            dataReadOptionV2.setSortOrder(1);
            udd uddVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2).e0(d.i);
            Intrinsics.checkNotNullExpressionValue(uddVarE0, "map(...)");
            sportChartDataRepository$getLastedClientId$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            sportChartDataRepository$getLastedClientId$1.label = 1;
            objC = qeh.c(uddVarE0, sportChartDataRepository$getLastedClientId$1);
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
        return objC;
    }

    @Nullable
    public final Object d(int i, @NotNull Continuation<? super ResourceBean> continuation) {
        HashMap map = new HashMap();
        map.put("resourceType", Boxing.boxInt(i));
        return BuildersKt.withContext(Dispatchers.getDefault(), new SportChartDataRepository$queryDescriptionResource$2(map, null), continuation);
    }
}
