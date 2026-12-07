package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.stress.DBStress;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;

/* loaded from: classes8.dex */
public class tnl extends j8<DBStress> {
    public final lil e;

    public tnl() {
        super(DBStress.class);
        this.e = this.c.U0();
    }

    private HashMap<Long, List<DBStress>> h(long j, long j2) {
        List<DBStress> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBStress>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBStress dBStress : listF) {
                List<DBStress> list = map.get(Long.valueOf(dBStress.getStartTimestamp()));
                if (list != null) {
                    list.add(dBStress);
                } else {
                    map.put(Long.valueOf(dBStress.getStartTimestamp()), new ArrayList(Collections.singletonList(dBStress)));
                }
            }
        }
        return map;
    }

    private void i(List<DBStress> list) {
        DBStress dBStressF = f(list);
        if (dBStressF.getDisplay() == 0) {
            dBStressF.setDisplay(1);
            if (dBStressF.getSyncStatus() > 0) {
                dBStressF.setUpdated(1);
            }
        }
        list.remove(dBStressF);
        for (int i = 0; i < list.size(); i++) {
            DBStress dBStress = list.get(i);
            if (dBStress.getDisplay() == 1) {
                dBStress.setDisplay(0);
                if (dBStress.getSyncStatus() > 0) {
                    dBStress.setUpdated(1);
                }
            }
        }
        list.add(dBStressF);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBStress> list) {
        boolean z;
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBStress dBStress : list) {
            dataCreatedTimestamp = Math.min(dBStress.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBStress.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        HashMap<Long, List<DBStress>> mapH = h(dataCreatedTimestamp, dataCreatedTimestamp2);
        List<DBStress> arrayList = new ArrayList<>();
        Iterator<DBStress> it = list.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                this.e.a(arrayList);
                return true;
            }
            DBStress next = it.next();
            wm4.c("StressMerge", "merge stress insert data, dataCreatedTimestamp: " + next.getDataCreatedTimestamp() + ", stress type: " + next.getStressType() + ", stress value: " + next.getStressValue());
            if (cgl.M(Integer.valueOf(next.getStressValue()))) {
                wm4.d("StressMerge", "merge stress value is out of range!, dataCreatedTime: " + next.getDataCreatedTimestamp());
                q42.trackReport.g("StressMerge", 1, 1);
                z = true;
            } else {
                z = false;
            }
            if (next.getStartTimestamp() <= 1420041600000L || next.getEndTimestamp() >= LocalDateTime.now().plusYears(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) {
                q42.trackReport.g("StressMerge", 1, 2);
            } else {
                z2 = z;
            }
            if (!z2) {
                e(next);
                List<DBStress> list2 = mapH.get(Long.valueOf(next.getStartTimestamp()));
                List<DBStress> arrayList2 = new ArrayList<>();
                if (list2 == null) {
                    arrayList.add(next);
                } else {
                    g(next, list2, arrayList, arrayList2);
                    if (!l80.b(arrayList2)) {
                        i(arrayList2);
                        arrayList.addAll(arrayList2);
                    }
                }
            }
        }
    }

    public final void e(DBStress dBStress) {
        if (dBStress.getDisplay() != 2) {
            dBStress.setDisplay(1);
        }
        if (cgl.t(dBStress.getClientDataId())) {
            dBStress.setClientDataId(cgl.o());
        }
    }

    public final DBStress f(List<DBStress> list) {
        int stressType = list.get(0).getStressType();
        Comparator comparatorComparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.snl
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DBStress) obj).getStressValue();
            }
        });
        return (stressType == 0 || stressType == 1) ? (DBStress) Collections.min(list, comparatorComparingInt) : (DBStress) Collections.max(list, comparatorComparingInt);
    }

    public final void g(DBStress dBStress, List<DBStress> list, List<DBStress> list2, List<DBStress> list3) {
        boolean z = true;
        boolean z2 = true;
        for (DBStress dBStress2 : list) {
            if (dBStress2.getStressType() == dBStress.getStressType()) {
                if (TextUtils.equals(dBStress.getDeviceUniqueId(), dBStress2.getDeviceUniqueId())) {
                    if (dBStress2.getStressValue() != dBStress.getStressValue() && dBStress.getSyncStatus() == 0) {
                        wm4.c("StressMerge", String.format("same client, replace: (oldType:%s, oldValue:%s, type:%s, value:%s, dataCreatedTimestamp:%s)", Integer.valueOf(dBStress2.getStressType()), Integer.valueOf(dBStress2.getStressValue()), Integer.valueOf(dBStress.getStressType()), Integer.valueOf(dBStress.getStressValue()), Long.valueOf(dBStress.getDataCreatedTimestamp())));
                        dBStress2.setStressValue(dBStress.getStressValue());
                        if (dBStress2.getSyncStatus() > 0) {
                            dBStress2.setUpdated(1);
                        }
                    }
                    if (dBStress.getSyncStatus() > 0) {
                        dBStress2.setSyncStatus(dBStress.getSyncStatus());
                        dBStress2.setClientDataId(dBStress.getClientDataId());
                        dBStress2.setModifiedTimestamp(dBStress.getModifiedTimestamp());
                        dBStress2.setUpdated(0);
                    }
                    z2 = false;
                }
                list3.add(dBStress2);
                z = false;
            }
        }
        if (z) {
            list2.add(dBStress);
        } else if (z2) {
            list3.add(dBStress);
        }
    }
}
