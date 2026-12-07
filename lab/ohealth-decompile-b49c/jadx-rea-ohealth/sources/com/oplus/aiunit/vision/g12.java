package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.BreathRate;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/g12;", "", "<init>", "()V", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/BreathRate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJ)Lcom/oplus/aiunit/vision/ocd;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class g12 {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<BreathRate> apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            f2b.o("BreathRateRepository", "queryBreathRateData, errorCode is ：" + commonBackBean.getErrorCode());
            ArrayList arrayList = new ArrayList();
            if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.BreathRate>");
                arrayList.addAll((List) obj);
            }
            return arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<BreathRate> apply(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.o("BreathRateRepository", "queryBreathRateData error:" + throwable.getMessage());
            return new ArrayList();
        }
    }

    @NotNull
    public final ocd<List<BreathRate>> a(long startTime, long endTime) {
        f2b.o("BreathRateRepository", "queryBreathRateData begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1048);
        dataReadOption.setStartTime(startTime);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        ocd<List<BreathRate>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i).n0(c.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }
}
