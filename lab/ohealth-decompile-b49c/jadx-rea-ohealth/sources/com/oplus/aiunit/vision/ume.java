package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.heytap.databaseengine.model.physiqueevaluation.PhysiqueMeasureDetail;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureAll;
import com.heytap.databaseengineservice.db.table.physique.DBPhysiqueMeasureDetail;
import com.heytap.databaseengineservice.sync.physiqueevaluation.PushPhysiqueEvaluationParams;
import com.heytap.databaseengineservice.sync.physiqueevaluation.QueryPhysiqueEvaluationRsp;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class ume extends e8k<DBPhysiqueMeasureDetail, PhysiqueMeasureDetail> {
    public final wme d = this.c.o0();
    public final ine e = this.c.p0();
    public final hne f;
    public final vme g;

    public class a extends um4<Object> {
        public final /* synthetic */ String i;
        public final /* synthetic */ boolean[] j;

        public a(String str, boolean[] zArr) {
            this.i = str;
            this.j = zArr;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("PhysiqueEvaStore", "deletePhysiqueEvaluation onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("PhysiqueEvaStore", "deletePhysiqueEvaluation success!");
            this.j[0] = (ume.this.d.delete(this.i) > 0) && (ume.this.e.delete(this.i) > 0);
        }
    }

    public class b extends um4<Object> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("PhysiqueEvaStore", "syncPhysiqueEvaluationData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        public void d(Object obj) {
            wm4.c("PhysiqueEvaStore", "syncPhysiqueEvaluationData success!");
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                ((DBPhysiqueMeasureDetail) it.next()).setSyncStatus(1);
            }
            ume.this.c.o0().b(this.i);
        }
    }

    public class c extends um4<QueryPhysiqueEvaluationRsp> {
        public final /* synthetic */ String i;

        public c(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("PhysiqueEvaStore", "queryPhysiqueEvaluation onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(QueryPhysiqueEvaluationRsp queryPhysiqueEvaluationRsp) {
            wm4.c("PhysiqueEvaStore", "queryPhysiqueEvaluation success!");
            if (queryPhysiqueEvaluationRsp != null) {
                wm4.a("PhysiqueEvaStore", "queryPhysiqueEvaluation success! result: " + queryPhysiqueEvaluationRsp);
                QueryPhysiqueEvaluationRsp.UserPhysiqueEvaluationBean userPhysiqueEvaluation = queryPhysiqueEvaluationRsp.getUserPhysiqueEvaluation();
                if (userPhysiqueEvaluation != null) {
                    ArrayList arrayList = new ArrayList();
                    DBPhysiqueMeasureAll dBPhysiqueMeasureAll = new DBPhysiqueMeasureAll();
                    dBPhysiqueMeasureAll.setSsoid(this.i);
                    dBPhysiqueMeasureAll.setGender(userPhysiqueEvaluation.getSex());
                    dBPhysiqueMeasureAll.setAgeRange(userPhysiqueEvaluation.getAgeRange());
                    dBPhysiqueMeasureAll.setTrainScore(userPhysiqueEvaluation.getScore());
                    dBPhysiqueMeasureAll.setLastScore(userPhysiqueEvaluation.getLastScore());
                    dBPhysiqueMeasureAll.setTrainEvaluation(userPhysiqueEvaluation.getLevel());
                    dBPhysiqueMeasureAll.setCompleteCount(userPhysiqueEvaluation.getCompleteCount());
                    dBPhysiqueMeasureAll.setTrainResult(cgl.y(userPhysiqueEvaluation.getAppraisement()));
                    dBPhysiqueMeasureAll.setTrainConclusion(userPhysiqueEvaluation.getAppraisement());
                    dBPhysiqueMeasureAll.setTrainRank(userPhysiqueEvaluation.getRanking());
                    dBPhysiqueMeasureAll.setSyncStatus(1);
                    dBPhysiqueMeasureAll.setTrainTime(userPhysiqueEvaluation.getModifiedTimestamp());
                    arrayList.add(dBPhysiqueMeasureAll);
                    ume.this.g.a(arrayList);
                }
                List<QueryPhysiqueEvaluationRsp.UserPhysiqueEvaluationDetailListBean> userPhysiqueEvaluationDetailList = queryPhysiqueEvaluationRsp.getUserPhysiqueEvaluationDetailList();
                if (l80.b(userPhysiqueEvaluationDetailList)) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (QueryPhysiqueEvaluationRsp.UserPhysiqueEvaluationDetailListBean userPhysiqueEvaluationDetailListBean : userPhysiqueEvaluationDetailList) {
                    DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail = new DBPhysiqueMeasureDetail();
                    dBPhysiqueMeasureDetail.setSsoid(this.i);
                    dBPhysiqueMeasureDetail.setSyncStatus(1);
                    dBPhysiqueMeasureDetail.setTrainParentId(userPhysiqueEvaluationDetailListBean.getEvaluationType());
                    dBPhysiqueMeasureDetail.setTrainRank(userPhysiqueEvaluationDetailListBean.getRanking());
                    dBPhysiqueMeasureDetail.setTrainScore(userPhysiqueEvaluationDetailListBean.getScore());
                    dBPhysiqueMeasureDetail.setLastScore(userPhysiqueEvaluationDetailListBean.getLastScore());
                    dBPhysiqueMeasureDetail.setTrainEvaluation(userPhysiqueEvaluationDetailListBean.getLevel());
                    dBPhysiqueMeasureDetail.setTrainResult(cgl.y(userPhysiqueEvaluationDetailListBean.getEvaluationResult()));
                    dBPhysiqueMeasureDetail.setTrainTime(userPhysiqueEvaluationDetailListBean.getModifiedTimestamp());
                    dBPhysiqueMeasureDetail.setGender(userPhysiqueEvaluationDetailListBean.getSex());
                    dBPhysiqueMeasureDetail.setAgeRange(userPhysiqueEvaluationDetailListBean.getAgeRange());
                    dBPhysiqueMeasureDetail.setEvaluationName(userPhysiqueEvaluationDetailListBean.getEvaluationName());
                    dBPhysiqueMeasureDetail.setExtension(userPhysiqueEvaluationDetailListBean.getExtension());
                    arrayList2.add(dBPhysiqueMeasureDetail);
                }
                ume.this.b.a(arrayList2);
            }
        }
    }

    public ume() {
        this.b = new gne();
        this.g = new vme();
        this.f = (hne) q42.syncCloudEncrypt.T(hne.class);
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(DataDeleteOption dataDeleteOption) {
        boolean[] zArr = {false};
        this.f.b().subscribe(new a(dataDeleteOption.getSsoid(), zArr));
        return zArr[0] ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(List<PhysiqueMeasureDetail> list) {
        wm4.c("PhysiqueEvaStore", "saveSportHealthData size is " + list.size());
        boolean zA = this.b.a(list);
        t();
        return zA ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<PhysiqueMeasureDetail> g(List<DBPhysiqueMeasureDetail> list, DataReadOption dataReadOption) {
        wm4.a("PhysiqueEvaStore", "read data:" + list);
        return i25.a.y(list);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public List<DBPhysiqueMeasureDetail> k(DataReadOption dataReadOption) {
        long startTime = dataReadOption.getStartTime();
        long endTime = dataReadOption.getEndTime();
        int readHealthDataType = dataReadOption.getReadHealthDataType();
        int dataTable = dataReadOption.getDataTable();
        String ssoid = dataReadOption.getSsoid();
        int count = dataReadOption.getCount();
        String dataReadType = dataReadOption.getDataReadType();
        wm4.c("PhysiqueEvaStore", "readSportHealthData: type is " + dataTable + ", count:" + count + ", read type:" + dataReadType + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("PhysiqueEvaStore", sb.toString());
        if (!TextUtils.isEmpty(dataReadType)) {
            return this.d.e(ssoid);
        }
        s(ssoid);
        return count > 0 ? this.d.d(ssoid, readHealthDataType) : new gne().e(ssoid);
    }

    public synchronized void s(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("queryType", (Number) 0);
        wm4.a("PhysiqueEvaStore", "readPhysiqueEvaluationStat para: " + jsonObject);
        this.f.c(jsonObject).subscribe(new c(str));
    }

    public final void t() {
        List<DBPhysiqueMeasureDetail> listH = this.c.o0().h(qm.a.b());
        if (l80.b(listH)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (DBPhysiqueMeasureDetail dBPhysiqueMeasureDetail : listH) {
            PushPhysiqueEvaluationParams.UserPhysiqueEvaluationListBean userPhysiqueEvaluationListBean = new PushPhysiqueEvaluationParams.UserPhysiqueEvaluationListBean();
            userPhysiqueEvaluationListBean.setSex(dBPhysiqueMeasureDetail.getGender());
            userPhysiqueEvaluationListBean.setEvaluationType(dBPhysiqueMeasureDetail.getTrainParentId());
            userPhysiqueEvaluationListBean.setScore(dBPhysiqueMeasureDetail.getTrainScore());
            userPhysiqueEvaluationListBean.setLastScore(dBPhysiqueMeasureDetail.getLastScore());
            userPhysiqueEvaluationListBean.setLevel(dBPhysiqueMeasureDetail.getTrainEvaluation());
            userPhysiqueEvaluationListBean.setAppraisement(String.valueOf(dBPhysiqueMeasureDetail.getTrainResult()));
            userPhysiqueEvaluationListBean.setEvaluationResult(String.valueOf(dBPhysiqueMeasureDetail.getTrainResult()));
            userPhysiqueEvaluationListBean.setDataCreatedTimestamp(dBPhysiqueMeasureDetail.getTrainTime());
            userPhysiqueEvaluationListBean.setExtension(dBPhysiqueMeasureDetail.getExtension());
            arrayList.add(userPhysiqueEvaluationListBean);
        }
        u(new PushPhysiqueEvaluationParams(arrayList), listH);
    }

    public final void u(PushPhysiqueEvaluationParams pushPhysiqueEvaluationParams, List<DBPhysiqueMeasureDetail> list) {
        this.f.a(pushPhysiqueEvaluationParams).D0(s2m.b()).subscribe(new b(list));
    }
}
