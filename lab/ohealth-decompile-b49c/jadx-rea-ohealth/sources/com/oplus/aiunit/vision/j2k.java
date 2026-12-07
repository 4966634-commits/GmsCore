package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/j2k;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class j2k {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<TrackMetadataStat> apply(CommonBackBean commonBackBean) {
            ArrayList arrayList = new ArrayList();
            if (commonBackBean != null && commonBackBean.getObj() != null && commonBackBean.getErrorCode() == 0) {
                Object obj = commonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.TrackMetadataStat>");
                arrayList.addAll((List) obj);
            }
            f2b.o("SportCastViewModel", "getHistoryLastRecords result:" + arrayList.size());
            return arrayList;
        }
    }

    @NotNull
    public final ocd<List<TrackMetadataStat>> a() {
        f2b.o("SportCastViewModel", "getHistoryLastRecords");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setSortOrder(1);
        dataReadOption.setCount(1);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(a.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }
}
