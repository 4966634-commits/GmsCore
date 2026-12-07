package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSleepRRInterval;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SleepRRIntervalPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u000f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030%2\u0006\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0%2\u0006\u0010'\u001a\u00020\u0003H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/bdm;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SleepRRIntervalPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengineservice/db/table/DBSleepRRInterval;", "list", "", "h0", "(Ljava/util/List;)V", "result", "l0", TtmlNode.TAG_BODY, "j0", "", "startTimestamp", "i0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "c0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/mfj;", "b0", "()Lcom/oplus/aiunit/vision/mfj;", "", "pojoList", "data", "m0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/DBSleepRRInterval;)V", "dbDataList", "k0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/SleepRRIntervalPOJO;)V", "Lcom/oplus/aiunit/vision/l8j;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/l8j;", "mDao", "a0", "()J", "localMaxVersion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class bdm extends w2m<List<? extends SleepRRIntervalPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final l8j mDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/bdm$b", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SleepRRIntervalPOJO;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<List<? extends SleepRRIntervalPOJO>> {
        public final /* synthetic */ long j;
        public final /* synthetic */ long k;

        public b(long j, long j2) {
            this.j = j;
            this.k = j2;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSleepRRInterval", "pullDataByTime onFailure:" + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SleepRRIntervalPOJO> result) {
            wm4.c("SyncSleepRRInterval", "pullDataByTime success!");
            bdm.this.l0(result);
            bdm.this.j0(result);
            bdm.this.c.a(this.j, this.k);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/bdm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBSleepRRInterval> j;

        public c(List<DBSleepRRInterval> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSleepRRInterval", "pushData onFailure:" + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSleepRRInterval", "pushData success:" + result.getModifiedTime());
            bdm.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bdm(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        l8j l8jVarE0 = this.d.E0();
        Intrinsics.checkNotNullExpressionValue(l8jVarE0, "sleepRRIntervalDao(...)");
        this.mDao = l8jVarE0;
    }

    private final long a0() {
        l8j l8jVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return i(l8jVar.h(ssoid, w(), System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(List<DBSleepRRInterval> list, PushSportHealthDataRspBody body) {
        for (DBSleepRRInterval dBSleepRRInterval : list) {
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            dBSleepRRInterval.setSsoid(ssoid);
            dBSleepRRInterval.setSyncStatus(1);
            dBSleepRRInterval.setModifiedTimestamp(body.getModifiedTime());
        }
        this.mDao.b(list);
    }

    public static final ocd d0(bdm bdmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarU = bdmVar.b0().u(it);
        Intrinsics.checkNotNullExpressionValue(ocdVarU, "querySleepRRIntervalVersionList(...)");
        return ocdVarU;
    }

    public static final ocd e0(bdm bdmVar, long j, long j2) {
        ocd<DBBaseResponse<List<SleepRRIntervalPOJO>>> ocdVarE = bdmVar.b0().e(new PullHealthDataVersionParams(j));
        Intrinsics.checkNotNullExpressionValue(ocdVarE, "querySleepRRInterval(...)");
        return ocdVarE;
    }

    public static final Unit f0(bdm bdmVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bdmVar.j0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SleepRRIntervalPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void h0(List<DBSleepRRInterval> list) {
        wm4.c("SyncSleepRRInterval", "pushData start!");
        wm4.a("SyncSleepRRInterval", "pushData resReq:" + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepRRInterval> it = list.iterator();
        while (it.hasNext()) {
            m0(arrayList, it.next());
        }
        b0().d(arrayList).D0(s2m.INSTANCE.a()).subscribe(new c(list));
    }

    private final List<DBSleepRRInterval> i0(long startTimestamp) {
        l8j l8jVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepRRInterval> listE = l8jVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncSleepRRInterval", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(List<SleepRRIntervalPOJO> body) {
        List<SleepRRIntervalPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncSleepRRInterval", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSleepRRInterval", "saveDownloadData list:" + body);
        ArrayList arrayList = new ArrayList();
        Iterator<SleepRRIntervalPOJO> it = body.iterator();
        while (it.hasNext()) {
            k0(arrayList, it.next());
        }
        this.mDao.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(List<SleepRRIntervalPOJO> result) {
        List<SleepRRIntervalPOJO> list = result;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<SleepRRIntervalPOJO> it = result.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.xcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bdm.d0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ycm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return bdm.e0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.zcm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bdm.f0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.adm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bdm.g0((List) obj);
            }
        }, false, 32, null);
    }

    public final mfj b0() {
        Object objB = k3h.b(mfj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (mfj) objB;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        ocd<DBBaseResponse<List<SleepRRIntervalPOJO>>> ocdVarO = b0().o(new PullSportHealthDataTimeParams(startTime, endTime));
        Objects.requireNonNull(ocdVarO);
        ocdVarO.subscribe(new b(startTime, endTime));
    }

    public final void k0(List<DBSleepRRInterval> dbDataList, SleepRRIntervalPOJO data) {
        String str = this.b;
        DBSleepRRInterval dBSleepRRInterval = new DBSleepRRInterval();
        Intrinsics.checkNotNull(str);
        dBSleepRRInterval.setSsoid(str);
        String dataClient = data.getDataClient();
        if (dataClient == null) {
            dataClient = "";
        }
        dBSleepRRInterval.setDataClient(dataClient);
        dBSleepRRInterval.setDataCreatedTimestamp(data.getStartTimestamp());
        dBSleepRRInterval.setDataList(nk8.g(data.getRrIntervalDataList()));
        dBSleepRRInterval.setSyncStatus(1);
        dBSleepRRInterval.setModifiedTimestamp(data.getModifiedTimestamp());
        dbDataList.add(dBSleepRRInterval);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SLEEP_RR_INTERVAL";
    }

    public final void m0(List<SleepRRIntervalPOJO> pojoList, DBSleepRRInterval data) {
        SleepRRIntervalPOJO sleepRRIntervalPOJO = new SleepRRIntervalPOJO();
        sleepRRIntervalPOJO.setDataClient(data.getDataClient());
        sleepRRIntervalPOJO.setStartTimestamp(data.getDataCreatedTimestamp());
        sleepRRIntervalPOJO.setRrIntervalDataList(nk8.d(data.getDataList(), Integer.class));
        pojoList.add(sleepRRIntervalPOJO);
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepRRInterval", "pushData() enter!");
        long j = 0;
        do {
            List<DBSleepRRInterval> listI0 = i0(j);
            if (listI0.isEmpty()) {
                wm4.c("SyncSleepRRInterval", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listI0, 30);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    h0((List) it.next());
                }
                int size = listI0.size();
                long dataCreatedTimestamp = listI0.get(size - 1).getDataCreatedTimestamp();
                wm4.c("SyncSleepRRInterval", "pushData startTimestamp:" + dataCreatedTimestamp);
                i = size;
                j = dataCreatedTimestamp;
            }
        } while (i >= 5000);
    }
}
