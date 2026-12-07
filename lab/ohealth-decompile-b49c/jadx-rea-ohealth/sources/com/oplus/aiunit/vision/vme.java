package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class vme extends j8<DBPhysiqueMeasureAll> {
    public final ine e;

    public vme() {
        super(DBPhysiqueMeasureAll.class);
        this.e = this.c.p0();
    }

    private HashMap<Long, List<DBPhysiqueMeasureAll>> e(long j, long j2) {
        List<DBPhysiqueMeasureAll> listF = this.e.f(this.a, j, j2);
        if (l80.b(listF)) {
            return new HashMap<>();
        }
        long trainTime = listF.get(0).getTrainTime();
        HashMap<Long, List<DBPhysiqueMeasureAll>> map = new HashMap<>();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listF.size(); i++) {
            if (listF.get(i).getTrainTime() != trainTime) {
                trainTime = listF.get(i).getTrainTime();
                arrayList = new ArrayList();
            }
            arrayList.add(listF.get(i));
            map.put(Long.valueOf(trainTime), arrayList);
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBPhysiqueMeasureAll> list) {
        long trainTime = list.get(0).getTrainTime();
        long trainTime2 = list.get(0).getTrainTime();
        this.a = list.get(0).getSsoid();
        for (DBPhysiqueMeasureAll dBPhysiqueMeasureAll : list) {
            trainTime = Math.min(dBPhysiqueMeasureAll.getTrainTime(), trainTime);
            trainTime2 = Math.max(dBPhysiqueMeasureAll.getTrainTime(), trainTime2);
        }
        HashMap<Long, List<DBPhysiqueMeasureAll>> mapE = e(trainTime, trainTime2);
        int iF = f();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DBPhysiqueMeasureAll dBPhysiqueMeasureAll2 : list) {
            wm4.c("PhysiqueEvaluationAllMerge", "merge physique evaluation detail insert data, train time: " + dBPhysiqueMeasureAll2.getTrainTime());
            List<DBPhysiqueMeasureAll> list2 = mapE.get(Long.valueOf(dBPhysiqueMeasureAll2.getTrainTime()));
            if (list2 == null) {
                wm4.c("PhysiqueEvaluationAllMerge", "insert data");
                dBPhysiqueMeasureAll2.setLastScore(iF);
                arrayList.add(dBPhysiqueMeasureAll2);
            } else if (dBPhysiqueMeasureAll2.getSyncStatus() > 0) {
                for (DBPhysiqueMeasureAll dBPhysiqueMeasureAll3 : list2) {
                    dBPhysiqueMeasureAll3.setTrainRank(dBPhysiqueMeasureAll2.getTrainRank());
                    dBPhysiqueMeasureAll3.setTrainConclusion(dBPhysiqueMeasureAll2.getTrainConclusion());
                    dBPhysiqueMeasureAll3.setSyncStatus(dBPhysiqueMeasureAll2.getSyncStatus());
                    arrayList2.add(dBPhysiqueMeasureAll3);
                }
            }
        }
        wm4.c("PhysiqueEvaluationAllMerge", "insert list size: " + arrayList.size() + ", update list size: " + arrayList2.size());
        this.e.a(arrayList);
        this.e.b(arrayList2);
        return true;
    }

    public final int f() {
        DBPhysiqueMeasureAll dBPhysiqueMeasureAllD = this.e.d(this.a);
        if (dBPhysiqueMeasureAllD == null) {
            return 0;
        }
        return dBPhysiqueMeasureAllD.getTrainScore();
    }
}
