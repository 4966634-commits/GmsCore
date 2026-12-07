package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengine.model.physiqueevaluation.PhysiqueMeasureAll;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import com.heytap.databaseengineservice.sync.physiqueevaluation.PushPhysiqueEvaluationParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class tme extends e8k<DBPhysiqueMeasureAll, PhysiqueMeasureAll> {
    public final ine d = this.c.p0();
    public final hne e;
    public final ume f;

    public class a extends um4<Object> {
        public final /* synthetic */ List i;

        public a(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("PhysiqueEvaStatStore", "syncPhysiqueEvaluationStatData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("PhysiqueEvaStatStore", "syncPhysiqueEvaluationStatData success!");
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                ((DBPhysiqueMeasureAll) it.next()).setSyncStatus(1);
            }
            AppDatabase.M(tme.this.a).p0().b(this.i);
        }
    }

    public tme() {
        this.b = new vme();
        this.e = (hne) q42.syncCloudEncrypt.T(hne.class);
        this.f = new ume();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        return this.f.b(dataDeleteOption);
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<PhysiqueMeasureAll> list) {
        wm4.c("PhysiqueEvaStatStore", "saveSportHealthData size is " + list.size());
        boolean zA = this.b.a(list);
        o();
        return zA ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<PhysiqueMeasureAll> g(List<DBPhysiqueMeasureAll> list, DataReadOption dataReadOption) {
        wm4.a("PhysiqueEvaStatStore", "read data:" + list);
        return i25.a.z(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBPhysiqueMeasureAll> k(DataReadOption dataReadOption) {
        String ssoid = dataReadOption.getSsoid();
        if (TextUtils.isEmpty(dataReadOption.getDataReadType())) {
            this.f.s(ssoid);
        }
        return this.d.c(ssoid);
    }

    public final void o() {
        List<DBPhysiqueMeasureAll> listH = this.c.p0().h(qm.a.b());
        if (l80.b(listH)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (DBPhysiqueMeasureAll dBPhysiqueMeasureAll : listH) {
            PushPhysiqueEvaluationParams.UserPhysiqueEvaluationListBean userPhysiqueEvaluationListBean = new PushPhysiqueEvaluationParams.UserPhysiqueEvaluationListBean();
            userPhysiqueEvaluationListBean.setSex(dBPhysiqueMeasureAll.getGender());
            userPhysiqueEvaluationListBean.setEvaluationType(0);
            userPhysiqueEvaluationListBean.setScore(dBPhysiqueMeasureAll.getTrainScore());
            userPhysiqueEvaluationListBean.setLastScore(dBPhysiqueMeasureAll.getLastScore());
            userPhysiqueEvaluationListBean.setLevel(dBPhysiqueMeasureAll.getTrainEvaluation());
            userPhysiqueEvaluationListBean.setCompleteCount(dBPhysiqueMeasureAll.getCompleteCount());
            userPhysiqueEvaluationListBean.setAppraisement(String.valueOf(dBPhysiqueMeasureAll.getTrainResult()));
            userPhysiqueEvaluationListBean.setEvaluationResult(String.valueOf(dBPhysiqueMeasureAll.getTrainResult()));
            userPhysiqueEvaluationListBean.setDataCreatedTimestamp(dBPhysiqueMeasureAll.getTrainTime());
            userPhysiqueEvaluationListBean.setExtension(dBPhysiqueMeasureAll.getExtension());
            arrayList.add(userPhysiqueEvaluationListBean);
        }
        p(new PushPhysiqueEvaluationParams(arrayList), listH);
    }

    public final void p(PushPhysiqueEvaluationParams pushPhysiqueEvaluationParams, List<DBPhysiqueMeasureAll> list) {
        this.e.a(pushPhysiqueEvaluationParams).D0(s2m.b()).subscribe(new a(list));
    }
}
