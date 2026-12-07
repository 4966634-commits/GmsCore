package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.livedata.OLiveData;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/jr8;", "", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "bestRecord", "", "dataReadType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/livedata/OLiveData;Ljava/lang/String;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class jr8 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/jr8$b", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<CommonBackBean> {
        public final /* synthetic */ OLiveData<TrackMetadataStat> i;

        public b(OLiveData<TrackMetadataStat> oLiveData) {
            this.i = oLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            if ((result != null ? result.getObj() : null) == null) {
                this.i.postValue(new TrackMetadataStat());
                return;
            }
            if (result.getErrorCode() != 0) {
                TrackMetadataStat trackMetadataStat = new TrackMetadataStat();
                f2b.c("HeaderMapCardRepository", "trackMetadataStat:" + trackMetadataStat);
                this.i.postValue(trackMetadataStat);
                return;
            }
            if (result.getObj() instanceof List) {
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                if (!((List) obj).isEmpty()) {
                    Object obj2 = result.getObj();
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    Object obj3 = ((List) obj2).get(0);
                    f2b.c("HeaderMapCardRepository", "trackMetadataStat : " + obj3);
                    if (obj3 instanceof TrackMetadataStat) {
                        this.i.postValue(obj3);
                        return;
                    } else {
                        this.i.postValue(new TrackMetadataStat());
                        f2b.c("HeaderMapCardRepository", "oneTimeSportStat is null ");
                        return;
                    }
                }
            }
            f2b.c("HeaderMapCardRepository", "list isEmpty ");
            this.i.postValue(new TrackMetadataStat());
        }
    }

    public final void a(@NotNull OLiveData<TrackMetadataStat> bestRecord, @NotNull String dataReadType) {
        Intrinsics.checkNotNullParameter(bestRecord, "bestRecord");
        Intrinsics.checkNotNullParameter(dataReadType, "dataReadType");
        f2b.o("HeaderMapCardRepository", "get best record");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(100);
        dataReadOption.setDataTable(1041);
        dataReadOption.setDataReadType(dataReadType);
        dataReadOption.setGroupUnitType(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new b(bestRecord));
    }
}
