package com.heytap.databaseengineservice.store.merge;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBSleep;
import com.oplus.aiunit.vision.cgl;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.j8;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.twi;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.yxe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class SleepMerge extends j8<DBSleep> {
    public final twi e;

    public static class SleepStateComparator implements Comparator<DBSleep>, Serializable {
        private SleepStateComparator() {
        }

        @Override // java.util.Comparator
        public int compare(DBSleep dBSleep, DBSleep dBSleep2) {
            return yxe.a(dBSleep.getSleepState(), dBSleep2.getSleepState());
        }
    }

    public SleepMerge() {
        super(DBSleep.class);
        this.e = this.c.x0();
    }

    private HashMap<Long, List<DBSleep>> k(long j, long j2) {
        List<DBSleep> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBSleep>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBSleep dBSleep : listF) {
                List<DBSleep> list = map.get(Long.valueOf(dBSleep.getStartTimestamp()));
                if (list != null) {
                    list.add(dBSleep);
                } else {
                    map.put(Long.valueOf(dBSleep.getStartTimestamp()), new ArrayList(Collections.singletonList(dBSleep)));
                }
            }
        }
        return map;
    }

    private void l(List<DBSleep> list) {
        DBSleep dBSleep = (DBSleep) Collections.max(list, new SleepStateComparator());
        if (dBSleep.getDisplay() == 0) {
            dBSleep.setDisplay(1);
            if (dBSleep.getSyncStatus() > 0) {
                dBSleep.setUpdated(1);
            }
        }
        list.remove(dBSleep);
        for (int i = 0; i < list.size(); i++) {
            DBSleep dBSleep2 = list.get(i);
            if (dBSleep2.getDisplay() == 1) {
                dBSleep2.setDisplay(0);
                if (dBSleep2.getSyncStatus() > 0) {
                    dBSleep2.setUpdated(1);
                }
            }
        }
        list.add(dBSleep);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSleep> list) {
        Iterator<Map.Entry<String, List<DBSleep>>> it = f(list).entrySet().iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!i(it.next().getValue())) {
                z = false;
            }
        }
        return z;
    }

    public final void e(DBSleep dBSleep) {
        if (dBSleep.getDisplay() != 2) {
            dBSleep.setDisplay(1);
        }
        if (cgl.t(dBSleep.getClientDataId())) {
            dBSleep.setClientDataId(cgl.o());
        }
    }

    public final HashMap<String, List<DBSleep>> f(List<DBSleep> list) {
        HashMap<String, List<DBSleep>> map = new HashMap<>();
        if (!l80.b(list)) {
            for (DBSleep dBSleep : list) {
                Integer deviceType = dBSleep.getDeviceType();
                String str = (deviceType == null || deviceType.intValue() != 0) ? "Wear" : "Phone";
                int i = h55.i(h55.p(dBSleep.getStartTimestamp()));
                List<DBSleep> list2 = map.get(i + "_" + str);
                if (list2 == null) {
                    map.put(i + "_" + str, new ArrayList(Collections.singletonList(dBSleep)));
                } else {
                    list2.add(dBSleep);
                }
            }
        }
        return map;
    }

    public final void g(List<DBSleep> list, long j, long j2) {
        if (!l80.b(this.e.n(this.a, j, j2, 0))) {
            wm4.c("SleepMerge", "insert phone sleep, has wear device data!");
            for (DBSleep dBSleep : list) {
                if (dBSleep.getDisplay() != 0) {
                    dBSleep.setDisplay(0);
                    dBSleep.setUpdated(1);
                }
            }
        }
        this.e.a(list);
    }

    public final void h(long j, long j2) {
        List<DBSleep> listO = this.e.o(this.a, h55.q(j), h55.p(j2), 0, "0");
        if (l80.b(listO)) {
            wm4.c("SleepMerge", "insert wear sleep, no phone data!");
            return;
        }
        long startTimestamp = listO.get(0).getStartTimestamp();
        if (j > listO.get(listO.size() - 1).getEndTimestamp() || startTimestamp > j2) {
            return;
        }
        wm4.c("SleepMerge", "insert wear sleep, has phone data!");
        for (DBSleep dBSleep : listO) {
            if (dBSleep.getDisplay() != 0) {
                dBSleep.setDisplay(0);
                dBSleep.setUpdated(1);
            }
        }
        this.e.a(listO);
    }

    public final boolean i(List<DBSleep> list) {
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        this.a = list.get(0).getSsoid();
        Integer deviceType = list.get(0).getDeviceType();
        long jMin = startTimestamp;
        long jMax = endTimestamp;
        for (DBSleep dBSleep : list) {
            e(dBSleep);
            jMin = Math.min(dBSleep.getStartTimestamp(), jMin);
            jMax = Math.max(dBSleep.getEndTimestamp(), jMax);
        }
        if (deviceType != null && deviceType.intValue() == 0) {
            g(list, jMin, jMax);
            return true;
        }
        h(jMin, jMax);
        HashMap<Long, List<DBSleep>> mapK = k(jMin, jMax);
        ArrayList arrayList = new ArrayList();
        for (DBSleep dBSleep2 : list) {
            wm4.c("SleepMerge", "merge sleep insert data, startTime: " + dBSleep2.getStartTimestamp() + ", end time: " + dBSleep2.getEndTimestamp() + ", sleep type: " + dBSleep2.getSleepType() + ", device type: " + dBSleep2.getDeviceType() + ", sleep state: " + dBSleep2.getSleepState());
            List<DBSleep> list2 = mapK.get(Long.valueOf(dBSleep2.getStartTimestamp()));
            ArrayList arrayList2 = new ArrayList();
            if (list2 == null) {
                arrayList.add(dBSleep2);
            } else {
                if (!j(dBSleep2, list2)) {
                    arrayList2.add(dBSleep2);
                }
                arrayList2.addAll(list2);
                if (!l80.b(arrayList2)) {
                    l(arrayList2);
                    arrayList.addAll(arrayList2);
                }
            }
        }
        return !this.e.a(arrayList).isEmpty();
    }

    public final boolean j(DBSleep dBSleep, List<DBSleep> list) {
        for (DBSleep dBSleep2 : list) {
            if (TextUtils.equals(dBSleep.getDeviceUniqueId(), dBSleep2.getDeviceUniqueId())) {
                if (dBSleep2.getSleepState() != dBSleep.getSleepState() && dBSleep.getSyncStatus() == 0) {
                    wm4.c("SleepMerge", String.format("same client, replace: (oldType:%s, oldState:%s, type:%s, state:%s, startTime:%s, endTime:%s)", Integer.valueOf(dBSleep2.getSleepType()), Integer.valueOf(dBSleep2.getSleepState()), Integer.valueOf(dBSleep.getSleepType()), Integer.valueOf(dBSleep.getSleepState()), Long.valueOf(dBSleep.getStartTimestamp()), Long.valueOf(dBSleep.getEndTimestamp())));
                    dBSleep2.setSleepType(dBSleep.getSleepType());
                    dBSleep2.setSleepState(dBSleep.getSleepState());
                    if (dBSleep2.getSyncStatus() > 0) {
                        dBSleep2.setUpdated(1);
                    }
                }
                if (dBSleep.getSyncStatus() > 0) {
                    dBSleep2.setSyncStatus(dBSleep.getSyncStatus());
                    dBSleep2.setClientDataId(dBSleep.getClientDataId());
                    dBSleep2.setModifiedTimestamp(dBSleep.getModifiedTimestamp());
                    dBSleep2.setUpdated(0);
                }
                return true;
            }
        }
        return false;
    }
}
