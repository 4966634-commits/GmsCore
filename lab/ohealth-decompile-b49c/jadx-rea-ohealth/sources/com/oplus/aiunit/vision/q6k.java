package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.StepFrequency;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import com.heytap.databaseengineservice.db.table.DBSportDataStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class q6k extends e8k<DBSportDataDetail, SportDataDetail> {
    public final u5k d = this.c.P0();

    public q6k() {
        this.b = new mqe();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.dx9
    public int a(List<DataSet> list) {
        return c(h(list));
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setStartTime(dataDeleteOption.getStartTime());
        dataReadOption.setEndTime(dataDeleteOption.getEndTime());
        dataReadOption.setDataTable(dataDeleteOption.getDataTable());
        dataReadOption.setReadSportMode(dataDeleteOption.getSportMode());
        dataReadOption.setSsoid(dataDeleteOption.getSsoid());
        return this.d.j(k(dataReadOption));
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<SportDataDetail> list) {
        wm4.c("SportDataDetailStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBSportDataDetail> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_DAILY_ACTIVITY);
        for (DBSportDataDetail dBSportDataDetail : list) {
            q6k q6kVar = this;
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_DAILY_ACTIVITY).e(dBSportDataDetail.getStartTimestamp()).f(q6kVar.j(dBSportDataDetail.getStartTimestamp(), dataReadOption.getGroupUnitType(), dBSportDataDetail.getTimestamp())).c(Element.ELEMENT_STEP, dBSportDataDetail.getSteps()).c(Element.ELEMENT_DISTANCE, dBSportDataDetail.getDistance()).c(Element.ELEMENT_CALORIE, (int) dBSportDataDetail.getCalories()).a());
            this = q6kVar;
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SportDataDetail> g(List<DBSportDataDetail> list, DataReadOption dataReadOption) {
        int groupUnitType = dataReadOption.getGroupUnitType();
        List<SportDataDetail> listO = i25.a.O(list);
        if (listO == null) {
            return null;
        }
        if (groupUnitType == 3 && dataReadOption.getReadSportMode() == -3) {
            int anchor = dataReadOption.getAnchor();
            int count = dataReadOption.getCount();
            String str = " start_time " + (dataReadOption.getSortOrder() == 0 ? " asc" : " desc");
            String strB = e4l.b(groupUnitType, dataReadOption.getGroupUnitSize(), "DBSportDataDetail");
            if (count > anchor) {
                str = str + " limit " + anchor + Consistents.CONTACT_DOS + count;
            }
            List<DBSportDataStat> listO2 = this.d.o(p(dataReadOption.getSsoid(), 0, dataReadOption.getStartTime(), dataReadOption.getEndTime(), 0, 30, strB, str));
            if (!l80.b(listO)) {
                for (int i = 0; i < listO.size(); i++) {
                    if (!l80.b(listO2)) {
                        wm4.a("SportDataDetailStore", String.format("daily event get hours move about times:%s", Integer.valueOf(listO2.get(i).getTotalMoveAboutTimes())));
                        if (listO2.get(i).getTotalMoveAboutTimes() > 0) {
                            listO.get(i).setMoveAbout(1);
                        }
                    }
                }
            }
        }
        return listO;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<SportDataDetail> h(List<DataSet> list) {
        return super.h(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        if (!"activity_step_frequency".equals(dataReadOption.getDataReadType())) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
            return;
        }
        wm4.c("SportDataDetailStore", "read step frequency");
        List<DBSportDataDetail> listM = this.d.m(o(dataReadOption.getSsoid(), dataReadOption.getStartTime(), dataReadOption.getEndTime(), dataReadOption.getSortOrder() == 0 ? " asc" : " desc"));
        ArrayList arrayList = new ArrayList();
        if (!l80.b(listM)) {
            for (DBSportDataDetail dBSportDataDetail : listM) {
                arrayList.add(new StepFrequency(dBSportDataDetail.getSsoid(), dBSportDataDetail.getDeviceUniqueId(), h55.i(dBSportDataDetail.getStartTimestamp()), dBSportDataDetail.getSteps(), dBSportDataDetail.getDistance()));
            }
        }
        wm4.a("SportDataDetailStore", "freList:" + arrayList);
        wx4.k(i, arrayList, iDataReadResultListener);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBSportDataDetail> k(DataReadOption dataReadOption) {
        int i;
        q6k q6kVar;
        SupportSQLiteQuery supportSQLiteQueryQ;
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readSportMode = dataReadOption.getReadSportMode();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        wm4.c("SportDataDetailStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SportDataDetailStore", sb.toString());
        if (groupUnitType < 1) {
            if ("activity_step_frequency".equals(dataReadOption.getDataReadType())) {
                return null;
            }
            return "one_day_or_one_data".equals(dataReadOption.getDataReadType()) ? count > 0 ? this.d.c(ssoid, startTime, endTime, 1, sortOrder, count) : this.d.l(ssoid, startTime, endTime, 1, sortOrder) : dataReadOption.getAggregateType() == 103 ? this.d.r(ssoid, startTime, endTime) : dataReadOption.getAggregateType() == 107 ? this.d.n(ssoid, startTime, endTime) : this.d.k(ssoid, startTime, endTime);
        }
        String str = sortOrder == 0 ? " asc" : " desc";
        String strB = e4l.b(groupUnitType, dataReadOption.getGroupUnitSize(), "DBSportDataDetail");
        String str2 = " start_time " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        String str3 = str2;
        if (readSportMode != -3) {
            q6kVar = this;
            supportSQLiteQueryQ = q6kVar.n(ssoid, startTime, endTime, readSportMode, strB, str3);
            i = readSportMode;
        } else {
            i = readSportMode;
            q6kVar = this;
            supportSQLiteQueryQ = q6kVar.q(ssoid, startTime, endTime, strB, str3);
        }
        wm4.a("SportDataDetailStore", "readSportDataDetail aggregate query str:" + supportSQLiteQueryQ.getQuery() + ", who is " + ssoid + " sportMode is " + i);
        return q6kVar.d.m(supportSQLiteQueryQ);
    }

    public final SupportSQLiteQuery n(String str, long j, long j2, int i, String str2, String str3) {
        String str4;
        if (i == -2) {
            str4 = " != " + i;
        } else {
            str4 = " = " + i;
        }
        return SupportSQLiteQueryBuilder.builder("DBSportDataDetail").columns(new String[]{"_id", "device_unique_id", "case when device_category = 'Band' then device_category end as device_category", "ssoid", "start_time", "end_time", i + " as sport_mode", "display", "timezone", "modified_time", "updated", "sum(steps) as steps", "sum(distance) as distance", "sum(calories) as calories", "sync_status", "sum(amount_of_exercise) as amount_of_exercise", "sum(altitude_offset) as altitude_offset", "sum(workout) as workout", "sum(sedentary_state) as sedentary_state"}).groupBy(!TextUtils.isEmpty(str2) ? str2 : null).orderBy(str3).selection("ssoid = ? and start_time between ? and ? and display = 1 and sport_mode" + str4, new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    public final SupportSQLiteQuery o(String str, long j, long j2, String str2) {
        return SupportSQLiteQueryBuilder.builder("DBSportDataDetail").columns(new String[]{"device_unique_id", "ssoid", "start_time", "end_time", "min(steps) as steps", "max(steps) as distance"}).groupBy(e4l.b(4, 0, "DBSportDataDetail")).orderBy("start_time" + str2).selection("ssoid = ? and start_time between ? and ? and display = 1 and steps > 0", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    public SupportSQLiteQuery p(String str, int i, long j, long j2, int i2, int i3, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder("DBSportDataDetail").columns(new String[]{"0 as _id", "ssoid", "device_unique_id", "sport_mode", i + " as date", "sum(case when device_category in ('Watch') then steps > " + i2 + " when device_category not in ('Watch','Phone','mobile','') then steps > " + i3 + " end) as total_move_about_times"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and start_time between ? and ? and display = 1 and device_category not in ('Phone','mobile','')", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    public final SupportSQLiteQuery q(String str, long j, long j2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder("DBSportDataDetail").columns(new String[]{"_id", "device_unique_id", "ssoid", "start_time", "end_time", "sport_mode", "display", "timezone", "sum(steps) as steps", "sum(distance) as distance", "sum(calories) as calories", "sync_status", "device_category", "sum(altitude_offset) as altitude_offset", "sum(amount_of_exercise) as amount_of_exercise", "sum(workout) as workout", "sum(sedentary_state) as sedentary_state"}).groupBy(str2).orderBy(str3).selection("ssoid = ? and start_time between ? and ? and display = 1 and device_category not in ('Phone','mobile','')", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
