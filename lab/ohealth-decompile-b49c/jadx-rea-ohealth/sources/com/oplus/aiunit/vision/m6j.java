package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.newsleep.DBBreathRateStat;
import com.heytap.databaseengineservice.db.table.newsleep.HeartRateWarningBehavior;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class m6j extends j8<DBSleepIndex> {
    public final x5j e;

    public m6j() {
        super(DBSleepIndex.class);
        this.e = this.c.C0();
    }

    @NonNull
    public static DBPhysicalMentalStat g(DBSleepIndex dBSleepIndex) {
        DBPhysicalMentalStat dBPhysicalMentalStat = new DBPhysicalMentalStat();
        dBPhysicalMentalStat.setSsoid(dBSleepIndex.getSsoid());
        dBPhysicalMentalStat.setDataClient(dBSleepIndex.getDeviceUniqueId());
        dBPhysicalMentalStat.setClientModel(dBSleepIndex.getDeviceName());
        dBPhysicalMentalStat.setDate(h55.i(dBSleepIndex.getDataTimestamp()));
        dBPhysicalMentalStat.setBaseHrv(cgl.w(dBSleepIndex.getBasalHrv()));
        dBPhysicalMentalStat.setAvgSleepHrv(cgl.w(dBSleepIndex.getBasalHrv()));
        dBPhysicalMentalStat.setMinSleepHrv(cgl.w(dBSleepIndex.getMinHrv()));
        dBPhysicalMentalStat.setMaxSleepHrv(cgl.w(dBSleepIndex.getMaxHrv()));
        dBPhysicalMentalStat.setHrvReasonableRangeLow(cgl.w(dBSleepIndex.getHrvReasonableRangeLow()));
        dBPhysicalMentalStat.setHrvReasonableRangeHigh(cgl.w(dBSleepIndex.getHrvReasonableRangeHigh()));
        dBPhysicalMentalStat.setSyncStatus(dBSleepIndex.getSyncStatus());
        return dBPhysicalMentalStat;
    }

    private ConcurrentHashMap<String, DBSleepIndex> h(long j, long j2) {
        List<DBSleepIndex> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<String, DBSleepIndex> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBSleepIndex dBSleepIndex : listF) {
                concurrentHashMap.put(dBSleepIndex.getDeviceUniqueId() + "_" + dBSleepIndex.getDataTimestamp(), dBSleepIndex);
            }
        }
        return concurrentHashMap;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSleepIndex> list) {
        long jC = this.e.c(list.get(0).getSsoid());
        long dataTimestamp = list.get(0).getDataTimestamp();
        this.a = list.get(0).getSsoid();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jMax = dataTimestamp;
        for (DBSleepIndex dBSleepIndex : list) {
            dBSleepIndex.setModifiedTimestamp(Math.max(dBSleepIndex.getModifiedTimestamp(), jC));
            dataTimestamp = Math.min(dBSleepIndex.getDataTimestamp(), dataTimestamp);
            jMax = Math.max(dBSleepIndex.getDataTimestamp(), jMax);
            if (!cgl.A(dBSleepIndex.getMaxHrv())) {
                arrayList.add(g(dBSleepIndex));
            }
            if (!cgl.e(dBSleepIndex.getAvgSleepBreathRangeHigh())) {
                arrayList2.add(e(dBSleepIndex));
            }
            List<HeartRateWarningBehavior> listF = f(dBSleepIndex);
            if (!l80.b(listF)) {
                arrayList3.addAll(listF);
            }
        }
        ConcurrentHashMap<String, DBSleepIndex> concurrentHashMapH = h(dataTimestamp, jMax);
        for (DBSleepIndex dBSleepIndex2 : list) {
            DBSleepIndex dBSleepIndex3 = concurrentHashMapH.get(dBSleepIndex2.getDeviceUniqueId() + "_" + dBSleepIndex2.getDataTimestamp());
            if (dBSleepIndex3 != null) {
                wm4.c("SleepIndexMerge", "get max hrw, oldHRW:" + dBSleepIndex3.getHasHeartRateWarning() + ", dataHRW:" + dBSleepIndex2.getHasHeartRateWarning() + ", oldLabel:" + dBSleepIndex3.getHeartRateWarningLabel() + ", dataLabel:" + dBSleepIndex2.getHeartRateWarningLabel());
                if (cgl.L(dBSleepIndex2.getAvgSleepSpo2())) {
                    dBSleepIndex2.setAvgSleepSpo2(dBSleepIndex3.getAvgSleepSpo2());
                }
                if (cgl.p(dBSleepIndex2.getAvgSleepHeartRate())) {
                    dBSleepIndex2.setAvgSleepHeartRate(dBSleepIndex3.getAvgSleepHeartRate());
                }
                if (cgl.p(dBSleepIndex2.getSleepHeartRateRangeLow())) {
                    dBSleepIndex2.setSleepHeartRateRangeLow(dBSleepIndex3.getSleepHeartRateRangeLow());
                }
                if (cgl.p(dBSleepIndex2.getSleepHeartRateRangeHigh())) {
                    dBSleepIndex2.setSleepHeartRateRangeHigh(dBSleepIndex3.getSleepHeartRateRangeHigh());
                }
                if (cgl.e(dBSleepIndex2.getAvgSleepBreathRangeLow())) {
                    dBSleepIndex2.setAvgSleepBreathRangeLow(dBSleepIndex3.getAvgSleepBreathRangeLow());
                }
                if (cgl.e(dBSleepIndex2.getAvgSleepBreathRangeHigh())) {
                    dBSleepIndex2.setAvgSleepBreathRangeHigh(dBSleepIndex3.getAvgSleepBreathRangeHigh());
                }
                dBSleepIndex2.setHasHeartRateWarning(Math.max(dBSleepIndex2.getHasHeartRateWarning(), dBSleepIndex3.getHasHeartRateWarning()));
                if (TextUtils.isEmpty(dBSleepIndex2.getHeartRateWarningLabel())) {
                    dBSleepIndex2.setHeartRateWarningLabel(dBSleepIndex3.getHeartRateWarningLabel());
                }
                if (TextUtils.isEmpty(dBSleepIndex2.getSleepBedTimeDataList())) {
                    dBSleepIndex2.setSleepBedTimeDataList(dBSleepIndex3.getSleepBedTimeDataList());
                }
            }
        }
        this.e.a(list);
        uck.b(1071).a(new ArrayList(list), false);
        uck.b(1074).a(new ArrayList(arrayList), false);
        this.c.v().a(arrayList2);
        this.c.a0().a(arrayList3);
        return true;
    }

    public final DBBreathRateStat e(DBSleepIndex dBSleepIndex) {
        DBBreathRateStat dBBreathRateStat = new DBBreathRateStat();
        dBBreathRateStat.setSsoid(dBSleepIndex.getSsoid());
        dBBreathRateStat.setDataClient(dBSleepIndex.getDeviceUniqueId());
        dBBreathRateStat.setDate(h55.i(dBSleepIndex.getDataTimestamp()));
        dBBreathRateStat.setMin(cgl.w(dBSleepIndex.getAvgSleepBreathRangeLow()));
        dBBreathRateStat.setMax(cgl.w(dBSleepIndex.getAvgSleepBreathRangeHigh()));
        dBBreathRateStat.setReasonableRangeLow(cgl.w(dBSleepIndex.getBreatheReasonableRangeLow()));
        dBBreathRateStat.setReasonableRangeHigh(cgl.w(dBSleepIndex.getBreatheReasonableRangeHigh()));
        return dBBreathRateStat;
    }

    public final List<HeartRateWarningBehavior> f(DBSleepIndex dBSleepIndex) {
        if (TextUtils.isEmpty(dBSleepIndex.getHeartRateWarningLabel())) {
            return null;
        }
        String[] strArrSplit = dBSleepIndex.getHeartRateWarningLabel().split(Consistents.CONTACT_DOS);
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            HeartRateWarningBehavior heartRateWarningBehavior = new HeartRateWarningBehavior();
            heartRateWarningBehavior.setSsoid(dBSleepIndex.getSsoid());
            heartRateWarningBehavior.setDataClient(dBSleepIndex.getDeviceUniqueId());
            heartRateWarningBehavior.setDate(h55.i(dBSleepIndex.getDataTimestamp()));
            heartRateWarningBehavior.setBehavior(cgl.y(str));
            arrayList.add(heartRateWarningBehavior);
        }
        return arrayList;
    }
}
