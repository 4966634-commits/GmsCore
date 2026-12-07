package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class gne extends j8<DBPhysiqueMeasureDetail> {
    public final wme e;

    public gne() {
        super(DBPhysiqueMeasureDetail.class);
        this.e = this.c.o0();
    }

    private HashMap<String, List<DBPhysiqueMeasureDetail>> f(long j, long j2) {
        List<DBPhysiqueMeasureDetail> listF = this.e.f(this.a, j, j2);
        if (l80.b(listF)) {
            return new HashMap<>();
        }
        HashMap<String, List<DBPhysiqueMeasureDetail>> map = new HashMap<>();
        for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail : listF) {
            List<DBPhysiqueMeasureDetail> list = map.get(dBPhysiqueMeasureDetail.getTrainTime() + "_" + dBPhysiqueMeasureDetail.getTrainParentId());
            if (list != null) {
                list.add(dBPhysiqueMeasureDetail);
            } else {
                map.put(dBPhysiqueMeasureDetail.getTrainTime() + "_" + dBPhysiqueMeasureDetail.getTrainParentId(), new ArrayList(Collections.singletonList(dBPhysiqueMeasureDetail)));
            }
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBPhysiqueMeasureDetail> list) {
        long trainTime = list.get(0).getTrainTime();
        long trainTime2 = list.get(0).getTrainTime();
        this.a = list.get(0).getSsoid();
        for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail : list) {
            trainTime = Math.min(dBPhysiqueMeasureDetail.getTrainTime(), trainTime);
            trainTime2 = Math.max(dBPhysiqueMeasureDetail.getTrainTime(), trainTime2);
        }
        HashMap<String, List<DBPhysiqueMeasureDetail>> mapF = f(trainTime, trainTime2);
        HashMap<Integer, Integer> mapG = g();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail2 : list) {
            wm4.c("PhysiqueEvaluationMerge", "merge physique evaluation detail insert data, train time: " + dBPhysiqueMeasureDetail2.getTrainTime() + ", train type: " + dBPhysiqueMeasureDetail2.getTrainId() + ", train parent id: " + dBPhysiqueMeasureDetail2.getTrainParentId());
            StringBuilder sb = new StringBuilder();
            sb.append(dBPhysiqueMeasureDetail2.getTrainTime());
            sb.append("_");
            sb.append(dBPhysiqueMeasureDetail2.getTrainParentId());
            List<DBPhysiqueMeasureDetail> list2 = mapF.get(sb.toString());
            if (list2 == null) {
                wm4.c("PhysiqueEvaluationMerge", "insert data");
                Integer num = mapG.get(Integer.valueOf(dBPhysiqueMeasureDetail2.getTrainParentId()));
                if (num != null && dBPhysiqueMeasureDetail2.getLastScore() == 0) {
                    dBPhysiqueMeasureDetail2.setLastScore(num.intValue());
                }
                arrayList.add(dBPhysiqueMeasureDetail2);
            } else if (dBPhysiqueMeasureDetail2.getSyncStatus() > 0) {
                for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail3 : list2) {
                    dBPhysiqueMeasureDetail3.setSyncStatus(dBPhysiqueMeasureDetail2.getSyncStatus());
                    dBPhysiqueMeasureDetail3.setTrainRank(dBPhysiqueMeasureDetail2.getTrainRank());
                    arrayList2.add(dBPhysiqueMeasureDetail3);
                }
            }
        }
        wm4.c("PhysiqueEvaluationMerge", "insert list size:" + arrayList.size() + ", update list size:" + arrayList2.size());
        this.e.a(arrayList);
        this.e.b(arrayList2);
        return true;
    }

    @NotNull
    public List<DBPhysiqueMeasureDetail> e(String str) {
        HashMap map = new HashMap();
        List<DBPhysiqueMeasureDetail> listC = this.e.c(str);
        if (!l80.b(listC)) {
            for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail : listC) {
                map.put(Integer.valueOf(dBPhysiqueMeasureDetail.getTrainParentId()), dBPhysiqueMeasureDetail);
            }
        }
        return map.size() > 0 ? new ArrayList(map.values()) : new ArrayList();
    }

    public final HashMap<Integer, Integer> g() {
        List<DBPhysiqueMeasureDetail> listE = e(this.a);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail : listE) {
            map.put(Integer.valueOf(dBPhysiqueMeasureDetail.getTrainParentId()), Integer.valueOf(dBPhysiqueMeasureDetail.getTrainScore()));
        }
        return map;
    }
}
