package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreEnvNoise;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SnoreEnvNoisePOJO;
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
public class ldm extends t2m<PullSportHealthDataRspBody<SnoreEnvNoisePOJO>> {
    public static CopyOnWriteArrayList<Long> p;
    public final ikj o;

    public class a implements bed<DBBaseResponse<List<SnoreEnvNoisePOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(@NotNull DBBaseResponse<List<SnoreEnvNoisePOJO>> dBBaseResponse) {
            wm4.a("SyncSnoreEnvNoise", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncSnoreEnvNoise", "onComplete enter!");
            ldm.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(@NotNull Throwable th) {
            wm4.b("SyncSnoreEnvNoise", "onError: " + th.getMessage());
            ldm.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(@NotNull io.reactivex.rxjava3.disposables.a aVar) {
            wm4.c("SyncSnoreEnvNoise", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSnoreEnvNoise", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("SyncSnoreEnvNoise", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            ldm.this.u0(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<SnoreEnvNoisePOJO>> {
        public final /* synthetic */ long i;
        public final /* synthetic */ long j;

        public c(long j, long j2) {
            this.i = j;
            this.j = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncSnoreEnvNoise", "pullDataByTime onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SnoreEnvNoisePOJO> list) {
            wm4.c("SyncSnoreEnvNoise", "pullDataByTime success!");
            ldm.this.y0(list);
            ldm.this.w0(list);
            ldm.this.c.a(this.i, this.j);
        }
    }

    public ldm(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.I0();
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
        wm4.c("SyncSnoreEnvNoise", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ udd c0(List list) {
        wm4.c("SyncSnoreEnvNoise", "old unSync versionList: " + p.toString());
        return ocd.X(p);
    }

    public static /* synthetic */ boolean f0(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncSnoreEnvNoise", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean g0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncSnoreEnvNoise", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    private List<SnoreEnvNoisePOJO.NoiseListBean> m0(List<DBSnoreEnvNoise> list, long j) {
        ArrayList arrayList = new ArrayList();
        for (DBSnoreEnvNoise dBSnoreEnvNoise : list) {
            SnoreEnvNoisePOJO.NoiseListBean noiseListBean = new SnoreEnvNoisePOJO.NoiseListBean();
            noiseListBean.setStartTimeOffset((int) (dBSnoreEnvNoise.getDataTimestamp() - j));
            noiseListBean.setEndTimeOffset((int) (dBSnoreEnvNoise.getDataTimestamp() - j));
            noiseListBean.setNoiseValue(dBSnoreEnvNoise.getValue().intValue());
            arrayList.add(noiseListBean);
        }
        wm4.c("SyncSnoreEnvNoise", "buildDataList:" + arrayList);
        return arrayList;
    }

    private long n0() {
        return Math.max(i(this.o.h(this.b, w(), System.currentTimeMillis())), U());
    }

    private HashMap<String, List<DBSnoreEnvNoise>> o0(List<DBSnoreEnvNoise> list) {
        HashMap<String, List<DBSnoreEnvNoise>> map = new HashMap<>();
        if (!l80.b(list)) {
            for (DBSnoreEnvNoise dBSnoreEnvNoise : list) {
                if (cgl.K(dBSnoreEnvNoise.getValue())) {
                    wm4.c("SyncSnoreEnvNoise", "getPushData data value is out of range:" + dBSnoreEnvNoise.getValue());
                } else {
                    List<DBSnoreEnvNoise> list2 = map.get(dBSnoreEnvNoise.getDeviceUniqueId() + "_" + h55.i(dBSnoreEnvNoise.getDataTimestamp()));
                    if (list2 != null) {
                        list2.add(dBSnoreEnvNoise);
                    } else {
                        map.put(dBSnoreEnvNoise.getDeviceUniqueId() + "_" + h55.i(dBSnoreEnvNoise.getDataTimestamp()), new ArrayList(Collections.singletonList(dBSnoreEnvNoise)));
                    }
                }
            }
        }
        return map;
    }

    private erd p0() {
        return (erd) k3h.b(erd.class);
    }

    private List<DBSnoreEnvNoise> q0(long j) {
        List<DBSnoreEnvNoise> listE = this.o.e(j, System.currentTimeMillis(), 5000, 0, this.b);
        wm4.a("SyncSnoreEnvNoise", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, p);
        }
        n2m.b(m(), p, this.b);
        wm4.c("SyncSnoreEnvNoise", "old unSync versionList: " + p.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd s0(Long l) throws Throwable {
        wm4.c("SyncSnoreEnvNoise", "pull data by version start!");
        return p0().m(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(DBBaseResponse dBBaseResponse) throws Throwable {
        w0((List) dBBaseResponse.getBody());
        p.remove(Long.valueOf(((SnoreEnvNoisePOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), p, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(List<List<DBSnoreEnvNoise>> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBSnoreEnvNoise>> it = list.iterator();
        while (it.hasNext()) {
            for (DBSnoreEnvNoise dBSnoreEnvNoise : it.next()) {
                dBSnoreEnvNoise.setSsoid(this.b);
                dBSnoreEnvNoise.setSyncStatus(1);
                dBSnoreEnvNoise.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
                dBSnoreEnvNoise.setUpdated(0);
                arrayList.add(dBSnoreEnvNoise);
            }
        }
        this.o.b(arrayList);
    }

    private void v0(List<List<DBSnoreEnvNoise>> list) {
        wm4.c("SyncSnoreEnvNoise", "pushData start!");
        wm4.a("SyncSnoreEnvNoise", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<List<DBSnoreEnvNoise>> it = list.iterator();
        while (it.hasNext()) {
            z0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarG = p0().g(arrayList);
        Objects.requireNonNull(ocdVarG);
        ocdVarG.D0(s2m.b()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(List<SnoreEnvNoisePOJO> list) {
        if (l80.b(list)) {
            wm4.d("SyncSnoreEnvNoise", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSnoreEnvNoise", "saveDownloadData list: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<SnoreEnvNoisePOJO> it = list.iterator();
        while (it.hasNext()) {
            x0(arrayList, it.next());
        }
        if (Objects.equals(qm.a.b(), this.b) && !this.b.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            new tkj().d(arrayList);
        } else {
            this.o.a(arrayList);
            wm4.c("SyncSnoreEnvNoise", "saveDownloadData friend data");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(List<SnoreEnvNoisePOJO> list) {
        if (l80.b(list)) {
            return;
        }
        Iterator<SnoreEnvNoisePOJO> it = list.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    private void z0(List<SnoreEnvNoisePOJO> list, List<DBSnoreEnvNoise> list2) {
        if (l80.b(list2)) {
            wm4.d("SyncSnoreEnvNoise", "setPOJO list is empty");
            return;
        }
        long dataTimestamp = list2.get(0).getDataTimestamp();
        long dataTimestamp2 = list2.get(0).getDataTimestamp();
        for (DBSnoreEnvNoise dBSnoreEnvNoise : list2) {
            dataTimestamp = Math.min(dBSnoreEnvNoise.getDataTimestamp(), dataTimestamp);
            dataTimestamp2 = Math.max(dBSnoreEnvNoise.getDataTimestamp(), dataTimestamp2);
        }
        SnoreEnvNoisePOJO snoreEnvNoisePOJO = new SnoreEnvNoisePOJO();
        snoreEnvNoisePOJO.setClientId(list2.get(0).getDeviceUniqueId());
        snoreEnvNoisePOJO.setStartTimestamp(dataTimestamp);
        snoreEnvNoisePOJO.setEndTimestamp(dataTimestamp2);
        snoreEnvNoisePOJO.setEnvNoiseDataList(m0(list2, dataTimestamp));
        list.add(snoreEnvNoisePOJO);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSnoreEnvNoise", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jN0 = n0();
        final long[] jArr = {jN0};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jN0, 0);
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarL = p0().l(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew);
        Objects.requireNonNull(ocdVarL);
        ocdVarL.D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.cdm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ldm.g0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ddm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ldm.Z((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.edm
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return ldm.Y(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.fdm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.gdm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.r0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.hdm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ldm.c0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.idm
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.s0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.jdm
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return ldm.f0((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.kdm
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.t0((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
        if (W(j)) {
            wm4.c("SyncSnoreEnvNoise", "pullDataByTime family start time is less!");
            return;
        }
        ocd<DBBaseResponse<List<SnoreEnvNoisePOJO>>> ocdVarH = p0().h(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(j, j2));
        Objects.requireNonNull(ocdVarH);
        ocdVarH.subscribe(new c(j, j2));
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "SNORE_ENV_NOISE";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncSnoreEnvNoise", "pushData() enter!");
        long dataTimestamp = 0;
        do {
            List<DBSnoreEnvNoise> listQ0 = q0(dataTimestamp);
            size = 0;
            if (l80.b(listQ0)) {
                wm4.c("SyncSnoreEnvNoise", "have not detail data to upload");
            } else {
                HashMap<String, List<DBSnoreEnvNoise>> mapO0 = o0(listQ0);
                if (mapO0.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSnoreEnvNoise>> entry : mapO0.entrySet()) {
                    wm4.c("SyncSnoreEnvNoise", "pushData realCalculateData size need push days is:" + mapO0.size() + ", current date is:" + entry.getKey().split("_")[1]);
                    arrayList.addAll(v(entry.getValue(), 300));
                }
                int size2 = arrayList.size();
                while (size < size2) {
                    int i = size + 50;
                    v0(arrayList.subList(size, Math.min(i, size2)));
                    size = i;
                }
                size = listQ0.size();
                dataTimestamp = listQ0.get(size - 1).getDataTimestamp();
                wm4.c("SyncSnoreEnvNoise", "pushData startTimestamp:" + dataTimestamp);
            }
        } while (size >= 5000);
    }

    public final void x0(List<DBSnoreEnvNoise> list, SnoreEnvNoisePOJO snoreEnvNoisePOJO) {
        if (l80.b(snoreEnvNoisePOJO.getEnvNoiseDataList())) {
            wm4.d("SyncSnoreEnvNoise", "saveResult data list is empty");
            return;
        }
        String deviceId = snoreEnvNoisePOJO.getDeviceId();
        long startTimestamp = snoreEnvNoisePOJO.getStartTimestamp();
        long modifiedTimestamp = snoreEnvNoisePOJO.getModifiedTimestamp();
        for (SnoreEnvNoisePOJO.NoiseListBean noiseListBean : snoreEnvNoisePOJO.getEnvNoiseDataList()) {
            if (cgl.K(Integer.valueOf(noiseListBean.getNoiseValue()))) {
                wm4.c("SyncSnoreEnvNoise", "save result data is out of range, value:" + noiseListBean.getNoiseValue());
            } else {
                DBSnoreEnvNoise dBSnoreEnvNoise = new DBSnoreEnvNoise();
                dBSnoreEnvNoise.setSsoid(this.b);
                dBSnoreEnvNoise.setDeviceUniqueId(deviceId);
                dBSnoreEnvNoise.setDataTimestamp(noiseListBean.getStartTimeOffset() + startTimestamp);
                dBSnoreEnvNoise.setValue(Integer.valueOf(noiseListBean.getNoiseValue()));
                dBSnoreEnvNoise.setDisplay(1);
                dBSnoreEnvNoise.setSyncStatus(1);
                dBSnoreEnvNoise.setModifiedTimestamp(modifiedTimestamp);
                list.add(dBSnoreEnvNoise);
            }
        }
    }
}
