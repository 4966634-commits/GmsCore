package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.FitCourseSyncBean;
import com.heytap.databaseengineservice.sync.responsebean.FitDataParams;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PullThirdPartFitCourseRspBean;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBody;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class ygm extends v8 {
    public final v9n f = this.d.Y0();

    public class a implements bed<PullSportHealthDataRspBody<PullThirdPartFitCourseRspBean>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(PullSportHealthDataRspBody<PullThirdPartFitCourseRspBean> pullSportHealthDataRspBody) {
            wm4.a("SyncThirdPartFitCourse", "onNext pullSportTrackRspBody: " + pullSportHealthDataRspBody);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncThirdPartFitCourse", "onComplete enter!");
            ygm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncThirdPartFitCourse", "onError: " + th.getMessage());
            ygm.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncThirdPartFitCourse", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncThirdPartFitCourse", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncThirdPartFitCourse", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            ygm.this.O(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<PullSportHealthDataRspBody<PullThirdPartFitCourseRspBean>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncThirdPartFitCourse", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PullSportHealthDataRspBody<PullThirdPartFitCourseRspBean> pullSportHealthDataRspBody) {
            wm4.b("SyncThirdPartFitCourse", "pullDataByTime success!");
            ygm.this.Q(pullSportHealthDataRspBody);
        }
    }

    public static /* synthetic */ udd B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncThirdPartFitCourse", "get versionList: " + ((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime());
        return ocd.X(((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime());
    }

    public static /* synthetic */ boolean C(DBBaseResponse dBBaseResponse) {
        if (dBBaseResponse.getBody() != null && ((VersionListRspBody) dBBaseResponse.getBody()).getModifiedTime() != null) {
            return true;
        }
        wm4.c("SyncThirdPartFitCourse", "version list body is null!");
        return false;
    }

    public static /* synthetic */ boolean D(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncThirdPartFitCourse", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    public static /* synthetic */ boolean E(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncThirdPartFitCourse", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0;
    }

    public static /* synthetic */ PullSportHealthDataRspBody F(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncThirdPartFitCourse", "map apply enter!");
        return (PullSportHealthDataRspBody) dBBaseResponse.getBody();
    }

    private long J() {
        return this.f.c(this.b);
    }

    private kv7 K() {
        return (kv7) k3h.b(kv7.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(PullSportHealthDataRspBody pullSportHealthDataRspBody) throws Throwable {
        wm4.c("SyncThirdPartFitCourse", "saveDownloadData enter!");
        Q(pullSportHealthDataRspBody);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(List<FitCourseSyncBean> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ArrayList arrayList = new ArrayList();
        Iterator<FitCourseSyncBean> it = list.iterator();
        while (it.hasNext()) {
            DBThirdPartFitCourse dBThirdPartFitCourseE = this.f.e(this.b, String.valueOf(it.next().getCourseCode()));
            dBThirdPartFitCourseE.setSyncStatus(1);
            dBThirdPartFitCourseE.setModifiedTime(pushSportHealthDataRspBody.getModifiedTime());
            arrayList.add(dBThirdPartFitCourseE);
        }
        this.f.b(arrayList);
    }

    private void P(List<FitCourseSyncBean> list) {
        wm4.a("SyncThirdPartFitCourse", "pushData start");
        K().e(new FitDataParams(list)).D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(PullSportHealthDataRspBody<PullThirdPartFitCourseRspBean> pullSportHealthDataRspBody) {
        wm4.c("SyncThirdPartFitCourse", "saveDownloadData enter!");
        if (pullSportHealthDataRspBody == null || l80.b(pullSportHealthDataRspBody.getResultList())) {
            wm4.d("SyncThirdPartFitCourse", "saveDownloadData data is null or empty!");
            return;
        }
        List<PullThirdPartFitCourseRspBean> resultList = pullSportHealthDataRspBody.getResultList();
        ean eanVar = new ean();
        for (PullThirdPartFitCourseRspBean pullThirdPartFitCourseRspBean : resultList) {
            String strValueOf = String.valueOf(pullThirdPartFitCourseRspBean.getCourseCode());
            DBThirdPartFitCourse dBThirdPartFitCourseE = this.f.e(this.b, strValueOf);
            if (dBThirdPartFitCourseE == null || dBThirdPartFitCourseE.getSyncStatus() == 1) {
                DBThirdPartFitCourse dBThirdPartFitCourse = new DBThirdPartFitCourse();
                dBThirdPartFitCourse.setSsoid(this.b);
                dBThirdPartFitCourse.setCourseId(strValueOf);
                dBThirdPartFitCourse.setCourseSource(pullThirdPartFitCourseRspBean.getCourseSource());
                dBThirdPartFitCourse.setCourseName(pullThirdPartFitCourseRspBean.getCourseName());
                dBThirdPartFitCourse.setTotalDuration(pullThirdPartFitCourseRspBean.getTotalDuration());
                dBThirdPartFitCourse.setTotalCalorie(pullThirdPartFitCourseRspBean.getTotalCalorie());
                dBThirdPartFitCourse.setDeleted(pullThirdPartFitCourseRspBean.getDeleted());
                dBThirdPartFitCourse.setDeletedTimestamp(pullThirdPartFitCourseRspBean.getDeletedTime());
                dBThirdPartFitCourse.setLastTrainTime(pullThirdPartFitCourseRspBean.getLastTrainTime());
                dBThirdPartFitCourse.setFinishNumber(pullThirdPartFitCourseRspBean.getFinishNumber());
                dBThirdPartFitCourse.setSportMode(pullThirdPartFitCourseRspBean.getTrainType());
                dBThirdPartFitCourse.setDifficultyLevel(pullThirdPartFitCourseRspBean.getDifficultyLevel());
                dBThirdPartFitCourse.setTheoryCalorie(pullThirdPartFitCourseRspBean.getCalorie());
                dBThirdPartFitCourse.setTheoryDuration(pullThirdPartFitCourseRspBean.getTrainDuration());
                dBThirdPartFitCourse.setImageUrlThumb(pullThirdPartFitCourseRspBean.getImageUrl());
                dBThirdPartFitCourse.setExtension(pullThirdPartFitCourseRspBean.getExtension());
                dBThirdPartFitCourse.setJoinTime(pullThirdPartFitCourseRspBean.getJoinTime());
                dBThirdPartFitCourse.setModifiedTime(pullThirdPartFitCourseRspBean.getModifiedTime());
                dBThirdPartFitCourse.setSyncStatus(1);
                eanVar.a(Collections.singletonList(dBThirdPartFitCourse));
            }
        }
    }

    public static /* synthetic */ udd z(List list) {
        wm4.c("SyncThirdPartFitCourse", "flatMapObservable ObservableSource enter! ");
        return ocd.X(list);
    }

    public final List<FitCourseSyncBean> L() {
        List<DBThirdPartFitCourse> listH = this.f.h(this.b);
        wm4.a("SyncThirdPartFitCourse", "getUploadData ssoid: " + this.b);
        ArrayList arrayList = new ArrayList();
        for (DBThirdPartFitCourse dBThirdPartFitCourse : listH) {
            if (!TextUtils.isEmpty(dBThirdPartFitCourse.getCourseName())) {
                FitCourseSyncBean fitCourseSyncBean = new FitCourseSyncBean();
                fitCourseSyncBean.setLastTrainTime(dBThirdPartFitCourse.getLastTrainTime());
                fitCourseSyncBean.setTotalCalorie(dBThirdPartFitCourse.getTotalCalorie());
                fitCourseSyncBean.setTotalDuration(dBThirdPartFitCourse.getTotalDuration());
                fitCourseSyncBean.setFinishNumber(dBThirdPartFitCourse.getFinishNumber());
                fitCourseSyncBean.setCourseName(dBThirdPartFitCourse.getCourseName());
                fitCourseSyncBean.setCourseCode(dBThirdPartFitCourse.getCourseId());
                fitCourseSyncBean.setCourseSource(dBThirdPartFitCourse.getCourseSource());
                fitCourseSyncBean.setExtension(dBThirdPartFitCourse.getExtension());
                arrayList.add(fitCourseSyncBean);
            }
        }
        return arrayList;
    }

    public final /* synthetic */ udd M(JsonObject jsonObject, Long l) throws Throwable {
        wm4.c("SyncThirdPartFitCourse", "pull data by version start!");
        jsonObject.addProperty("modifiedTime", l);
        return K().i(jsonObject);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncThirdPartFitCourse", "pullDataByVersion begin!");
        long J = J();
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("modifiedTime", Long.valueOf(J));
        wm4.a("SyncThirdPartFitCourse", "reReq = " + jsonObject);
        K().b(jsonObject).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.qgm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ygm.E((DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.rgm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ygm.C((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.sgm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ygm.B((DBBaseResponse) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.tgm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.M(jsonObject, (Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ugm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ygm.D((DBBaseResponse) obj);
            }
        }).R0().p(new g98() { // from class: com.oplus.aiunit.vision.vgm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ygm.z((List) obj);
            }
        }).e0(new g98() { // from class: com.oplus.aiunit.vision.wgm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ygm.F((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.xgm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.N((PullSportHealthDataRspBody) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        K().i(new PullSportHealthDataTimeParams(j, j2)).D0(s2m.b()).subscribe(new c());
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "THIRD_PART_FIT_COURSE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        wm4.c("SyncThirdPartFitCourse", "pushData() enter!");
        List<FitCourseSyncBean> listL = L();
        if (l80.b(listL)) {
            wm4.c("SyncThirdPartFitCourse", "have not stat data to upload");
            return;
        }
        Iterator it = v(listL, 50).iterator();
        while (it.hasNext()) {
            P((List) it.next());
        }
    }
}
