package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbBuff;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.OsaResultPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.QueryUserFileRsp;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class drd extends t2m<PullSportHealthDataRspBody<OsaResultPOJO>> {
    public static CopyOnWriteArrayList<Long> s;
    public final aqd o;
    public final ypj p;
    public final hxn q;
    public final ljj r;

    public class a implements bed<DBBaseResponse<List<OsaResultPOJO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<List<OsaResultPOJO>> dBBaseResponse) {
            wm4.a("OsaResultData", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("OsaResultData", "onComplete enter!");
            drd.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("OsaResultData", "onError: " + th.getMessage());
            drd.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("OsaResultData", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody pushSportHealthDataRspBody) {
            wm4.c("OsaResultData", "pushData success: " + pushSportHealthDataRspBody.getModifiedTime());
            drd.this.r0(this.i, pushSportHealthDataRspBody);
        }
    }

    public class c extends um4<List<QueryUserFileRsp>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("OsaResultData", "queryUserFiles onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<QueryUserFileRsp> list) {
            wm4.c("OsaResultData", "queryUserFiles onSuccess");
            wm4.a("OsaResultData", "queryUserFiles onSuccess result is " + list);
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            Iterator<QueryUserFileRsp> it = list.iterator();
            while (it.hasNext()) {
                DBSnoreDbFileInfo dBSnoreDbFileInfo = (DBSnoreDbFileInfo) nk8.a(it.next().getFileRemark(), DBSnoreDbFileInfo.class);
                wm4.a("OsaResultData", "queryUserFiles dbSnoreDbFileInfo is " + dBSnoreDbFileInfo);
                if (dBSnoreDbFileInfo != null) {
                    dBSnoreDbFileInfo.setDisplay(1);
                    dBSnoreDbFileInfo.setSyncStatus(1);
                    dBSnoreDbFileInfo.setSsoid(drd.this.b);
                    copyOnWriteArrayList.add(dBSnoreDbFileInfo);
                }
            }
            wm4.a("OsaResultData", "queryUserFiles dbSnoreDbFileInfoList is " + copyOnWriteArrayList);
            drd.this.r.a(copyOnWriteArrayList);
        }
    }

    public drd(DataSyncOption dataSyncOption) {
        super(dataSyncOption);
        this.o = this.d.i0();
        this.p = new ypj();
        this.q = new hxn();
        this.r = this.d.H0();
        s = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean Z(DBBaseResponse dBBaseResponse) {
        wm4.c("OsaResultData", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ udd a0(List list) {
        wm4.c("OsaResultData", "unSync versionList: " + s.toString());
        return ocd.X(s);
    }

    public static /* synthetic */ boolean b0(DBBaseResponse dBBaseResponse) {
        wm4.c("OsaResultData", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean c0(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ boolean e0(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("OsaResultData", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new crd())).longValue();
        return true;
    }

    private long l0() {
        return Math.max(this.o.c(this.b), getEarliestVersion());
    }

    private erd m0() {
        return (erd) k3h.b(erd.class);
    }

    private List<DBOsaResult> n0(int i) {
        List<DBOsaResult> listF = this.o.f(i, h55.i(System.currentTimeMillis()), 200, 0, this.b);
        wm4.a("OsaResultData", "getUploadData ssoid: " + this.b);
        return listF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(List list) throws Throwable {
        if (!l80.b(list)) {
            wm4.c("OsaResultData", "unSync versionList: " + list);
            wm4.c("OsaResultData", "old unSync versionList: " + s);
            l(list, s);
        }
        n2m.b(m(), s, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd p0(Long l) throws Throwable {
        wm4.c("OsaResultData", "pull data by version start!");
        return m0().e(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(DBBaseResponse dBBaseResponse) throws Throwable {
        w0((List) dBBaseResponse.getBody());
        s.remove(Long.valueOf(((OsaResultPOJO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), s, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r0(List<DBOsaResult> list, PushSportHealthDataRspBody pushSportHealthDataRspBody) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        int date = list.get(0).getDate();
        for (DBOsaResult dBOsaResult : list) {
            concurrentHashMap.put(dBOsaResult.getDate() + "_" + dBOsaResult.getVersion(), dBOsaResult);
            copyOnWriteArrayList.add(Integer.valueOf(dBOsaResult.getDate()));
            if (dBOsaResult.getDate() > date) {
                date = dBOsaResult.getDate();
            }
        }
        List<DBOsaResult> listH = this.o.h(copyOnWriteArrayList, this.b);
        for (DBOsaResult dBOsaResult2 : listH) {
            if (dBOsaResult2.getDate() == date) {
                if (v0(dBOsaResult2, (DBOsaResult) concurrentHashMap.get(dBOsaResult2.getDate() + "_" + dBOsaResult2.getVersion()))) {
                    dBOsaResult2.setSyncStatus(1);
                    dBOsaResult2.setUpdated(0);
                }
            }
            dBOsaResult2.setModifiedTimestamp(pushSportHealthDataRspBody.getModifiedTime());
        }
        this.o.b(listH);
    }

    private void s0(List<DBOsaResult> list) {
        wm4.c("OsaResultData", "pushData start!");
        wm4.a("OsaResultData", "pushData resReq: " + list.toString());
        ArrayList arrayList = new ArrayList();
        Iterator<DBOsaResult> it = list.iterator();
        while (it.hasNext()) {
            y0(arrayList, it.next());
        }
        m0().b(arrayList).subscribe(new b(list));
    }

    private void w0(List<OsaResultPOJO> list) {
        if (l80.b(list)) {
            wm4.d("OsaResultData", "saveDownloadData data is null or empty!");
            return;
        }
        List<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        List<DBOsaResult> arrayList = new ArrayList<>();
        for (OsaResultPOJO osaResultPOJO : list) {
            x0(arrayList, osaResultPOJO);
            SnoreResultBean snoreResultBean = (SnoreResultBean) nk8.a(cgl.N(osaResultPOJO.getSnoreResultBean()), SnoreResultBean.class);
            if (snoreResultBean != null) {
                snoreResultBean.setSsoid(this.b);
                List<SnoreDbBuff> snoreDbBuff = snoreResultBean.getSnoreDbBuff();
                if (!l80.b(snoreDbBuff)) {
                    Iterator<SnoreDbBuff> it = snoreDbBuff.iterator();
                    while (it.hasNext()) {
                        it.next().setSsoid(this.b);
                    }
                }
                this.p.c(Collections.singletonList(snoreResultBean));
            }
            List<TypicalFragmentBean> listD = nk8.d(cgl.N(osaResultPOJO.getTypicalFragmentBeanList()), TypicalFragmentBean.class);
            ArrayList arrayList2 = new ArrayList();
            if (!l80.b(listD)) {
                for (TypicalFragmentBean typicalFragmentBean : listD) {
                    typicalFragmentBean.setSsoid(this.b);
                    arrayList2.add(typicalFragmentBean);
                }
                this.q.c(arrayList2);
            }
            List<String> listG = this.r.g(this.b, osaResultPOJO.getDate());
            List<String> listD2 = nk8.d(osaResultPOJO.getSnoreFileDataIdList(), String.class);
            if (!l80.b(listD2)) {
                for (String str : listD2) {
                    if (l80.b(listG) || !listG.contains(str)) {
                        copyOnWriteArrayList.add(str);
                    }
                }
            }
        }
        List<String> listH = this.r.h(this.b, 0);
        if (!l80.b(listH)) {
            copyOnWriteArrayList.addAll(listH);
        }
        u0(copyOnWriteArrayList);
        this.o.a(arrayList);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        final int[] iArr = {0};
        long jL0 = l0();
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jL0, 0);
        final long[] jArr = {jL0};
        m0().i(getVirtualSsoid(), getEncryptedFriendSsoid(), pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.tqd
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return drd.e0(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.uqd
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return drd.b0((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.vqd
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return drd.c0(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.wqd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.xqd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.o0((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.yqd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return drd.a0((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.zqd
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.p0((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.ard
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return drd.Z((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.brd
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
        return "OSA_RESULT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("OsaResultData", "pushData() enter!");
        z0();
        t0();
        int i2 = 20190101;
        do {
            List<DBOsaResult> listN0 = n0(i2);
            if (l80.b(listN0)) {
                wm4.c("OsaResultData", "have not osa result data to upload");
                i = 0;
            } else {
                Iterator it = v(listN0, 30).iterator();
                while (it.hasNext()) {
                    s0((List) it.next());
                }
                int size = listN0.size();
                int date = listN0.get(size - 1).getDate();
                wm4.c("OsaResultData", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 200);
    }

    public final void t0() {
        try {
            List<String> listK = this.o.k(this.b);
            if (l80.b(listK)) {
                return;
            }
            List<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            Iterator<String> it = listK.iterator();
            while (it.hasNext()) {
                List listD = nk8.d(it.next(), String.class);
                if (!l80.b(listD)) {
                    copyOnWriteArrayList.addAll(listD);
                }
            }
            wm4.c("OsaResultData", "queryFiles(), idList size:" + copyOnWriteArrayList.size());
            u0(copyOnWriteArrayList);
        } catch (Exception e) {
            wm4.b("OsaResultData", "queryFiles() e:" + e.getMessage());
        }
    }

    public void u0(List<String> list) {
        if (l80.b(list)) {
            wm4.d("OsaResultData", "queryUserFiles clientFileId is null or empty");
            return;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("clientFileIdList", list);
        ((zjj) k3h.b(zjj.class)).a(concurrentHashMap).D0(s2m.b()).subscribe(new c());
    }

    public final boolean v0(DBOsaResult dBOsaResult, DBOsaResult dBOsaResult2) {
        return dBOsaResult2 != null && dBOsaResult.getOsaLevel() == dBOsaResult2.getOsaLevel();
    }

    public final void x0(List<DBOsaResult> list, OsaResultPOJO osaResultPOJO) {
        DBOsaResult dBOsaResult = new DBOsaResult();
        dBOsaResult.setSsoid(this.b);
        dBOsaResult.setDate(osaResultPOJO.getDate());
        dBOsaResult.setTimezone(osaResultPOJO.getTimeZone());
        dBOsaResult.setFirstSleepTime(osaResultPOJO.getFirstSleepTime());
        dBOsaResult.setLastSleepTime(osaResultPOJO.getLastSleepTime());
        dBOsaResult.setFirstSpo2Time(osaResultPOJO.getFirstSpo2Time());
        dBOsaResult.setLastSpo2Time(osaResultPOJO.getLastSpo2Time());
        dBOsaResult.setFirstHrvTime(osaResultPOJO.getFirstHrvTime());
        dBOsaResult.setLastHrvTime(osaResultPOJO.getLastHrvTime());
        dBOsaResult.setFirstSnoreInfoTime(osaResultPOJO.getFirstSnoreInfoTime());
        dBOsaResult.setLastSnoreInfoTime(osaResultPOJO.getLastSnoreInfoTime());
        dBOsaResult.setRecordTimeInterval(nk8.g(osaResultPOJO.getSnoreOperationTimeList()));
        dBOsaResult.setOsaLevel((byte) osaResultPOJO.getOsaLevel());
        dBOsaResult.setSnoreResultBean(osaResultPOJO.getSnoreResultBean());
        dBOsaResult.setTypicalFragmentBeanList(osaResultPOJO.getTypicalFragmentBeanList());
        dBOsaResult.setTypicalFragmentNum((byte) osaResultPOJO.getTypicalFragmentNum());
        dBOsaResult.setOsaFeature(nk8.g(osaResultPOJO.getOsaFeatureList()));
        dBOsaResult.setSleepBreathType(osaResultPOJO.getSleepBreathType());
        dBOsaResult.setInvalidSpo2Ratio(osaResultPOJO.getInvalidSpo2ratio());
        dBOsaResult.setSnoreRatio(osaResultPOJO.getSnoreRatio());
        dBOsaResult.setExtension(osaResultPOJO.getExtension());
        dBOsaResult.setSyncStatus(1);
        dBOsaResult.setModifiedTimestamp(osaResultPOJO.getModifiedTimestamp());
        dBOsaResult.setUpdated(osaResultPOJO.getUpdated());
        dBOsaResult.setVersion(osaResultPOJO.getVersion());
        dBOsaResult.setSnoreFileDataIdList(osaResultPOJO.getSnoreFileDataIdList());
        dBOsaResult.setAhi(Float.valueOf((float) osaResultPOJO.getAhi()));
        dBOsaResult.setFromType(osaResultPOJO.getFromType());
        dBOsaResult.setSilencedRatio(osaResultPOJO.getSilencedRatio());
        dBOsaResult.setSilencedTime(osaResultPOJO.getSilencedTime());
        list.add(dBOsaResult);
    }

    public final void y0(List<OsaResultPOJO> list, DBOsaResult dBOsaResult) {
        OsaResultPOJO osaResultPOJO = new OsaResultPOJO();
        osaResultPOJO.setDeviceUniqueId(dBOsaResult.getDeviceUniqueId());
        osaResultPOJO.setDate(dBOsaResult.getDate());
        osaResultPOJO.setSnoreFileDataIdList(dBOsaResult.getSnoreFileDataIdList());
        osaResultPOJO.setOsaLevel(dBOsaResult.getOsaLevel());
        osaResultPOJO.setTimeZone(dBOsaResult.getTimezone());
        osaResultPOJO.setFirstSleepTime(dBOsaResult.getFirstSleepTime());
        osaResultPOJO.setLastSleepTime(dBOsaResult.getLastSleepTime());
        osaResultPOJO.setFirstSpo2Time(dBOsaResult.getFirstSpo2Time());
        osaResultPOJO.setLastSpo2Time(dBOsaResult.getLastSpo2Time());
        osaResultPOJO.setFirstHrvTime(dBOsaResult.getFirstHrvTime());
        osaResultPOJO.setLastHrvTime(dBOsaResult.getLastHrvTime());
        osaResultPOJO.setFirstSnoreInfoTime(dBOsaResult.getFirstSnoreInfoTime());
        osaResultPOJO.setLastSnoreInfoTime(dBOsaResult.getLastSnoreInfoTime());
        List<DBSnoreDbBuff> listE = this.d.G0().e(this.b, dBOsaResult.getDate(), dBOsaResult.getDate());
        SnoreResultBean snoreResultBean = (SnoreResultBean) nk8.a(cgl.N(dBOsaResult.getSnoreResultBean()), SnoreResultBean.class);
        if (snoreResultBean != null) {
            snoreResultBean.setSnoreDbBuff(i25.a.H(listE));
        }
        osaResultPOJO.setSnoreResultBean(cgl.h(nk8.g(snoreResultBean)));
        osaResultPOJO.setTypicalFragmentBeanList(dBOsaResult.getTypicalFragmentBeanList());
        osaResultPOJO.setTypicalFragmentNum(dBOsaResult.getTypicalFragmentNum());
        osaResultPOJO.setSleepBreathType(dBOsaResult.getSleepBreathType());
        osaResultPOJO.setInvalidSpo2ratio(dBOsaResult.getInvalidSpo2Ratio());
        osaResultPOJO.setSnoreRatio(dBOsaResult.getSnoreRatio());
        osaResultPOJO.setOsaFeatureList(nk8.d(dBOsaResult.getOsaFeature(), Double.class));
        osaResultPOJO.setExtension(dBOsaResult.getExtension());
        osaResultPOJO.setUpdated(dBOsaResult.getUpdated());
        osaResultPOJO.setVersion(dBOsaResult.getVersion());
        osaResultPOJO.setSnoreOperationTimeList(nk8.d(dBOsaResult.getRecordTimeInterval(), OsaResultPOJO.SnoreOperationTimeListBean.class));
        if (dBOsaResult.getAhi() != null) {
            osaResultPOJO.setAhi(dBOsaResult.getAhi().doubleValue());
        }
        osaResultPOJO.setFromType(dBOsaResult.getFromType());
        osaResultPOJO.setSilencedRatio(dBOsaResult.getSilencedRatio());
        osaResultPOJO.setSilencedTime(dBOsaResult.getSilencedTime());
        wm4.a("OsaResultData", "setOsaResultPOJO:" + osaResultPOJO);
        list.add(osaResultPOJO);
    }

    public final void z0() {
    }
}
