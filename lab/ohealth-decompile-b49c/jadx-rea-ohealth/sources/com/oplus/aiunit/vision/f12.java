package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBBreathRate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.ToIntFunction;

/* loaded from: classes8.dex */
public class f12 extends j8<DBBreathRate> {
    public final r02 e;

    public f12() {
        super(DBBreathRate.class);
        this.e = this.c.u();
    }

    private HashMap<Long, List<DBBreathRate>> h(long j, long j2) {
        List<DBBreathRate> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBBreathRate>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBBreathRate dBBreathRate : listF) {
                List<DBBreathRate> list = map.get(Long.valueOf(dBBreathRate.getDataCreatedTimestamp()));
                if (list != null) {
                    list.add(dBBreathRate);
                } else {
                    map.put(Long.valueOf(dBBreathRate.getDataCreatedTimestamp()), new ArrayList(Collections.singletonList(dBBreathRate)));
                }
            }
        }
        return map;
    }

    private void i(List<DBBreathRate> list) {
        DBBreathRate dBBreathRateF = f(list);
        if (dBBreathRateF.getDisplay() == 0) {
            dBBreathRateF.setDisplay(1);
            if (dBBreathRateF.getSyncStatus() > 0) {
                dBBreathRateF.setUpdated(1);
            }
        }
        list.remove(dBBreathRateF);
        for (int i = 0; i < list.size(); i++) {
            DBBreathRate dBBreathRate = list.get(i);
            if (dBBreathRate.getDisplay() == 1) {
                dBBreathRate.setDisplay(0);
                if (dBBreathRate.getSyncStatus() > 0) {
                    dBBreathRate.setUpdated(1);
                }
            }
        }
        list.add(dBBreathRateF);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBBreathRate> list) {
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBBreathRate dBBreathRate : list) {
            dataCreatedTimestamp = Math.min(dBBreathRate.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBBreathRate.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        HashMap<Long, List<DBBreathRate>> mapH = h(dataCreatedTimestamp, dataCreatedTimestamp2);
        ArrayList arrayList = new ArrayList();
        Iterator<DBBreathRate> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DBBreathRate next = it.next();
            wm4.c("BreathRateMerge", "merge insert data, dataCreatedTimestamp: " + next.getDataCreatedTimestamp() + ", value: " + next.getValue());
            if (cgl.e(next.getValue())) {
                wm4.d("BreathRateMerge", "merge data value is out of range!, dataCreatedTime: " + next.getDataCreatedTimestamp());
                q42.trackReport.g(getClass().getSimpleName(), 1, 1);
            } else {
                e(next);
                List<DBBreathRate> list2 = mapH.get(Long.valueOf(next.getDataCreatedTimestamp()));
                ArrayList arrayList2 = new ArrayList();
                if (list2 == null) {
                    arrayList.add(next);
                } else {
                    if (!g(next, list2)) {
                        arrayList2.add(next);
                    }
                    arrayList2.addAll(list2);
                    if (!l80.b(arrayList2)) {
                        i(arrayList2);
                        arrayList.addAll(arrayList2);
                    }
                }
            }
        }
        boolean zIsEmpty = arrayList.isEmpty() ? true : true ^ this.e.a(arrayList).isEmpty();
        if (zIsEmpty && h55.i(dataCreatedTimestamp2) == h55.i(System.currentTimeMillis())) {
            wm4.c("BreathRateMerge", "statDay today sleep breath rate changed!");
            z12.e(this.b, 24);
        }
        return zIsEmpty;
    }

    public final void e(DBBreathRate dBBreathRate) {
        if (dBBreathRate.getDisplay() != 2) {
            dBBreathRate.setDisplay(1);
        }
    }

    public final DBBreathRate f(List<DBBreathRate> list) {
        return (DBBreathRate) Collections.min(list, Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.e12
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DBBreathRate) obj).getValue().intValue();
            }
        }));
    }

    public final boolean g(DBBreathRate dBBreathRate, List<DBBreathRate> list) {
        for (DBBreathRate dBBreathRate2 : list) {
            if (TextUtils.equals(dBBreathRate.getDeviceUniqueId(), dBBreathRate2.getDeviceUniqueId())) {
                if (!Objects.equals(dBBreathRate2.getValue(), dBBreathRate.getValue()) && dBBreathRate.getSyncStatus() == 0) {
                    wm4.c("BreathRateMerge", String.format("same device, replace: (oldType:%s, oldValue:%s, type:%s, value:%s, dataTime:%s, )", dBBreathRate2.getDeviceType(), dBBreathRate2.getValue(), dBBreathRate.getDeviceType(), dBBreathRate.getValue(), Long.valueOf(dBBreathRate.getDataCreatedTimestamp())));
                    dBBreathRate2.setDeviceType(dBBreathRate.getDeviceType());
                    dBBreathRate2.setValue(dBBreathRate.getValue());
                    if (dBBreathRate2.getSyncStatus() > 0) {
                        dBBreathRate2.setUpdated(1);
                    }
                }
                if (dBBreathRate.getSyncStatus() > 0) {
                    dBBreathRate2.setSyncStatus(dBBreathRate.getSyncStatus());
                    dBBreathRate2.setModifiedTimestamp(dBBreathRate.getModifiedTimestamp());
                    dBBreathRate2.setUpdated(0);
                }
                return true;
            }
        }
        return false;
    }
}
