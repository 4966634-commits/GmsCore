package com.oplus.aiunit.vision;

import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressure;
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class gu1 extends tck {
    public boolean e = false;
    public final st1 c = this.b.p();
    public final ju1 d = this.b.q();

    private synchronized void d(List<SportHealthData> list, boolean z) {
        try {
            wm4.c("BloodPressureDataStat", String.format("stat start size:%s", Integer.valueOf(list.size())));
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Iterator<SportHealthData> it = list.iterator();
            while (it.hasNext()) {
                DBBloodPressure dBBloodPressure = (DBBloodPressure) it.next();
                int bpType = dBBloodPressure.getBpType();
                if (!concurrentHashMap.containsKey(h55.i(dBBloodPressure.getMeasureTimestamp()) + "_" + bpType)) {
                    concurrentHashMap.put(h55.i(dBBloodPressure.getMeasureTimestamp()) + "_" + bpType, dBBloodPressure);
                }
                if (1 == dBBloodPressure.getDeleted()) {
                    z = true;
                }
            }
            Iterator it2 = concurrentHashMap.values().iterator();
            while (it2.hasNext()) {
                b((DBBloodPressure) it2.next(), z);
            }
            if (this.e) {
                wm4.c("BloodPressureDataStat", "statDay today stress stat changed!");
                z12.e(this.a, 13);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(List<SportHealthData> list, boolean z) {
        d(list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(DBBloodPressure dBBloodPressure, boolean z) {
        String str;
        int i;
        String str2;
        int i2;
        gu1 gu1Var;
        boolean z2;
        String ssoid = dBBloodPressure.getSsoid();
        long jR = h55.r(dBBloodPressure.getMeasureTimestamp());
        long jL = h55.l(dBBloodPressure.getMeasureTimestamp());
        int i3 = h55.i(dBBloodPressure.getMeasureTimestamp());
        int bpType = dBBloodPressure.getBpType();
        String strB = e4l.b(4, 0, DBTableConstants.BloodPressure.DETAIL_TABLE_NAME);
        if (bpType > 0) {
            i2 = 1037;
            gu1Var = this;
            SupportSQLiteQuery supportSQLiteQueryC = gu1Var.c(ssoid, jR, jL, i3, strB, " asc", bpType);
            str = strB;
            i = bpType;
            str2 = " asc";
            DBBloodPressureStat dBBloodPressureStatO = gu1Var.c.o(supportSQLiteQueryC);
            DBBloodPressureStat dBBloodPressureStatJ = gu1Var.d.j(ssoid, i3, i);
            if (dBBloodPressureStatO != null) {
                wm4.c("BloodPressureDataStat", String.format("insertOrUpdate() db stat data:(maxSystolic:%s, minSystolic:%s, maxDiastolic:%s, minDiastolic:%s, highNormalTimes:%s, mildTimes:%s, modeTimes:%s, severeTimes:%s, normalTimes:%s, date:%s, bpType:%s)", Integer.valueOf(dBBloodPressureStatO.getMaxSystolic()), Integer.valueOf(dBBloodPressureStatO.getMinSystolic()), Integer.valueOf(dBBloodPressureStatO.getMaxDiastolic()), Integer.valueOf(dBBloodPressureStatO.getMinDiastolic()), Integer.valueOf(dBBloodPressureStatO.getHighNormalTimes()), Integer.valueOf(dBBloodPressureStatO.getMildHypertensionTimes()), Integer.valueOf(dBBloodPressureStatO.getModerateHypertensionTimes()), Integer.valueOf(dBBloodPressureStatO.getSevereHypertensionTimes()), Integer.valueOf(dBBloodPressureStatO.getNormalTimes()), Integer.valueOf(i3), Integer.valueOf(i)));
                uck.b(1037).a(Collections.singletonList(dBBloodPressureStatO), z);
            } else if (dBBloodPressureStatJ != null) {
                dBBloodPressureStatJ.setMaxSystolic(0);
                dBBloodPressureStatJ.setMinSystolic(0);
                dBBloodPressureStatJ.setAvgSystolic(0);
                dBBloodPressureStatJ.setMaxDiastolic(0);
                dBBloodPressureStatJ.setMinDiastolic(0);
                dBBloodPressureStatJ.setAvgDiastolic(0);
                dBBloodPressureStatJ.setNormalTimes(0);
                dBBloodPressureStatJ.setHighNormalTimes(0);
                dBBloodPressureStatJ.setMildHypertensionTimes(0);
                dBBloodPressureStatJ.setModerateHypertensionTimes(0);
                dBBloodPressureStatJ.setSevereHypertensionTimes(0);
                dBBloodPressureStatJ.setHighTimes(0);
                dBBloodPressureStatJ.setLowTimes(0);
                dBBloodPressureStatJ.setSyncStatus(0);
                dBBloodPressureStatJ.setUpdated(1);
                uck.b(1037).a(Collections.singletonList(dBBloodPressureStatJ), true);
            }
        } else {
            str = strB;
            i = bpType;
            str2 = " asc";
            i2 = 1037;
            gu1Var = this;
        }
        int i4 = i;
        DBBloodPressureStat dBBloodPressureStatO2 = gu1Var.c.o(gu1Var.c(ssoid, jR, jL, i3, str, str2, 0));
        DBBloodPressureStat dBBloodPressureStatJ2 = gu1Var.d.j(ssoid, i3, 0);
        if (dBBloodPressureStatO2 == null) {
            if (dBBloodPressureStatJ2 != null) {
                dBBloodPressureStatJ2.setMaxSystolic(0);
                dBBloodPressureStatJ2.setMinSystolic(0);
                dBBloodPressureStatJ2.setAvgSystolic(0);
                dBBloodPressureStatJ2.setMaxDiastolic(0);
                dBBloodPressureStatJ2.setMinDiastolic(0);
                dBBloodPressureStatJ2.setAvgDiastolic(0);
                dBBloodPressureStatJ2.setNormalTimes(0);
                dBBloodPressureStatJ2.setHighNormalTimes(0);
                dBBloodPressureStatJ2.setMildHypertensionTimes(0);
                dBBloodPressureStatJ2.setModerateHypertensionTimes(0);
                dBBloodPressureStatJ2.setSevereHypertensionTimes(0);
                dBBloodPressureStatJ2.setHighTimes(0);
                dBBloodPressureStatJ2.setLowTimes(0);
                dBBloodPressureStatJ2.setSyncStatus(0);
                z2 = true;
                dBBloodPressureStatJ2.setUpdated(1);
                uck.b(i2).a(Collections.singletonList(dBBloodPressureStatJ2), true);
            }
            if (i3 != h55.i(System.currentTimeMillis())) {
                gu1Var.e = z2;
                return;
            }
            return;
        }
        wm4.c("BloodPressureDataStat", String.format("insertOrUpdate() db stat data:(maxSystolic:%s, minSystolic:%s, maxDiastolic:%s, minDiastolic:%s, highNormalTimes:%s, mildTimes:%s, modeTimes:%s, severeTimes:%s, normalTimes:%s, date:%s, bpType:%s)", Integer.valueOf(dBBloodPressureStatO2.getMaxSystolic()), Integer.valueOf(dBBloodPressureStatO2.getMinSystolic()), Integer.valueOf(dBBloodPressureStatO2.getMaxDiastolic()), Integer.valueOf(dBBloodPressureStatO2.getMinDiastolic()), Integer.valueOf(dBBloodPressureStatO2.getHighNormalTimes()), Integer.valueOf(dBBloodPressureStatO2.getMildHypertensionTimes()), Integer.valueOf(dBBloodPressureStatO2.getModerateHypertensionTimes()), Integer.valueOf(dBBloodPressureStatO2.getSevereHypertensionTimes()), Integer.valueOf(dBBloodPressureStatO2.getNormalTimes()), Integer.valueOf(i3), Integer.valueOf(i4)));
        uck.b(i2).a(Collections.singletonList(dBBloodPressureStatO2), z);
        z2 = true;
        if (i3 != h55.i(System.currentTimeMillis())) {
        }
    }

    public final SupportSQLiteQuery c(String str, long j, long j2, int i, String str2, String str3, int i2) {
        String str4;
        String[] strArr = {"ssoid", i + " as date", i2 + " as bp_type", "max(systolic) as max_systolic", "min(systolic) as min_systolic", "avg(systolic) as avg_systolic", "avg(diastolic) as avg_diastolic", "max(diastolic) as max_diastolic", "min(diastolic) as min_diastolic", "sum(case when (systolic < 120 and diastolic < 80) then 1 else 0 end) as normal_times", "sum(case when ((systolic between 120 and 139 and diastolic between 80 and 89) or (systolic between 120 and 139 and diastolic < 80) or (systolic < 120 and diastolic between 80 and 89)) then 1 else 0 end) as high_normal_times", "sum(case when ((systolic between 140 and 159 and diastolic between 90 and 99) or (systolic between 140 and 159 and diastolic < 90) or (systolic < 140 and diastolic between 90 and 99)) then 1 else 0 end) as mild_hypertension_times", "sum(case when ((systolic between 160 and 179 and diastolic between 100 and 109)or (systolic between 160 and 179 and diastolic < 100) or (systolic < 160 and diastolic between 100 and 109)) then 1 else 0 end) as moderate_hypertension_times", "sum(case when (systolic >= 180 or diastolic >= 110) then 1 else 0 end) as severe_hypertension_times", "sync_status", "0 as modified_timestamp", "updated"};
        if (i2 == 1 || i2 == 2) {
            str4 = " = '" + i2 + "'";
        } else {
            str4 = " in (0,1,2)";
        }
        return SupportSQLiteQueryBuilder.builder(DBTableConstants.BloodPressure.DETAIL_TABLE_NAME).columns(strArr).distinct().groupBy(str2).orderBy(DBTableConstants.BloodPressure.MEASURE_TIMESTAMP + str3).selection("ssoid = ? and measure_timestamp between ? and ? and display = 1 and deleted != 1 and bp_type" + str4, new Object[]{str, Long.valueOf(j), Long.valueOf(j2)}).create();
    }
}
