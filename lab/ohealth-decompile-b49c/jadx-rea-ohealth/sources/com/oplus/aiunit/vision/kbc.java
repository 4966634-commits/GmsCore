package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.platform.account.webview.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/kbc;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "dataList", "", "clientModel", "dataClient", "", "d", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "b", "(JJ)Lcom/oplus/aiunit/vision/ocd;", "c", "()Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kbc {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MobilityEvaluateRepository";

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/kbc$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.c(kbc.this.TAG, "cervical action : errorCode = " + result.getErrorCode());
        }
    }

    @NotNull
    public final ocd<CommonBackBean> b(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setDataTable(1056);
        dataReadOption.setCount(1);
        dataReadOption.setSortOrder(1);
        h55.i(System.currentTimeMillis());
        h55.i(endTime);
        ocd<CommonBackBean> ocdVarD0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        return ocdVarD0;
    }

    @NotNull
    public final ocd<CommonBackBean> c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(1669824000000L);
        dataReadOption.setEndTime(jCurrentTimeMillis);
        dataReadOption.setDataTable(1056);
        dataReadOption.setSortOrder(1);
        if (h55.i(System.currentTimeMillis()) <= h55.i(jCurrentTimeMillis)) {
            dataReadOption.setIsParse(2);
        }
        ocd<CommonBackBean> ocdVarD0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d());
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "subscribeOn(...)");
        return ocdVarD0;
    }

    public final void d(@NotNull List<DetectType> dataList, @Nullable String clientModel, @Nullable String dataClient) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        List<SportHealthData> listListOf = CollectionsKt.listOf(new CervicalSpineAction(hnh.l().t("user_ssoid"), dataClient, clientModel, System.currentTimeMillis(), dataList));
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1056);
        dataInsertOption.setDatas(listListOf);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new a());
    }
}
