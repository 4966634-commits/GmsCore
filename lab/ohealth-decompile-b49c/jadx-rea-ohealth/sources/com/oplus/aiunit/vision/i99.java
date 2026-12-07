package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBHeartRateDataStat;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i99 extends tck {
    public final o89 c = this.b.Z();

    public static void d(DBHeartRateDataStat dBHeartRateDataStat) {
        boolean z;
        int iY;
        int iY2;
        try {
            if (l80.a(dBHeartRateDataStat.getMetadata())) {
                return;
            }
            JSONObject jSONObject = new JSONObject(dBHeartRateDataStat.getMetadata());
            if (!jSONObject.has(HeartRateDataStat.WALK_AVG_HR) || dBHeartRateDataStat.getWalkAvgHeartRate() == (iY2 = cgl.y(jSONObject.getString(HeartRateDataStat.WALK_AVG_HR)))) {
                z = false;
            } else {
                dBHeartRateDataStat.setWalkAvgHeartRate(iY2);
                z = true;
            }
            if (jSONObject.has(HeartRateDataStat.SLEEP_BASE_HR) && dBHeartRateDataStat.getSleepBaseHeartRate() != (iY = cgl.y(jSONObject.getString(HeartRateDataStat.SLEEP_BASE_HR)))) {
                dBHeartRateDataStat.setSleepBaseHeartRate(iY);
                z = true;
            }
            if (z) {
                dBHeartRateDataStat.setSyncStatus(0);
                dBHeartRateDataStat.setUpdated(1);
            }
        } catch (JSONException e) {
            wm4.b("HeartRateStatProcess", "setSleepBaseHRAndWalkAvgHRValue exception: " + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        for (SportHealthData sportHealthData : list) {
            if (sportHealthData instanceof DBHeartRateDataStat) {
                DBHeartRateDataStat dBHeartRateDataStat = (DBHeartRateDataStat) sportHealthData;
                d(dBHeartRateDataStat);
                e(dBHeartRateDataStat, z);
            }
        }
    }

    public final int b(int i, int i2) {
        return cgl.p(Integer.valueOf(i2)) ? i : cgl.p(Integer.valueOf(i)) ? i2 : Math.min(i, i2);
    }

    public final int c(int i, int i2) {
        return cgl.p(Integer.valueOf(i2)) ? i : i2;
    }

    public final synchronized void e(DBHeartRateDataStat dBHeartRateDataStat, boolean z) {
        try {
            String ssoid = dBHeartRateDataStat.getSsoid();
            int date = dBHeartRateDataStat.getDate();
            DBHeartRateDataStat dBHeartRateDataStatM = this.c.m(ssoid, date);
            wm4.c("HeartRateStatProcess", String.format("insertOrUpdate() db stat data:(maxHR:%s, minHR:%s, avgHR:%s, restHR:%s, date:%s, MT:%s)", Integer.valueOf(dBHeartRateDataStat.getMaxHeartRate()), Integer.valueOf(dBHeartRateDataStat.getMinHeartRate()), Integer.valueOf(dBHeartRateDataStat.getAverageHeartRate()), Integer.valueOf(dBHeartRateDataStat.getRestHeartRate()), Integer.valueOf(date), Long.valueOf(dBHeartRateDataStat.getModifiedTimestamp())));
            if (dBHeartRateDataStatM != null) {
                wm4.c("HeartRateStatProcess", String.format("insertOrUpdate() old stat data:(oldMaxHR:%s, oldMinHR:%s, oldAvgHR:%s, oldRestHR:%s, date:%s)", Integer.valueOf(dBHeartRateDataStatM.getMaxHeartRate()), Integer.valueOf(dBHeartRateDataStatM.getMinHeartRate()), Integer.valueOf(dBHeartRateDataStatM.getAverageHeartRate()), Integer.valueOf(dBHeartRateDataStatM.getRestHeartRate()), Integer.valueOf(date)));
                if (dBHeartRateDataStat.getSyncStatus() > 0) {
                    dBHeartRateDataStatM.setMaxHeartRate(Math.max(c(dBHeartRateDataStatM.getMaxHeartRate(), dBHeartRateDataStat.getMaxHeartRate()), dBHeartRateDataStatM.getMaxHeartRate()));
                } else {
                    dBHeartRateDataStatM.setMaxHeartRate(c(dBHeartRateDataStatM.getMaxHeartRate(), dBHeartRateDataStat.getMaxHeartRate()));
                }
                if (dBHeartRateDataStat.getSyncStatus() > 0) {
                    dBHeartRateDataStatM.setMinHeartRate(Math.min(c(dBHeartRateDataStatM.getMinHeartRate(), dBHeartRateDataStat.getMinHeartRate()), dBHeartRateDataStatM.getMinHeartRate()));
                } else {
                    dBHeartRateDataStatM.setMinHeartRate(c(dBHeartRateDataStatM.getMinHeartRate(), dBHeartRateDataStat.getMinHeartRate()));
                }
                dBHeartRateDataStatM.setAverageHeartRate(c(dBHeartRateDataStatM.getAverageHeartRate(), dBHeartRateDataStat.getAverageHeartRate()));
                dBHeartRateDataStatM.setRestHeartRate(b(dBHeartRateDataStatM.getRestHeartRate(), dBHeartRateDataStat.getRestHeartRate()));
                if (dBHeartRateDataStat.getSyncStatus() > 0) {
                    dBHeartRateDataStatM.setWalkAvgHeartRate(Math.max(c(dBHeartRateDataStatM.getWalkAvgHeartRate(), dBHeartRateDataStat.getWalkAvgHeartRate()), dBHeartRateDataStatM.getWalkAvgHeartRate()));
                } else {
                    dBHeartRateDataStatM.setWalkAvgHeartRate(c(dBHeartRateDataStatM.getWalkAvgHeartRate(), dBHeartRateDataStat.getWalkAvgHeartRate()));
                }
                if (dBHeartRateDataStat.getSyncStatus() > 0) {
                    dBHeartRateDataStatM.setSleepBaseHeartRate(Math.max(c(dBHeartRateDataStatM.getSleepBaseHeartRate(), dBHeartRateDataStat.getSleepBaseHeartRate()), dBHeartRateDataStatM.getSleepBaseHeartRate()));
                } else {
                    dBHeartRateDataStatM.setSleepBaseHeartRate(c(dBHeartRateDataStatM.getSleepBaseHeartRate(), dBHeartRateDataStat.getSleepBaseHeartRate()));
                }
                dBHeartRateDataStatM.setMetadata(cgl.O(dBHeartRateDataStatM.getMetadata(), dBHeartRateDataStat.getMetadata()));
                if (dBHeartRateDataStat.getModifiedTimestamp() > dBHeartRateDataStatM.getModifiedTimestamp()) {
                    dBHeartRateDataStatM.setModifiedTimestamp(dBHeartRateDataStat.getModifiedTimestamp());
                }
                if (z) {
                    dBHeartRateDataStatM.setSyncStatus(0);
                    dBHeartRateDataStatM.setUpdated(1);
                    wm4.c("HeartRateStatProcess", "insertOrUpdate() old data need deleteDataUpdate sync cloud!, date = " + date);
                } else if (dBHeartRateDataStat.getSyncStatus() == 0) {
                    dBHeartRateDataStatM.setSyncStatus(0);
                    dBHeartRateDataStatM.setUpdated(1);
                    wm4.c("HeartRateStatProcess", "insertOrUpdate() old data need update sync cloud!, date = " + date);
                }
                if (!cgl.t(dBHeartRateDataStat.getClientDataId()) && dBHeartRateDataStat.getModifiedTimestamp() > 0) {
                    dBHeartRateDataStatM.setClientDataId(dBHeartRateDataStat.getClientDataId());
                }
                this.c.q(dBHeartRateDataStatM);
            } else {
                if (cgl.t(dBHeartRateDataStat.getClientDataId())) {
                    dBHeartRateDataStat.setClientDataId(cgl.o());
                }
                wm4.c("HeartRateStatProcess", " insertOrUpdate() insert result = " + this.c.p(dBHeartRateDataStat).longValue() + ", date = " + date);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
