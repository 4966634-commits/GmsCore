package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.HearingHealth;
import com.heytap.databaseengine.model.HearingHealthStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class o19 extends e8k<DBHearingHealth, HearingHealth> {
    public final p09 d = this.c.W();

    public static SupportSQLiteQuery n(String str, long j, long j2, String str2, int i) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHearingHealthTable.TABLE_NAME).orderBy("data_created_timestamp" + str2).limit(String.valueOf(i)).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<HearingHealth> list) {
        if (l80.b(list)) {
            wm4.d("HearingHealthStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("HearingHealthStore", "saveSportHealthData size is " + list.size());
        return !this.d.a(nk8.d(nk8.g(list), DBHearingHealth.class)).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBHearingHealth> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_HEARING_HEALTH);
        for (DBHearingHealth dBHearingHealth : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_HEARING_HEALTH).e(dBHearingHealth.getDataCreatedTimestamp()).c(Element.ELEMENT_HEARING_HEALTH, (int) dBHearingHealth.getDbValue()).c(Element.ELEMENT_DURATION, (int) (dBHearingHealth.getDuration() / 1000)).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<HearingHealth> g(List<DBHearingHealth> list, DataReadOption dataReadOption) {
        return i25.a.q(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        wm4.c("HearingHealthStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HearingHealthStore", sb.toString());
        if (dataReadOption.getGroupUnitType() < 1) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
        } else if (dataReadOption.getCount() <= 0) {
            wx4.k(i, nk8.d(nk8.g(this.d.j(o(ssoid, startTime, endTime, dataReadOption.getSortOrder() == 0 ? " asc" : " desc", dataReadOption.getGroupUnitType()))), HearingHealthStat.class), iDataReadResultListener);
        } else {
            wx4.k(i, this.d.c(dataReadOption.getSsoid(), 1), iDataReadResultListener);
        }
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBHearingHealth> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        wm4.c("HearingHealthStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("HearingHealthStore", sb.toString());
        if (dataReadOption.getGroupUnitType() >= 1) {
            return null;
        }
        if (count <= 0) {
            return this.d.l(ssoid, startTime, endTime, 1, dataReadOption.getSortOrder());
        }
        List<DBHearingHealth> listD = this.d.d(n(ssoid, startTime, endTime, str, count));
        wm4.a("HearingHealthStore", "data:" + listD);
        return listD;
    }

    public final SupportSQLiteQuery o(String str, long j, long j2, String str2, int i) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHearingHealthTable.TABLE_NAME).columns(new String[]{"ssoid", "device_unique_id", "device_name", "data_created_timestamp/1000 as date", "max(db_value) as max_value", "min(db_value) as min_value", "avg(db_value) as average_value", "sum(duration) as total_duration"}).groupBy(e4l.b(i, 30, DBTableConstants.DBHearingHealthTable.TABLE_NAME)).orderBy("data_created_timestamp" + str2).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
