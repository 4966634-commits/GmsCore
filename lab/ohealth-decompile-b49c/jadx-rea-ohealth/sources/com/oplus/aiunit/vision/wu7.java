package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import java.util.List;

/* loaded from: classes8.dex */
public class wu7 extends j8<DBFitPlan> {
    public final nu7 e;

    public wu7() {
        super(DBFitPlan.class);
        this.e = this.c.L();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(List<DBFitPlan> list) {
        for (DBFitPlan dBFitPlan : list) {
            this.a = dBFitPlan.getSsoid();
            DBFitPlan dBFitPlanE = this.e.e(this.a, dBFitPlan.getPlanId());
            if (dBFitPlanE == null) {
                this.e.d(dBFitPlan);
            } else {
                dBFitPlan.setId(dBFitPlanE.getId());
                if (dBFitPlan.getPlanDetail() != null) {
                    dBFitPlan.setLastTrainTime(dBFitPlanE.getLastTrainTime());
                    dBFitPlan.setFinishedCourse(dBFitPlanE.getFinishedCourse());
                    dBFitPlan.setTotalDuration(dBFitPlanE.getTotalDuration());
                    dBFitPlan.setTotalCalorie(dBFitPlanE.getTotalCalorie());
                    dBFitPlan.setModifiedTime(dBFitPlanE.getModifiedTime());
                    dBFitPlan.setJoinTime(dBFitPlanE.getJoinTime());
                }
                this.e.a(dBFitPlan);
            }
        }
        return true;
    }
}
