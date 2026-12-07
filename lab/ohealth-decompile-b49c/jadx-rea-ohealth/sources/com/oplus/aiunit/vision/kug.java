package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.apiv3.data.DataPoint;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class kug extends e8k<DBRelax, Relax> {
    public final fsg d = this.c.s0();

    public kug() {
        this.b = new stg();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<Relax> list) {
        wm4.c("RelaxStore", "saveSportHealthData list size is " + list.size());
        return this.b.a(list) ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DataSet> f(List<DBRelax> list, DataReadOption dataReadOption) {
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarBuilder = DataSet.builder(DataType.TYPE_RELAX);
        for (DBRelax dBRelax : list) {
            bVarBuilder.a(DataPoint.builder(DataType.TYPE_RELAX).e(dBRelax.getStartTimestamp()).c(Element.ELEMENT_TYPE, dBRelax.getType()).c(Element.ELEMENT_SUB_TYPE, dBRelax.getSubType()).c(Element.ELEMENT_PRESSURE, dBRelax.getStressValue()).c(Element.ELEMENT_DURATION, dBRelax.getRelaxDuration()).a());
        }
        arrayList.add(bVarBuilder.c());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<Relax> g(List<DBRelax> list, DataReadOption dataReadOption) {
        return i25.a.B(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        if (groupUnitType < 1) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
            return;
        }
        String strB = e4l.b(groupUnitType, dataReadOption.getGroupUnitSize(), DBTableConstants.DBRelaxTable.TABLE_NAME);
        String str2 = " start_timestamp " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, h55.i(startTime), startTime, endTime, strB, str2);
        wm4.a("RelaxStore", "readRelax aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        wx4.k(dataReadOption.getDataTable(), nk8.d(nk8.g(this.d.h(supportSQLiteQueryN)), RelaxStat.class), iDataReadResultListener);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBRelax> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int readHealthDataType = dataReadOption.getReadHealthDataType() == 0 ? -2 : dataReadOption.getReadHealthDataType();
        wm4.c("RelaxStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("RelaxStore", sb.toString());
        if (groupUnitType >= 1) {
            return null;
        }
        List<DBRelax> listK = readHealthDataType == -2 ? this.d.k(ssoid, startTime, endTime) : this.d.g(ssoid, startTime, endTime, readHealthDataType);
        wm4.a("RelaxStore", "relax data: " + listK);
        return listK;
    }

    public final SupportSQLiteQuery n(String str, int i, long j, long j2, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBRelaxTable.TABLE_NAME).columns(new String[]{"ssoid", "device_unique_id", "start_timestamp", i + " as date", "type", "sum(relax_duration) as total_duration", "count(start_timestamp) as total_counts"}).groupBy("type," + str2).orderBy(str3).selection("ssoid = ? and start_timestamp between ? and ? and display = 1 and type in (1,2,3)", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
