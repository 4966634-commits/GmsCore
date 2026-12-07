package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBSportDataDetail;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public class mqe extends j8<DBSportDataDetail> {
    public final u5k e;

    public static class a implements Comparator<DBSportDataDetail> {
        public final String i = "PointDataMerge";

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DBSportDataDetail dBSportDataDetail, DBSportDataDetail dBSportDataDetail2) {
            Integer numC = c(dBSportDataDetail, dBSportDataDetail2);
            if (numC != null) {
                return numC.intValue();
            }
            Integer numE = e(dBSportDataDetail, dBSportDataDetail2);
            if (numE != null) {
                return numE.intValue();
            }
            Integer numB = b(dBSportDataDetail, dBSportDataDetail2);
            return numB != null ? numB.intValue() : d(dBSportDataDetail, dBSportDataDetail2);
        }

        @Nullable
        public final Integer b(DBSportDataDetail dBSportDataDetail, DBSportDataDetail dBSportDataDetail2) {
            int steps = dBSportDataDetail.getSteps() - dBSportDataDetail2.getSteps();
            if (steps == 0) {
                return null;
            }
            wm4.a("PointDataMerge", "compare calDiff is: " + steps);
            return Integer.valueOf(steps);
        }

        @Nullable
        public final Integer c(DBSportDataDetail dBSportDataDetail, DBSportDataDetail dBSportDataDetail2) {
            int iIntValue = yxe.b(dBSportDataDetail.getDeviceType()).intValue() - yxe.b(dBSportDataDetail2.getDeviceType()).intValue();
            if (iIntValue == 0) {
                return null;
            }
            wm4.c("PointDataMerge", "compare devicePriority is: " + iIntValue);
            return Integer.valueOf(iIntValue);
        }

        public final int d(DBSportDataDetail dBSportDataDetail, DBSportDataDetail dBSportDataDetail2) {
            String deviceUniqueId = dBSportDataDetail.getDeviceUniqueId();
            String deviceUniqueId2 = dBSportDataDetail2.getDeviceUniqueId();
            if (l80.a(deviceUniqueId) || l80.a(deviceUniqueId2)) {
                return 0;
            }
            wm4.c("PointDataMerge", "compare deviceUniqueIdPriority");
            return deviceUniqueId.compareTo(deviceUniqueId2);
        }

        @Nullable
        public final Integer e(DBSportDataDetail dBSportDataDetail, DBSportDataDetail dBSportDataDetail2) {
            int iC = yxe.c(dBSportDataDetail.getSportMode()) - yxe.c(dBSportDataDetail2.getSportMode());
            if (iC == 0) {
                return null;
            }
            wm4.a("PointDataMerge", "compare sportModePriority is: " + iC);
            return Integer.valueOf(iC);
        }
    }

    public mqe() {
        super(DBSportDataDetail.class);
        this.e = this.c.P0();
    }

    private ConcurrentHashMap<Long, List<DBSportDataDetail>> i(long j, long j2) {
        List<DBSportDataDetail> listF = this.e.f(this.a, j, j2);
        ConcurrentHashMap<Long, List<DBSportDataDetail>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(listF)) {
            for (DBSportDataDetail dBSportDataDetail : listF) {
                List<DBSportDataDetail> list = concurrentHashMap.get(Long.valueOf(dBSportDataDetail.getStartTimestamp()));
                if (list != null) {
                    list.add(dBSportDataDetail);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBSportDataDetail.getStartTimestamp()), new ArrayList(Collections.singletonList(dBSportDataDetail)));
                }
            }
        }
        return concurrentHashMap;
    }

    private void k(List<DBSportDataDetail> list) {
        DBSportDataDetail dBSportDataDetail = (DBSportDataDetail) Collections.max(list, new a());
        for (int i = 0; i < list.size(); i++) {
            DBSportDataDetail dBSportDataDetail2 = list.get(i);
            int display = dBSportDataDetail2.getDisplay();
            if (TextUtils.equals(dBSportDataDetail2.getDeviceUniqueId(), dBSportDataDetail.getDeviceUniqueId())) {
                if (display == 0) {
                    dBSportDataDetail2.setDisplay(1);
                    if (dBSportDataDetail2.getSyncStatus() > 0) {
                        dBSportDataDetail2.setUpdated(1);
                    }
                }
            } else if (display == 1) {
                dBSportDataDetail2.setDisplay(0);
                if (dBSportDataDetail2.getSyncStatus() > 0) {
                    dBSportDataDetail2.setUpdated(1);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBSportDataDetail> list) {
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        this.a = list.get(0).getSsoid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (DBSportDataDetail dBSportDataDetail : list) {
            wm4.c("PointDataMerge", "merge step insert data, startTime: " + dBSportDataDetail.getStartTimestamp() + ", steps: " + dBSportDataDetail.getSteps() + ", distance: " + dBSportDataDetail.getDistance() + ", calories: " + dBSportDataDetail.getCalories() + ", workout: " + dBSportDataDetail.getWorkout() + ", sedentary_state: " + dBSportDataDetail.getSedentaryState() + ", sportMode: " + dBSportDataDetail.getSportMode() + ", deviceType: " + dBSportDataDetail.getDeviceType() + ", modifiedTimestamp: " + dBSportDataDetail.getModifiedTime());
            startTimestamp = Math.min(dBSportDataDetail.getStartTimestamp(), startTimestamp);
            endTimestamp = Math.max(dBSportDataDetail.getEndTimestamp(), endTimestamp);
            if (dBSportDataDetail.getStartTimestamp() < jCurrentTimeMillis && dBSportDataDetail.getStartTimestamp() > 0) {
                jCurrentTimeMillis = dBSportDataDetail.getStartTimestamp();
            }
        }
        w7a.INSTANCE.a().b(this.a, 1001, jCurrentTimeMillis);
        ConcurrentHashMap<Long, List<DBSportDataDetail>> concurrentHashMapI = i(startTimestamp - 60000, endTimestamp);
        ConcurrentHashMap<Long, List<DBSportDataDetail>> concurrentHashMapE = e(list);
        ArrayList arrayList = new ArrayList();
        for (List<DBSportDataDetail> list2 : concurrentHashMapE.values()) {
            DBSportDataDetail dBSportDataDetail2 = list2.get(0);
            List<DBSportDataDetail> list3 = concurrentHashMapI.get(Long.valueOf(dBSportDataDetail2.getStartTimestamp()));
            ArrayList arrayList2 = new ArrayList();
            List<DBSportDataDetail> list4 = concurrentHashMapI.get(Long.valueOf(dBSportDataDetail2.getStartTimestamp() - 60000));
            if (l80.b(list3) && l80.b(list4)) {
                if (list2.size() == 1 && list2.get(0).getDeviceUniqueId().contains(":")) {
                    list2.get(0).setDisplay(1);
                }
                arrayList.addAll(list2);
            } else {
                if (((concurrentHashMapE.get(Long.valueOf(dBSportDataDetail2.getStartTimestamp() - 60000)) == null && h(list4)) || h(concurrentHashMapI.get(Long.valueOf(dBSportDataDetail2.getStartTimestamp())))) && !l80.b(list4)) {
                    arrayList2.addAll(list4);
                }
                g(list2, list3, arrayList2);
                if (!l80.b(list3)) {
                    arrayList2.addAll(list3);
                }
                if (!l80.b(arrayList2)) {
                    k(arrayList2);
                    arrayList.addAll(arrayList2);
                }
            }
        }
        if (l80.b(arrayList)) {
            return true;
        }
        boolean z = !this.e.a(arrayList).isEmpty();
        w7a.INSTANCE.a().b(this.a, 1001, System.currentTimeMillis());
        return z;
    }

    public final ConcurrentHashMap<Long, List<DBSportDataDetail>> e(List<DBSportDataDetail> list) {
        if (l80.b(list)) {
            return new ConcurrentHashMap<>();
        }
        ConcurrentHashMap<Long, List<DBSportDataDetail>> concurrentHashMap = new ConcurrentHashMap<>();
        for (DBSportDataDetail dBSportDataDetail : list) {
            if (cgl.r(dBSportDataDetail.getSteps(), dBSportDataDetail.getDistance(), dBSportDataDetail.getCalories(), dBSportDataDetail.getAltitudeOffset(), dBSportDataDetail.getWorkout())) {
                wm4.d("PointDataMerge", "insert data is not valid, data start time is " + dBSportDataDetail.getStartTimestamp() + ", deviceCategory is " + dBSportDataDetail.getDeviceType());
            } else {
                f(dBSportDataDetail);
                List<DBSportDataDetail> list2 = concurrentHashMap.get(Long.valueOf(dBSportDataDetail.getStartTimestamp()));
                if (list2 != null) {
                    list2.add(dBSportDataDetail);
                } else {
                    concurrentHashMap.put(Long.valueOf(dBSportDataDetail.getStartTimestamp()), new ArrayList(Collections.singletonList(dBSportDataDetail)));
                }
            }
        }
        return concurrentHashMap;
    }

    public final void f(DBSportDataDetail dBSportDataDetail) {
        if (l80.a(dBSportDataDetail.getTimezone())) {
            dBSportDataDetail.setTimezone(h55.s(null));
        }
        if (cgl.t(dBSportDataDetail.getClientDataId())) {
            dBSportDataDetail.setClientDataId(cgl.o());
        }
    }

    public final void g(List<DBSportDataDetail> list, List<DBSportDataDetail> list2, List<DBSportDataDetail> list3) {
        for (DBSportDataDetail dBSportDataDetail : list) {
            if (!l80.b(list2)) {
                for (DBSportDataDetail dBSportDataDetail2 : list2) {
                    if (TextUtils.equals(dBSportDataDetail.getDeviceUniqueId(), dBSportDataDetail2.getDeviceUniqueId()) && dBSportDataDetail.getStartTimestamp() == dBSportDataDetail2.getStartTimestamp()) {
                        if (dBSportDataDetail.getWorkout() > 0) {
                            dBSportDataDetail2.setWorkout(dBSportDataDetail.getWorkout());
                        }
                        if (dBSportDataDetail2.getCalories() < dBSportDataDetail.getCalories()) {
                            j(dBSportDataDetail, dBSportDataDetail2);
                        } else if (dBSportDataDetail2.getCalories() > dBSportDataDetail.getCalories() && dBSportDataDetail.getSyncStatus() > 0) {
                            dBSportDataDetail2.setClientDataId(dBSportDataDetail.getClientDataId());
                            dBSportDataDetail2.setModifiedTime(dBSportDataDetail.getModifiedTime());
                            dBSportDataDetail2.setUpdated(1);
                        }
                    }
                }
            }
            list3.add(dBSportDataDetail);
        }
    }

    public final boolean h(List<DBSportDataDetail> list) {
        if (l80.b(list)) {
            return false;
        }
        Iterator<DBSportDataDetail> it = list.iterator();
        while (it.hasNext() && "Phone".equals(it.next().getDeviceType())) {
        }
        return true;
    }

    public final void j(DBSportDataDetail dBSportDataDetail, DBSportDataDetail dBSportDataDetail2) {
        dBSportDataDetail2.setSteps(dBSportDataDetail.getSteps());
        dBSportDataDetail2.setDistance(dBSportDataDetail.getDistance());
        dBSportDataDetail2.setCalories(dBSportDataDetail.getCalories());
        dBSportDataDetail2.setAltitudeOffset(dBSportDataDetail.getAltitudeOffset());
        dBSportDataDetail2.setSportMode(dBSportDataDetail.getSportMode());
        if (dBSportDataDetail.getSyncStatus() == 1) {
            dBSportDataDetail2.setClientDataId(dBSportDataDetail.getClientDataId());
            dBSportDataDetail2.setModifiedTime(dBSportDataDetail.getModifiedTime());
            dBSportDataDetail2.setSyncStatus(1);
            dBSportDataDetail2.setUpdated(0);
            return;
        }
        if (dBSportDataDetail2.getSyncStatus() > 0) {
            dBSportDataDetail2.setSyncStatus(0);
            dBSportDataDetail2.setUpdated(1);
        }
    }
}
