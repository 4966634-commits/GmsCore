package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.db.table.DBSleepDataStat;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToLongFunction;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class afj {
    public final DBSleepDataStat a(String str, String str2, int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, String str3, int i2) {
        DBSleepDataStat dBSleepDataStat = new DBSleepDataStat();
        dBSleepDataStat.setSsoid(str);
        dBSleepDataStat.setDeviceUniqueId(str2);
        dBSleepDataStat.setDate(i);
        dBSleepDataStat.setFallAsleep(j);
        dBSleepDataStat.setSleepOut(j2);
        dBSleepDataStat.setTotalSleepTime(j3);
        dBSleepDataStat.setTotalDeepSleepTime(j4);
        dBSleepDataStat.setTotalRemTime(j6);
        dBSleepDataStat.setTotalLightlySleepTime(j5);
        dBSleepDataStat.setTotalWakeUpTime(j7);
        dBSleepDataStat.setSleepScore(0);
        dBSleepDataStat.setCheckedSleepScore(0);
        dBSleepDataStat.setSyncStatus(i2);
        dBSleepDataStat.setTimezone(str3);
        return dBSleepDataStat;
    }

    public final int b(String str, int i) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("state") ? cgl.y(jSONObject.getString("state")) & i : i;
        } catch (Throwable th) {
            wm4.b("SleepStat", "jsonObject exception e = " + th.getMessage());
            return 0;
        }
    }

    public DBSleepDataStat c(List<DBSleep> list) {
        if (l80.b(list)) {
            wm4.d("SleepStat", "statDaySleep dbSleeps is null or empty!");
            return new DBSleepDataStat();
        }
        wm4.c("SleepStat", "statDaySleep dbSleeps = " + list.size());
        list.sort(Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.zej
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((DBSleep) obj).getStartTimestamp();
            }
        }));
        long endTimestamp = 0;
        long startTimestamp = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        boolean z = true;
        long endTimestamp2 = 0;
        boolean z2 = false;
        for (DBSleep dBSleep : list) {
            int sleepState = dBSleep.getSleepState();
            String metadata = dBSleep.getMetadata();
            int iB = 111;
            if (TextUtils.isEmpty(metadata)) {
                z2 = true;
            } else {
                iB = b(metadata, 111);
            }
            if (sleepState != 5 && sleepState != 0) {
                if (z) {
                    startTimestamp = dBSleep.getStartTimestamp();
                    z = false;
                } else {
                    long startTimestamp2 = ((dBSleep.getStartTimestamp() - endTimestamp2) / 60) / 1000;
                    wm4.a("SleepStat", "statDaySleep two sleep state time interval minutes is: " + startTimestamp2);
                    if ((startTimestamp2 >= 120 && z2) || (startTimestamp2 >= 20 && iB > 0)) {
                        j += startTimestamp2;
                        wm4.c("SleepStat", String.format("statDaySleep needSubWakeUp:%s", Long.valueOf(j)));
                    }
                }
                endTimestamp2 = dBSleep.getEndTimestamp();
                endTimestamp = dBSleep.getEndTimestamp();
                j3 = 0;
            }
            switch (sleepState) {
                case 1:
                    startTimestamp = dBSleep.getStartTimestamp();
                    break;
                case 2:
                    j4++;
                    break;
                case 3:
                    j6++;
                    break;
                case 4:
                    j5++;
                    break;
                case 5:
                    j2++;
                    if (dBSleep.getStartTimestamp() >= endTimestamp) {
                        j3++;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    endTimestamp = dBSleep.getEndTimestamp();
                    break;
            }
        }
        long j7 = j4 + j5 + j6;
        long jMax = Math.max(((((endTimestamp - startTimestamp) / 60) / 1000) - j7) - j, 0L);
        if (j2 > 0) {
            jMax = Math.min(jMax, j2 - j3);
        }
        long j8 = jMax;
        return j7 > 0 ? a(list.get(0).getSsoid(), list.get(0).getDeviceUniqueId(), h55.i(h55.p(list.get(0).getStartTimestamp())), cgl.g(startTimestamp, true), cgl.g(endTimestamp, false), j7, j4, j5, j6, j8, h55.s(null), list.get(0).getSyncStatus()) : new DBSleepDataStat();
    }
}
