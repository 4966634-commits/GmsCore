package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class yol extends e8k<DBStress, Stress> {
    public final lil d = this.c.U0();

    public yol() {
        this.b = new tnl();
    }

    private static SupportSQLiteQuery n(String str, long j, long j2, String str2, int i) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBStressTable.TABLE_NAME).orderBy("data_created_timestamp" + str2).limit(String.valueOf(i)).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    public static SupportSQLiteQuery o(String str, long j, long j2, String str2) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBStressTable.TABLE_NAME).columns(new String[]{"ssoid", "device_unique_id", "device_name", "data_created_timestamp/1000 as date", "max(stress_value) as max_hr", "min(stress_value) as min_hr", "avg(stress_value) as average_hr"}).groupBy(e4l.b(11, 30, DBTableConstants.DBStressTable.TABLE_NAME)).orderBy("data_created_timestamp" + str2).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<Stress> list) {
        wm4.c("StressStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBStress> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_PRESSURE);
        for (DBStress dBStress : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_PRESSURE).e(dBStress.getStartTimestamp()).f(dBStress.getEndTimestamp()).c(Element.ELEMENT_PRESSURE, dBStress.getStressValue()).c(Element.ELEMENT_TYPE, dBStress.getStressType()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<Stress> g(List<DBStress> list, DataReadOption dataReadOption) {
        return i25.a.P(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        if (dataReadOption.getCount() > 0 || dataReadOption.getGroupUnitType() <= 2) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
        } else {
            wx4.k(i, nk8.d(nk8.g(this.d.j(o(ssoid, startTime, endTime, str))), StressDataStat.class), iDataReadResultListener);
        }
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBStress> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        wm4.c("StressStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("StressStore", sb.toString());
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        int count = dataReadOption.getCount();
        if (count <= 0) {
            if (dataReadOption.getGroupUnitType() > 2) {
                return null;
            }
            return this.d.k(ssoid, startTime, endTime, 1, dataReadOption.getSortOrder());
        }
        List<DBStress> listL = this.d.l(n(ssoid, startTime, endTime, str, count));
        wm4.a("StressStore", "data:" + listL);
        return listL;
    }
}
