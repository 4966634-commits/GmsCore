package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import com.heytap.databaseengineservice.db.table.stress.DBStressDataStat;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class vnl extends tck {
    public boolean d = false;
    public final lil c = this.b.U0();

    private synchronized void e(List<SportHealthData> list, boolean z) {
        try {
            wm4.c("StressStat", String.format("stat start size:%s", Integer.valueOf(list.size())));
            if (((DBStress) list.get(0)).getStressType() == 1) {
                wm4.a("StressStat", String.format("stat stress:%s", list.get(0)));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            Iterator<SportHealthData> it = list.iterator();
            while (it.hasNext()) {
                DBStress dBStress = (DBStress) it.next();
                if (!map.containsKey(Integer.valueOf(h55.i(dBStress.getDataCreatedTimestamp())))) {
                    map.put(Integer.valueOf(h55.i(dBStress.getDataCreatedTimestamp())), dBStress);
                }
            }
            this.d = false;
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                c((DBStress) it2.next(), z);
            }
            if (this.d) {
                wm4.c("StressStat", "statDay today stress stat changed!");
                z12.e(this.a, 11);
            }
            wm4.c("StressStat", String.format("StressStat saveStat size:%s, totalTime:%s", Integer.valueOf(list.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        e(list, z);
    }

    public final int b(List<DBStressDataStat> list) {
        float averageStress = 0.0f;
        while (list.iterator().hasNext()) {
            averageStress += r2.next().getAverageStress();
        }
        return new BigDecimal(averageStress / list.size()).setScale(0, RoundingMode.HALF_UP).intValue();
    }

    public final void c(DBStress dBStress, boolean z) {
        String ssoid = dBStress.getSsoid();
        long jR = h55.r(dBStress.getDataCreatedTimestamp());
        long jL = h55.l(dBStress.getDataCreatedTimestamp());
        int i = h55.i(dBStress.getDataCreatedTimestamp());
        String strS = h55.s(null);
        DBStressDataStat dBStressDataStatC = this.c.c(d(ssoid, jR, jL, i, e4l.b(4, 0, DBTableConstants.DBStressTable.TABLE_NAME), " asc"));
        List<DBStressDataStat> listJ = this.c.j(yol.o(ssoid, jR, jL, " asc"));
        if (dBStressDataStatC != null) {
            wm4.c("StressStat", String.format("saveOneStat() db stat data:(maxStress:%s, minStress:%s, avgStress:%s, relaxTime:%s, normalTime:%s, middleTime:%s, highTime:%s, date:%s)", Integer.valueOf(dBStressDataStatC.getMaxStress()), Integer.valueOf(dBStressDataStatC.getMinStress()), Integer.valueOf(dBStressDataStatC.getAverageStress()), Integer.valueOf(dBStressDataStatC.getRelaxStressTotalTime()), Integer.valueOf(dBStressDataStatC.getNormalStressTotalTime()), Integer.valueOf(dBStressDataStatC.getMiddleStressTotalTime()), Integer.valueOf(dBStressDataStatC.getHighStressTotalTime()), Integer.valueOf(i)));
            if (!l80.b(listJ)) {
                dBStressDataStatC.setAverageStress(b(listJ));
            }
            dBStressDataStatC.setTimezone(strS);
            dBStressDataStatC.setSyncStatus(dBStress.getSyncStatus());
            uck.b(1018).a(Collections.singletonList(dBStressDataStatC), z);
        }
        if (i == h55.i(System.currentTimeMillis())) {
            this.d = true;
        }
    }

    public final SupportSQLiteQuery d(String str, long j, long j2, int i, String str2, String str3) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBStressTable.TABLE_NAME).columns(new String[]{"0 as _id", "ssoid", "device_unique_id", i + " as date", "max(stress_value) as max_hr", "min(stress_value) as min_hr", "avg(stress_value) as average_hr", "sum(case when stress_value <= 29 and stress_value > 0 then 1 else 0 end) as relax_stress_total_time", "sum(case when stress_value <= 59 and stress_value > 29 then 1 else 0 end) as normal_stress_total_time", "sum(case when stress_value <= 79 and stress_value > 59 then 1 else 0 end) as middle_stress_total_time", "sum(case when stress_value <= 100 and stress_value > 79 then 1 else 0 end) as high_stress_total_time", "sync_status", "0 as modified_timestamp", "updated"}).distinct().groupBy(str2).orderBy("data_created_timestamp" + str3).selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1 and stress_type in (0,1)", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
