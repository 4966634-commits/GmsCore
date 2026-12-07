package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n89 extends tck {
    public final j99 d = new j99();
    public final y39 c = this.b.Y();

    @NonNull
    public static DBPhysicalMentalStat b(DBHeartRateDataStat dBHeartRateDataStat, String str, int i) {
        DBPhysicalMentalStat dBPhysicalMentalStat = new DBPhysicalMentalStat();
        dBPhysicalMentalStat.setSsoid(dBHeartRateDataStat.getSsoid());
        dBPhysicalMentalStat.setDataClient(str);
        dBPhysicalMentalStat.setDate(dBHeartRateDataStat.getDate());
        dBPhysicalMentalStat.setSyncStatus(i);
        dBPhysicalMentalStat.setAvgRestingHeartRate(dBHeartRateDataStat.getRestHeartRate());
        return dBPhysicalMentalStat;
    }

    private synchronized void d(List<SportHealthData> list, boolean z) {
        try {
            wm4.c("HeartRateStat", String.format("stat start size:%s", Integer.valueOf(list.size())));
            if (((DBHeartRate) list.get(0)).getHeartRateType() == 1) {
                wm4.a("HeartRateStat", String.format("stat HR:%s", list.get(0)));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            Iterator<SportHealthData> it = list.iterator();
            while (it.hasNext()) {
                DBHeartRate dBHeartRate = (DBHeartRate) it.next();
                if (!map.containsKey(Integer.valueOf(h55.i(dBHeartRate.getDataCreatedTimestamp())))) {
                    map.put(Integer.valueOf(h55.i(dBHeartRate.getDataCreatedTimestamp())), dBHeartRate);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                c((DBHeartRate) it2.next(), z, arrayList);
            }
            uck.b(1074).a(new ArrayList(arrayList), false);
            wm4.c("HeartRateStat", "statDay today heart rate stat changed!");
            z12.e(this.a, 9);
            wm4.c("HeartRateStat", String.format("HeartRateStat saveStat size:%s, totalTime:%s", Integer.valueOf(list.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        d(list, z);
    }

    public final void c(DBHeartRate dBHeartRate, boolean z, List<DBPhysicalMentalStat> list) {
        String ssoid = dBHeartRate.getSsoid();
        long jR = h55.r(dBHeartRate.getDataCreatedTimestamp());
        long jL = h55.l(dBHeartRate.getDataCreatedTimestamp());
        int i = h55.i(dBHeartRate.getDataCreatedTimestamp());
        int syncStatus = dBHeartRate.getSyncStatus();
        String strS = h55.s(null);
        String strB = e4l.b(4, 0, DBTableConstants.DBHeartRateTable.TABLE_NAME);
        DBHeartRateDataStat dBHeartRateDataStatK = this.c.k(this.d.o(ssoid, jR, jL, i, strB, " asc", 0));
        DBHeartRateDataStat dBHeartRateDataStatK2 = this.c.k(this.d.o(ssoid, jR, jL, i, strB, " asc", 1));
        DBHeartRateDataStat dBHeartRateDataStatK3 = this.c.k(this.d.o(ssoid, jR, jL, i, strB, " asc", 3));
        if (dBHeartRateDataStatK != null) {
            if (dBHeartRateDataStatK2 != null) {
                dBHeartRateDataStatK.setRestHeartRate(dBHeartRateDataStatK2.getRestHeartRate());
                dBHeartRateDataStatK.setWalkAvgHeartRate(dBHeartRateDataStatK2.getWalkAvgHeartRate());
                dBHeartRateDataStatK.setSleepBaseHeartRate(dBHeartRateDataStatK2.getSleepBaseHeartRate());
                list.add(b(dBHeartRateDataStatK, dBHeartRate.getDeviceUniqueId(), syncStatus));
            }
            JSONObject jSONObject = new JSONObject();
            if (dBHeartRateDataStatK3 != null) {
                try {
                    cgl.B(jSONObject, HeartRateDataStat.QUIET_HR_HIGH_MAX, dBHeartRateDataStatK3.getMaxHeartRate());
                    cgl.B(jSONObject, HeartRateDataStat.QUIET_HR_HIGH_MIN, dBHeartRateDataStatK3.getMinHeartRate());
                    cgl.B(jSONObject, HeartRateDataStat.LOW_HR_WARN_MAX, dBHeartRateDataStatK3.getAverageHeartRate());
                    cgl.B(jSONObject, HeartRateDataStat.LOW_HR_WARN_MIN, dBHeartRateDataStatK3.getSyncStatus());
                    cgl.B(jSONObject, HeartRateDataStat.WALK_AVG_HR, dBHeartRateDataStatK3.getRestHeartRate());
                    cgl.B(jSONObject, HeartRateDataStat.SLEEP_BASE_HR, dBHeartRateDataStatK3.getUpdated());
                } catch (JSONException e) {
                    wm4.b("HeartRateStat", "JSONException e = " + e.getMessage());
                }
            }
            wm4.c("HeartRateStat", String.format("saveOneStat() db stat data:(maxHR:%s, minHR:%s, avgHR:%s, restHR:%s, metadata:%s, date:%s)", Integer.valueOf(dBHeartRateDataStatK.getMaxHeartRate()), Integer.valueOf(dBHeartRateDataStatK.getMinHeartRate()), Integer.valueOf(dBHeartRateDataStatK.getAverageHeartRate()), Integer.valueOf(dBHeartRateDataStatK.getRestHeartRate()), dBHeartRateDataStatK.getMetadata(), Integer.valueOf(i)));
            dBHeartRateDataStatK.setMetadata(jSONObject.toString());
            dBHeartRateDataStatK.setTimezone(strS);
            dBHeartRateDataStatK.setSyncStatus(syncStatus);
            uck.b(1009).a(Collections.singletonList(dBHeartRateDataStatK), z);
        }
    }
}
