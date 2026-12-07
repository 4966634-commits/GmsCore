package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.FitDataParams;
import com.heytap.databaseengineservice.sync.responsebean.FitPlanSyncBean;
import com.heytap.databaseengineservice.sync.responsebean.PullFitDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullFitPlanRspBean;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBody;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public class o4m extends v8 {
    public final nu7 f = this.d.L();

    public class a implements bed<PullSportHealthDataRspBody<PullFitPlanRspBean>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(PullSportHealthDataRspBody<PullFitPlanRspBean> pullSportHealthDataRspBody) {
            wm4.c("SyncFitPlan", "onNext pullSportTrackRspBody: " + pullSportHealthDataRspBody);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncFitPlan", "onComplete enter!");
            o4m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncFitPlan", "onError: " + th.getMessage());
            o4m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncFitPlan", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncFitPlan", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncFitPlan", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            o4m.this.P(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<PullSportHealthDataRspBody<PullFitPlanRspBean>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncFitPlan", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<PullFitPlanRspBean> pullSportHealthDataRspBody) {
            wm4.b("SyncFitPlan", "pullDataByTime success!");
            o4m.this.R(pullSportHealthDataRspBody);
        }
    }

    public static /* synthetic */ udd A(List list) {
        wm4.c("SyncFitPlan", "flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    public static /* synthetic */ boolean C(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitPlan", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    public static /* synthetic */ PullSportHealthDataRspBody D(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitPlan", "map apply enter!");
        return (PullSportHealthDataRspBody) dBBaseResponse.getBody();
    }

    public static /* synthetic */ boolean F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitPlan", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    private long J() {
        return this.f.c(this.b);
    }

    private kv7 K() {
        return (kv7) k3h.b(kv7.class);
    }

    private List<DBFitPlan> L(long j) {
        List<DBFitPlan> listG = this.f.g(j, 5000, 0, this.b);
        wm4.a("SyncFitPlan", "getUploadData ssoid: " + this.b);
        return listG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd M(PullFitDataVersionParams pullFitDataVersionParams, Long l) throws Throwable {
        wm4.c("SyncFitPlan", "pull data by version start!");
        pullFitDataVersionParams.setModifiedTime(l.longValue());
        return K().c(pullFitDataVersionParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(PullSportHealthDataRspBody pullSportHealthDataRspBody) throws Throwable {
        wm4.c("SyncFitPlan", "saveDownloadData enter!");
        R(pullSportHealthDataRspBody);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(List<DBFitPlan> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        for (DBFitPlan dBFitPlan : list) {
            dBFitPlan.setSyncStatus(1);
            dBFitPlan.setModifiedTime(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.f.b(list);
    }

    private void Q(List<DBFitPlan> list) {
        wm4.a("SyncFitPlan", "pushData start");
        ArrayList arrayList = new ArrayList();
        for (DBFitPlan dBFitPlan : list) {
            FitPlanSyncBean fitPlanSyncBean = new FitPlanSyncBean();
            fitPlanSyncBean.setPlanId(Long.parseLong(dBFitPlan.getPlanId()));
            fitPlanSyncBean.setPlanName(dBFitPlan.getPlanName());
            fitPlanSyncBean.setFinishedCourseIdsInPlan(dBFitPlan.getFinishedCourse());
            fitPlanSyncBean.setLastTrainTime(dBFitPlan.getLastTrainTime());
            fitPlanSyncBean.setTotalCalorie(dBFitPlan.getTotalCalorie());
            fitPlanSyncBean.setTotalDuration(dBFitPlan.getTotalDuration());
            arrayList.add(fitPlanSyncBean);
        }
        K().g(new FitDataParams(arrayList)).D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(PullSportHealthDataRspBody<PullFitPlanRspBean> pullSportHealthDataRspBody) {
        wm4.c("SyncFitPlan", "saveDownloadData enter!");
        if (pullSportHealthDataRspBody == null || l80.b(pullSportHealthDataRspBody.getResultList())) {
            wm4.d("SyncFitPlan", "saveDownloadData data is null or empty!");
            return;
        }
        List<PullFitPlanRspBean> resultList = pullSportHealthDataRspBody.getResultList();
        wu7 wu7Var = new wu7();
        ArrayList arrayList = new ArrayList();
        for (PullFitPlanRspBean pullFitPlanRspBean : resultList) {
            String strValueOf = String.valueOf(pullFitPlanRspBean.getPlanId());
            DBFitPlan dBFitPlanE = this.f.e(this.b, strValueOf);
            if (dBFitPlanE == null || dBFitPlanE.getSyncStatus() == 1) {
                DBFitPlan dBFitPlan = new DBFitPlan();
                dBFitPlan.setPlanId(strValueOf);
                if (dBFitPlanE != null) {
                    dBFitPlan.setFinishedCourse(dBFitPlanE.getFinishedCourse());
                    O(pullFitPlanRspBean, dBFitPlan);
                } else {
                    dBFitPlan.setFinishedCourse(pullFitPlanRspBean.getFinishedCourseIdsInPlan());
                }
                dBFitPlan.setDifficultyLevel(pullFitPlanRspBean.getDifficultyLevel());
                dBFitPlan.setTotalDuration(pullFitPlanRspBean.getTotalDuration());
                dBFitPlan.setTotalCalorie(pullFitPlanRspBean.getTotalCalorie());
                dBFitPlan.setImageUrlDetail(pullFitPlanRspBean.getImageUrlDetail());
                dBFitPlan.setImageUrlJoined(pullFitPlanRspBean.getImageUrlJoined());
                dBFitPlan.setImageUrlList(pullFitPlanRspBean.getImageUrl());
                dBFitPlan.setLastTrainTime(pullFitPlanRspBean.getLastTrainTime());
                dBFitPlan.setJoinTime(pullFitPlanRspBean.getJoinTime());
                dBFitPlan.setModifiedTime(pullFitPlanRspBean.getModifiedTime());
                dBFitPlan.setSsoid(this.b);
                dBFitPlan.setPlanName(pullFitPlanRspBean.getName());
                dBFitPlan.setTheoryCalorie(pullFitPlanRspBean.getCalorie());
                dBFitPlan.setTheoryDuration(pullFitPlanRspBean.getTrainDuration());
                dBFitPlan.setNumber(pullFitPlanRspBean.getCourseNumber());
                dBFitPlan.setTrainType(pullFitPlanRspBean.getTrainType());
                dBFitPlan.setSyncStatus(1);
                arrayList.add(dBFitPlan);
            } else {
                O(pullFitPlanRspBean, dBFitPlanE);
                this.f.a(dBFitPlanE);
            }
        }
        wu7Var.d(arrayList);
    }

    public static /* synthetic */ boolean y(DBBaseResponse dBBaseResponse) {
        if (dBBaseResponse.getBody() != null && ((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime() != null) {
            return true;
        }
        wm4.c("SyncFitPlan", "version list body is null!");
        return false;
    }

    public static /* synthetic */ udd z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitPlan", "get versionList: " + ((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime());
        return ocd.X(((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime());
    }

    public final void O(PullFitPlanRspBean pullFitPlanRspBean, DBFitPlan dBFitPlan) {
        String finishedCourse = dBFitPlan.getFinishedCourse();
        String finishedCourseIdsInPlan = pullFitPlanRspBean.getFinishedCourseIdsInPlan();
        if (Objects.equals(finishedCourse, finishedCourseIdsInPlan)) {
            return;
        }
        wm4.c("SyncFitPlan", "merge fitplan finishedCourseIdsInPlan diff >> cloud:" + finishedCourseIdsInPlan + "  >> local:" + finishedCourse);
        StringBuilder sb = new StringBuilder(Objects.toString(finishedCourse, ""));
        if (!TextUtils.isEmpty(finishedCourseIdsInPlan)) {
            for (String str : finishedCourseIdsInPlan.split(Consistents.CONTACT_DOS)) {
                if (!sb.toString().contains(str)) {
                    if (!sb.toString().trim().isEmpty()) {
                        sb.append(Consistents.CONTACT_DOS);
                    }
                    sb.append(str);
                }
            }
        }
        dBFitPlan.setFinishedCourse(sb.toString());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncFitPlan", "pullDataByVersion begin!");
        long J = J();
        final PullFitDataVersionParams pullFitDataVersionParams = new PullFitDataVersionParams();
        pullFitDataVersionParams.setModifiedTime(J);
        pullFitDataVersionParams.setType(1);
        wm4.a("SyncFitPlan", "resReq = " + pullFitDataVersionParams);
        K().d(pullFitDataVersionParams).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.g4m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return o4m.F((DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.h4m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return o4m.y((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.i4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return o4m.z((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.j4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.M(pullFitDataVersionParams, (Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.k4m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return o4m.C((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.l4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return o4m.A((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.m4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return o4m.D((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.n4m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.N((PullSportHealthDataRspBody) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        K().c(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new c());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "FIT_PLAN";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncFitPlan", "pushData() enter!");
        long j = 0;
        do {
            List<DBFitPlan> listL = L(j);
            if (l80.b(listL)) {
                wm4.c("SyncFitPlan", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listL, 50).iterator();
                while (it.hasNext()) {
                    Q((List) it.next());
                }
                int size = listL.size();
                long id = listL.get(size - 1).getId();
                wm4.c("SyncFitPlan", "pushData startId:" + id);
                i = size;
                j = id;
            }
        } while (i >= 5000);
    }
}
