package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalRecordBean;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes10.dex */
public class qmb {

    public class a extends yb1<List<MedalRecordBean>> {
        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.o("MedalDebug", "uploadGetMedal-----onFailure");
            iin.e("Failure");
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<MedalRecordBean> list) {
            f2b.o("MedalDebug", "uploadGetMedal-----onSuccess");
            iin.e("Success");
        }
    }

    public class b extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("MedalDebug", "sportTrackStat : errorCode = " + commonBackBean.getErrorCode());
        }
    }

    public class c extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("MedalDebug", "sportDataStat : errorCode = " + commonBackBean.getErrorCode());
        }
    }

    public class d extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("MedalDebug", "setAllSportUp : errorCode = " + commonBackBean.getErrorCode());
        }
    }

    public class e extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("MedalDebug", "insertContinueCompleteDailySportTimes : errorCode = " + commonBackBean.getErrorCode());
        }
    }

    public static MedalUploadBean a(String str, long j, int i) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(str);
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(0);
        medalUploadBean.setRemark(String.valueOf(j));
        return medalUploadBean;
    }

    public static MedalUploadBean b(String str, String str2, int i) {
        String ssoid = bm.a().getSsoid();
        MedalUploadBean medalUploadBean = new MedalUploadBean();
        medalUploadBean.setCode(str);
        medalUploadBean.setAcquisitionDate(System.currentTimeMillis());
        medalUploadBean.setGetResult(i);
        medalUploadBean.setSsoid(ssoid);
        medalUploadBean.setMedalFlag(0);
        medalUploadBean.setRemark(String.valueOf(str2));
        return medalUploadBean;
    }

    public static String c() {
        return new SimpleDateFormat(LaunchConstant.DATE_FORMAT).format(new Date(System.currentTimeMillis())).substring(0, 8);
    }

    public static String d(long j) {
        String strSubstring = new SimpleDateFormat(LaunchConstant.DATE_FORMAT).format(new Date(j)).substring(0, 8);
        f2b.c("MedalDebug", "weekCode = " + strSubstring);
        return strSubstring;
    }

    public static void e(int i) {
        String ssoid = bm.a().getSsoid();
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1002);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ((i - i2) * 86400000);
            SportDataStat sportDataStat = new SportDataStat();
            sportDataStat.setSsoid(ssoid);
            sportDataStat.setDeviceUniqueId(xim.i());
            sportDataStat.setDate(Integer.parseInt(d(jCurrentTimeMillis)));
            sportDataStat.setSportMode(-3);
            sportDataStat.setTotalDistance(10000);
            sportDataStat.setTotalSteps(10000);
            sportDataStat.setCurrentDayStepsGoal(8000);
            sportDataStat.setStepsGoalComplete(1);
            sportDataStat.setTotalCalories(1000000L);
            sportDataStat.setCurrentDayCaloriesGoal(300000);
            sportDataStat.setCaloriesGoalComplete(1);
            sportDataStat.setTotalMoveAboutTimes(30);
            sportDataStat.setTotalWorkoutMinutes(300);
            sportDataStat.setTotalAltitudeOffset(0);
            sportDataStat.setTotalDuration(3600000L);
            sportDataStat.setSyncStatus(0);
            sportDataStat.setTimezone(h55.s(null));
            arrayList.add(sportDataStat);
        }
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new e());
    }

    public static void f(int i) {
        String ssoid = bm.a().getSsoid();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            long jCurrentTimeMillis = System.currentTimeMillis() - (((i - i2) - 1) * 86400000);
            SportDataStat sportDataStat = new SportDataStat();
            sportDataStat.setSsoid(ssoid);
            sportDataStat.setDeviceUniqueId(xim.i());
            sportDataStat.setDate(Integer.parseInt(d(jCurrentTimeMillis)));
            sportDataStat.setSportMode(-2);
            sportDataStat.setTotalSteps(11000);
            sportDataStat.setTotalDistance(11000);
            sportDataStat.setTotalCalories(11000L);
            sportDataStat.setTotalAltitudeOffset(0);
            sportDataStat.setTotalDuration(3600000L);
            sportDataStat.setSyncStatus(0);
            sportDataStat.setTimezone(h55.s(null));
            sportDataStat.setCurrentDayStepsGoal(8000);
            sportDataStat.setStepsGoalComplete(1);
            arrayList.add(sportDataStat);
        }
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1002);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new d());
    }

    public static void g(long j, int i, int i2) {
        String ssoid = bm.a().getSsoid();
        ArrayList arrayList = new ArrayList();
        SportDataStat sportDataStat = new SportDataStat();
        sportDataStat.setSsoid(ssoid);
        sportDataStat.setDeviceUniqueId(xim.i());
        sportDataStat.setDate(Integer.parseInt(c()));
        sportDataStat.setSportMode(-2);
        sportDataStat.setTotalSteps(i * 1000);
        sportDataStat.setTotalDistance(i2 * 1000);
        sportDataStat.setTotalCalories(j * 1000);
        sportDataStat.setTotalAltitudeOffset(0);
        sportDataStat.setTotalDuration(3600000L);
        sportDataStat.setSyncStatus(0);
        sportDataStat.setTimezone(h55.s(null));
        sportDataStat.setCurrentDayStepsGoal(8000);
        sportDataStat.setStepsGoalComplete(0);
        arrayList.add(sportDataStat);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1002);
        dataInsertOption.setDatas(arrayList);
        f2b.c("MedalDebug", "保存运动统计数据: " + sportDataStat);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new c());
    }

    public static void h(int i, int i2) {
        String ssoid = bm.a().getSsoid();
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        TrackMetaData trackMetaData = new TrackMetaData();
        trackMetaData.setSportId(jCurrentTimeMillis + "");
        trackMetaData.setSportMode(i);
        trackMetaData.setTotalCalories(0L);
        trackMetaData.setTotalTime(3600000L);
        trackMetaData.setTotalDistance(i2 * 1000);
        trackMetaData.setTotalSteps(0);
        trackMetaData.setAltitude(new ArrayMap());
        trackMetaData.setAvgPace(0);
        OneTimeSport oneTimeSport = new OneTimeSport();
        oneTimeSport.setStartTimestamp(jCurrentTimeMillis);
        oneTimeSport.setEndTimestamp(jCurrentTimeMillis + 3600000);
        oneTimeSport.setTimezone(h55.s(null));
        oneTimeSport.setData("");
        oneTimeSport.setMetaData(nk8.g(trackMetaData));
        oneTimeSport.setSsoid(ssoid);
        oneTimeSport.setDeviceUniqueId(xim.i());
        oneTimeSport.setSportMode(i);
        oneTimeSport.setSyncStatus(0);
        arrayList.add(oneTimeSport);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(arrayList);
        f2b.c("MedalDebug", "保存轨迹数据: " + oneTimeSport);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new b());
    }

    public static void i(ArrayList arrayList) {
        ((omb) k3h.b(omb.class)).a(arrayList).D0(mqh.d()).h0(oc0.b()).subscribe(new a());
    }
}
