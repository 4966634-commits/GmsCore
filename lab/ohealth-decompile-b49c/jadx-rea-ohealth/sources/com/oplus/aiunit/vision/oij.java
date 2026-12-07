package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class oij {
    public final String a = "SnoreCropRepository";

    public static /* synthetic */ List c(CommonBackBean commonBackBean) {
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List d(Throwable th) {
        return new ArrayList();
    }

    public ocd<List<OsaResultBean>> g(long j, long j2) {
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.iij
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return oij.c((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.jij
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return oij.d((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ Boolean h(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SnoreCropRepository", "saveSnoreOsaResult code:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean i(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SnoreCropRepository", "upLoadAudioPathList code:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean j(Throwable th) throws Throwable {
        f2b.g("SnoreCropRepository", "upLoadAudioPathList error:" + th.getMessage());
        return Boolean.FALSE;
    }

    public ocd<Boolean> k(OsaResultBean osaResultBean) {
        f2b.o("SnoreCropRepository", "saveSnoreOsaResult");
        if (osaResultBean.getSnoreResultBean().getSnoreDbBuff() != null) {
            f2b.o("SnoreCropRepository", "snoreDbBuffer size = " + osaResultBean.getSnoreResultBean().getSnoreDbBuff().size());
            f2b.o("SnoreCropRepository", "snoreDbBuffer length = " + osaResultBean.getSnoreResultBean().getSnoreDbBuffLen());
        }
        f2b.o("SnoreCropRepository", "recordTimeInterval:" + nk8.g(osaResultBean.getRecordTimeInterval()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(osaResultBean);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(arrayList);
        dataInsertOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.mij
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.h((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.nij
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.FALSE;
            }
        });
    }

    public ocd<Boolean> l(List<SnoreDbFileInfo> list) {
        f2b.o("SnoreCropRepository", "upLoadAudioPathList:" + list.size());
        ArrayList arrayList = new ArrayList(list);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(arrayList);
        dataInsertOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.kij
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.i((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.lij
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.j((Throwable) obj);
            }
        });
    }
}
