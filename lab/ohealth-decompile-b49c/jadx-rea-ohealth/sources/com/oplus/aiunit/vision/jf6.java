package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.model.DisturbSleep;
import com.heytap.databaseengine.model.DisturbSleepStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBDisturbSleep;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class jf6 extends e8k<DBDisturbSleep, DisturbSleep> {
    public final pe6 d = this.c.E();

    public static SupportSQLiteQuery o(String str, long j, long j2, int i, int i2) {
        String[] strArr;
        String str2;
        String str3 = i == 0 ? " asc" : " desc";
        if (11 == i2) {
            strArr = new String[]{"ssoid", DBTableConstants.DisturbSleep.PACKAGE_NAME, DBTableConstants.DisturbSleep.APP_NAME, "start_timestamp", "sum(use_time) as use_time", "count(package_name) as sync_status"};
            str2 = e4l.b(i2, 30, DBTableConstants.DisturbSleep.TABLE_NAME) + ", package_name";
        } else {
            strArr = null;
            str2 = null;
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DisturbSleep.TABLE_NAME).columns(strArr).groupBy(str2).orderBy("start_timestamp" + str3).selection("ssoid = ? and start_timestamp between ? and ?", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<DisturbSleep> list) {
        wm4.c("DisturbSleepStore", "saveSportHealthData list size is " + list.size());
        if (l80.b(list)) {
            wm4.d("DisturbSleepStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("DisturbSleepStore", "saveSportHealthData size is " + list.size());
        ArrayList arrayList = new ArrayList();
        n(list, arrayList);
        return p(arrayList);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DisturbSleep> g(List<DBDisturbSleep> list, DataReadOption dataReadOption) {
        return i25.a.h(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public void i(int i, List<?> list, IDataReadResultListener iDataReadResultListener, DataReadOption dataReadOption) throws RemoteException {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int sortOrder = dataReadOption.getSortOrder();
        int groupUnitType = dataReadOption.getGroupUnitType();
        wm4.c("DisturbSleepStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("DisturbSleepStore", sb.toString());
        if (11 != groupUnitType) {
            super.i(i, list, iDataReadResultListener, dataReadOption);
            return;
        }
        List<DBDisturbSleep> listI = this.d.i(o(ssoid, startTime, endTime, sortOrder, groupUnitType));
        ArrayList arrayList = new ArrayList();
        if (!l80.b(listI)) {
            wm4.c("DisturbSleepStore", "readActual listData size is " + listI.size() + ", startTime = " + dataReadOption.getStartTime() + ", endTime = " + dataReadOption.getEndTime());
            for (DBDisturbSleep dBDisturbSleep : listI) {
                DisturbSleepStat disturbSleepStat = new DisturbSleepStat();
                disturbSleepStat.setDate((int) (dBDisturbSleep.getStartTimestamp() / 1000));
                disturbSleepStat.setLunchCount(dBDisturbSleep.getSyncStatus());
                disturbSleepStat.setPackageName(dBDisturbSleep.getPackageName());
                disturbSleepStat.setAppName(dBDisturbSleep.getAppName());
                disturbSleepStat.setSsoid(dBDisturbSleep.getSsoid());
                disturbSleepStat.setTotalDuration(dBDisturbSleep.getUseTime());
                disturbSleepStat.setTimezone(h55.s(null));
                arrayList.add(disturbSleepStat);
            }
        }
        wx4.k(i, arrayList, iDataReadResultListener);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBDisturbSleep> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int sortOrder = dataReadOption.getSortOrder();
        int groupUnitType = dataReadOption.getGroupUnitType();
        wm4.c("DisturbSleepStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("DisturbSleepStore", sb.toString());
        DataSyncOption dataSyncOption = new DataSyncOption();
        dataSyncOption.setSsoid(ssoid);
        dataSyncOption.setEarliestVersion(startTime);
        new g3m(dataSyncOption).c(startTime, endTime);
        if (groupUnitType == 11) {
            return null;
        }
        return this.d.i(o(ssoid, startTime, endTime, sortOrder, groupUnitType));
    }

    public final void n(List<DisturbSleep> list, List<DBDisturbSleep> list2) {
        for (DisturbSleep disturbSleep : list) {
            DBDisturbSleep dBDisturbSleep = new DBDisturbSleep();
            dBDisturbSleep.setSsoid(disturbSleep.getSsoid());
            dBDisturbSleep.setPackageName(disturbSleep.getPackageName());
            dBDisturbSleep.setAppName(disturbSleep.getAppName());
            dBDisturbSleep.setStartTimestamp(disturbSleep.getStartTimestamp());
            dBDisturbSleep.setUseTime(disturbSleep.getUseTime());
            list2.add(dBDisturbSleep);
        }
    }

    public int p(List<DBDisturbSleep> list) {
        if (l80.b(list)) {
            wm4.d("DisturbSleepStore", "save data change to db data list is null or empty!");
            return 0;
        }
        wm4.c("DisturbSleepStore", "dataList: " + list);
        return !this.d.a(list).isEmpty() ? 0 : 101001;
    }
}
