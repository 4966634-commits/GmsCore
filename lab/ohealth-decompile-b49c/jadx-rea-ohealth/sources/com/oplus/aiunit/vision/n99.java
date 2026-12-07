package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.os.Trace;
import android.util.ArrayMap;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.hrnewdaycard.HeartRateReadNewDayCard;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n99 extends e8k<DBHeartRate, HeartRate> {
    public final y39 d = this.c.Y();

    public n99() {
        this.b = new t79();
    }

    public static SupportSQLiteQuery r(String str, long j, long j2, String str2, int i, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHeartRateTable.TABLE_NAME).orderBy("data_created_timestamp" + str2).limit(String.valueOf(i)).selection("one_day_or_one_data".equals(str3) ? "ssoid = ? and data_created_timestamp between ? and ? and display = 1 and heart_rate_type not in (1,4,5)" : "ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<HeartRate> list) {
        wm4.c("HeartRateStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBHeartRate> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        if (!l80.b(list)) {
            DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_HEART_RATE);
            for (DBHeartRate dBHeartRate : list) {
                bVarBuilder.a(DataPoint.builder(DataType.TYPE_HEART_RATE).e(dBHeartRate.getDataCreatedTimestamp()).c(Element.ELEMENT_HEART_RATE, dBHeartRate.getHeartRateValue()).a());
            }
            arrayList.add(bVarBuilder.c());
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HeartRate> g(List<DBHeartRate> list, DataReadOption dataReadOption) {
        if (dataReadOption.getAggregateType() != 105) {
            return i25.a.s(list);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws JSONException, RemoteException {
        ArrayMap<Integer, List<DBHeartRate>> arrayMap;
        ArrayMap<Integer, List<DBHeartRateDataStat>> arrayMap2;
        ArrayMap<Integer, List<DBHeartRateDataStat>> arrayMap3;
        wm4.a("HeartRateStore", "HeartRateStore_divideList");
        Trace.beginSection("HeartRateStore_divideList");
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int i2 = h55.i(startTime);
        int i3 = h55.i(endTime);
        String ssoid = dataReadOption.getSsoid();
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        if (dataReadOption.getAggregateType() != 105) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayMap<Integer, List<DBHeartRate>> arrayMapP = p(this.d.m(ssoid, startTime, endTime, 1, tv8.a, str.trim()));
            ArrayMap<Integer, List<DBHeartRateDataStat>> arrayMapQ = q(this.d.n(t(ssoid, startTime, endTime, str, 3)));
            ArrayMap<Integer, List<DBHeartRateDataStat>> arrayMapQ2 = q(this.d.n(t(ssoid, startTime, endTime, str, 6)));
            ArrayMap<Integer, List<DBHeartRate>> arrayMapP2 = p(this.d.l(ssoid, startTime, endTime, 1, 1, str.trim()));
            int i4 = i3;
            ArrayMap<Integer, List<DBHeartRateDataStat>> arrayMap4 = arrayMapQ2;
            ArrayMap<Integer, List<DBHeartRate>> arrayMapP3 = p(this.d.c(ssoid, startTime, endTime, 1, DBHealthReviewPlan.DESC));
            int iM = i2;
            while (iM <= i4) {
                wm4.c("HeartRateStore", "readHeartRate data, startDate start " + iM);
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                HeartRateReadNewDayCard heartRateReadNewDayCard = new HeartRateReadNewDayCard();
                List<DBHeartRate> list2 = arrayMapP.get(Integer.valueOf(iM));
                List<DBHeartRateDataStat> list3 = arrayMapQ.get(Integer.valueOf(iM));
                int i5 = iM;
                List<DBHeartRateDataStat> list4 = arrayMap4.get(Integer.valueOf(i5));
                int i6 = i4;
                List<DBHeartRate> list5 = arrayMapP2.get(Integer.valueOf(i5));
                ArrayMap<Integer, List<DBHeartRate>> arrayMap5 = arrayMapP2;
                List<DBHeartRate> list6 = arrayMapP3.get(Integer.valueOf(i5));
                if (!l80.b(list2)) {
                    n(arrayList2, list2);
                    heartRateReadNewDayCard.setCurveHalfAnHour(arrayList2);
                }
                if (l80.b(list3)) {
                    arrayMap = arrayMapP3;
                    arrayMap2 = arrayMap4;
                } else {
                    int i7 = 0;
                    while (i7 < list3.size()) {
                        ArrayMap<Integer, List<DBHeartRate>> arrayMap6 = arrayMapP3;
                        if (list3.get(i7).getAverageHeartRate() > 0) {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                arrayMap3 = arrayMap4;
                                try {
                                    cgl.B(jSONObject, HeartRateDataStat.QUIET_HR_HIGH_MAX, list3.get(i7).getAverageHeartRate());
                                    cgl.B(jSONObject, HeartRateDataStat.QUIET_HR_HIGH_MIN, list3.get(i7).getRestHeartRate());
                                    jSONObject.put(HeartRateDataStat.QUIET_HR_HIGH_TIME_START, list3.get(i7).getSyncStatus());
                                    jSONObject.put(HeartRateDataStat.QUIET_HR_HIGH_TIME_END, list3.get(i7).getMetadata());
                                    cgl.B(jSONObject, HeartRateDataStat.LOW_HR_WARN_MAX, list4.get(i7).getAverageHeartRate());
                                    cgl.B(jSONObject, HeartRateDataStat.LOW_HR_WARN_MIN, list4.get(i7).getRestHeartRate());
                                    jSONObject.put(HeartRateDataStat.LOW_HR_WARN_TIME_START, list4.get(i7).getSyncStatus());
                                    jSONObject.put(HeartRateDataStat.LOW_HR_WARN_TIME_END, list4.get(i7).getMetadata());
                                } catch (JSONException e) {
                                    e = e;
                                    wm4.b("HeartRateStore", "getHRDayCardDetailData JSONException e = " + e.getMessage());
                                    list3.get(i7).setMetadata(jSONObject.toString());
                                    i7++;
                                    arrayMapP3 = arrayMap6;
                                    arrayMap4 = arrayMap3;
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                arrayMap3 = arrayMap4;
                            }
                            list3.get(i7).setMetadata(jSONObject.toString());
                        } else {
                            arrayMap3 = arrayMap4;
                        }
                        i7++;
                        arrayMapP3 = arrayMap6;
                        arrayMap4 = arrayMap3;
                    }
                    arrayMap = arrayMapP3;
                    arrayMap2 = arrayMap4;
                    o(arrayList3, list3);
                    heartRateReadNewDayCard.setHistogramHalfAnHour(arrayList3);
                }
                if (!l80.b(list5)) {
                    n(arrayList4, list5);
                    heartRateReadNewDayCard.setRestHR(arrayList4);
                }
                if (!l80.b(list6)) {
                    n(arrayList5, list6);
                    heartRateReadNewDayCard.setWalkAvgAndSleepBaseHR(arrayList5);
                }
                wm4.a("HeartRateStore", "readHeartRateData new half an hour data: ");
                arrayList.add(heartRateReadNewDayCard);
                iM = h55.m(h55.a(i5));
                wm4.c("HeartRateStore", "readHeartRate data, startDate after " + iM);
                arrayMapP2 = arrayMap5;
                arrayMapP3 = arrayMap;
                i4 = i6;
                arrayMap4 = arrayMap2;
            }
            wx4.e(i, arrayList, iDataReadResultListener);
        }
        Trace.endSection();
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHeartRate> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        int readHealthDataType = dataReadOption.getReadHealthDataType();
        int groupUnitType = dataReadOption.getGroupUnitType();
        wm4.c("HeartRateStore", "readSportHealthData: readHeartRateType is " + readHealthDataType + ", groupUnitType=" + groupUnitType + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HeartRateStore", sb.toString());
        if (dataReadOption.getAggregateType() == 105) {
            return null;
        }
        if (groupUnitType > 1) {
            List<DBHeartRate> listO = this.d.o(s(ssoid, startTime, endTime, str, groupUnitType, readHealthDataType));
            wm4.a("HeartRateStore", "data:" + listO);
            return listO;
        }
        if (count <= 0) {
            return this.d.j(ssoid, startTime, endTime, 1, dataReadOption.getSortOrder());
        }
        List<DBHeartRate> listO2 = this.d.o(r(ssoid, startTime, endTime, str, count, dataReadOption.getDataReadType()));
        wm4.a("HeartRateStore", "data:" + listO2);
        return listO2;
    }

    public final void n(List<HeartRate> list, List<DBHeartRate> list2) {
        for (DBHeartRate dBHeartRate : list2) {
            HeartRate heartRate = new HeartRate();
            heartRate.setSsoid(dBHeartRate.getSsoid());
            heartRate.setDataCreatedTimestamp(dBHeartRate.getDataCreatedTimestamp());
            heartRate.setDeviceUniqueId(dBHeartRate.getDeviceUniqueId());
            heartRate.setHeartRateType(dBHeartRate.getHeartRateType());
            heartRate.setDisplay(dBHeartRate.getDisplay());
            heartRate.setHeartRateValue(dBHeartRate.getHeartRateValue());
            heartRate.setSyncStatus(dBHeartRate.getSyncStatus());
            list.add(heartRate);
        }
    }

    public final void o(List<HeartRateDataStat> list, List<DBHeartRateDataStat> list2) {
        for (DBHeartRateDataStat dBHeartRateDataStat : list2) {
            HeartRateDataStat heartRateDataStat = new HeartRateDataStat();
            heartRateDataStat.setSsoid(dBHeartRateDataStat.getSsoid());
            heartRateDataStat.setDate(dBHeartRateDataStat.getDate());
            heartRateDataStat.setAverageHeartRate(dBHeartRateDataStat.getAverageHeartRate());
            heartRateDataStat.setMetadata(dBHeartRateDataStat.getMetadata());
            heartRateDataStat.setMaxHeartRate(dBHeartRateDataStat.getMaxHeartRate());
            heartRateDataStat.setMinHeartRate(dBHeartRateDataStat.getMinHeartRate());
            heartRateDataStat.setRestHeartRate(dBHeartRateDataStat.getRestHeartRate());
            heartRateDataStat.setDeviceUniqueId(dBHeartRateDataStat.getDeviceUniqueId());
            heartRateDataStat.setSyncStatus(dBHeartRateDataStat.getSyncStatus());
            heartRateDataStat.setTimezone(dBHeartRateDataStat.getTimezone());
            list.add(heartRateDataStat);
        }
    }

    public final ArrayMap<Integer, List<DBHeartRate>> p(List<DBHeartRate> list) {
        ArrayMap<Integer, List<DBHeartRate>> arrayMap = new ArrayMap<>();
        if (!l80.b(list)) {
            long jR = h55.r(list.get(0).getDataCreatedTimestamp());
            long jL = h55.l(list.get(0).getDataCreatedTimestamp());
            int i = h55.i(list.get(0).getDataCreatedTimestamp());
            for (DBHeartRate dBHeartRate : list) {
                if (dBHeartRate.getDataCreatedTimestamp() < jR || dBHeartRate.getDataCreatedTimestamp() > jL) {
                    i = h55.i(dBHeartRate.getDataCreatedTimestamp());
                    jR = h55.r(dBHeartRate.getDataCreatedTimestamp());
                    jL = h55.l(dBHeartRate.getDataCreatedTimestamp());
                }
                List<DBHeartRate> list2 = arrayMap.get(Integer.valueOf(i));
                if (list2 != null) {
                    list2.add(dBHeartRate);
                } else {
                    arrayMap.put(Integer.valueOf(i), new ArrayList(Collections.singletonList(dBHeartRate)));
                }
            }
        }
        return arrayMap;
    }

    public final ArrayMap<Integer, List<DBHeartRateDataStat>> q(List<DBHeartRateDataStat> list) {
        ArrayMap<Integer, List<DBHeartRateDataStat>> arrayMap = new ArrayMap<>();
        if (!l80.b(list)) {
            long jR = h55.r(list.get(0).getDate() * 1000);
            long jL = h55.l(list.get(0).getDate() * 1000);
            int i = h55.i(list.get(0).getDate() * 1000);
            for (DBHeartRateDataStat dBHeartRateDataStat : list) {
                if (dBHeartRateDataStat.getDate() * 1000 < jR || dBHeartRateDataStat.getDate() * 1000 > jL) {
                    i = h55.i(dBHeartRateDataStat.getDate() * 1000);
                    jR = h55.r(dBHeartRateDataStat.getDate() * 1000);
                    jL = h55.l(dBHeartRateDataStat.getDate() * 1000);
                }
                List<DBHeartRateDataStat> list2 = arrayMap.get(Integer.valueOf(i));
                if (list2 != null) {
                    list2.add(dBHeartRateDataStat);
                } else {
                    arrayMap.put(Integer.valueOf(i), new ArrayList(Collections.singletonList(dBHeartRateDataStat)));
                }
            }
        }
        return arrayMap;
    }

    public final SupportSQLiteQuery s(String str, long j, long j2, String str2, int i, int i2) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHeartRateTable.TABLE_NAME).groupBy(e4l.b(i, 30, DBTableConstants.DBHeartRateTable.TABLE_NAME)).orderBy("data_created_timestamp" + str2).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1 and heart_rate_type = ?", new Object[]{str, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i2)}).create();
    }

    public final SupportSQLiteQuery t(String str, long j, long j2, String str2, int i) {
        SupportSQLiteQueryBuilder supportSQLiteQueryBuilderGroupBy = SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHeartRateTable.TABLE_NAME).columns(new String[]{"ssoid", "device_type", "device_unique_id", "data_created_timestamp/1000 as date", "max(heart_rate_value) as max_hr", "min(heart_rate_value) as min_hr", "max(case when heart_rate_type = " + i + " then heart_rate_value end) as average_hr", "min(case when heart_rate_type = " + i + " then heart_rate_value end) as rest_hr", "max(case when heart_rate_type = " + i + " then data_created_timestamp/1000 end) as metadata", "min(case when heart_rate_type = " + i + " then data_created_timestamp/1000 end) as sync_status"}).groupBy(e4l.b(11, 30, DBTableConstants.DBHeartRateTable.TABLE_NAME));
        StringBuilder sb = new StringBuilder();
        sb.append("data_created_timestamp");
        sb.append(str2);
        return supportSQLiteQueryBuilderGroupBy.orderBy(sb.toString()).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1 and heart_rate_type in (0,2,3,6,7)", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
