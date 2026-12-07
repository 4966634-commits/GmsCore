package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.function.ToIntFunction;

/* loaded from: classes8.dex */
public class s1i extends j8<DBSensorOsa> {
    public final a1i e;

    public s1i() {
        super(DBSensorOsa.class);
        this.e = this.c.v0();
    }

    private HashMap<Long, List<DBSensorOsa>> h(long j, long j2) {
        List<DBSensorOsa> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBSensorOsa>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBSensorOsa dBSensorOsa : listF) {
                List<DBSensorOsa> list = map.get(Long.valueOf(dBSensorOsa.getDataTimestamp()));
                if (list != null) {
                    list.add(dBSensorOsa);
                } else {
                    map.put(Long.valueOf(dBSensorOsa.getDataTimestamp()), new ArrayList(Collections.singletonList(dBSensorOsa)));
                }
            }
        }
        return map;
    }

    private void i(List<DBSensorOsa> list) {
        DBSensorOsa dBSensorOsaF = f(list);
        if (dBSensorOsaF.getDisplay() == 0) {
            dBSensorOsaF.setDisplay(1);
            if (dBSensorOsaF.getSyncStatus() > 0) {
                dBSensorOsaF.setUpdated(1);
            }
        }
        list.remove(dBSensorOsaF);
        for (int i = 0; i < list.size(); i++) {
            DBSensorOsa dBSensorOsa = list.get(i);
            if (dBSensorOsa.getDisplay() == 1) {
                dBSensorOsa.setDisplay(0);
                if (dBSensorOsa.getSyncStatus() > 0) {
                    dBSensorOsa.setUpdated(1);
                }
            }
        }
        list.add(dBSensorOsaF);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSensorOsa> list) {
        long dataTimestamp = list.get(0).getDataTimestamp();
        this.a = list.get(0).getSsoid();
        long jMax = dataTimestamp;
        for (DBSensorOsa dBSensorOsa : list) {
            dataTimestamp = Math.min(dBSensorOsa.getDataTimestamp(), dataTimestamp);
            jMax = Math.max(dBSensorOsa.getDataTimestamp(), jMax);
        }
        HashMap<Long, List<DBSensorOsa>> mapH = h(dataTimestamp, jMax);
        ArrayList arrayList = new ArrayList();
        for (DBSensorOsa dBSensorOsa2 : list) {
            wm4.c("SensorOsaMerge", "merge insert data, data timestamp: " + dBSensorOsa2.getDataTimestamp() + ", type: " + dBSensorOsa2.getType() + ", value: " + dBSensorOsa2.getValue());
            if (cgl.I(Integer.valueOf(dBSensorOsa2.getValue()))) {
                wm4.d("SensorOsaMerge", "merge value is invalid!, data timestamp: " + dBSensorOsa2.getDataTimestamp());
                q42.trackReport.g(getClass().getSimpleName(), 1, 1);
            } else {
                e(dBSensorOsa2);
                List<DBSensorOsa> list2 = mapH.get(Long.valueOf(dBSensorOsa2.getDataTimestamp()));
                ArrayList arrayList2 = new ArrayList();
                if (list2 == null) {
                    arrayList.add(dBSensorOsa2);
                } else {
                    if (!g(dBSensorOsa2, list2)) {
                        arrayList2.add(dBSensorOsa2);
                    }
                    arrayList2.addAll(list2);
                    if (!l80.b(arrayList2)) {
                        i(arrayList2);
                        arrayList.addAll(arrayList2);
                    }
                }
            }
        }
        if (l80.b(arrayList)) {
            return true;
        }
        return !this.e.a(arrayList).isEmpty();
    }

    public final void e(DBSensorOsa dBSensorOsa) {
        if (dBSensorOsa.getDisplay() != 2) {
            dBSensorOsa.setDisplay(1);
        }
    }

    public final DBSensorOsa f(List<DBSensorOsa> list) {
        int type = list.get(0).getType();
        Comparator comparatorComparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.r1i
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DBSensorOsa) obj).getValue();
            }
        });
        return type != 0 ? (DBSensorOsa) Collections.max(list, comparatorComparingInt) : (DBSensorOsa) Collections.min(list, comparatorComparingInt);
    }

    public final boolean g(DBSensorOsa dBSensorOsa, List<DBSensorOsa> list) {
        for (DBSensorOsa dBSensorOsa2 : list) {
            if (TextUtils.equals(dBSensorOsa.getDeviceUniqueId(), dBSensorOsa2.getDeviceUniqueId())) {
                if (dBSensorOsa2.getValue() != dBSensorOsa.getValue() && dBSensorOsa.getSyncStatus() == 0) {
                    wm4.c("SensorOsaMerge", String.format("same client, replace: (oldType:%s, oldState:%s, type:%s, state:%s, dataTime:%s, )", Integer.valueOf(dBSensorOsa2.getType()), Integer.valueOf(dBSensorOsa2.getValue()), Integer.valueOf(dBSensorOsa.getType()), Integer.valueOf(dBSensorOsa.getValue()), Long.valueOf(dBSensorOsa.getDataTimestamp())));
                    dBSensorOsa2.setType(dBSensorOsa.getType());
                    dBSensorOsa2.setValue(dBSensorOsa.getValue());
                    if (dBSensorOsa2.getSyncStatus() > 0) {
                        dBSensorOsa2.setUpdated(1);
                    }
                }
                if (dBSensorOsa.getSyncStatus() > 0) {
                    dBSensorOsa2.setSyncStatus(dBSensorOsa.getSyncStatus());
                    dBSensorOsa2.setModifiedTimestamp(dBSensorOsa.getModifiedTimestamp());
                    dBSensorOsa2.setUpdated(0);
                }
                return true;
            }
        }
        return false;
    }
}
