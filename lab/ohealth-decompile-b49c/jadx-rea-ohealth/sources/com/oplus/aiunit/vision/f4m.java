package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.FitCourseSyncBean;
import com.heytap.databaseengineservice.sync.responsebean.FitDataParams;
import com.heytap.databaseengineservice.sync.responsebean.PullFitCourseRspBean;
import com.heytap.databaseengineservice.sync.responsebean.PullFitDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBody;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class f4m extends v8 {
    public final au7 f = this.d.K();

    public class a implements bed<PullSportHealthDataRspBody<PullFitCourseRspBean>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(PullSportHealthDataRspBody<PullFitCourseRspBean> pullSportHealthDataRspBody) {
            wm4.a("SyncFitCourse", "onNext pullSportTrackRspBody: " + pullSportHealthDataRspBody);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncFitCourse", "onComplete enter!");
            f4m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncFitCourse", "onError: " + th.getMessage());
            f4m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncFitCourse", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncFitCourse", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncFitCourse", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            f4m.this.P(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<PullSportHealthDataRspBody<PullFitCourseRspBean>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncFitCourse", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<PullFitCourseRspBean> pullSportHealthDataRspBody) {
            wm4.b("SyncFitCourse", "pullDataByTime success!");
            f4m.this.R(pullSportHealthDataRspBody);
        }
    }

    public static /* synthetic */ PullSportHealthDataRspBody C(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitCourse", "map apply enter!");
        return (PullSportHealthDataRspBody) dBBaseResponse.getBody();
    }

    public static /* synthetic */ boolean D(DBBaseResponse dBBaseResponse) {
        if (dBBaseResponse.getBody() != null && ((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime() != null) {
            return true;
        }
        wm4.c("SyncFitCourse", "version list body is null!");
        return false;
    }

    public static /* synthetic */ udd E(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitCourse", "get versionList: " + ((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime());
        return ocd.X(((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime());
    }

    public static /* synthetic */ boolean F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitCourse", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    private long K() {
        return this.f.c(this.b);
    }

    private List<DBFitCourse> M(long j) {
        List<DBFitCourse> listG = this.f.g(j, 5000, 0, this.b);
        wm4.a("SyncFitCourse", "getUploadData ssoid: " + this.b);
        return listG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(List<DBFitCourse> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        for (DBFitCourse dBFitCourse : list) {
            dBFitCourse.setSyncStatus(1);
            dBFitCourse.setModifiedTime(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.f.b(list);
    }

    private void Q(List<DBFitCourse> list) {
        wm4.a("SyncFitCourse", "pushData start");
        ArrayList arrayList = new ArrayList();
        for (DBFitCourse dBFitCourse : list) {
            if (cgl.z(dBFitCourse.getCourseId()) > 0) {
                FitCourseSyncBean fitCourseSyncBean = new FitCourseSyncBean();
                fitCourseSyncBean.setCourseId(cgl.z(dBFitCourse.getCourseId()));
                fitCourseSyncBean.setCourseName(dBFitCourse.getCourseName());
                fitCourseSyncBean.setFinishNumber(dBFitCourse.getFinishNumber());
                fitCourseSyncBean.setLastTrainTime(dBFitCourse.getLastTrainTime());
                fitCourseSyncBean.setTotalCalorie(dBFitCourse.getTotalCalorie());
                fitCourseSyncBean.setTotalDuration(dBFitCourse.getTotalDuration());
                arrayList.add(fitCourseSyncBean);
            }
        }
        if (arrayList.isEmpty()) {
            wm4.a("SyncFitCourse", "pushData syncBeans is empty");
        } else {
            L().h(new FitDataParams(arrayList)).D0(s2m.b()).subscribe(new b(list));
        }
    }

    public static /* synthetic */ udd y(List list) {
        wm4.c("SyncFitCourse", "flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    public static /* synthetic */ boolean z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncFitCourse", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    @NonNull
    public final DBFitCourse J(PullFitCourseRspBean pullFitCourseRspBean, String str) {
        DBFitCourse dBFitCourse = new DBFitCourse();
        dBFitCourse.setCourseId(str);
        dBFitCourse.setCourseName(pullFitCourseRspBean.getName());
        dBFitCourse.setSsoid(this.b);
        dBFitCourse.setLastTrainTime(pullFitCourseRspBean.getLastTrainTime());
        dBFitCourse.setFinishNumber(pullFitCourseRspBean.getFinishNumber());
        dBFitCourse.setType(pullFitCourseRspBean.getType());
        dBFitCourse.setTotalCalorie(pullFitCourseRspBean.getTotalCalorie());
        dBFitCourse.setTotalDuration(pullFitCourseRspBean.getTotalDuration());
        dBFitCourse.setTheoryDuration(pullFitCourseRspBean.getTrainDuration());
        dBFitCourse.setTheoryCalorie(pullFitCourseRspBean.getCalorie());
        dBFitCourse.setDifficultyLevel(pullFitCourseRspBean.getDifficultyLevel());
        dBFitCourse.setImageUrlRecord(pullFitCourseRspBean.getImageUrlRecord());
        dBFitCourse.setImageUrlShare(pullFitCourseRspBean.getImageUrlShare());
        dBFitCourse.setImageUrlThumb(pullFitCourseRspBean.getImageUrlThumb());
        dBFitCourse.setNumber(pullFitCourseRspBean.getActionNumber());
        dBFitCourse.setJoinTime(pullFitCourseRspBean.getJoinTime());
        dBFitCourse.setModifiedTime(pullFitCourseRspBean.getModifiedTime());
        dBFitCourse.setSyncStatus(1);
        return dBFitCourse;
    }

    public final kv7 L() {
        return (kv7) k3h.b(kv7.class);
    }

    public final /* synthetic */ udd N(PullFitDataVersionParams pullFitDataVersionParams, Long l) throws Throwable {
        wm4.c("SyncFitCourse", "pull data by version start!");
        pullFitDataVersionParams.setModifiedTime(l.longValue());
        return L().a(pullFitDataVersionParams);
    }

    public final /* synthetic */ void O(PullSportHealthDataRspBody pullSportHealthDataRspBody) throws Throwable {
        wm4.c("SyncFitCourse", "saveDownloadData enter!");
        R(pullSportHealthDataRspBody);
    }

    public final void R(PullSportHealthDataRspBody<PullFitCourseRspBean> pullSportHealthDataRspBody) {
        wm4.c("SyncFitCourse", "saveDownloadData enter!");
        if (pullSportHealthDataRspBody == null || l80.b(pullSportHealthDataRspBody.getResultList())) {
            wm4.d("SyncFitCourse", "saveDownloadData data is null or empty!");
            return;
        }
        List<PullFitCourseRspBean> resultList = pullSportHealthDataRspBody.getResultList();
        ju7 ju7Var = new ju7();
        ArrayList arrayList = new ArrayList();
        for (PullFitCourseRspBean pullFitCourseRspBean : resultList) {
            String strValueOf = String.valueOf(pullFitCourseRspBean.getCourseId());
            DBFitCourse dBFitCourseE = this.f.e(this.b, strValueOf);
            if (dBFitCourseE == null || dBFitCourseE.getSyncStatus() == 1) {
                arrayList.add(J(pullFitCourseRspBean, strValueOf));
            }
        }
        ju7Var.d(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncFitCourse", "pullDataByVersion begin!");
        long jK = K();
        final PullFitDataVersionParams pullFitDataVersionParams = new PullFitDataVersionParams();
        pullFitDataVersionParams.setModifiedTime(jK);
        pullFitDataVersionParams.setType(2);
        wm4.a("SyncFitCourse", "reReq = " + pullFitDataVersionParams);
        L().f(pullFitDataVersionParams).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.x3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return f4m.F((DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.y3m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return f4m.D((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.z3m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return f4m.E((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.a4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.N(pullFitDataVersionParams, (Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.b4m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return f4m.z((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.c4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return f4m.y((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.d4m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return f4m.C((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.e4m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.O((PullSportHealthDataRspBody) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        L().a(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new c());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "FIT_COURSE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncFitCourse", "pushData() enter!");
        long j = 0;
        do {
            List<DBFitCourse> listM = M(j);
            if (l80.b(listM)) {
                wm4.c("SyncFitCourse", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listM, 50).iterator();
                while (it.hasNext()) {
                    Q((List) it.next());
                }
                int size = listM.size();
                long id = listM.get(size - 1).getId();
                wm4.c("SyncFitCourse", "pushData startId:" + id);
                i = size;
                j = id;
            }
        } while (i >= 5000);
    }
}
