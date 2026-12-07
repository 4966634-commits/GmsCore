package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class a19 extends tck {
    public boolean d = false;
    public final p09 c = this.b.W();

    private synchronized void d(List<SportHealthData> list, boolean z) {
        try {
            wm4.c("HearingHealthDataStat", String.format("stat start size:%s", Integer.valueOf(list.size())));
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            Iterator<SportHealthData> it = list.iterator();
            while (it.hasNext()) {
                DBHearingHealth dBHearingHealth = (DBHearingHealth) it.next();
                if (!map.containsKey(Integer.valueOf(h55.i(dBHearingHealth.getDataCreatedTimestamp())))) {
                    map.put(Integer.valueOf(h55.i(dBHearingHealth.getDataCreatedTimestamp())), dBHearingHealth);
                }
            }
            this.d = false;
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                b((DBHearingHealth) it2.next(), z);
            }
            if (this.d) {
                wm4.c("HearingHealthDataStat", "statDay today stress stat changed!");
                z12.e(this.a, 14);
            }
            wm4.c("HearingHealthDataStat", String.format("StressStat saveStat size:%s, totalTime:%s", Integer.valueOf(list.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        d(list, z);
    }

    public final void b(DBHearingHealth dBHearingHealth, boolean z) {
        String ssoid = dBHearingHealth.getSsoid();
        long jR = h55.r(dBHearingHealth.getDataCreatedTimestamp());
        long jL = h55.l(dBHearingHealth.getDataCreatedTimestamp());
        int i = h55.i(dBHearingHealth.getDataCreatedTimestamp());
        int syncStatus = dBHearingHealth.getSyncStatus();
        String strS = h55.s(null);
        DBHearingHealthStat dBHearingHealthStatF = this.c.f(c(ssoid, jR, jL, i, e4l.b(4, 0, DBTableConstants.DBHearingHealthTable.TABLE_NAME), " asc"));
        if (dBHearingHealthStatF != null) {
            wm4.c("HearingHealthDataStat", String.format("saveOneStat() db stat data:(maxStress:%s, minStress:%s, avgStress:%s, totalDuration:%s, exposure:%s, date:%s)", Double.valueOf(dBHearingHealthStatF.getMaxValue()), Double.valueOf(dBHearingHealthStatF.getMinValue()), Double.valueOf(dBHearingHealthStatF.getAverageValue()), Long.valueOf(dBHearingHealthStatF.getTotalDuration()), Double.valueOf(dBHearingHealthStatF.getExposure()), Integer.valueOf(i)));
            dBHearingHealthStatF.setTimezone(strS);
            dBHearingHealthStatF.setSyncStatus(syncStatus);
            uck.b(1039).a(Collections.singletonList(dBHearingHealthStatF), z);
        }
        if (i == h55.i(System.currentTimeMillis())) {
            this.d = true;
        }
    }

    public final SupportSQLiteQuery c(String str, long j, long j2, int i, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBHearingHealthTable.TABLE_NAME).columns(new String[]{"0 as _id", "ssoid", "device_unique_id", i + " as date", "max(db_value) as max_value", "min(db_value) as min_value", "avg(db_value) as average_value", "sum(duration) as total_duration", "sync_status", "0 as modified_timestamp", "updated"}).distinct().groupBy(str2).orderBy("data_created_timestamp" + str3).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
