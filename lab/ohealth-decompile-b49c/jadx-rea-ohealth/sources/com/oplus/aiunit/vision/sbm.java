package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.newsleep.SleepAdvicePOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\"J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020-2\u0006\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b.\u0010/J+\u00102\u001a\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f002\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/sbm;", "Lcom/oplus/aiunit/vision/t2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/newsleep/SleepAdvicePOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/mfj;", "h0", "()Lcom/oplus/aiunit/vision/mfj;", "", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepAdvice;", "list", "", "n0", "(Ljava/util/List;)V", "", "startTime", "o0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", TtmlNode.TAG_BODY, "i0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "g0", "()J", "result", "s0", "q0", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "endTime", "c", "(JJ)V", "pojoList", "data", "t0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepAdvice;)V", "oldData", "newData", "", "p0", "(Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepAdvice;Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepAdvice;)Z", "", "dbDataList", "r0", "(Ljava/util/Map;Lcom/heytap/databaseengineservice/sync/responsebean/newsleep/SleepAdvicePOJO;)V", "Lcom/oplus/aiunit/vision/dri;", "o", "Lcom/oplus/aiunit/vision/dri;", "mDao", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSleepAdvice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSleepAdvice.kt\ncom/heytap/databaseengineservice/sync/syncdata/newsleep/SyncSleepAdvice\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,249:1\n1869#2,2:250\n*S KotlinDebug\n*F\n+ 1 SyncSleepAdvice.kt\ncom/heytap/databaseengineservice/sync/syncdata/newsleep/SyncSleepAdvice\n*L\n149#1:250,2\n*E\n"})
/* loaded from: classes8.dex */
public final class sbm extends t2m<List<SleepAdvicePOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final dri mDao;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/sbm$b", "Lcom/oplus/aiunit/vision/um4;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/newsleep/SleepAdvicePOJO;", "result", "", "e", "(Ljava/util/List;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<List<? extends SleepAdvicePOJO>> {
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
            wm4.b("SyncSleepAdvice", "pullDataByTime onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(List<SleepAdvicePOJO> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSleepAdvice", "pullDataByTime success!");
            sbm.this.s0(result);
            sbm.this.q0(result);
            sbm.this.c.a(this.j, this.k);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/sbm$c", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBSleepAdvice> j;

        public c(List<DBSleepAdvice> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSleepAdvice", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            wm4.c("SyncSleepAdvice", "pushData success: " + result.getModifiedTime());
            sbm.this.i0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sbm(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        dri driVarW0 = this.d.w0();
        Intrinsics.checkNotNullExpressionValue(driVarW0, "sleepAdviceDao(...)");
        this.mDao = driVarW0;
    }

    private final long g0() {
        dri driVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(driVar.h(ssoid, w(), System.currentTimeMillis()), getEarliestVersion());
    }

    private final mfj h0() {
        Object objB = k3h.b(mfj.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (mfj) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(List<DBSleepAdvice> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (DBSleepAdvice dBSleepAdvice : list) {
            concurrentHashMap.put(dBSleepAdvice.getDataClient() + "_" + dBSleepAdvice.getDataTimestamp(), dBSleepAdvice);
            copyOnWriteArrayList.add(Long.valueOf(dBSleepAdvice.getDataTimestamp()));
        }
        dri driVar = this.mDao;
        List<Long> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepAdvice> listI = driVar.i(listDistinct, ssoid);
        for (DBSleepAdvice dBSleepAdvice2 : listI) {
            if (p0(dBSleepAdvice2, (DBSleepAdvice) concurrentHashMap.get(dBSleepAdvice2.getDataClient() + "_" + dBSleepAdvice2.getDataTimestamp()))) {
                dBSleepAdvice2.setSyncStatus(1);
            }
            dBSleepAdvice2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBSleepAdvice2.getModifiedTimestamp());
        }
        this.mDao.b(listI);
    }

    public static final ocd j0(sbm sbmVar, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ocd<DBBaseResponse<VersionListRspBodyNewModify>> ocdVarJ = sbmVar.h0().j(sbmVar.getVirtualSsoid(), sbmVar.getEncryptedFriendSsoid(), it);
        Intrinsics.checkNotNullExpressionValue(ocdVarJ, "querySleepAdviceVersionList(...)");
        return ocdVarJ;
    }

    public static final ocd k0(sbm sbmVar, long j, long j2) {
        ocd<DBBaseResponse<List<SleepAdvicePOJO>>> ocdVarB = sbmVar.h0().b(sbmVar.getVirtualSsoid(), sbmVar.getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j));
        Intrinsics.checkNotNullExpressionValue(ocdVarB, "querySleepAdvice(...)");
        return ocdVarB;
    }

    public static final Unit l0(sbm sbmVar, List response) {
        Intrinsics.checkNotNullParameter(response, "response");
        sbmVar.q0(response);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SleepAdvicePOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void n0(List<DBSleepAdvice> list) {
        wm4.c("SyncSleepAdvice", "pushData start!");
        wm4.a("SyncSleepAdvice", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepAdvice> it = list.iterator();
        while (it.hasNext()) {
            t0(arrayList, it.next());
        }
        h0().c(arrayList).D0(s2m.INSTANCE.a()).subscribe(new c(list));
    }

    private final List<DBSleepAdvice> o0(long startTime) {
        dri driVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepAdvice> listE = driVar.e(startTime, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncSleepAdvice", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(List<SleepAdvicePOJO> body) {
        if (body.isEmpty()) {
            wm4.d("SyncSleepAdvice", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSleepAdvice", "saveDownloadData list:" + body);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (SleepAdvicePOJO sleepAdvicePOJO : body) {
            r0(concurrentHashMap, sleepAdvicePOJO);
            copyOnWriteArrayList.add(Long.valueOf(sleepAdvicePOJO.getDataCreatedTimestamp()));
        }
        dri driVar = this.mDao;
        List<Long> listDistinct = CollectionsKt.distinct(copyOnWriteArrayList);
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        for (DBSleepAdvice dBSleepAdvice : driVar.i(listDistinct, ssoid)) {
            if (!p0(dBSleepAdvice, concurrentHashMap.get(dBSleepAdvice.getDataClient() + "_" + dBSleepAdvice.getDataTimestamp())) && dBSleepAdvice.getSyncStatus() == 0) {
                wm4.c("SyncSleepAdvice", "save download data, local has same client new data, k:" + dBSleepAdvice.getDataClient() + "_" + dBSleepAdvice.getDataTimestamp());
                DBSleepAdvice dBSleepAdvice2 = concurrentHashMap.get(dBSleepAdvice.getDataClient() + "_" + dBSleepAdvice.getDataTimestamp());
                dBSleepAdvice.setModifiedTimestamp(dBSleepAdvice2 != null ? dBSleepAdvice2.getModifiedTimestamp() : dBSleepAdvice.getModifiedTimestamp());
                concurrentHashMap.put(dBSleepAdvice.getDataClient() + "_" + dBSleepAdvice.getDataTimestamp(), dBSleepAdvice);
            }
        }
        this.mDao.a(CollectionsKt.distinct(concurrentHashMap.values()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(List<SleepAdvicePOJO> result) {
        Iterator<SleepAdvicePOJO> it = result.iterator();
        while (it.hasNext()) {
            it.next().setModifiedTimestamp(0L);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSleepAdvice", "pullDataByVersion begin!");
        SyncData.M(this, g0(), new Function1() { // from class: com.oplus.aiunit.vision.obm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sbm.j0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.pbm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return sbm.k0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.qbm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sbm.l0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.rbm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sbm.m0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        if (W(startTime)) {
            wm4.c("SyncSleepAdvice", "pullDataByTime family start time is less!");
        } else {
            h0().q(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullSportHealthDataTimeParams(startTime, endTime)).subscribe(new b(startTime, endTime));
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SLEEP_ADVICE";
    }

    public final boolean p0(DBSleepAdvice oldData, DBSleepAdvice newData) {
        return newData != null && oldData.getBedtime() == newData.getBedtime() && oldData.getOutBedtime() == newData.getOutBedtime() && oldData.getDuration() == newData.getDuration() && oldData.getBurden() == newData.getBurden();
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepAdvice", "pushData() enter!");
        long j = 0;
        do {
            List<DBSleepAdvice> listO0 = o0(j);
            if (listO0.isEmpty()) {
                wm4.c("SyncSleepAdvice", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listO0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    n0((List) it.next());
                }
                int size = listO0.size();
                long startTimestamp = listO0.get(size - 1).getStartTimestamp();
                wm4.c("SyncSleepAdvice", "pushData startTimestamp:" + startTimestamp);
                i = size;
                j = startTimestamp;
            }
        } while (i >= 5000);
    }

    public final void r0(Map<String, DBSleepAdvice> dbDataList, SleepAdvicePOJO data) {
        String str = this.b;
        String str2 = data.getDataClient() + "_" + data.getDataCreatedTimestamp();
        DBSleepAdvice dBSleepAdvice = new DBSleepAdvice();
        Intrinsics.checkNotNull(str);
        dBSleepAdvice.setSsoid(str);
        String dataClient = data.getDataClient();
        if (dataClient == null) {
            dataClient = "";
        }
        dBSleepAdvice.setDataClient(dataClient);
        dBSleepAdvice.setDataTimestamp(data.getDataCreatedTimestamp());
        dBSleepAdvice.setBedtime(data.getBedtime());
        dBSleepAdvice.setOutBedtime(data.getOutBedtime());
        dBSleepAdvice.setDuration(data.getDuration());
        dBSleepAdvice.setBurden(data.getBurden());
        dBSleepAdvice.setSyncStatus(1);
        dBSleepAdvice.setModifiedTimestamp(data.getModifiedTimestamp());
        dbDataList.put(str2, dBSleepAdvice);
    }

    public final void t0(List<SleepAdvicePOJO> pojoList, DBSleepAdvice data) {
        SleepAdvicePOJO sleepAdvicePOJO = new SleepAdvicePOJO();
        sleepAdvicePOJO.setDataClient(data.getDataClient());
        sleepAdvicePOJO.setDataCreatedTimestamp(data.getDataTimestamp());
        sleepAdvicePOJO.setBedtime(data.getBedtime());
        sleepAdvicePOJO.setOutBedtime(data.getOutBedtime());
        sleepAdvicePOJO.setDuration(data.getDuration());
        sleepAdvicePOJO.setBurden(data.getBurden());
        sleepAdvicePOJO.setModifiedTimestamp(data.getModifiedTimestamp());
        pojoList.add(sleepAdvicePOJO);
    }
}
