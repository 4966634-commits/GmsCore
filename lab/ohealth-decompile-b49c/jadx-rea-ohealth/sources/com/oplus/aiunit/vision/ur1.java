package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturationDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* loaded from: classes8.dex */
public class ur1 implements cx9 {
    public static /* synthetic */ List b(int i, CommonBackBean commonBackBean) {
        List arrayList = new ArrayList();
        if (commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
            Collections.sort(arrayList, Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.kr1
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((Spo2Warning) obj).getStartTimestamp();
                }
            }));
        }
        f2b.o("BloodOxygenRepository", "fetchSpo2Warning result : " + arrayList.size() + "/type:" + i);
        return arrayList;
    }

    public static /* synthetic */ List c(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ Long d(CommonBackBean commonBackBean) {
        if (commonBackBean.getObj() != null) {
            List list = (List) commonBackBean.getObj();
            f2b.o("BloodOxygenRepository", "fetchLastDataTime result: dataList.size() is " + list.size());
            if (list.size() > 0) {
                return Long.valueOf(h55.a(((BloodOxygenSaturationDataStat) list.get(0)).getDate()));
            }
        }
        return Long.MIN_VALUE;
    }

    public static /* synthetic */ List e(CommonBackBean commonBackBean) {
        List arrayList;
        int errorCode = commonBackBean.getErrorCode();
        if (commonBackBean.getObj() != null) {
            arrayList = (List) commonBackBean.getObj();
            Collections.sort(arrayList, Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.rr1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((BloodOxygenSaturationDataStat) obj).getDate();
                }
            }));
        } else {
            arrayList = new ArrayList();
        }
        oy0.c("BloodOxygenRepository", "queryStatData, result ：" + errorCode + "/" + arrayList.size());
        return arrayList;
    }

    public static /* synthetic */ List f(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List g(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List h(CommonBackBean commonBackBean) {
        oy0.c("BloodOxygenRepository", "queryBloodOxygenData, errorCode is ：" + commonBackBean.getErrorCode());
        return commonBackBean.getObj() != null ? (List) commonBackBean.getObj() : new ArrayList();
    }

    public static /* synthetic */ List i(Throwable th) {
        return new ArrayList();
    }

    public static /* synthetic */ List j(CommonBackBean commonBackBean) {
        oy0.c("BloodOxygenRepository", "queryBloodOxygenData, errorCode is ：" + commonBackBean.getErrorCode());
        return commonBackBean.getObj() != null ? (List) commonBackBean.getObj() : new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.cx9
    @NonNull
    public ocd<Long> a() {
        f2b.c("BloodOxygenRepository", "fetchLastDataTime");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1015);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.jr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.d((CommonBackBean) obj);
            }
        });
    }

    public ocd<List<Spo2Warning>> k(String str, long j, long j2, final int i) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        oy0.c("BloodOxygenRepository", "fetchSpo2Warning: ,startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", j2)) + "/type:" + i);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(str);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1050);
        dataReadOption.setSortOrder(1);
        if (h55.i(j2) >= h55.i(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.sr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.b(i, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.tr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.c((Throwable) obj);
            }
        });
    }

    public ocd<List<BloodOxygenSaturation>> l(String str, long j, long j2, int i) {
        return m(str, j, j2, i, -1, 0);
    }

    public ocd<List<BloodOxygenSaturation>> m(String str, long j, long j2, int i, int i2, int i3) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1014);
        dataReadOption.setStartTime(j);
        dataReadOption.setSsoid(str);
        dataReadOption.setEndTime(j2);
        if (i > 0) {
            dataReadOption.setCount(i);
        }
        dataReadOption.setReadHealthDataType(i2);
        dataReadOption.setSortOrder(i3);
        if (h55.i(j2) >= h55.i(System.currentTimeMillis())) {
            dataReadOption.setIsParse(2);
        }
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.pr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.h((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.qr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.g((Throwable) obj);
            }
        });
    }

    public ocd<List<BloodOxygenSaturation>> n() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1014);
        dataReadOption.setDataReadType("one_day_or_one_data");
        dataReadOption.setSortOrder(1);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.lr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.j((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.mr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.f((Throwable) obj);
            }
        });
    }

    public ocd<List<BloodOxygenSaturationDataStat>> o(String str, long j, long j2, int i) {
        if (j < SlicePageUtil.CHART_DETAILS_START_TIME) {
            j = 1546272000000L;
        }
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1015);
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setGroupUnitType(i);
        dataReadOption.setSsoid(str);
        dataReadOption.setSortOrder(0);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.nr1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.e((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.or1
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ur1.i((Throwable) obj);
            }
        });
    }
}
