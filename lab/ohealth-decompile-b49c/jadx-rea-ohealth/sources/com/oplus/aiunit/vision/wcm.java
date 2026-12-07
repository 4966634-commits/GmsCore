package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.heytap.databaseengine.model.SleepBedTimeData;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SleepIndexPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class wcm extends t2m<PullSportHealthDataRspBody<SleepIndexPOJO>> {
    public static CopyOnWriteArrayList<Long> p;
    public final x5j o;

    public class a implements bed<DBBaseResponse<List<SleepIndexPOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<SleepIndexPOJO>> dBBaseResponse) {
            wm4.a("SyncSleepIndex", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncSleepIndex", "onComplete enter!");
            wcm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncSleepIndex", "onError: " + th.getMessage());
            wcm.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncSleepIndex", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSleepIndex", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncSleepIndex", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            wcm.this.r0(this.i, pushSportHealthDataRspBody);
        }
    }

    public wcm(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.C0();
        p = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Y(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean Z(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSleepIndex", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean d0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSleepIndex", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ udd e0(List list) {
        wm4.c("SyncSleepIndex", "old unSync versionList: " + p.toString());
        return ocd.X(p);
    }

    public static /* synthetic */ boolean f0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncSleepIndex", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    @Nullable
    public static List<SleepIndexPOJO.BedtimeData> j0(List<SleepBedTimeData> list) {
        if (l80.b(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SleepBedTimeData sleepBedTimeData : list) {
            SleepIndexPOJO.BedtimeData bedtimeData = new SleepIndexPOJO.BedtimeData();
            bedtimeData.setType(sleepBedTimeData.getType());
            bedtimeData.setBedTimestamp((int) (sleepBedTimeData.getDataTimestamp() / 1000));
            arrayList.add(bedtimeData);
        }
        return arrayList;
    }

    private long k0() {
        return Math.max(this.o.c(this.b), getEarliestVersion());
    }

    @Nullable
    public static List<SleepBedTimeData> l0(SleepIndexPOJO sleepIndexPOJO) {
        if (l80.b(sleepIndexPOJO.getBedtimeData())) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SleepIndexPOJO.BedtimeData bedtimeData : sleepIndexPOJO.getBedtimeData()) {
            SleepBedTimeData sleepBedTimeData = new SleepBedTimeData();
            sleepBedTimeData.setType(bedtimeData.getType());
            sleepBedTimeData.setDataTimestamp(bedtimeData.getBedTimestamp() * 1000);
            arrayList.add(sleepBedTimeData);
        }
        return arrayList;
    }

    private mfj m0() {
        return (mfj) k3h.b(mfj.class);
    }

    private List<DBSleepIndex> n0(long j) {
        List<DBSleepIndex> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSleepIndex", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, p);
        }
        n2m.b(m(), p, this.b);
        wm4.c("SyncSleepIndex", "old unSync versionList: " + p.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd p0(Long l) throws Throwable {
        wm4.c("SyncSleepIndex", "pull data by version start!");
        return m0().h(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(DBBaseResponse dBBaseResponse) throws Throwable {
        u0((List) dBBaseResponse.getBody());
        p.remove(Long.valueOf(((SleepIndexPOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), p, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r0(List<DBSleepIndex> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        long dataTimestamp = list.get(0).getDataTimestamp();
        for (DBSleepIndex dBSleepIndex : list) {
            concurrentHashMap.put(dBSleepIndex.getDeviceUniqueId() + "_" + dBSleepIndex.getDataTimestamp(), dBSleepIndex);
            copyOnWriteArrayList.add(Long.valueOf(dBSleepIndex.getDataTimestamp()));
            if (dBSleepIndex.getDataTimestamp() > dataTimestamp) {
                dataTimestamp = dBSleepIndex.getDataTimestamp();
            }
        }
        List<DBSleepIndex> listI = this.o.i(copyOnWriteArrayList, this.b);
        for (DBSleepIndex dBSleepIndex2 : listI) {
            if (dBSleepIndex2.getDataTimestamp() == dataTimestamp) {
                if (t0(dBSleepIndex2, (DBSleepIndex) concurrentHashMap.get(dBSleepIndex2.getDeviceUniqueId() + "_" + dBSleepIndex2.getDataTimestamp()))) {
                    dBSleepIndex2.setSyncStatus(1);
                    dBSleepIndex2.setUpdated(0);
                }
            }
            dBSleepIndex2.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.o.b(listI);
    }

    private void s0(List<DBSleepIndex> list) {
        wm4.c("SyncSleepIndex", "pushData start!");
        wm4.a("SyncSleepIndex", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepIndex> it = list.iterator();
        while (it.hasNext()) {
            w0(arrayList, it.next());
        }
        if (arrayList.isEmpty()) {
            wm4.c("SyncSleepIndex", "data is empty, stop push!");
        } else {
            m0().k(arrayList).D0(s2m.b()).subscribe(new b(list));
        }
    }

    private void u0(List<SleepIndexPOJO> list) {
        if (l80.b(list)) {
            wm4.d("SyncSleepIndex", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSleepIndex", "saveDownloadData list: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<SleepIndexPOJO> it = list.iterator();
        while (it.hasNext()) {
            v0(arrayList, it.next());
        }
        new m6j().c(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSleepIndex", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jK0 = k0();
        final long[] jArr = {jK0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jK0, 0);
        m0().a(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.ncm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return wcm.f0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ocm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return wcm.d0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.pcm
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return wcm.Y(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.qcm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.rcm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.o0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.scm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return wcm.e0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.tcm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.p0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ucm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return wcm.Z((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.vcm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.q0((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "SLEEP_INDEX";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepIndex", "pushData() enter!");
        long j = 0;
        do {
            List<DBSleepIndex> listN0 = n0(j);
            if (l80.b(listN0)) {
                wm4.c("SyncSleepIndex", "have not detail data to upload");
                i = 0;
            } else {
                Iterator it = v(listN0, 300).iterator();
                while (it.hasNext()) {
                    s0((List) it.next());
                }
                int size = listN0.size();
                long dataTimestamp = listN0.get(size - 1).getDataTimestamp();
                wm4.c("SyncSleepIndex", "pushData startTimestamp:" + dataTimestamp);
                i = size;
                j = dataTimestamp;
            }
        } while (i >= 5000);
    }

    public final boolean t0(DBSleepIndex dBSleepIndex, DBSleepIndex dBSleepIndex2) {
        return dBSleepIndex2 != null && Objects.equals(dBSleepIndex.getAvgSleepSpo2(), dBSleepIndex2.getAvgSleepSpo2()) && Objects.equals(dBSleepIndex.getAvgSleepHeartRate(), dBSleepIndex2.getAvgSleepHeartRate()) && Objects.equals(dBSleepIndex.getSleepHeartRateRangeLow(), dBSleepIndex2.getSleepHeartRateRangeLow()) && Objects.equals(dBSleepIndex.getSleepHeartRateRangeHigh(), dBSleepIndex2.getSleepHeartRateRangeHigh()) && Objects.equals(dBSleepIndex.getAvgSleepBreathRangeLow(), dBSleepIndex2.getAvgSleepBreathRangeLow()) && Objects.equals(dBSleepIndex.getAvgSleepBreathRangeHigh(), dBSleepIndex2.getAvgSleepBreathRangeHigh()) && dBSleepIndex.getHasHeartRateWarning() == dBSleepIndex2.getHasHeartRateWarning() && Objects.equals(dBSleepIndex.getHeartRateWarningLabel(), dBSleepIndex2.getHeartRateWarningLabel()) && Objects.equals(dBSleepIndex.getSleepBedTimeDataList(), dBSleepIndex2.getSleepBedTimeDataList()) && Objects.equals(dBSleepIndex.getBasalHrv(), dBSleepIndex2.getBasalHrv()) && Objects.equals(dBSleepIndex.getHrvReasonableRangeLow(), dBSleepIndex2.getHrvReasonableRangeLow()) && Objects.equals(dBSleepIndex.getHrvReasonableRangeHigh(), dBSleepIndex2.getHrvReasonableRangeHigh()) && Objects.equals(dBSleepIndex.getMinHrv(), dBSleepIndex2.getMinHrv()) && Objects.equals(dBSleepIndex.getMaxHrv(), dBSleepIndex2.getMaxHrv()) && Objects.equals(dBSleepIndex.getBasalBreathe(), dBSleepIndex2.getBasalBreathe()) && Objects.equals(dBSleepIndex.getBreatheReasonableRangeLow(), dBSleepIndex2.getBreatheReasonableRangeLow()) && Objects.equals(dBSleepIndex.getBreatheReasonableRangeHigh(), dBSleepIndex2.getBreatheReasonableRangeHigh()) && Objects.equals(dBSleepIndex.getHeartRateReasonableRangeLow(), dBSleepIndex2.getHeartRateReasonableRangeLow()) && Objects.equals(dBSleepIndex.getHeartRateReasonableRangeHigh(), dBSleepIndex2.getHeartRateReasonableRangeHigh()) && Objects.equals(dBSleepIndex.getSleepRecoveryRate(), dBSleepIndex2.getSleepRecoveryRate()) && Objects.equals(dBSleepIndex.getSleepRecoveryDiffValue(), dBSleepIndex2.getSleepRecoveryDiffValue());
    }

    public final void v0(List<DBSleepIndex> list, SleepIndexPOJO sleepIndexPOJO) {
        DBSleepIndex dBSleepIndex = new DBSleepIndex();
        dBSleepIndex.setSsoid(this.b);
        dBSleepIndex.setDeviceUniqueId(sleepIndexPOJO.getDeviceUniqueId());
        dBSleepIndex.setDataTimestamp(h55.a(sleepIndexPOJO.getDate()));
        dBSleepIndex.setAvgSleepSpo2(sleepIndexPOJO.getAvgSleepSpo2());
        dBSleepIndex.setAvgSleepHeartRate(sleepIndexPOJO.getBasalSleepHeartRate());
        dBSleepIndex.setSleepHeartRateRangeLow(sleepIndexPOJO.getSleepHeartRateRangeLow());
        dBSleepIndex.setSleepHeartRateRangeHigh(sleepIndexPOJO.getSleepHeartRateRangeHigh());
        dBSleepIndex.setAvgSleepBreathRangeLow(sleepIndexPOJO.getSleepBreatheRangeLow());
        dBSleepIndex.setAvgSleepBreathRangeHigh(sleepIndexPOJO.getSleepBreatheRangeHigh());
        dBSleepIndex.setHasHeartRateWarning(sleepIndexPOJO.getHasHeartRateWarning());
        dBSleepIndex.setHeartRateWarningLabel(sleepIndexPOJO.getHeartRateWarningLabel());
        dBSleepIndex.setSleepBedTimeDataList(nk8.g(l0(sleepIndexPOJO)));
        dBSleepIndex.setBasalBreathe(sleepIndexPOJO.getBasalBreathe());
        dBSleepIndex.setBreatheReasonableRangeLow(sleepIndexPOJO.getBreatheReasonableRangeLow());
        dBSleepIndex.setBreatheReasonableRangeHigh(sleepIndexPOJO.getBreatheReasonableRangeHigh());
        dBSleepIndex.setHeartRateReasonableRangeLow(sleepIndexPOJO.getHeartRateReasonableRangeLow());
        dBSleepIndex.setHeartRateReasonableRangeHigh(sleepIndexPOJO.getHeartRateReasonableRangeHigh());
        dBSleepIndex.setSleepRecoveryRate(sleepIndexPOJO.getSleepRecoveryRate());
        dBSleepIndex.setSleepRecoveryDiffValue(sleepIndexPOJO.getSleepRecoveryDiffValue());
        dBSleepIndex.setSyncStatus(1);
        dBSleepIndex.setModifiedTimestamp(sleepIndexPOJO.getModifiedTimestamp());
        list.add(dBSleepIndex);
    }

    public final void w0(List<SleepIndexPOJO> list, DBSleepIndex dBSleepIndex) {
        boolean z;
        SleepIndexPOJO sleepIndexPOJO = new SleepIndexPOJO();
        sleepIndexPOJO.setDate(h55.i(dBSleepIndex.getDataTimestamp()));
        sleepIndexPOJO.setDeviceUniqueId(dBSleepIndex.getDeviceUniqueId());
        if (cgl.L(dBSleepIndex.getAvgSleepSpo2())) {
            z = false;
        } else {
            sleepIndexPOJO.setAvgSleepSpo2(dBSleepIndex.getAvgSleepSpo2());
            z = true;
        }
        if (!cgl.p(dBSleepIndex.getAvgSleepHeartRate())) {
            sleepIndexPOJO.setBasalSleepHeartRate(dBSleepIndex.getAvgSleepHeartRate());
            z = true;
        }
        if (!cgl.p(dBSleepIndex.getSleepHeartRateRangeLow())) {
            sleepIndexPOJO.setSleepHeartRateRangeLow(dBSleepIndex.getSleepHeartRateRangeLow());
            z = true;
        }
        if (!cgl.p(dBSleepIndex.getSleepHeartRateRangeHigh())) {
            sleepIndexPOJO.setSleepHeartRateRangeHigh(dBSleepIndex.getSleepHeartRateRangeHigh());
        }
        if (!cgl.e(dBSleepIndex.getAvgSleepBreathRangeLow())) {
            sleepIndexPOJO.setSleepBreatheRangeLow(dBSleepIndex.getAvgSleepBreathRangeLow());
            z = true;
        }
        if (!cgl.e(dBSleepIndex.getAvgSleepBreathRangeHigh())) {
            sleepIndexPOJO.setSleepBreatheRangeHigh(dBSleepIndex.getAvgSleepBreathRangeHigh());
        }
        sleepIndexPOJO.setHasHeartRateWarning(dBSleepIndex.getHasHeartRateWarning());
        sleepIndexPOJO.setHeartRateWarningLabel(dBSleepIndex.getHeartRateWarningLabel());
        sleepIndexPOJO.setBedtimeData(j0(nk8.d(dBSleepIndex.getSleepBedTimeDataList(), SleepBedTimeData.class)));
        if (!cgl.e(dBSleepIndex.getBasalBreathe())) {
            sleepIndexPOJO.setBasalBreathe(dBSleepIndex.getBasalBreathe());
        }
        if (!cgl.e(dBSleepIndex.getBreatheReasonableRangeLow())) {
            sleepIndexPOJO.setBreatheReasonableRangeLow(dBSleepIndex.getBreatheReasonableRangeLow());
        }
        if (!cgl.e(dBSleepIndex.getBreatheReasonableRangeHigh())) {
            sleepIndexPOJO.setBreatheReasonableRangeHigh(dBSleepIndex.getBreatheReasonableRangeHigh());
        }
        if (!cgl.p(dBSleepIndex.getHeartRateReasonableRangeLow())) {
            sleepIndexPOJO.setHeartRateReasonableRangeLow(dBSleepIndex.getHeartRateReasonableRangeLow());
        }
        if (!cgl.p(dBSleepIndex.getHeartRateReasonableRangeHigh())) {
            sleepIndexPOJO.setHeartRateReasonableRangeHigh(dBSleepIndex.getHeartRateReasonableRangeHigh());
        }
        if (1 <= cgl.w(dBSleepIndex.getSleepRecoveryRate()) && cgl.w(dBSleepIndex.getSleepRecoveryRate()) <= 101) {
            sleepIndexPOJO.setSleepRecoveryRate(dBSleepIndex.getSleepRecoveryRate());
        }
        if (1 <= cgl.w(dBSleepIndex.getSleepRecoveryDiffValue()) && cgl.w(dBSleepIndex.getSleepRecoveryDiffValue()) <= 100) {
            sleepIndexPOJO.setSleepRecoveryDiffValue(dBSleepIndex.getSleepRecoveryDiffValue());
        }
        sleepIndexPOJO.setUpdated(dBSleepIndex.getUpdated());
        if (z) {
            list.add(sleepIndexPOJO);
        }
    }
}
