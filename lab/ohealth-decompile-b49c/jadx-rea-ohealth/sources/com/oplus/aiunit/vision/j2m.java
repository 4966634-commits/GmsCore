package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBBreathRate;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.BreathRatePOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class j2m extends t2m<PullSportHealthDataRspBody<BreathRatePOJO>> {
    public static CopyOnWriteArrayList<Long> p;
    public final r02 o;

    public class a implements bed<DBBaseResponse<List<BreathRatePOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<BreathRatePOJO>> dBBaseResponse) {
            wm4.a("SyncBreathRate", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncBreathRate", "onComplete enter!");
            j2m.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncBreathRate", "onError: " + th.getMessage());
            j2m.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncBreathRate", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncBreathRate", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncBreathRate", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            j2m.this.u0(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<BreathRatePOJO>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncBreathRate", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<BreathRatePOJO> list) {
            wm4.c("SyncBreathRate", "pullDataByTime success!");
            j2m.this.y0(list);
            j2m.this.w0(list);
            j2m.this.c.a(this.i, this.j);
        }
    }

    public j2m(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.u();
        p = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Y(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncBreathRate", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ udd Z(List list) {
        wm4.c("SyncBreathRate", "old unSync versionList: " + p.toString());
        return ocd.X(p);
    }

    public static /* synthetic */ boolean c0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncBreathRate", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    public static /* synthetic */ boolean f0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncBreathRate", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean g0(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    private List<BreathRatePOJO.BreathRateListBean> m0(List<DBBreathRate> list, long j) {
        ArrayList arrayList = new ArrayList();
        for (DBBreathRate dBBreathRate : list) {
            BreathRatePOJO.BreathRateListBean breathRateListBean = new BreathRatePOJO.BreathRateListBean();
            breathRateListBean.setStartTimeOffset((int) (dBBreathRate.getDataCreatedTimestamp() - j));
            breathRateListBean.setRespiratoryRate(dBBreathRate.getValue().intValue());
            breathRateListBean.setDisplay(dBBreathRate.getDisplay());
            arrayList.add(breathRateListBean);
        }
        wm4.c("SyncBreathRate", "buildDataList:" + arrayList);
        return arrayList;
    }

    private long n0() {
        return Math.max(i(this.o.h(this.b, w(), System.currentTimeMillis())), U());
    }

    private HashMap<String, List<DBBreathRate>> o0(List<DBBreathRate> list) {
        HashMap<String, List<DBBreathRate>> map = new HashMap<>();
        if (!l80.b(list)) {
            for (DBBreathRate dBBreathRate : list) {
                List<DBBreathRate> list2 = map.get(dBBreathRate.getDeviceUniqueId() + "_" + h55.i(dBBreathRate.getDataCreatedTimestamp()));
                if (list2 != null) {
                    list2.add(dBBreathRate);
                } else {
                    map.put(dBBreathRate.getDeviceUniqueId() + "_" + h55.i(dBBreathRate.getDataCreatedTimestamp()), new ArrayList(Collections.singletonList(dBBreathRate)));
                }
            }
        }
        return map;
    }

    private List<DBBreathRate> q0(long j) {
        List<DBBreathRate> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncBreathRate", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, p);
        }
        n2m.b(m(), p, this.b);
        wm4.c("SyncBreathRate", "old unSync versionList: " + p.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd s0(Long l) throws Throwable {
        wm4.c("SyncBreathRate", "pull data by version start!");
        return p0().b(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(DBBaseResponse dBBaseResponse) throws Throwable {
        w0((List) dBBaseResponse.getBody());
        p.remove(Long.valueOf(((BreathRatePOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), p, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(List<List<DBBreathRate>> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBBreathRate>> it = list.iterator();
        while (it.hasNext()) {
            for (DBBreathRate dBBreathRate : it.next()) {
                dBBreathRate.setSsoid(this.b);
                dBBreathRate.setSyncStatus(1);
                dBBreathRate.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
                dBBreathRate.setUpdated(0);
                arrayList.add(dBBreathRate);
            }
        }
        this.o.b(arrayList);
    }

    private void v0(List<List<DBBreathRate>> list) {
        wm4.c("SyncBreathRate", "pushData start!");
        wm4.a("SyncBreathRate", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBBreathRate>> it = list.iterator();
        while (it.hasNext()) {
            z0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarE = p0().e(arrayList);
        Objects.requireNonNull(ocdVarE);
        ocdVarE.D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(List<BreathRatePOJO> list) {
        if (l80.b(list)) {
            wm4.d("SyncBreathRate", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncBreathRate", "saveDownloadData list: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<BreathRatePOJO> it = list.iterator();
        while (it.hasNext()) {
            x0(arrayList, it.next());
        }
        if (Objects.equals(qm.a.b(), this.b) && !this.b.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            new f12().d(arrayList);
        } else {
            this.o.a(arrayList);
            wm4.c("SyncBreathRate", "saveDownloadData friend data");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(List<BreathRatePOJO> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<BreathRatePOJO> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    private void z0(List<BreathRatePOJO> list, List<DBBreathRate> list2) {
        if (l80.b(list2)) {
            wm4.d("SyncBreathRate", "setPOJO list is empty");
            return;
        }
        long dataCreatedTimestamp = list2.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list2.get(0).getDataCreatedTimestamp();
        for (DBBreathRate dBBreathRate : list2) {
            dataCreatedTimestamp = Math.min(dBBreathRate.getDataCreatedTimestamp(), dataCreatedTimestamp);
            dataCreatedTimestamp2 = Math.max(dBBreathRate.getDataCreatedTimestamp(), dataCreatedTimestamp2);
        }
        BreathRatePOJO breathRatePOJO = new BreathRatePOJO();
        breathRatePOJO.setDeviceUniqueId(list2.get(0).getDeviceUniqueId());
        breathRatePOJO.setStartTimestamp(dataCreatedTimestamp);
        breathRatePOJO.setEndTimestamp(dataCreatedTimestamp2);
        breathRatePOJO.setDataList(m0(list2, dataCreatedTimestamp));
        list.add(breathRatePOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncBreathRate", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jN0 = n0();
        final long[] jArr = {jN0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jN0, 0);
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarA = p0().a(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew);
        Objects.requireNonNull(ocdVarA);
        ocdVarA.D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.a2m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return j2m.c0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.b2m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return j2m.Y((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.c2m
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return j2m.g0(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.d2m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.e2m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.f2m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return j2m.Z((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.g2m
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.s0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.h2m
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return j2m.f0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.i2m
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.t0((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        if (X(j)) {
            wm4.c("SyncBreathRate", "pullDataByTime family start time is less!");
            return;
        }
        ocd<DBBaseResponse<List<BreathRatePOJO>>> ocdVarC = p0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(j, j2));
        Objects.requireNonNull(ocdVarC);
        ocdVarC.subscribe(new c(j, j2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "BREATH_RATE";
    }

    public final p12 p0() {
        return (p12) k3h.b(p12.class);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncBreathRate", "pushData() enter!");
        long dataCreatedTimestamp = 0;
        do {
            List<DBBreathRate> listQ0 = q0(dataCreatedTimestamp);
            size = 0;
            if (l80.b(listQ0)) {
                wm4.c("SyncBreathRate", "have not detail data to upload");
            } else {
                HashMap<String, List<DBBreathRate>> mapO0 = o0(listQ0);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBBreathRate>> entry : mapO0.entrySet()) {
                    wm4.c("SyncBreathRate", "pushData realCalculateData size need push days is:" + mapO0.size() + ", current date is:" + entry.getKey().split("_")[1]);
                    arrayList.addAll(v(entry.getValue(), 300));
                }
                int size2 = arrayList.size();
                while (size < size2) {
                    int i = size + 50;
                    v0(arrayList.subList(size, Math.min(i, size2)));
                    size = i;
                }
                size = listQ0.size();
                dataCreatedTimestamp = listQ0.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncBreathRate", "pushData startTimestamp:" + dataCreatedTimestamp);
            }
        } while (size >= 5000);
    }

    public final void x0(List<DBBreathRate> list, BreathRatePOJO breathRatePOJO) {
        if (l80.b(breathRatePOJO.getDataList())) {
            wm4.d("SyncBreathRate", "saveResult data list is empty");
            return;
        }
        String deviceUniqueId = breathRatePOJO.getDeviceUniqueId();
        long startTimestamp = breathRatePOJO.getStartTimestamp();
        long modifiedTimestamp = breathRatePOJO.getModifiedTimestamp();
        for (BreathRatePOJO.BreathRateListBean breathRateListBean : breathRatePOJO.getDataList()) {
            if (cgl.e(Integer.valueOf(breathRateListBean.getRespiratoryRate()))) {
                wm4.c("SyncBreathRate", "save result data is out of range, value:" + breathRateListBean.getRespiratoryRate());
            } else {
                DBBreathRate dBBreathRate = new DBBreathRate();
                dBBreathRate.setSsoid(this.b);
                dBBreathRate.setDeviceUniqueId(deviceUniqueId);
                dBBreathRate.setDataCreatedTimestamp(breathRateListBean.getStartTimeOffset() + startTimestamp);
                dBBreathRate.setValue(Integer.valueOf(breathRateListBean.getRespiratoryRate()));
                dBBreathRate.setDisplay(breathRateListBean.getDisplay());
                dBBreathRate.setSyncStatus(1);
                dBBreathRate.setModifiedTimestamp(modifiedTimestamp);
                list.add(dBBreathRate);
            }
        }
    }
}
