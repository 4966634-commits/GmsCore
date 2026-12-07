package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class stg extends j8<DBRelax> {
    public final fsg e;

    public stg() {
        super(DBRelax.class);
        this.e = this.c.s0();
    }

    private HashMap<Long, List<DBRelax>> f(long j, long j2) {
        List<DBRelax> listF = this.e.f(this.a, j, j2);
        if (l80.b(listF)) {
            return new HashMap<>();
        }
        long startTimestamp = listF.get(0).getStartTimestamp();
        HashMap<Long, List<DBRelax>> map = new HashMap<>();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listF.size(); i++) {
            if (listF.get(i).getStartTimestamp() != startTimestamp) {
                startTimestamp = listF.get(i).getStartTimestamp();
                arrayList = new ArrayList();
            }
            arrayList.add(listF.get(i));
            map.put(Long.valueOf(startTimestamp), arrayList);
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBRelax> list) {
        long startTimestamp = list.get(0).getStartTimestamp();
        long startTimestamp2 = list.get(0).getStartTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBRelax dBRelax : list) {
            startTimestamp = Math.min(dBRelax.getStartTimestamp(), startTimestamp);
            startTimestamp2 = Math.max(dBRelax.getStartTimestamp(), startTimestamp2);
        }
        HashMap<Long, List<DBRelax>> mapF = f(startTimestamp, startTimestamp2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DBRelax dBRelax2 : list) {
            e(dBRelax2);
            wm4.c("RelaxMerge", "merge relax detail insert data, train time: " + dBRelax2.getStartTimestamp() + ", type: " + dBRelax2.getType() + ", sub type: " + dBRelax2.getSubType() + ", duration id: " + dBRelax2.getRelaxDuration());
            List<DBRelax> list2 = mapF.get(Long.valueOf(dBRelax2.getStartTimestamp()));
            if (list2 == null) {
                arrayList.add(dBRelax2);
            } else if (dBRelax2.getSyncStatus() > 0) {
                for (DBRelax dBRelax3 : list2) {
                    if (dBRelax3.getSyncStatus() == 0) {
                        dBRelax3.setSyncStatus(1);
                        dBRelax3.setModifiedTimestamp(dBRelax2.getModifiedTimestamp());
                        arrayList2.add(dBRelax3);
                    }
                }
            }
        }
        if (!l80.b(arrayList)) {
            this.e.a(arrayList);
        }
        if (!l80.b(arrayList2)) {
            this.e.b(arrayList2);
        }
        return true;
    }

    public final void e(DBRelax dBRelax) {
        if (cgl.t(dBRelax.getClientDataId())) {
            dBRelax.setClientDataId(cgl.o());
        }
    }
}
