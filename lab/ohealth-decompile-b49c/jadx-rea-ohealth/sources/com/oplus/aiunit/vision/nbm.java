package com.oplus.aiunit.vision;

import androidx.work.WorkRequest;
import com.heytap.databaseengineservice.db.table.snore.DBSensorOsa;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SensorOsaPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class nbm extends v8 {
    public static CopyOnWriteArrayList<Long> g;
    public final a1i f = this.d.v0();

    public class a implements bed<DBBaseResponse<List<SensorOsaPOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<SensorOsaPOJO>> dBBaseResponse) {
            wm4.a("SyncSensorOsa", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncSensorOsa", "onComplete enter!");
            nbm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncSensorOsa", "onError: " + th.getMessage());
            nbm.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncSensorOsa", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSensorOsa", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncSensorOsa", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            nbm.this.W(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<SensorOsaPOJO>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSensorOsa", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SensorOsaPOJO> list) {
            wm4.c("SyncSensorOsa", "pullDataByTime success!");
            nbm.this.a0(list);
            nbm.this.Y(list);
            nbm.this.c.a(this.i, this.j);
        }
    }

    public nbm() {
        g = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ udd A(List list) {
        wm4.c("SyncSensorOsa", "old unSync versionList: " + g.toString());
        return ocd.X(g);
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSensorOsa", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean C(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncSensorOsa", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    public static /* synthetic */ boolean E(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSensorOsa", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    private long P() {
        return i(this.f.h(this.b, w(), System.currentTimeMillis()));
    }

    private List<DBSensorOsa> S(long j) {
        List<DBSensorOsa> listE = this.f.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSensorOsa", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, g);
        }
        n2m.b(m(), g, this.b);
        wm4.c("SyncSensorOsa", "old unSync versionList: " + g.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd U(Long l) throws Throwable {
        wm4.c("SyncSensorOsa", "pull data by version start!");
        return R().d(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(DBBaseResponse dBBaseResponse) throws Throwable {
        Y((List) dBBaseResponse.getBody());
        g.remove(Long.valueOf(((SensorOsaPOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), g, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(List<List<DBSensorOsa>> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBSensorOsa>> it = list.iterator();
        while (it.hasNext()) {
            for (DBSensorOsa dBSensorOsa : it.next()) {
                dBSensorOsa.setSsoid(this.b);
                dBSensorOsa.setSyncStatus(1);
                dBSensorOsa.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
                dBSensorOsa.setUpdated(0);
                arrayList.add(dBSensorOsa);
            }
        }
        this.f.b(arrayList);
    }

    private void X(List<List<DBSensorOsa>> list) {
        wm4.c("SyncSensorOsa", "pushData start!");
        wm4.a("SyncSensorOsa", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBSensorOsa>> it = list.iterator();
        while (it.hasNext()) {
            b0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarE = R().e(arrayList);
        Objects.requireNonNull(ocdVarE);
        ocdVarE.D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(List<SensorOsaPOJO> list) {
        if (l80.b(list)) {
            wm4.d("SyncSensorOsa", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSensorOsa", "saveDownloadData list: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<SensorOsaPOJO> it = list.iterator();
        while (it.hasNext()) {
            Z(arrayList, it.next());
        }
        new s1i().d(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(List<SensorOsaPOJO> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<SensorOsaPOJO> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    public static /* synthetic */ boolean y(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ int z(DBSensorOsa dBSensorOsa, DBSensorOsa dBSensorOsa2) {
        return (int) (dBSensorOsa.getDataTimestamp() - dBSensorOsa2.getDataTimestamp());
    }

    public final List<Integer> N(List<DBSensorOsa> list, int i, long j) {
        Integer[] numArr = new Integer[i];
        Arrays.fill((Object[]) numArr, (Object) (-1));
        for (DBSensorOsa dBSensorOsa : list) {
            numArr[(int) ((dBSensorOsa.getDataTimestamp() - j) / 60000)] = Integer.valueOf(dBSensorOsa.getValue());
        }
        wm4.c("SyncSensorOsa", "buildStateList: size:" + i + ", state:" + Arrays.toString(numArr));
        return Arrays.asList(numArr);
    }

    public final List<List<DBSensorOsa>> O(List<DBSensorOsa> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        list.sort(new Comparator() { // from class: com.oplus.aiunit.vision.dbm
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nbm.z((DBSensorOsa) obj, (DBSensorOsa) obj2);
            }
        });
        long dataTimestamp = list.get(0).getDataTimestamp();
        for (DBSensorOsa dBSensorOsa : list) {
            if (dBSensorOsa.getDataTimestamp() < WorkRequest.MAX_BACKOFF_MILLIS + dataTimestamp) {
                arrayList2.add(dBSensorOsa);
            } else {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
                arrayList2.add(dBSensorOsa);
                dataTimestamp = dBSensorOsa.getDataTimestamp();
            }
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final HashMap<String, List<DBSensorOsa>> Q(List<DBSensorOsa> list) {
        HashMap<String, List<DBSensorOsa>> map = new HashMap<>();
        if (!l80.b(list)) {
            for (DBSensorOsa dBSensorOsa : list) {
                List<DBSensorOsa> list2 = map.get(dBSensorOsa.getDeviceUniqueId() + "_" + h55.i(dBSensorOsa.getDataTimestamp()));
                if (list2 != null) {
                    list2.add(dBSensorOsa);
                } else {
                    map.put(dBSensorOsa.getDeviceUniqueId() + "_" + h55.i(dBSensorOsa.getDataTimestamp()), new ArrayList(Collections.singletonList(dBSensorOsa)));
                }
            }
        }
        return map;
    }

    public final u1i R() {
        return (u1i) k3h.b(u1i.class);
    }

    public final void Z(List<DBSensorOsa> list, SensorOsaPOJO sensorOsaPOJO) {
        if (l80.b(sensorOsaPOJO.getStateList())) {
            wm4.d("SyncSensorOsa", "saveResult data list is empty");
            return;
        }
        String deviceUniqueId = sensorOsaPOJO.getDeviceUniqueId();
        long startTimestamp = sensorOsaPOJO.getStartTimestamp();
        int size = sensorOsaPOJO.getStateList().size();
        long modifiedTimestamp = sensorOsaPOJO.getModifiedTimestamp();
        for (int i = 0; i < size; i++) {
            if (cgl.I(sensorOsaPOJO.getStateList().get(i))) {
                wm4.c("SyncSensorOsa", "save result data is out of range, value:" + sensorOsaPOJO.getStateList().get(i) + ", i=" + i);
            } else {
                DBSensorOsa dBSensorOsa = new DBSensorOsa();
                dBSensorOsa.setSsoid(this.b);
                dBSensorOsa.setDeviceUniqueId(deviceUniqueId);
                dBSensorOsa.setDataTimestamp((i * 60000) + startTimestamp);
                dBSensorOsa.setType(0);
                dBSensorOsa.setValue(sensorOsaPOJO.getStateList().get(i).intValue());
                dBSensorOsa.setSyncStatus(1);
                dBSensorOsa.setModifiedTimestamp(modifiedTimestamp);
                list.add(dBSensorOsa);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSensorOsa", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jP = P();
        final long[] jArr = {jP};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jP, 0);
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarC = R().c(pullHealthDataVersionParamsNew);
        Objects.requireNonNull(ocdVarC);
        ocdVarC.D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.ebm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return nbm.C(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.fbm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return nbm.B((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.gbm
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return nbm.y(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.hbm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.ibm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.T((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.jbm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return nbm.A((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.kbm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.U((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.lbm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return nbm.E((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.mbm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.V((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    public final void b0(List<SensorOsaPOJO> list, List<DBSensorOsa> list2) {
        if (l80.b(list2)) {
            wm4.d("SyncSensorOsa", "setPOJO list is empty");
            return;
        }
        long dataTimestamp = list2.get(0).getDataTimestamp();
        long dataTimestamp2 = list2.get(0).getDataTimestamp();
        for (DBSensorOsa dBSensorOsa : list2) {
            dataTimestamp = Math.min(dBSensorOsa.getDataTimestamp(), dataTimestamp);
            dataTimestamp2 = Math.max(dBSensorOsa.getDataTimestamp(), dataTimestamp2);
        }
        SensorOsaPOJO sensorOsaPOJO = new SensorOsaPOJO();
        sensorOsaPOJO.setDeviceUniqueId(list2.get(0).getDeviceUniqueId());
        sensorOsaPOJO.setStartTimestamp(dataTimestamp);
        sensorOsaPOJO.setEndTimestamp(dataTimestamp2);
        sensorOsaPOJO.setStateList(N(list2, (int) (((dataTimestamp2 - dataTimestamp) / 60000) + 1), dataTimestamp));
        list.add(sensorOsaPOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        R().f(new PullSportHealthDataTimeParams(j, j2)).subscribe(new c(j, j2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "SENSOR_OSA";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncSensorOsa", "pushData() enter!");
        long dataTimestamp = 0;
        do {
            List<DBSensorOsa> listS = S(dataTimestamp);
            size = 0;
            if (l80.b(listS)) {
                wm4.c("SyncSensorOsa", "have not detail data to upload");
            } else {
                HashMap<String, List<DBSensorOsa>> mapQ = Q(listS);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSensorOsa>> entry : mapQ.entrySet()) {
                    wm4.c("SyncSensorOsa", "pushData realCalculateData size need push days is:" + mapQ.size() + ", current date is:" + entry.getKey().split("_")[1]);
                    arrayList.addAll(O(entry.getValue()));
                }
                int size2 = arrayList.size();
                while (size < size2) {
                    int i = size + 50;
                    X(arrayList.subList(size, Math.min(i, size2)));
                    size = i;
                }
                size = listS.size();
                dataTimestamp = listS.get(size - 1).getDataTimestamp();
                wm4.c("SyncSensorOsa", "pushData startTimestamp:" + dataTimestamp);
            }
        } while (size >= 5000);
    }
}
