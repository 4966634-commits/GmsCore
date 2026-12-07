package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import java.util.List;

/* loaded from: classes8.dex */
public class ean extends j8<DBThirdPartFitCourse> {
    public final v9n e;

    public ean() {
        super(DBThirdPartFitCourse.class);
        this.e = this.c.Y0();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBThirdPartFitCourse> list) {
        wm4.c("ThirdPartFitCourseMerge", "insertData");
        for (DBThirdPartFitCourse dBThirdPartFitCourse : list) {
            this.a = dBThirdPartFitCourse.getSsoid();
            DBThirdPartFitCourse dBThirdPartFitCourseE = this.e.e(this.a, dBThirdPartFitCourse.getCourseId());
            if (dBThirdPartFitCourseE != null) {
                if (dBThirdPartFitCourse.getModifiedTime() > dBThirdPartFitCourseE.getModifiedTime()) {
                    dBThirdPartFitCourseE.setLastTrainTime(Math.max(dBThirdPartFitCourse.getLastTrainTime(), dBThirdPartFitCourseE.getLastTrainTime()));
                    dBThirdPartFitCourseE.setTotalDuration(Math.max(dBThirdPartFitCourse.getTotalDuration(), dBThirdPartFitCourseE.getTotalDuration()));
                    dBThirdPartFitCourseE.setTotalCalorie(Math.max(dBThirdPartFitCourse.getTotalCalorie(), dBThirdPartFitCourseE.getTotalCalorie()));
                    dBThirdPartFitCourseE.setFinishNumber(Math.max(dBThirdPartFitCourse.getFinishNumber(), dBThirdPartFitCourseE.getFinishNumber()));
                    dBThirdPartFitCourseE.setModifiedTime(dBThirdPartFitCourse.getModifiedTime());
                } else if (dBThirdPartFitCourse.getModifiedTime() == 0) {
                    dBThirdPartFitCourseE.setCourseDetail(dBThirdPartFitCourse.getCourseDetail());
                }
                this.e.a(dBThirdPartFitCourseE);
            } else {
                this.e.d(dBThirdPartFitCourse);
            }
        }
        return true;
    }
}
