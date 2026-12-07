package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBHeartRate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;

/* loaded from: classes8.dex */
public class t79 extends j8<DBHeartRate> {
    public final y39 e;

    public t79() {
        super(DBHeartRate.class);
        this.e = this.c.Y();
    }

    private HashMap<Long, List<DBHeartRate>> h(long j, long j2) {
        List<DBHeartRate> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBHeartRate>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBHeartRate dBHeartRate : listF) {
                List<DBHeartRate> list = map.get(Long.valueOf(dBHeartRate.getDataCreatedTimestamp()));
                if (list != null) {
                    list.add(dBHeartRate);
                } else {
                    map.put(Long.valueOf(dBHeartRate.getDataCreatedTimestamp()), new ArrayList(Collections.singletonList(dBHeartRate)));
                }
            }
        }
        return map;
    }

    private void i(List<DBHeartRate> list) {
        DBHeartRate dBHeartRateF = f(list);
        if (dBHeartRateF.getDisplay() == 0) {
            dBHeartRateF.setDisplay(1);
            if (dBHeartRateF.getSyncStatus() > 0) {
                dBHeartRateF.setUpdated(1);
            }
        }
        list.remove(dBHeartRateF);
        for (int i = 0; i < list.size(); i++) {
            DBHeartRate dBHeartRate = list.get(i);
            if (dBHeartRate.getDisplay() == 1) {
                dBHeartRate.setDisplay(0);
                if (dBHeartRate.getSyncStatus() > 0) {
                    dBHeartRate.setUpdated(1);
                }
            }
        }
        list.add(dBHeartRateF);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBHeartRate> list) {
        boolean z;
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBHeartRate dBHeartRate : list) {
            dataCreatedTimestamp = Math.min(dBHeartRate.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBHeartRate.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        HashMap<Long, List<DBHeartRate>> mapH = h(dataCreatedTimestamp, dataCreatedTimestamp2);
        List<DBHeartRate> arrayList = new ArrayList<>();
        Iterator<DBHeartRate> it = list.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            DBHeartRate next = it.next();
            wm4.c("HeartRateMerge", "merge heart rate insert data, dataCreatedTimestamp: " + next.getDataCreatedTimestamp() + ", heart rate type: " + next.getHeartRateType() + ", heart rate value: " + next.getHeartRateValue());
            if (next.getHeartRateType() > 20 || next.getHeartRateType() < 0) {
                q42.trackReport.g("HeartRateMerge", 1, 1);
                z = true;
            } else {
                z = false;
            }
            if (cgl.p(Integer.valueOf(next.getHeartRateValue()))) {
                wm4.d("HeartRateMerge", "merge hr value is out of range!, dataCreatedTime: " + next.getDataCreatedTimestamp());
                q42.trackReport.g("HeartRateMerge", 1, 2);
            } else {
                z2 = z;
            }
            if (!z2) {
                e(next);
                List<DBHeartRate> list2 = mapH.get(Long.valueOf(next.getDataCreatedTimestamp()));
                List<DBHeartRate> arrayList2 = new ArrayList<>();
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
        if (arrayList.isEmpty()) {
            return true;
        }
        return !this.e.a(arrayList).isEmpty();
    }

    public final void e(DBHeartRate dBHeartRate) {
        if (dBHeartRate.getDisplay() != 2) {
            dBHeartRate.setDisplay(1);
        }
        if (cgl.t(dBHeartRate.getClientDataId())) {
            dBHeartRate.setClientDataId(cgl.o());
        }
    }

    public final DBHeartRate f(List<DBHeartRate> list) {
        int heartRateType = list.get(0).getHeartRateType();
        Comparator comparatorComparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.s79
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DBHeartRate) obj).getHeartRateValue();
            }
        });
        return (heartRateType == 0 || heartRateType == 1 || heartRateType == 2) ? (DBHeartRate) Collections.min(list, comparatorComparingInt) : (DBHeartRate) Collections.max(list, comparatorComparingInt);
    }

    public final void g(DBHeartRate dBHeartRate, List<DBHeartRate> list, List<DBHeartRate> list2, List<DBHeartRate> list3) {
        boolean z = true;
        boolean z2 = true;
        for (DBHeartRate dBHeartRate2 : list) {
            if (dBHeartRate2.getHeartRateType() == dBHeartRate.getHeartRateType()) {
                if (TextUtils.equals(dBHeartRate.getDeviceUniqueId(), dBHeartRate2.getDeviceUniqueId())) {
                    if (dBHeartRate2.getHeartRateValue() != dBHeartRate.getHeartRateValue() && dBHeartRate.getSyncStatus() == 0) {
                        wm4.c("HeartRateMerge", String.format("same client, replace: (oldType:%s, oldValue:%s, type:%s, value:%s, dataCreatedTimestamp:%s)", Integer.valueOf(dBHeartRate2.getHeartRateType()), Integer.valueOf(dBHeartRate2.getHeartRateValue()), Integer.valueOf(dBHeartRate.getHeartRateType()), Integer.valueOf(dBHeartRate.getHeartRateValue()), Long.valueOf(dBHeartRate.getDataCreatedTimestamp())));
                        dBHeartRate2.setHeartRateValue(dBHeartRate.getHeartRateValue());
                        if (dBHeartRate2.getSyncStatus() > 0) {
                            dBHeartRate2.setUpdated(1);
                        }
                    }
                    if (dBHeartRate.getSyncStatus() > 0) {
                        dBHeartRate2.setSyncStatus(dBHeartRate.getSyncStatus());
                        dBHeartRate2.setClientDataId(dBHeartRate.getClientDataId());
                        dBHeartRate2.setModifiedTimestamp(dBHeartRate.getModifiedTimestamp());
                        dBHeartRate2.setUpdated(0);
                    }
                    z2 = false;
                }
                list3.add(dBHeartRate2);
                z = false;
            }
        }
        if (z) {
            list2.add(dBHeartRate);
        } else if (z2) {
            list3.add(dBHeartRate);
        }
    }
}
