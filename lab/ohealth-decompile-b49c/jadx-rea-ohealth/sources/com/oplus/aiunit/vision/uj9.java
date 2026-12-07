package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.snore.DBHrvData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.function.ToIntFunction;

/* loaded from: classes8.dex */
public class uj9 extends j8<DBHrvData> {
    public final oi9 e;

    public uj9() {
        super(DBHrvData.class);
        this.e = this.c.c0();
    }

    private HashMap<Long, List<DBHrvData>> h(long j, long j2) {
        List<DBHrvData> listF = this.e.f(this.a, j, j2);
        HashMap<Long, List<DBHrvData>> map = new HashMap<>();
        if (!l80.b(listF)) {
            for (DBHrvData dBHrvData : listF) {
                List<DBHrvData> list = map.get(Long.valueOf(dBHrvData.getStartTimestamp()));
                if (list != null) {
                    list.add(dBHrvData);
                } else {
                    map.put(Long.valueOf(dBHrvData.getStartTimestamp()), new ArrayList(Collections.singletonList(dBHrvData)));
                }
            }
        }
        return map;
    }

    private void i(List<DBHrvData> list) {
        DBHrvData dBHrvDataF = f(list);
        if (dBHrvDataF.getDisplay() == 0) {
            dBHrvDataF.setDisplay(1);
            if (dBHrvDataF.getSyncStatus() > 0) {
                dBHrvDataF.setUpdated(1);
            }
        }
        list.remove(dBHrvDataF);
        for (int i = 0; i < list.size(); i++) {
            DBHrvData dBHrvData = list.get(i);
            if (dBHrvData.getDisplay() == 1) {
                dBHrvData.setDisplay(0);
                if (dBHrvData.getSyncStatus() > 0) {
                    dBHrvData.setUpdated(1);
                }
            }
        }
        list.add(dBHrvDataF);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBHrvData> list) {
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        this.a = list.get(0).getSsoid();
        for (DBHrvData dBHrvData : list) {
            startTimestamp = Math.min(dBHrvData.getStartTimestamp(), startTimestamp);
            endTimestamp = Math.max(dBHrvData.getEndTimestamp(), endTimestamp);
        }
        HashMap<Long, List<DBHrvData>> mapH = h(startTimestamp, endTimestamp);
        ArrayList arrayList = new ArrayList();
        for (DBHrvData dBHrvData2 : list) {
            wm4.c("HrvMerge", "merge hrv insert data, startTime: " + dBHrvData2.getStartTimestamp() + ", end time: " + dBHrvData2.getEndTimestamp() + ", hrv type: " + dBHrvData2.getHrvType() + ", hrv value: " + dBHrvData2.getHrvValue());
            if (cgl.q(Integer.valueOf(dBHrvData2.getHrvValue()))) {
                wm4.d("HrvMerge", "merge hrv value is lower than zero!, data startTimestamp: " + dBHrvData2.getStartTimestamp());
                q42.trackReport.g("HrvMerge", 1, 1);
            } else {
                e(dBHrvData2);
                List<DBHrvData> list2 = mapH.get(Long.valueOf(dBHrvData2.getStartTimestamp()));
                ArrayList arrayList2 = new ArrayList();
                if (list2 == null) {
                    arrayList.add(dBHrvData2);
                } else {
                    if (!g(dBHrvData2, list2)) {
                        arrayList2.add(dBHrvData2);
                    }
                    arrayList2.addAll(list2);
                    if (!l80.b(arrayList2)) {
                        i(arrayList2);
                        arrayList.addAll(arrayList2);
                    }
                }
            }
        }
        this.e.a(arrayList);
        return true;
    }

    public final void e(DBHrvData dBHrvData) {
        if (dBHrvData.getDisplay() != 2) {
            dBHrvData.setDisplay(1);
        }
        if (cgl.t(dBHrvData.getClientDataId())) {
            dBHrvData.setClientDataId(cgl.o());
        }
    }

    public final DBHrvData f(List<DBHrvData> list) {
        int hrvType = list.get(0).getHrvType();
        Comparator comparatorComparingInt = Comparator.comparingInt(new ToIntFunction() { // from class: com.oplus.aiunit.vision.tj9
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DBHrvData) obj).getHrvValue();
            }
        });
        return hrvType != 0 ? (DBHrvData) Collections.max(list, comparatorComparingInt) : (DBHrvData) Collections.min(list, comparatorComparingInt);
    }

    public final boolean g(DBHrvData dBHrvData, List<DBHrvData> list) {
        for (DBHrvData dBHrvData2 : list) {
            if (TextUtils.equals(dBHrvData.getDeviceUniqueId(), dBHrvData2.getDeviceUniqueId())) {
                if (dBHrvData2.getHrvValue() != dBHrvData.getHrvValue() && dBHrvData.getSyncStatus() == 0) {
                    wm4.c("HrvMerge", String.format("same client, replace: (oldType:%s, oldState:%s, type:%s, state:%s, startTime:%s, endTime:%s)", Integer.valueOf(dBHrvData2.getHrvType()), Integer.valueOf(dBHrvData2.getHrvValue()), Integer.valueOf(dBHrvData.getHrvType()), Integer.valueOf(dBHrvData.getHrvValue()), Long.valueOf(dBHrvData.getStartTimestamp()), Long.valueOf(dBHrvData.getEndTimestamp())));
                    dBHrvData2.setHrvType(dBHrvData.getHrvType());
                    dBHrvData2.setHrvValue(dBHrvData.getHrvValue());
                    if (dBHrvData2.getSyncStatus() > 0) {
                        dBHrvData2.setUpdated(1);
                    }
                }
                if (dBHrvData.getSyncStatus() > 0) {
                    dBHrvData2.setSyncStatus(dBHrvData.getSyncStatus());
                    dBHrvData2.setClientDataId(dBHrvData.getClientDataId());
                    dBHrvData2.setModifiedTimestamp(dBHrvData.getModifiedTimestamp());
                    dBHrvData2.setUpdated(0);
                }
                return true;
            }
        }
        return false;
    }
}
