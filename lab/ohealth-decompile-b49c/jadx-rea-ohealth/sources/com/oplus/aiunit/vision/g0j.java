package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HealthOriginData;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.Sleep;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.model.snore.HrvData;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SensorOsaData;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreEnvNoise;
import com.heytap.databaseengine.model.snore.SnoreFeature;
import com.heytap.databaseengine.model.snore.SnoreOsaModel;
import com.heytap.databaseengine.model.snore.SnoreOsaSummarize;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.sleep.bean.SleepDayBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class g0j {
    public final String a = "SleepDayDataRepository";
    public final i0j b = new i0j();

    public static /* synthetic */ List H(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List I(CommonBackBean commonBackBean) {
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List M(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List T(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ UserInfo U(CommonBackBean commonBackBean) {
        if (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) {
            return null;
        }
        return (UserInfo) ((List) commonBackBean.getObj()).get(0);
    }

    public static /* synthetic */ List V(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List X(CommonBackBean commonBackBean) {
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List g(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ UserInfo m(Throwable th) {
        return new UserInfo();
    }

    public static /* synthetic */ List n(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List p(CommonBackBean commonBackBean) {
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List w(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List y(Throwable th) {
        return new ArrayList();
    }

    public final /* synthetic */ List A0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        f2b.o("SleepDayDataRepository", "getSnoreFeature result:" + commonBackBean.getErrorCode());
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getSnoreFeature result size:" + arrayList.size());
        return arrayList;
    }

    public final /* synthetic */ List B0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "getSnoreFeature error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ List C0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        f2b.o("SleepDayDataRepository", "getSnoreOsaModelList result:" + commonBackBean.getErrorCode());
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getSnoreOsaModelList result size:" + arrayList.size());
        return arrayList;
    }

    public final /* synthetic */ List D0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "getSnoreOsaModelList error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ List E0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getSnoreOsaResult code:" + commonBackBean.getErrorCode() + "/size:" + arrayList.size());
        return arrayList;
    }

    public final /* synthetic */ List F0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        f2b.o("SleepDayDataRepository", "getSnoreOsaSummarizeList result:" + commonBackBean.getErrorCode());
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getSnoreOsaSummarizeList result size:" + arrayList.size());
        return arrayList;
    }

    public final /* synthetic */ List G0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "getSnoreOsaSummarizeList error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ List H0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getWristTemperatureStat result size:" + arrayList.size() + "/" + commonBackBean.getErrorCode());
        return arrayList;
    }

    public final /* synthetic */ List I0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "getWristTemperatureStat error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ List J0(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SleepDayDataRepository", "fetchHeartRateLineData, errorCode is ：" + commonBackBean.getErrorCode());
        ArrayList arrayList = new ArrayList();
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? arrayList : (List) commonBackBean.getObj();
    }

    public final /* synthetic */ List K0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "queryHrvStatList result size:" + arrayList.size() + "/" + commonBackBean.getErrorCode());
        return arrayList;
    }

    public final /* synthetic */ List L0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "queryHrvStatList error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ Boolean M0(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SleepDayDataRepository", "saveSnoreSpo2DataList code:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean N0(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "saveSnoreSpo2DataList error:" + th.getMessage());
        return Boolean.FALSE;
    }

    public final /* synthetic */ Boolean O0(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreDBValue result:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean P0(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreDBValue throwable:" + th.getMessage());
        return Boolean.FALSE;
    }

    public final /* synthetic */ void Q0(add addVar) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreEnvNoise result true. list is empty");
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public final /* synthetic */ Boolean R0(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreEnvNoise result:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean S0(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreEnvNoise throwable:" + th.getMessage());
        return Boolean.FALSE;
    }

    public final /* synthetic */ void T0(add addVar) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreFeature result true. list is empty");
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public final /* synthetic */ Boolean U0(CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean == null) {
            f2b.o("SleepDayDataRepository", "upLoadSnoreFeature result commonBackBean is null");
            return Boolean.FALSE;
        }
        f2b.o("SleepDayDataRepository", "upLoadSnoreFeature result:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean V0(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreFeature throwable:" + th.getMessage());
        return Boolean.FALSE;
    }

    public final /* synthetic */ void W0(add addVar) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaModelList result true. list is empty");
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public final /* synthetic */ Boolean X0(CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean == null) {
            f2b.o("SleepDayDataRepository", "upLoadSnoreOsaModelList result commonBackBean is null");
            return Boolean.FALSE;
        }
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaModelList result:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public final /* synthetic */ Boolean Y0(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaModelList throwable:" + th.getMessage());
        return Boolean.FALSE;
    }

    public final /* synthetic */ void Z0(add addVar) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaSummarize result true. parameter is empty");
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public ocd<List<HeartRate>> a0(long j, long j2, int i) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        f2b.o("SleepDayDataRepository", "fetchHeartRateLineData");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setDataTable(1008);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.uzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.r0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.vzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.H((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ Boolean a1(CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean == null) {
            f2b.o("SleepDayDataRepository", "upLoadSnoreOsaSummarize result commonBackBean is null");
            return Boolean.FALSE;
        }
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaSummarize result:" + commonBackBean.getErrorCode());
        return Boolean.valueOf(commonBackBean.getErrorCode() == 0);
    }

    public ocd<List<OsaResultBean>> b0(long j, long j2) {
        f2b.o("SleepDayDataRepository", "fetchOsaLevels startTime:" + j + "/endTime:" + j2);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        dataReadOption.setDataReadType("osa_level");
        dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.uyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.s0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.vyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.y((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ Boolean b1(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaSummarize throwable:" + th.getMessage());
        return Boolean.FALSE;
    }

    public ocd<List<Sleep>> c0(long j, long j2) {
        f2b.o("SleepDayDataRepository", "fetch phone sleep");
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        f2b.o("SleepDayDataRepository", "fetch sleep day data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        dataReadOption.setDataTable(1010);
        dataReadOption.setDataReadType(String.valueOf(0));
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.yyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.I((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.zyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.t0((Throwable) obj);
            }
        });
    }

    public ocd<List<BloodOxygenSaturation>> c1(long j, long j2) {
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        f2b.o("SleepDayDataRepository", "queryBloodOxygenData begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1014);
        dataReadOption.setStartTime(j);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        dataReadOption.setReadHealthDataType(0);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.ozi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.J0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.pzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.g((Throwable) obj);
            }
        });
    }

    public ocd<List<SleepDayBean>> d0(long j, final long j2, int i, final boolean z) {
        long j3 = j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME ? 1546257600000L : j;
        f2b.o("SleepDayDataRepository", "fetch sleep day data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j3);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        dataReadOption.setDataTable(1010);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
        ocd<lvi> ocdVarC = new pvi().c(bm.a().getSsoid(), j3, j2);
        final long j4 = j3;
        return ocd.X0(sportHealthData, ocdVarC, c0(j4, j2), new h98() { // from class: com.oplus.aiunit.vision.syi
            @Override // com.oplus.aiunit.vision.h98
            public final Object a(Object obj, Object obj2, Object obj3) {
                return this.a.u0(z, j4, j2, (CommonBackBean) obj, (lvi) obj2, (List) obj3);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.tyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.v0((Throwable) obj);
            }
        });
    }

    public ocd<List<PhysicalMentalStat>> d1(long j, long j2) {
        f2b.c("SleepDayDataRepository", "queryHrvStatList: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1074);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.wzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.K0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.xzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.L0((Throwable) obj);
            }
        });
    }

    public ocd<List<SleepDataStat>> e0(int i, long j, long j2) {
        return f0(i, j, j2, -1, 0);
    }

    public ocd<List<HealthOriginData>> e1(long j, long j2, int i) {
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1016);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setReadHealthDataType(i);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.wyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.p((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.xyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.T((Throwable) obj);
            }
        });
    }

    public ocd<List<SleepDataStat>> f0(int i, long j, long j2, int i2, int i3) {
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        f2b.o("SleepDayDataRepository", "fetch sleep history stat datafetchSleepHistoryStatData begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        dataReadOption.setDataTable(1011);
        dataReadOption.setGroupUnitType(i);
        if (i2 > 0) {
            dataReadOption.setCount(i2);
        }
        dataReadOption.setSortOrder(i3);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.qzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.w0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.rzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.V((Throwable) obj);
            }
        });
    }

    public ocd<Boolean> f1(OsaResultBean osaResultBean) {
        f2b.o("SleepDayDataRepository", "saveSnoreOsaResult");
        if (osaResultBean.getSnoreResultBean().getSnoreDbBuff() != null) {
            f2b.o("SleepDayDataRepository", "snoreDbBuffer size = " + osaResultBean.getSnoreResultBean().getSnoreDbBuff().size());
            f2b.o("SleepDayDataRepository", "snoreDbBuffer length = " + osaResultBean.getSnoreResultBean().getSnoreDbBuffLen());
        }
        f2b.o("SleepDayDataRepository", "recordTimeInterval:" + nk8.g(osaResultBean.getRecordTimeInterval()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(osaResultBean);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDatas(arrayList);
        dataInsertOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.yzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.valueOf(((CommonBackBean) obj).getErrorCode() == 0);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.b0j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return Boolean.FALSE;
            }
        });
    }

    public ocd<UserInfo> g0() {
        return h0(false);
    }

    public ocd<Boolean> g1(List<SportHealthData> list) {
        f2b.o("SleepDayDataRepository", "saveSnoreSpo2DataList spo2DataList size:" + list.size());
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1014);
        dataInsertOption.setDatas(list);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.pyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.M0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.qyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.N0((Throwable) obj);
            }
        });
    }

    public ocd<UserInfo> h0(boolean z) {
        return z ? ocd.d0(new UserInfo()) : SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()).e0(new g98() { // from class: com.oplus.aiunit.vision.lyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.U((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.myi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.m((Throwable) obj);
            }
        });
    }

    public ocd<Boolean> h1(@NonNull List<SnoreDbBuff> list) {
        f2b.c("SleepDayDataRepository", "upLoadSnoreDBValue size:" + list.size());
        ArrayList arrayList = new ArrayList(list);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(AnalyticsListener.EVENT_DRM_SESSION_RELEASED);
        dataInsertOption.setDatas(arrayList);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.zzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.O0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.a0j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.P0((Throwable) obj);
            }
        });
    }

    public ocd<List<HrvData>> i0(long j, long j2) {
        f2b.c("SleepDayDataRepository", "getHrvData: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.nyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.X((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.oyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.n((Throwable) obj);
            }
        });
    }

    public ocd<Boolean> i1(List<SnoreEnvNoise> list) {
        f2b.o("SleepDayDataRepository", "upLoadSnoreEnvNoise:" + list.size());
        if (list.isEmpty()) {
            return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.azi
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.Q0(addVar);
                }
            });
        }
        ArrayList arrayList = new ArrayList(list);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(zzfjm.zzC);
        dataInsertOption.setDatas(arrayList);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.bzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.R0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.dzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.S0((Throwable) obj);
            }
        });
    }

    public ocd<List<SensorOsaData>> j0(long j, long j2) {
        f2b.c("SleepDayDataRepository", "getSensorOsaData: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1045);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.e0j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.x0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.f0j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.M((Throwable) obj);
            }
        });
    }

    public ocd<Boolean> j1(List<SnoreFeature> list) {
        f2b.o("SleepDayDataRepository", "upLoadSnoreFeature size:" + list.size());
        if (list.isEmpty()) {
            return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hzi
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.T0(addVar);
                }
            });
        }
        ArrayList arrayList = new ArrayList(list);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(zzfjm.zzD);
        dataInsertOption.setDatas(arrayList);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.izi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.U0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.jzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.V0((Throwable) obj);
            }
        });
    }

    public i0j k0() {
        return this.b;
    }

    public ocd<Boolean> k1(List<SnoreOsaModel> list) {
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaModelList size:" + list.size());
        if (list.isEmpty()) {
            return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kzi
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.W0(addVar);
                }
            });
        }
        ArrayList arrayList = new ArrayList(list);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1066);
        dataInsertOption.setDatas(arrayList);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.lzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.X0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.mzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.Y0((Throwable) obj);
            }
        });
    }

    public ocd<List<SleepIndex>> l0(long j, long j2) {
        f2b.c("SleepDayDataRepository", "getSleepIndex: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1049);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(4);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.jyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.y0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.kyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.z0((Throwable) obj);
            }
        });
    }

    public ocd<Boolean> l1(SnoreOsaSummarize snoreOsaSummarize) {
        f2b.o("SleepDayDataRepository", "upLoadSnoreOsaSummarize");
        if (snoreOsaSummarize == null) {
            return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ezi
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.Z0(addVar);
                }
            });
        }
        f2b.o("SleepDayDataRepository", "silencedRatio:" + snoreOsaSummarize.getSilencedRatio() + "/silencedTime:" + snoreOsaSummarize.getSilencedTime());
        ArrayList arrayList = new ArrayList();
        arrayList.add(snoreOsaSummarize);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1067);
        dataInsertOption.setDatas(arrayList);
        return SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).e0(new g98() { // from class: com.oplus.aiunit.vision.fzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.a1((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.gzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.b1((Throwable) obj);
            }
        });
    }

    public ocd<List<SnoreFeature>> m0(long j, long j2) {
        f2b.c("SleepDayDataRepository", "getSnoreFeature: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(zzfjm.zzD);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.czi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.A0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.nzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.B0((Throwable) obj);
            }
        });
    }

    public ocd<List<SnoreOsaModel>> n0(long j, long j2) {
        f2b.c("SleepDayDataRepository", "getSnoreOsaModelList: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1066);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(4);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.hyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.C0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.iyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.D0((Throwable) obj);
            }
        });
    }

    public ocd<List<OsaResultBean>> o0(long j, long j2) {
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.c0j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.E0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.d0j
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0j.w((Throwable) obj);
            }
        });
    }

    public ocd<List<SnoreOsaSummarize>> p0(long j, long j2) {
        f2b.c("SleepDayDataRepository", "getSnoreOsaSummarizeList: start:" + j + " endTime = " + j2);
        if (j < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            j = 1546257600000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1067);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(4);
        wv8 wv8Var = wv8.a;
        if (wv8Var.d(j2) >= wv8Var.d(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.gyi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.F0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.ryi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.G0((Throwable) obj);
            }
        });
    }

    public ocd<List<WristTemperatureStat>> q0(long j, long j2, int i) {
        f2b.c("SleepDayDataRepository", "getWristTemperatureStat: start:" + j + " endTime = " + j2);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1064);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.szi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.H0((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.tzi
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.I0((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ List r0(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SleepDayDataRepository", "fetchHeartRateLineData, errorCode is ：" + commonBackBean.getErrorCode());
        List list = (List) commonBackBean.getObj();
        return list == null ? new ArrayList() : list;
    }

    public final /* synthetic */ List s0(CommonBackBean commonBackBean) throws Throwable {
        f2b.o("SleepDayDataRepository", "fetchOsaLevels, errorCode is ：" + commonBackBean.getErrorCode());
        List arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        f2b.o("SleepDayDataRepository", "fetchOsaLevels result:" + arrayList);
        return arrayList;
    }

    public final /* synthetic */ List t0(Throwable th) throws Throwable {
        f2b.o("SleepDayDataRepository", "getCalibrationData error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ List u0(boolean z, long j, long j2, CommonBackBean commonBackBean, lvi lviVar, List list) throws Throwable {
        List<Sleep> arrayList = new ArrayList<>();
        int errorCode = commonBackBean.getErrorCode();
        if (commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "fetch sleep day data end, errorCode is ：" + errorCode + ", size:" + arrayList.size());
        if (bwa.a(arrayList)) {
            return z ? this.b.f(j, j2, arrayList, lviVar, list) : this.b.g(j2);
        }
        return this.b.f(j, j2, arrayList, lviVar, list);
    }

    public final /* synthetic */ List v0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "fetchSleepDayData error:" + th.getMessage());
        return new ArrayList();
    }

    public final /* synthetic */ List w0(CommonBackBean commonBackBean) throws Throwable {
        ArrayList arrayList = new ArrayList();
        f2b.o("SleepDayDataRepository", "fetch sleep history stat data end： errorCode " + commonBackBean.getErrorCode());
        if (commonBackBean.getObj() == null) {
            return arrayList;
        }
        List list = (List) commonBackBean.getObj();
        v2b.e("SleepDayDataRepository", "sleep history stat data list is : " + list.toString());
        return list;
    }

    public final /* synthetic */ List x0(CommonBackBean commonBackBean) throws Throwable {
        List arrayList = new ArrayList();
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getSensorOsaData result size:" + arrayList.size() + "/code:" + commonBackBean.getErrorCode());
        return arrayList;
    }

    public final /* synthetic */ List y0(CommonBackBean commonBackBean) throws Throwable {
        List<? extends SleepIndex> arrayList = new ArrayList<>();
        f2b.o("SleepDayDataRepository", "getSleepIndex result:" + commonBackBean.getErrorCode());
        if (commonBackBean.getErrorCode() == 0 && commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
        }
        f2b.o("SleepDayDataRepository", "getSleepIndex result size:" + arrayList.size());
        return new w5j().b(arrayList);
    }

    public final /* synthetic */ List z0(Throwable th) throws Throwable {
        f2b.g("SleepDayDataRepository", "getSleepIndex error:" + th.getMessage());
        return new ArrayList();
    }
}
