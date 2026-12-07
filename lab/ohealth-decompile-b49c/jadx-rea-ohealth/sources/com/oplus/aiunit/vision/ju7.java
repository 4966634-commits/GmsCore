package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import java.util.List;

/* loaded from: classes8.dex */
public class ju7 extends j8<DBFitCourse> {
    public final au7 e;

    public ju7() {
        super(DBFitCourse.class);
        this.e = this.c.K();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBFitCourse> list) {
        for (DBFitCourse dBFitCourse : list) {
            this.a = dBFitCourse.getSsoid();
            DBFitCourse dBFitCourseE = this.e.e(this.a, dBFitCourse.getCourseId());
            if (dBFitCourseE == null) {
                this.e.i(dBFitCourse);
            } else {
                if (dBFitCourse.getModifiedTime() == 0) {
                    dBFitCourse.setId(dBFitCourseE.getId());
                    dBFitCourse.setLastTrainTime(dBFitCourseE.getLastTrainTime());
                    dBFitCourse.setTotalDuration(dBFitCourseE.getTotalDuration());
                    dBFitCourse.setTotalCalorie(dBFitCourseE.getTotalCalorie());
                    dBFitCourse.setModifiedTime(dBFitCourseE.getModifiedTime());
                }
                this.e.h(dBFitCourse);
            }
        }
        return true;
    }
}
