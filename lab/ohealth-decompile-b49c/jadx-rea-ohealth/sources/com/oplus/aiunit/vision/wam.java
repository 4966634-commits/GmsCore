package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.heytap.databaseengineservice.db.table.relax.DBRelax;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBodyNew;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.syncdata.relax.CloudRelaxPOVO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class wam extends v8 {
    public static CopyOnWriteArrayList<Long> h;
    public final fsg f = this.d.s0();
    public final stg g = new stg();

    public class a implements bed<DBBaseResponse<List<CloudRelaxPOVO>>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(DBBaseResponse<List<CloudRelaxPOVO>> dBBaseResponse) {
            wm4.a("SyncRelaxDetail", "onNext pullSportHealthDetailDataRspBody: " + dBBaseResponse);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            wm4.c("SyncRelaxDetail", "onComplete enter!");
            wam.this.x();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            wm4.b("SyncRelaxDetail", "onError: " + th.getMessage());
            wam.this.s();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            wm4.a("SyncRelaxDetail", "onSubscribe: " + aVar);
        }
    }

    public class b extends um4<PushSportHealthDataRspBodyNew> {
        public final /* synthetic */ List i;

        public b(List list) {
            this.i = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable th, String str) {
            wm4.b("SyncRelaxDetail", "pushData onFailure: " + str);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBodyNew pushSportHealthDataRspBodyNew) {
            wm4.c("SyncRelaxDetail", "pushData success: " + pushSportHealthDataRspBodyNew.getModifiedTimestamp());
            wam.this.R(this.i, pushSportHealthDataRspBodyNew);
        }
    }

    public wam() {
        h = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    public static /* synthetic */ boolean B(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncRelaxDetail", "pull data errCode: " + dBBaseResponse.getErrorCode());
        return (dBBaseResponse.getErrorCode() != 0 || dBBaseResponse.getBody() == null || ((List) dBBaseResponse.getBody()).isEmpty()) ? false : true;
    }

    public static /* synthetic */ boolean C(int[] iArr, PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew, long[] jArr) {
        if (iArr[0] <= 0) {
            return true;
        }
        pullHealthDataVersionParamsNew.setModifiedTimestamp(jArr[0]);
        return false;
    }

    public static /* synthetic */ udd D(List list) {
        wm4.c("SyncRelaxDetail", "old unSync versionList: " + h.toString());
        return ocd.X(h);
    }

    public static /* synthetic */ boolean F(int[] iArr, long[] jArr, DBBaseResponse dBBaseResponse) {
        iArr[0] = 0;
        if (dBBaseResponse.getBody() == null || l80.b(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList())) {
            wm4.c("SyncRelaxDetail", "version list body is null!");
            return false;
        }
        iArr[0] = ((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getHasMore();
        jArr[0] = ((Long) Collections.max(((VersionListRspBodyNewModify) dBBaseResponse.getBody()).getModifiedTimestampList(), new wzl())).longValue();
        return true;
    }

    private long K() {
        return this.f.c(this.b);
    }

    private List<DBRelax> N(long j) {
        List<DBRelax> listE = this.f.e(j, System.currentTimeMillis(), 200, 0, this.b);
        wm4.a("SyncRelaxDetail", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(List list) throws Throwable {
        if (!l80.b(list)) {
            l(list, h);
        }
        n2m.b(m(), h, this.b);
        wm4.c("SyncRelaxDetail", "old unSync versionList: " + h.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ udd P(Long l) throws Throwable {
        wm4.c("SyncRelaxDetail", "pull data by version start!");
        return M().a(new PullHealthDataVersionParams(l.longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(DBBaseResponse dBBaseResponse) throws Throwable {
        T((List) dBBaseResponse.getBody());
        h.remove(Long.valueOf(((CloudRelaxPOVO) ((List) dBBaseResponse.getBody()).get(0)).getModifiedTimestamp()));
        n2m.b(m(), h, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(List<DBRelax> list, PushSportHealthDataRspBodyNew pushSportHealthDataRspBodyNew) {
        for (DBRelax dBRelax : list) {
            dBRelax.setSsoid(this.b);
            dBRelax.setSyncStatus(1);
            dBRelax.setModifiedTimestamp(pushSportHealthDataRspBodyNew.getModifiedTimestamp());
            dBRelax.setUpdated(0);
        }
        this.f.b(list);
    }

    private void S(List<DBRelax> list) {
        wm4.c("SyncRelaxDetail", "pushData start");
        wm4.a("SyncRelaxDetail", "pushData resReq: " + list);
        M().b(L(list)).D0(s2m.b()).subscribe(new b(list));
    }

    private void T(List<CloudRelaxPOVO> list) {
        wm4.c("SyncRelaxDetail", "saveDownloadData enter!");
        if (l80.b(list)) {
            wm4.d("SyncRelaxDetail", "saveDownloadData data is null or empty!");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<CloudRelaxPOVO> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(J(it.next()));
        }
        this.g.a(arrayList);
        uck.b(1024).a(new CopyOnWriteArrayList(arrayList), false);
    }

    public static /* synthetic */ boolean y(DBBaseResponse dBBaseResponse) {
        wm4.c("SyncRelaxDetail", "get versionList errCode: " + dBBaseResponse.getErrorCode());
        return dBBaseResponse.getErrorCode() == 0 && dBBaseResponse.getBody() != null;
    }

    @NonNull
    public final DBRelax J(CloudRelaxPOVO cloudRelaxPOVO) {
        DBRelax dBRelax = new DBRelax();
        dBRelax.setClientDataId(cloudRelaxPOVO.getClientDataId());
        dBRelax.setSsoid(this.b);
        dBRelax.setDeviceUniqueId(cloudRelaxPOVO.getDeviceUniqueId());
        dBRelax.setStartTimestamp(cloudRelaxPOVO.getDataCreatedTimestamp());
        dBRelax.setRelaxDuration(cloudRelaxPOVO.getRelaxStressTotalTime());
        dBRelax.setMaxHeartRate(cloudRelaxPOVO.getMaxHeartRate());
        dBRelax.setMinHeartRate(cloudRelaxPOVO.getMinHeartRate());
        dBRelax.setStressValue(cloudRelaxPOVO.getStressValue());
        dBRelax.setPhysicalMental(cloudRelaxPOVO.getPhysicalMental());
        dBRelax.setPhysicalMentalState(cloudRelaxPOVO.getPhysicalMentalState());
        dBRelax.setType(cloudRelaxPOVO.getRelaxType());
        dBRelax.setSubType(cloudRelaxPOVO.getRelaxSubType());
        dBRelax.setHeartRateDetail(cloudRelaxPOVO.getHeartRateDetail());
        dBRelax.setExtension(cloudRelaxPOVO.getExtension());
        dBRelax.setDisplay(cloudRelaxPOVO.getDisplay());
        dBRelax.setSyncStatus(1);
        dBRelax.setModifiedTimestamp(cloudRelaxPOVO.getModifiedTimestamp());
        return dBRelax;
    }

    @NonNull
    public final List<CloudRelaxPOVO> L(List<DBRelax> list) {
        ArrayList arrayList = new ArrayList();
        for (DBRelax dBRelax : list) {
            CloudRelaxPOVO cloudRelaxPOVO = new CloudRelaxPOVO();
            cloudRelaxPOVO.setClientDataId(dBRelax.getClientDataId());
            cloudRelaxPOVO.setDeviceUniqueId(dBRelax.getDeviceUniqueId());
            cloudRelaxPOVO.setRelaxType(dBRelax.getType());
            cloudRelaxPOVO.setRelaxSubType(dBRelax.getSubType());
            cloudRelaxPOVO.setStressValue(dBRelax.getStressValue());
            if (dBRelax.getPhysicalMental() != null && dBRelax.getPhysicalMental().intValue() >= 0 && dBRelax.getPhysicalMental().intValue() <= 100) {
                cloudRelaxPOVO.setPhysicalMental(dBRelax.getPhysicalMental());
            }
            if (dBRelax.getPhysicalMentalState() != null && dBRelax.getPhysicalMentalState().intValue() >= 0 && dBRelax.getPhysicalMentalState().intValue() <= 4) {
                cloudRelaxPOVO.setPhysicalMentalState(dBRelax.getPhysicalMentalState());
            }
            cloudRelaxPOVO.setRelaxStressTotalTime(dBRelax.getRelaxDuration());
            cloudRelaxPOVO.setMaxHeartRate(dBRelax.getMaxHeartRate());
            cloudRelaxPOVO.setMinHeartRate(dBRelax.getMinHeartRate());
            cloudRelaxPOVO.setHeartRateDetail(dBRelax.getHeartRateDetail());
            cloudRelaxPOVO.setExtension(dBRelax.getExtension());
            cloudRelaxPOVO.setDataCreatedTimestamp(dBRelax.getStartTimestamp());
            cloudRelaxPOVO.setDisplay(dBRelax.getDisplay());
            cloudRelaxPOVO.setSyncStatus(dBRelax.getSyncStatus());
            arrayList.add(cloudRelaxPOVO);
        }
        return arrayList;
    }

    public final xam M() {
        return (xam) k3h.b(xam.class);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncRelaxDetail", "pullDataByVersion begin!");
        final int[] iArr = {0};
        long jK = K();
        final long[] jArr = {jK};
        final PullHealthDataVersionParamsNew pullHealthDataVersionParamsNew = new PullHealthDataVersionParamsNew(jK, 0);
        M().c(pullHealthDataVersionParamsNew).D0(s2m.b()).L(new vse() { // from class: com.oplus.aiunit.vision.nam
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return wam.F(iArr, jArr, (DBBaseResponse) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.oam
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return wam.y((DBBaseResponse) obj);
            }
        }).r0(new py1() { // from class: com.oplus.aiunit.vision.pam
            @Override // com.oplus.aiunit.vision.py1
            public final boolean getAsBoolean() {
                return wam.C(iArr, pullHealthDataVersionParamsNew, jArr);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.qam
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ocd.X(((VersionListRspBodyNewModify) ((DBBaseResponse) obj).getBody()).getModifiedTimestampList());
            }
        }).R0().k(new a04() { // from class: com.oplus.aiunit.vision.ram
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.O((List) obj);
            }
        }).p(new g98() { // from class: com.oplus.aiunit.vision.sam
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return wam.D((List) obj);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.tam
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.P((Long) obj);
            }
        }).L(new vse() { // from class: com.oplus.aiunit.vision.uam
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return wam.B((DBBaseResponse) obj);
            }
        }).E(new a04() { // from class: com.oplus.aiunit.vision.vam
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Q((DBBaseResponse) obj);
            }
        }).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long j, long j2) {
    }

    @Override // com.oplus.aiunit.vision.v8
    public String m() {
        return "RELAX_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncRelaxDetail", "pushData() enter!");
        long j = 0;
        do {
            List<DBRelax> listN = N(j);
            if (l80.b(listN)) {
                wm4.c("SyncRelaxDetail", "have not stat data to upload");
                i = 0;
            } else {
                Iterator it = v(listN, 300).iterator();
                while (it.hasNext()) {
                    S((List) it.next());
                }
                int size = listN.size();
                long startTimestamp = listN.get(size - 1).getStartTimestamp();
                wm4.c("SyncRelaxDetail", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 200);
    }
}
