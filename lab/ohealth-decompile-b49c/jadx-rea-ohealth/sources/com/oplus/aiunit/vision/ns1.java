package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturationDataStat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class ns1 extends tck {
    public boolean d = false;
    public final vr1 c = this.b.n();

    public static SupportSQLiteQuery d(String str, long j, long j2, int i) {
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME).columns(new String[]{"0 as _id", "ssoid", "device_unique_id", i + " as date", "max(blood_oxygen_saturation_value) as max_blood_oxygen_saturation", "min(blood_oxygen_saturation_value) as min_blood_oxygen_saturation", "avg(blood_oxygen_saturation_value) as average_blood_oxygen_saturation", "sync_status", "0 as modified_timestamp", "updated"}).distinct().groupBy(e4l.b(8, 0, DBTableConstants.DBBloodOxygenSaturationTable.TABLE_NAME)).orderBy("data_created_timestamp desc").limit("1").selection("ssoid = ? and data_created_timestamp between ? and ? and display = 1 and blood_oxygen_saturation_type in (0,1,2)", new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        e(list, z);
    }

    public final void b(boolean z, String str, String str2, int i, long j, int i2) {
        DBBloodOxygenSaturationDataStat dBBloodOxygenSaturationDataStatK = this.c.k(str, h55.r(j), h55.l(j), i, Arrays.asList(sv8.c));
        if (dBBloodOxygenSaturationDataStatK != null) {
            dBBloodOxygenSaturationDataStatK.setLowBloodOxygenSaturationTotalTime(this.c.j(str, r2, r4, sv8.a));
            if (dBBloodOxygenSaturationDataStatK.getMinBloodOxygenSaturation() < 90) {
                dBBloodOxygenSaturationDataStatK.setLowBloodOxygenSaturationDay(1);
            }
            dBBloodOxygenSaturationDataStatK.setTimezone(str2);
            dBBloodOxygenSaturationDataStatK.setSyncStatus(i2);
            wm4.a("BloodOxygenSaturationStat", "saveOneStat() spo2DataStat: " + dBBloodOxygenSaturationDataStatK);
            uck.b(1015).a(Collections.singletonList(dBBloodOxygenSaturationDataStatK), z);
        }
    }

    public final void c(DBBloodOxygenSaturation dBBloodOxygenSaturation, boolean z) {
        String ssoid = dBBloodOxygenSaturation.getSsoid();
        String strS = h55.s(null);
        long jL = h55.l(dBBloodOxygenSaturation.getDataCreatedTimestamp());
        int i = h55.i(jL);
        b(z, ssoid, strS, i, jL, dBBloodOxygenSaturation.getSyncStatus());
        if (i == h55.i(System.currentTimeMillis())) {
            this.d = true;
        }
    }

    public final synchronized void e(List<SportHealthData> list, boolean z) {
        try {
            wm4.c("BloodOxygenSaturationStat", "stat start size is " + list.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            Iterator<SportHealthData> it = list.iterator();
            while (it.hasNext()) {
                DBBloodOxygenSaturation dBBloodOxygenSaturation = (DBBloodOxygenSaturation) it.next();
                if (!map.containsKey(Integer.valueOf(h55.i(dBBloodOxygenSaturation.getDataCreatedTimestamp())))) {
                    map.put(Integer.valueOf(h55.i(dBBloodOxygenSaturation.getDataCreatedTimestamp())), dBBloodOxygenSaturation);
                }
            }
            this.d = false;
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                c((DBBloodOxygenSaturation) it2.next(), z);
            }
            if (this.d) {
                wm4.c("BloodOxygenSaturationStat", "statDay today spo2 stat changed!");
                z12.e(this.a, 10);
            }
            wm4.c("BloodOxygenSaturationStat", "BloodOxygenSaturation saveStat size = " + list.size() + ", totalTime = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }
}
