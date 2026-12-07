package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.bloodoxygensaturation.DBBloodOxygenSaturation;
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
public class ms1 extends j8<DBBloodOxygenSaturation> {
    public final vr1 e;

    public ms1() {
        super(DBBloodOxygenSaturation.class);
        this.e = this.c.n();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBBloodOxygenSaturation> list) {
        boolean z;
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBBloodOxygenSaturation dBBloodOxygenSaturation : list) {
            dataCreatedTimestamp = Math.min(dBBloodOxygenSaturation.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBBloodOxygenSaturation.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        HashMap<Long, List<DBBloodOxygenSaturation>> mapH = h(dataCreatedTimestamp, dataCreatedTimestamp2);
        List<DBBloodOxygenSaturation> arrayList = new ArrayList<>();
        Iterator<DBBloodOxygenSaturation> it = list.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            DBBloodOxygenSaturation next = it.next();
            wm4.c("BloodOxygenSaturationMerge", "merge SPO2 insert data, dataCreatedTimestamp: " + next.getDataCreatedTimestamp() + ", SPO2 type: " + next.getBloodOxygenSaturationType() + ", SPO2 value: " + next.getBloodOxygenSaturationValue());
            if (cgl.L(Integer.valueOf(next.getBloodOxygenSaturationValue()))) {
                wm4.d("BloodOxygenSaturationMerge", "merge bloodOxygenSaturationValue is out of range!, dataCreatedTime: " + next.getDataCreatedTimestamp());
                q42.trackReport.g("BloodOxygenSaturationMerge", 1, 1);
                z = true;
            } else {
                z = false;
            }
            if (next.getDataCreatedTimestamp() <= 1420041600000L || next.getDataCreatedTimestamp() >= LocalDateTime.now().plusYears(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) {
                q42.trackReport.g("BloodOxygenSaturationMerge", 1, 2);
            } else {
                z2 = z;
            }
            if (!z2) {
                e(next);
                List<DBBloodOxygenSaturation> list2 = mapH.get(Long.valueOf(next.getDataCreatedTimestamp()));
                List<DBBloodOxygenSaturation> arrayList2 = new ArrayList<>();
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

    public final void e(DBBloodOxygenSaturation dBBloodOxygenSaturation) {
        if (dBBloodOxygenSaturation.getDisplay() != 2) {
            dBBloodOxygenSaturation.setDisplay(1);
        }
        if (cgl.t(dBBloodOxygenSaturation.getClientDataId())) {
            dBBloodOxygenSaturation.setClientDataId(cgl.o());
        }
    }

    public final DBBloodOxygenSaturation f(List<DBBloodOxygenSaturation> list) {
        int bloodOxygenSaturationType = list.get(0).getBloodOxygenSaturationType();
        Comparator comparatorComparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.ls1
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DBBloodOxygenSaturation) obj).getBloodOxygenSaturationValue();
            }
        });
        return (bloodOxygenSaturationType == 0 || bloodOxygenSaturationType == 1 || bloodOxygenSaturationType == 2 || bloodOxygenSaturationType == 3 || bloodOxygenSaturationType == 10) ? (DBBloodOxygenSaturation) Collections.min(list, comparatorComparingInt) : (DBBloodOxygenSaturation) Collections.max(list, comparatorComparingInt);
    }

    public final void g(DBBloodOxygenSaturation dBBloodOxygenSaturation, List<DBBloodOxygenSaturation> list, List<DBBloodOxygenSaturation> list2, List<DBBloodOxygenSaturation> list3) {
        boolean z = true;
        boolean z2 = true;
        for (DBBloodOxygenSaturation dBBloodOxygenSaturation2 : list) {
            if (dBBloodOxygenSaturation2.getBloodOxygenSaturationType() == dBBloodOxygenSaturation.getBloodOxygenSaturationType()) {
                if (TextUtils.equals(dBBloodOxygenSaturation.getDeviceUniqueId(), dBBloodOxygenSaturation2.getDeviceUniqueId())) {
                    if (dBBloodOxygenSaturation2.getBloodOxygenSaturationValue() != dBBloodOxygenSaturation.getBloodOxygenSaturationValue() && dBBloodOxygenSaturation.getSyncStatus() == 0) {
                        wm4.c("BloodOxygenSaturationMerge", String.format("same client, replace: (oldType:%s, oldValue:%s, type:%s, value:%s, dataCreatedTimestamp:%s)", Integer.valueOf(dBBloodOxygenSaturation2.getBloodOxygenSaturationType()), Integer.valueOf(dBBloodOxygenSaturation2.getBloodOxygenSaturationValue()), Integer.valueOf(dBBloodOxygenSaturation.getBloodOxygenSaturationType()), Integer.valueOf(dBBloodOxygenSaturation.getBloodOxygenSaturationValue()), Long.valueOf(dBBloodOxygenSaturation.getDataCreatedTimestamp())));
                        dBBloodOxygenSaturation2.setBloodOxygenSaturationValue(dBBloodOxygenSaturation.getBloodOxygenSaturationValue());
                        if (dBBloodOxygenSaturation2.getSyncStatus() > 0) {
                            dBBloodOxygenSaturation2.setUpdated(1);
                        }
                    }
                    if (dBBloodOxygenSaturation.getSyncStatus() > 0) {
                        dBBloodOxygenSaturation2.setSyncStatus(dBBloodOxygenSaturation.getSyncStatus());
                        dBBloodOxygenSaturation2.setClientDataId(dBBloodOxygenSaturation.getClientDataId());
                        dBBloodOxygenSaturation2.setModifiedTimestamp(dBBloodOxygenSaturation.getModifiedTimestamp());
                        dBBloodOxygenSaturation2.setUpdated(0);
                    }
                    z2 = false;
                }
                list3.add(dBBloodOxygenSaturation2);
                z = false;
            }
        }
        if (z) {
            list2.add(dBBloodOxygenSaturation);
        } else if (z2) {
            list3.add(dBBloodOxygenSaturation);
        }
    }

    public final HashMap<Long, List<DBBloodOxygenSaturation>> h(long j, long j2) {
        List<DBBloodOxygenSaturation> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBBloodOxygenSaturation>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBBloodOxygenSaturation dBBloodOxygenSaturation : listF) {
                List<DBBloodOxygenSaturation> list = map.get(Long.valueOf(dBBloodOxygenSaturation.getDataCreatedTimestamp()));
                if (list != null) {
                    list.add(dBBloodOxygenSaturation);
                } else {
                    map.put(Long.valueOf(dBBloodOxygenSaturation.getDataCreatedTimestamp()), new ArrayList(Collections.singletonList(dBBloodOxygenSaturation)));
                }
            }
        }
        return map;
    }

    public final void i(List<DBBloodOxygenSaturation> list) {
        DBBloodOxygenSaturation dBBloodOxygenSaturationF = f(list);
        if (dBBloodOxygenSaturationF.getDisplay() == 0) {
            dBBloodOxygenSaturationF.setDisplay(1);
            if (dBBloodOxygenSaturationF.getSyncStatus() > 0) {
                dBBloodOxygenSaturationF.setUpdated(1);
            }
        }
        list.remove(dBBloodOxygenSaturationF);
        for (int i = 0; i < list.size(); i++) {
            DBBloodOxygenSaturation dBBloodOxygenSaturation = list.get(i);
            if (dBBloodOxygenSaturation.getDisplay() == 1) {
                dBBloodOxygenSaturation.setDisplay(0);
                if (dBBloodOxygenSaturation.getSyncStatus() > 0) {
                    dBBloodOxygenSaturation.setUpdated(1);
                }
            }
        }
        list.add(dBBloodOxygenSaturationF);
    }
}
