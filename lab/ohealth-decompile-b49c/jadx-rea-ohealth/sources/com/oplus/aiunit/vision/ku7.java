package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.SparseArray;
import com.google.gson.Gson;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class ku7 extends j8<DBOneTimeSport> {
    public final SparseArray<DBFitPlan> e;
    public final SparseArray<DBFitCourse> f;
    public final SparseArray<DBThirdPartFitCourse> g;
    public final dhd h;
    public final nu7 i;
    public final au7 j;
    public final v9n k;
    public final Gson l;
    public final z4d m;

    public ku7() {
        super(DBOneTimeSport.class);
        this.l = new Gson();
        this.e = new SparseArray<>();
        this.f = new SparseArray<>();
        this.g = new SparseArray<>();
        this.h = this.c.S0();
        this.i = this.c.L();
        this.j = this.c.K();
        this.k = this.c.Y0();
        this.m = z4d.h();
    }

    @Override // com.oplus.aiunit.vision.j8, com.oplus.aiunit.vision.li3
    public boolean a(List<? extends SportHealthData> list) {
        if (l80.b(list)) {
            wm4.d("FitCourseRecordMerge", "dbList is null or empty!!");
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (SportHealthData sportHealthData : list) {
            if (sportHealthData instanceof OneTimeSport) {
                OneTimeSport oneTimeSport = (OneTimeSport) sportHealthData;
                DBOneTimeSport dBOneTimeSport = new DBOneTimeSport();
                dBOneTimeSport.putBoolean("is_dividing", oneTimeSport.getBoolean("is_dividing"));
                dBOneTimeSport.setSsoid(oneTimeSport.getSsoid());
                dBOneTimeSport.setClientDataId(oneTimeSport.getClientDataId());
                dBOneTimeSport.setDeviceUniqueId(oneTimeSport.getDeviceUniqueId());
                dBOneTimeSport.setDeviceType(oneTimeSport.getDeviceType());
                dBOneTimeSport.setStartTimestamp(oneTimeSport.getStartTimestamp());
                dBOneTimeSport.setEndTimestamp(oneTimeSport.getTimestamp());
                dBOneTimeSport.setSportMode(oneTimeSport.getSportMode());
                dBOneTimeSport.setSource(oneTimeSport.getSource());
                dBOneTimeSport.setData(oneTimeSport.getData());
                dBOneTimeSport.setVersion(oneTimeSport.getVersion());
                dBOneTimeSport.setMetaData(oneTimeSport.getMetaData());
                dBOneTimeSport.setSyncStatus(oneTimeSport.getSyncStatus());
                dBOneTimeSport.setTimezone(oneTimeSport.getTimezone());
                dBOneTimeSport.setDisplay(oneTimeSport.getDisplay());
                arrayList.add(dBOneTimeSport);
            }
        }
        wm4.a("FitCourseRecordMerge", "dbList: " + arrayList);
        return c(arrayList);
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBOneTimeSport> list) {
        Iterator<DBOneTimeSport> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DBOneTimeSport next = it.next();
            if (next.getData() != null && next.getData().startsWith("H4sIAAAAAA")) {
                cpn.e().c(list);
            }
            this.a = next.getSsoid();
            long startTimestamp = next.getStartTimestamp();
            long timestamp = next.getTimestamp();
            int sportMode = next.getSportMode();
            wm4.c("FitCourseRecordMerge", "oneTimeSportData is dividing:" + next.getBoolean("is_dividing") + ", startTime:" + next.getStartTimestamp() + ", endTime:" + next.getTimestamp() + ", sportMode:" + next.getSportMode());
            if (next.getBoolean("is_dividing")) {
                wm4.b("FitCourseRecordMerge", "oneTimeSportData part data receive end!");
                cpn.e().b(next);
                break;
            }
            wm4.b("FitCourseRecordMerge", "oneTimeSportData all data receive end!");
            next.setData(cpn.e().h(next));
            List<DBOneTimeSport> listU = this.h.u(this.a, startTimestamp, timestamp, sportMode);
            if (l80.b(listU)) {
                wm4.d("FitCourseRecordMerge", "insert data!");
                if (cgl.t(next.getClientDataId())) {
                    next.setClientDataId(cgl.o());
                }
                if (2 != next.getDisplay()) {
                    next.setDisplay(1);
                }
                try {
                    next.setMetaData(this.l.toJson((SportMetaData) this.l.fromJson(next.getMetaData(), SportMetaData.class)));
                    this.m.l(next);
                    if (TextUtils.isEmpty(next.getDeviceType()) || next.getDeviceType().equals("Phone")) {
                        g(next);
                        h(next);
                    }
                    uck.b(1004).a(Collections.singletonList(next), false);
                } catch (Exception e) {
                    wm4.b("SyncOneTimeSport", "FitCourseRecordMerge.merge" + e.getMessage());
                }
            } else {
                for (DBOneTimeSport dBOneTimeSport : listU) {
                    if (next.getModifiedTime() > dBOneTimeSport.getModifiedTime()) {
                        wm4.d("FitCourseRecordMerge", "set track insert data from cloud setUpdated");
                        if (next.getMetaData().contains("courseName") || !(next.getSportMode() == 9 || next.getSportMode() == 12)) {
                            dBOneTimeSport.setMetaData(next.getMetaData());
                            dBOneTimeSport.setClientDataId(next.getClientDataId());
                            dBOneTimeSport.setModifiedTime(next.getModifiedTime());
                            dBOneTimeSport.setDisplay(Math.max(dBOneTimeSport.getDisplay(), next.getDisplay()));
                            if (dBOneTimeSport.getSyncStatus() == 0 || dBOneTimeSport.getUpdated() == 1) {
                                dBOneTimeSport.setSyncStatus(1);
                                dBOneTimeSport.setUpdated(0);
                            }
                            this.m.r(dBOneTimeSport);
                        } else {
                            wm4.b("SyncOneTimeSport", "set track insert data from cloud setUpdated error no courseName > " + next.getMetaData());
                        }
                    } else if (next.getModifiedTime() <= 0 && !cgl.t(next.getClientDataId())) {
                        wm4.c("FitCourseRecordMerge", "set track save clientDataId insert data from ui setUpdated");
                        dBOneTimeSport.setMetaData(next.getMetaData());
                        dBOneTimeSport.setDisplay(Math.max(dBOneTimeSport.getDisplay(), next.getDisplay()));
                        dBOneTimeSport.setUpdated(1);
                        this.m.r(dBOneTimeSport);
                    }
                }
            }
        }
        return true;
    }

    public final void e(DBOneTimeSport dBOneTimeSport, SportMetaData sportMetaData, String str) {
        DBFitCourse dBFitCourseE = this.f.get(str.hashCode());
        if (dBFitCourseE == null) {
            dBFitCourseE = this.j.e(this.a, str);
            if (dBFitCourseE == null) {
                dBFitCourseE = new DBFitCourse();
            }
            this.f.put(str.hashCode(), dBFitCourseE);
        }
        long modifiedTime = dBOneTimeSport.getModifiedTime();
        int syncStatus = dBFitCourseE.getSyncStatus();
        if (modifiedTime <= 0 || !(dBFitCourseE.getId() == 0 || syncStatus == 1)) {
            if (modifiedTime == 0) {
                dBFitCourseE.setSyncStatus(0);
            }
            if (dBFitCourseE.getSsoid() != null) {
                dBFitCourseE.setFinishNumber(dBFitCourseE.getFinishNumber() + 1);
                dBFitCourseE.setTotalDuration(dBFitCourseE.getTotalDuration() + sportMetaData.getTrainedDuration());
                dBFitCourseE.setTotalCalorie(dBFitCourseE.getTotalCalorie() + sportMetaData.getTrainedCalorie());
                this.j.h(dBFitCourseE);
                return;
            }
            dBFitCourseE.setSsoid(dBOneTimeSport.getSsoid());
            dBFitCourseE.setCourseId(str);
            dBFitCourseE.setCourseName(sportMetaData.getCourseName());
            dBFitCourseE.setLastTrainTime(dBOneTimeSport.getTimestamp());
            dBFitCourseE.setFinishNumber(1);
            dBFitCourseE.setNumber(sportMetaData.getTrainedActNum());
            dBFitCourseE.setTrainType(dBOneTimeSport.getSportMode());
            dBFitCourseE.setDifficultyLevel(sportMetaData.getDifficultyLevel());
            dBFitCourseE.setImageUrlShare(sportMetaData.getImageUrlShare());
            dBFitCourseE.setImageUrlThumb(sportMetaData.getImageUrlThumb());
            dBFitCourseE.setImageUrlRecord(sportMetaData.getImageUrlRecord());
            dBFitCourseE.setTheoryCalorie(sportMetaData.getTheoryCalorie());
            dBFitCourseE.setTotalCalorie(sportMetaData.getTrainedCalorie());
            dBFitCourseE.setTheoryDuration(sportMetaData.getTheoryDuration());
            dBFitCourseE.setTotalDuration(sportMetaData.getTrainedDuration());
            this.j.i(dBFitCourseE);
        }
    }

    public final void f(DBOneTimeSport dBOneTimeSport, SportMetaData sportMetaData, String str) {
        DBThirdPartFitCourse dBThirdPartFitCourseE = this.g.get(str.hashCode());
        if (dBThirdPartFitCourseE == null) {
            dBThirdPartFitCourseE = this.k.e(this.a, str);
            if (dBThirdPartFitCourseE == null) {
                dBThirdPartFitCourseE = new DBThirdPartFitCourse();
            }
            this.g.put(str.hashCode(), dBThirdPartFitCourseE);
        }
        long modifiedTime = dBOneTimeSport.getModifiedTime();
        int syncStatus = dBThirdPartFitCourseE.getSyncStatus();
        if (modifiedTime > 0 && syncStatus == 1) {
            wm4.c("FitCourseRecordMerge", "saveThirdFitCourse modifiedTime: " + modifiedTime + ", syncStatus:" + syncStatus);
            return;
        }
        if (modifiedTime == 0) {
            dBThirdPartFitCourseE.setSyncStatus(0);
        }
        if (!TextUtils.isEmpty(dBThirdPartFitCourseE.getSsoid())) {
            dBThirdPartFitCourseE.setCourseName(sportMetaData.getCourseName());
            dBThirdPartFitCourseE.setFinishNumber(dBThirdPartFitCourseE.getFinishNumber() + 1);
            dBThirdPartFitCourseE.setTotalDuration(dBThirdPartFitCourseE.getTotalDuration() + sportMetaData.getTrainedDuration());
            dBThirdPartFitCourseE.setLastTrainTime(dBOneTimeSport.getTimestamp());
            dBThirdPartFitCourseE.setTotalCalorie(dBThirdPartFitCourseE.getTotalCalorie() + sportMetaData.getTrainedCalorie());
            this.k.a(dBThirdPartFitCourseE);
            return;
        }
        dBThirdPartFitCourseE.setSsoid(dBOneTimeSport.getSsoid());
        dBThirdPartFitCourseE.setCourseId(str);
        dBThirdPartFitCourseE.setCourseSource(sportMetaData.getDataSource());
        dBThirdPartFitCourseE.setCourseName(sportMetaData.getCourseName());
        dBThirdPartFitCourseE.setTotalDuration(sportMetaData.getTrainedDuration());
        dBThirdPartFitCourseE.setTotalCalorie(sportMetaData.getTrainedCalorie());
        dBThirdPartFitCourseE.setLastTrainTime(dBOneTimeSport.getTimestamp());
        dBThirdPartFitCourseE.setFinishNumber(1);
        dBThirdPartFitCourseE.setSportMode(dBOneTimeSport.getSportMode());
        dBThirdPartFitCourseE.setDifficultyLevel(sportMetaData.getDifficultyLevel());
        dBThirdPartFitCourseE.setTheoryCalorie(sportMetaData.getTheoryCalorie());
        dBThirdPartFitCourseE.setTheoryDuration(sportMetaData.getTheoryDuration());
        dBThirdPartFitCourseE.setImageUrlThumb(sportMetaData.getImageUrlThumb());
        this.k.d(dBThirdPartFitCourseE);
    }

    public final void g(DBOneTimeSport dBOneTimeSport) {
        String metaData = dBOneTimeSport.getMetaData();
        SportMetaData sportMetaData = (SportMetaData) nk8.a(metaData, SportMetaData.class);
        if (sportMetaData == null) {
            wm4.c("FitCourseRecordMerge", "statCourse metaData is null");
            return;
        }
        String courseId = sportMetaData.getCourseId();
        if (TextUtils.isEmpty(courseId)) {
            wm4.c("FitCourseRecordMerge", "statCourse metaData: " + metaData);
            return;
        }
        int dataSource = sportMetaData.getDataSource();
        if (dataSource == 3) {
            wm4.c("FitCourseRecordMerge", "statCourse keep健身不需要统计数据");
        } else if (dataSource != 2) {
            e(dBOneTimeSport, sportMetaData, courseId);
        } else if (TextUtils.isEmpty(sportMetaData.getPlanId())) {
            f(dBOneTimeSport, sportMetaData, courseId);
        }
    }

    public final void h(DBOneTimeSport dBOneTimeSport) {
        SportMetaData sportMetaData = (SportMetaData) nk8.a(dBOneTimeSport.getMetaData(), SportMetaData.class);
        if (sportMetaData == null) {
            return;
        }
        String planId = sportMetaData.getPlanId();
        if (sportMetaData.getDataSource() == 3) {
            wm4.c("FitCourseRecordMerge", "keep健身不需要统计数据");
            return;
        }
        if (planId == null) {
            return;
        }
        DBFitPlan dBFitPlanE = this.e.get(planId.hashCode());
        if (dBFitPlanE == null) {
            dBFitPlanE = this.i.e(this.a, planId);
            if (dBFitPlanE == null) {
                dBFitPlanE = new DBFitPlan();
            }
            this.e.put(planId.hashCode(), dBFitPlanE);
        }
        long modifiedTime = dBOneTimeSport.getModifiedTime();
        int totalDuration = dBFitPlanE.getTotalDuration();
        int syncStatus = dBFitPlanE.getSyncStatus();
        if (modifiedTime <= 0 || !(totalDuration == 0 || syncStatus == 1)) {
            dBFitPlanE.setTotalCalorie(dBFitPlanE.getTotalCalorie() + sportMetaData.getTrainedCalorie());
            dBFitPlanE.setTotalDuration(dBFitPlanE.getTotalDuration() + sportMetaData.getTrainedDuration());
            dBFitPlanE.setLastTrainTime(dBOneTimeSport.getTimestamp());
            String finishedCourse = dBFitPlanE.getFinishedCourse();
            String courseId = sportMetaData.getCourseId();
            if (l80.a(finishedCourse) || finishedCourse.equals("")) {
                finishedCourse = courseId;
            } else if (!finishedCourse.contains(courseId)) {
                finishedCourse = finishedCourse + Consistents.CONTACT_DOS + courseId;
            }
            dBFitPlanE.setFinishedCourse(finishedCourse);
            if (modifiedTime == 0) {
                dBFitPlanE.setSyncStatus(0);
            }
            this.i.a(dBFitPlanE);
        }
    }
}
