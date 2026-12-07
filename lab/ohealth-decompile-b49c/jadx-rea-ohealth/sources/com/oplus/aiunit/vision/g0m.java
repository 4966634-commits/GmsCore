package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.AssessmentRecordPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class g0m extends v8 {
    public static CopyOnWriteArrayList<Long> g;
    public final yn0 f = this.d.k();

    public class a implements bed<DBBaseResponse<List<AssessmentRecordPOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<AssessmentRecordPOJO>> dBBaseResponse) {
            wm4.a("SyncAssessmentRecord", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncAssessmentRecord", "onComplete enter!");
            g0m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncAssessmentRecord", "onError: " + th.getMessage());
            g0m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncAssessmentRecord", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncAssessmentRecord", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncAssessmentRecord", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            g0m.this.R(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<AssessmentRecordPOJO>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncAssessmentRecord", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<AssessmentRecordPOJO> list) {
            wm4.c("SyncAssessmentRecord", "pullDataByTime success!");
            g0m.this.T(list);
            g0m.this.c.a(this.i, this.j);
        }
    }

    public g0m() {
        g = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean C(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncAssessmentRecord", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ udd F(List list) {
        wm4.c("SyncAssessmentRecord", "old unSync versionList: " + g.toString());
        return ocd.X(g);
    }

    public static /* synthetic */ boolean G(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncAssessmentRecord", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    public static /* synthetic */ boolean y(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncAssessmentRecord", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean z(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public final long L() {
        return this.f.c(this.b);
    }

    public final no0 M() {
        return (no0) k3h.b(no0.class);
    }

    public final List<DBAssessmentRecord> N(long j) {
        List<DBAssessmentRecord> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncAssessmentRecord", "getUploadData ssoid: " + this.b);
        return listE;
    }

    public final /* synthetic */ void O(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, g);
        }
        n2m.b(m(), g, this.b);
        wm4.c("SyncAssessmentRecord", "old unSync versionList: " + g.toString());
    }

    public final /* synthetic */ udd P(Long l) throws Throwable {
        wm4.c("SyncAssessmentRecord", "pull data by version start!");
        return M().d(new PullHealthDataVersionParams(l.longValue()));
    }

    public final /* synthetic */ void Q(DBBaseResponse dBBaseResponse) throws Throwable {
        T((List) dBBaseResponse.getBody());
        g.remove(Long.valueOf(((AssessmentRecordPOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), g, this.b);
    }

    public final void R(List<DBAssessmentRecord> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        for (DBAssessmentRecord dBAssessmentRecord : list) {
            dBAssessmentRecord.setSsoid(this.b);
            dBAssessmentRecord.setSyncStatus(1);
            dBAssessmentRecord.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.f.b(list);
    }

    public final void S(List<DBAssessmentRecord> list) {
        wm4.c("SyncAssessmentRecord", "pushData start!");
        wm4.a("SyncAssessmentRecord", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBAssessmentRecord> it = list.iterator();
        while (it.hasNext()) {
            V(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarE = M().e(arrayList);
        Objects.requireNonNull(ocdVarE);
        ocdVarE.D0(s2m.b()).subscribe(new b(list));
    }

    public final void T(List<AssessmentRecordPOJO> list) {
        if (l80.b(list)) {
            wm4.d("SyncAssessmentRecord", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncAssessmentRecord", "saveDownloadData list: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<AssessmentRecordPOJO> it = list.iterator();
        while (it.hasNext()) {
            U(arrayList, it.next());
        }
        new lo0().d(arrayList);
    }

    public final void U(List<DBAssessmentRecord> list, AssessmentRecordPOJO assessmentRecordPOJO) {
        DBAssessmentRecord dBAssessmentRecord = new DBAssessmentRecord();
        dBAssessmentRecord.setSsoid(this.b);
        dBAssessmentRecord.setDeviceUniqueId(assessmentRecordPOJO.getDeviceUniqueId());
        dBAssessmentRecord.setStartTimestamp(assessmentRecordPOJO.getStartTimestamp());
        dBAssessmentRecord.setEndTimestamp(assessmentRecordPOJO.getEndTimestamp());
        dBAssessmentRecord.setHeartRate(assessmentRecordPOJO.getHeartRateValue());
        dBAssessmentRecord.setStress(assessmentRecordPOJO.getStressValue());
        dBAssessmentRecord.setSpo2(assessmentRecordPOJO.getBloodOxygenSaturationValue());
        if (assessmentRecordPOJO.getEcgId() != null) {
            dBAssessmentRecord.setEcgId(assessmentRecordPOJO.getEcgId());
        } else {
            wm4.c("SyncAssessmentRecord", "saveResult, ecgId is null");
        }
        dBAssessmentRecord.setEcgDiagnosisResults(assessmentRecordPOJO.getEcgDiagnosisResults());
        dBAssessmentRecord.setDegreeVascularElasticity(assessmentRecordPOJO.getDegreeVascularElasticity());
        dBAssessmentRecord.setPwv(assessmentRecordPOJO.getPwv() == null ? null : Float.valueOf(assessmentRecordPOJO.getPwv().floatValue()));
        if (assessmentRecordPOJO.getPwvId() != null) {
            dBAssessmentRecord.setPwvId(assessmentRecordPOJO.getPwvId());
        } else {
            wm4.c("SyncAssessmentRecord", "saveResult, pwvId is null");
        }
        if (l80.b(assessmentRecordPOJO.getValidMeasurementItems())) {
            dBAssessmentRecord.setValidMeasurementItems("");
        } else {
            String string = assessmentRecordPOJO.getValidMeasurementItems().toString();
            dBAssessmentRecord.setValidMeasurementItems(string.substring(1, string.length() - 1).replaceAll(" ", ""));
        }
        dBAssessmentRecord.setTotalMeasurementItems(assessmentRecordPOJO.getTotalMeasurementItemsCount());
        if (l80.b(assessmentRecordPOJO.getFocusMeasurementItems())) {
            dBAssessmentRecord.setFocusMeasurementItems("");
        } else {
            String string2 = assessmentRecordPOJO.getFocusMeasurementItems().toString();
            dBAssessmentRecord.setFocusMeasurementItems(string2.substring(1, string2.length() - 1).replaceAll(" ", ""));
        }
        dBAssessmentRecord.setVersion(assessmentRecordPOJO.getProtocolVersion());
        dBAssessmentRecord.setDel(assessmentRecordPOJO.getDel());
        dBAssessmentRecord.setSyncStatus(1);
        dBAssessmentRecord.setModifiedTimestamp(assessmentRecordPOJO.getModifiedTimestamp());
        dBAssessmentRecord.setUserBodyInfo(assessmentRecordPOJO.getUserBodyInfo());
        dBAssessmentRecord.setWristTemperatureInfo(assessmentRecordPOJO.getWristTemperatureInfo());
        dBAssessmentRecord.setSingleSleepInfo(assessmentRecordPOJO.getSingleSleepInfo());
        dBAssessmentRecord.setSingleOsaInfo(assessmentRecordPOJO.getSingleOsaInfo());
        dBAssessmentRecord.setSleepCrossAnalysis(assessmentRecordPOJO.getSleepCrossAnalysis());
        dBAssessmentRecord.setTempCrossAnalysis(assessmentRecordPOJO.getTempCrossAnalysis());
        dBAssessmentRecord.setSnoreAnalysis(assessmentRecordPOJO.getSnoreAnalysis());
        dBAssessmentRecord.setScoreAnalysis(assessmentRecordPOJO.getScoreAnalysis());
        dBAssessmentRecord.setCardioHistoryInfo(assessmentRecordPOJO.getCardioHistoryInfo());
        dBAssessmentRecord.setVascularAgeInfo(assessmentRecordPOJO.getVascularAgeInfo());
        dBAssessmentRecord.setBloodPressureInfo(assessmentRecordPOJO.getBloodPressureInfo());
        dBAssessmentRecord.setBodyRecoveryInfo(assessmentRecordPOJO.getBodyRecoveryInfo());
        dBAssessmentRecord.setHrvInfo(assessmentRecordPOJO.getHrvInfo());
        list.add(dBAssessmentRecord);
    }

    public final void V(List<AssessmentRecordPOJO> list, DBAssessmentRecord dBAssessmentRecord) {
        AssessmentRecordPOJO assessmentRecordPOJO = new AssessmentRecordPOJO();
        assessmentRecordPOJO.setDeviceUniqueId(dBAssessmentRecord.getDeviceUniqueId());
        assessmentRecordPOJO.setUpdated(1);
        assessmentRecordPOJO.setStartTimestamp(dBAssessmentRecord.getStartTimestamp());
        assessmentRecordPOJO.setEndTimestamp(dBAssessmentRecord.getTimestamp());
        if (!cgl.p(dBAssessmentRecord.getHeartRate())) {
            assessmentRecordPOJO.setHeartRateValue(dBAssessmentRecord.getHeartRate());
        }
        if (!cgl.M(dBAssessmentRecord.getStress())) {
            assessmentRecordPOJO.setStressValue(dBAssessmentRecord.getStress());
        }
        if (!cgl.L(dBAssessmentRecord.getSpo2())) {
            assessmentRecordPOJO.setBloodOxygenSaturationValue(dBAssessmentRecord.getSpo2());
        }
        if (TextUtils.isEmpty(dBAssessmentRecord.getEcgId())) {
            wm4.c("SyncAssessmentRecord", "setPOJO, eId is empty, startTimestamp:" + dBAssessmentRecord.getStartTimestamp());
        } else {
            assessmentRecordPOJO.setEcgId(dBAssessmentRecord.getEcgId());
        }
        if (!cgl.k(dBAssessmentRecord.getEcgDiagnosisResults())) {
            assessmentRecordPOJO.setEcgDiagnosisResults(dBAssessmentRecord.getEcgDiagnosisResults());
        }
        if (!cgl.j(dBAssessmentRecord.getDegreeVascularElasticity())) {
            assessmentRecordPOJO.setDegreeVascularElasticity(dBAssessmentRecord.getDegreeVascularElasticity());
        }
        if (!TextUtils.isEmpty(dBAssessmentRecord.getValidMeasurementItems())) {
            assessmentRecordPOJO.setValidMeasurementItems((List) Arrays.asList(dBAssessmentRecord.getValidMeasurementItems().split(Consistents.CONTACT_DOS)).stream().map(new Function() { // from class: com.oplus.aiunit.vision.f0m
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Integer.valueOf(Integer.parseInt((String) obj));
                }
            }).collect(Collectors.toList()));
        }
        assessmentRecordPOJO.setTotalMeasurementItemsCount(dBAssessmentRecord.getTotalMeasurementItems());
        if (!TextUtils.isEmpty(dBAssessmentRecord.getFocusMeasurementItems())) {
            assessmentRecordPOJO.setFocusMeasurementItems((List) Arrays.asList(dBAssessmentRecord.getFocusMeasurementItems().split(Consistents.CONTACT_DOS)).stream().map(new Function() { // from class: com.oplus.aiunit.vision.f0m
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Integer.valueOf(Integer.parseInt((String) obj));
                }
            }).collect(Collectors.toList()));
        }
        if (!cgl.a(dBAssessmentRecord.getVersion())) {
            assessmentRecordPOJO.setProtocolVersion(dBAssessmentRecord.getVersion());
        }
        if (dBAssessmentRecord.getPwv() != null && !cgl.D(dBAssessmentRecord.getPwv())) {
            assessmentRecordPOJO.setPwv(Double.valueOf(dBAssessmentRecord.getPwv().doubleValue()));
        }
        if (!TextUtils.isEmpty(dBAssessmentRecord.getPwvId())) {
            assessmentRecordPOJO.setPwvId(dBAssessmentRecord.getPwvId());
        }
        assessmentRecordPOJO.setDel(Integer.valueOf(dBAssessmentRecord.getDel() == null ? 0 : dBAssessmentRecord.getDel().intValue()));
        assessmentRecordPOJO.setUserBodyInfo(dBAssessmentRecord.getUserBodyInfo());
        assessmentRecordPOJO.setWristTemperatureInfo(dBAssessmentRecord.getWristTemperatureInfo());
        assessmentRecordPOJO.setSingleSleepInfo(dBAssessmentRecord.getSingleSleepInfo());
        assessmentRecordPOJO.setSingleOsaInfo(dBAssessmentRecord.getSingleOsaInfo());
        assessmentRecordPOJO.setSleepCrossAnalysis(dBAssessmentRecord.getSleepCrossAnalysis());
        assessmentRecordPOJO.setTempCrossAnalysis(dBAssessmentRecord.getTempCrossAnalysis());
        assessmentRecordPOJO.setSnoreAnalysis(dBAssessmentRecord.getSnoreAnalysis());
        assessmentRecordPOJO.setScoreAnalysis(dBAssessmentRecord.getScoreAnalysis());
        assessmentRecordPOJO.setCardioHistoryInfo(dBAssessmentRecord.getCardioHistoryInfo());
        assessmentRecordPOJO.setVascularAgeInfo(dBAssessmentRecord.getVascularAgeInfo());
        assessmentRecordPOJO.setBloodPressureInfo(dBAssessmentRecord.getBloodPressureInfo());
        assessmentRecordPOJO.setBodyRecoveryInfo(dBAssessmentRecord.getBodyRecoveryInfo());
        assessmentRecordPOJO.setHrvInfo(dBAssessmentRecord.getHrvInfo());
        wm4.a("SyncAssessmentRecord", "upload POJO:" + assessmentRecordPOJO);
        list.add(assessmentRecordPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncAssessmentRecord", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jL = L();
        final long[] jArr = {jL};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jL, 0);
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarC = M().c(pullHealthDataVersionParamsNew);
        Objects.requireNonNull(ocdVarC);
        ocdVarC.D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.vzl
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g0m.G(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.xzl
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g0m.y((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.yzl
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return g0m.z(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.zzl
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.a0m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.O((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.b0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return g0m.F((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.c0m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.P((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.d0m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return g0m.C((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.e0m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Q((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        ocd<DBBaseResponse<List<AssessmentRecordPOJO>>> ocdVarF = M().f(new PullSportHealthDataTimeParams(j, j2));
        Objects.requireNonNull(ocdVarF);
        ocdVarF.subscribe(new c(j, j2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "ASSESSMENT_RECORD";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncAssessmentRecord", "pushData() enter!");
        long j = 0;
        do {
            List<DBAssessmentRecord> listN = N(j);
            if (l80.b(listN)) {
                wm4.c("SyncAssessmentRecord", "have not detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listN, 50).iterator();
                while (it.hasNext()) {
                    S((List) it.next());
                }
                int size = listN.size();
                long startTimestamp = listN.get(size - 1).getStartTimestamp();
                wm4.c("SyncAssessmentRecord", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }
}
