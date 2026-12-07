package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class mlj {
    public final String a = "SnoreExcerptRepository";

    public static /* synthetic */ List e(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List f(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List h(Throwable th) {
        return new ArrayList();
    }

    public ocd<Boolean> i(String str) {
        DataDeleteOption dataDeleteOption = new DataDeleteOption();
        dataDeleteOption.setSsoid(bm.a().getSsoid());
        dataDeleteOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
        dataDeleteOption.setClientDataId(str);
        return SportHealthDataAPI.getInstance().deleteSportHealthData(dataDeleteOption).e0(new g98() { // from class: com.oplus.aiunit.vision.klj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.llj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.FALSE;
            }
        });
    }

    public final /* synthetic */ List j(CommonBackBean commonBackBean) throws Throwable {
        f2b.c("SnoreExcerptRepository", "querySnoreDBuffer:" + commonBackBean.toString());
        ArrayList arrayList = new ArrayList();
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? arrayList : (List) commonBackBean.getObj();
    }

    public final /* synthetic */ List k(CommonBackBean commonBackBean) throws Throwable {
        f2b.c("SnoreExcerptRepository", "getAudioPath:" + commonBackBean.toString());
        ArrayList arrayList = new ArrayList();
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? arrayList : (List) commonBackBean.getObj();
    }

    public final /* synthetic */ List l(CommonBackBean commonBackBean) throws Throwable {
        f2b.c("SnoreExcerptRepository", "querySpo2:" + commonBackBean.toString());
        ArrayList arrayList = new ArrayList();
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? arrayList : (List) commonBackBean.getObj();
    }

    public ocd<List<SnoreDbBuff>> m(long j, long j2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_DRM_SESSION_RELEASED);
        dataReadOption.setReadSportMode(2);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.elj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.j((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.flj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return mlj.f((Throwable) obj);
            }
        });
    }

    public ocd<List<SnoreDbFileInfo>> n(long j) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j);
        dataReadOption.setSortOrder(0);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.glj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.k((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.hlj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return mlj.h((Throwable) obj);
            }
        });
    }

    public ocd<List<BloodOxygenSaturation>> o(long j, long j2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1014);
        dataReadOption.setStartTime(j);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        dataReadOption.setReadHealthDataType(4);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.ilj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.l((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.jlj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return mlj.e((Throwable) obj);
            }
        });
    }
}
