package com.heytap.databaseengineservice.sync.syncdata;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SleepDayStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.oplus.aiunit.vision.e2j;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.n2m;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.s1j;
import com.oplus.aiunit.vision.s3j;
import com.oplus.aiunit.vision.t2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.z6j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 [2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\\B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J+\u0010\u001a\u001a\u00020\u000e2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ%\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u000bH\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010+\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b/\u00100J\u001e\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00101\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b4\u00105J&\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f022\u0006\u00101\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b6\u00105J&\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f022\u0006\u00108\u001a\u000207H\u0082@¢\u0006\u0004\b9\u0010:J$\u0010<\u001a\b\u0012\u0004\u0012\u00020.022\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\u001fH\u0082@¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000eH\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000eH\u0016¢\u0006\u0004\bC\u0010BJ\u001f\u0010F\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u0011H\u0016¢\u0006\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00110L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/SyncSleepDayStat;", "Lcom/oplus/aiunit/vision/t2m;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataRspBody;", "Lcom/heytap/databaseengineservice/sync/responsebean/SleepDayStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/oplus/aiunit/vision/e2j;", "j0", "()Lcom/oplus/aiunit/vision/e2j;", "", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;", "list", "", "o0", "(Ljava/util/List;)V", "", "i0", "()J", TtmlNode.TAG_BODY, "r0", "", "", "map", "data", "u0", "(Ljava/util/Map;Lcom/heytap/databaseengineservice/sync/responsebean/SleepDayStatPOJO;)V", "s0", "(Lcom/heytap/databaseengineservice/sync/responsebean/SleepDayStatPOJO;)V", "t0", "", "sleepDayStatPOJOList", "v0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;)V", "dataPojo", "", "h0", "(Lcom/heytap/databaseengineservice/sync/responsebean/SleepDayStatPOJO;)Z", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepPiece;", "pieceList", "k0", "(Ljava/util/List;)Z", "startDate", "q0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "l0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "version", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "n0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p0", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "m0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPOJOList", "w0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/s1j;", "o", "Lcom/oplus/aiunit/vision/s1j;", "sleepDayStatDao", "Ljava/util/concurrent/CopyOnWriteArrayList;", TtmlNode.TAG_P, "Ljava/util/concurrent/CopyOnWriteArrayList;", "sVersions", "Lkotlinx/coroutines/CoroutineScope;", "q", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/z6j;", "Lcom/oplus/aiunit/vision/z6j;", "sleepMainDataStore", "Lcom/oplus/aiunit/vision/s3j;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/s3j;", "sleepFrgDataStore", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSleepDayStat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSleepDayStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSleepDayStat\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1869#2:421\n1869#2,2:422\n1870#2:424\n1869#2,2:425\n1869#2,2:427\n1869#2,2:429\n1869#2,2:431\n*S KotlinDebug\n*F\n+ 1 SyncSleepDayStat.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSleepDayStat\n*L\n243#1:421\n245#1:422,2\n243#1:424\n267#1:425,2\n348#1:427,2\n360#1:429,2\n382#1:431,2\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncSleepDayStat extends t2m<PullSportHealthDataRspBody<SleepDayStatPOJO>> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final s1j sleepDayStatDao;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public CopyOnWriteArrayList<Long> sVersions;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final z6j sleepMainDataStore;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final s3j sleepFrgDataStore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSleepDayStat(@NotNull DataSyncOption option) {
        super(option);
        Intrinsics.checkNotNullParameter(option, "option");
        s1j s1jVarA0 = this.d.A0();
        Intrinsics.checkNotNullExpressionValue(s1jVarA0, "sleepDayStatDao(...)");
        this.sleepDayStatDao = s1jVarA0;
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("SleepDayStat")));
        this.sleepMainDataStore = new z6j();
        this.sleepFrgDataStore = new s3j();
        this.sVersions = new CopyOnWriteArrayList<>(n2m.a(m(), this.b));
    }

    private final long i0() {
        s1j s1jVar = this.sleepDayStatDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return RangesKt.coerceAtLeast(s1jVar.c(ssoid), getEarliestVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l0(List<DBSleepDayStat> list, PushSportHealthDataRspBody body) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        int date = list.get(0).getDate();
        for (DBSleepDayStat dBSleepDayStat : list) {
            concurrentHashMap.put(Integer.valueOf(dBSleepDayStat.getDate()), Integer.valueOf(dBSleepDayStat.getTotalSleepTime()));
            if (dBSleepDayStat.getDate() > date) {
                date = dBSleepDayStat.getDate();
            }
        }
        s1j s1jVar = this.sleepDayStatDao;
        List<Integer> list2 = CollectionsKt.toList(concurrentHashMap.keySet());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepDayStat> listL = s1jVar.l(list2, ssoid);
        for (DBSleepDayStat dBSleepDayStat2 : listL) {
            if (dBSleepDayStat2.getDate() == date) {
                int totalSleepTime = dBSleepDayStat2.getTotalSleepTime();
                Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(dBSleepDayStat2.getDate()));
                if (num != null && totalSleepTime == num.intValue()) {
                    dBSleepDayStat2.setSyncStatus(1);
                    dBSleepDayStat2.setUpdated(0);
                }
            }
            dBSleepDayStat2.setModifiedTimestamp(body != null ? body.getModifiedTime() : dBSleepDayStat2.getModifiedTimestamp());
        }
        this.sleepDayStatDao.b(listL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n0(long j, Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation) {
        return j0().b(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParamsNew(j, 0), continuation);
    }

    private final void o0(List<DBSleepDayStat> list) {
        wm4.c("SyncSleepDayStat", "pushData start!");
        wm4.a("SyncSleepDayStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepDayStat> it = list.iterator();
        while (it.hasNext()) {
            v0(arrayList, it.next());
        }
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncSleepDayStat$pushData$2(this, arrayList, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(List<SleepDayStatPOJO> body) {
        DBSleepDayStat dBSleepDayStat;
        if (body != null) {
            wm4.a("SyncSleepDayStat", "saveDownloadData list: " + body);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Iterator<SleepDayStatPOJO> it = body.iterator();
            while (it.hasNext()) {
                u0(concurrentHashMap, it.next());
            }
            wm4.a("SyncSleepDayStat", "saveDownloadData db list: " + CollectionsKt.distinct(concurrentHashMap.values()));
            s1j s1jVar = this.sleepDayStatDao;
            List<Integer> listDistinct = CollectionsKt.distinct(concurrentHashMap.keySet());
            String ssoid = this.b;
            Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
            for (DBSleepDayStat dBSleepDayStat2 : s1jVar.l(listDistinct, ssoid)) {
                if (concurrentHashMap.get(Integer.valueOf(dBSleepDayStat2.getDate())) != null && ((dBSleepDayStat = concurrentHashMap.get(Integer.valueOf(dBSleepDayStat2.getDate()))) == null || dBSleepDayStat2.getTotalSleepTime() != dBSleepDayStat.getTotalSleepTime())) {
                    if (dBSleepDayStat2.getSyncStatus() == 0 || dBSleepDayStat2.getUpdated() > 0) {
                        wm4.c("SyncSleepDayStat", "save download data, local has same client new data, k:" + dBSleepDayStat2.getDate());
                        DBSleepDayStat dBSleepDayStat3 = concurrentHashMap.get(Integer.valueOf(dBSleepDayStat2.getDate()));
                        dBSleepDayStat2.setModifiedTimestamp(dBSleepDayStat3 != null ? dBSleepDayStat3.getModifiedTimestamp() : dBSleepDayStat2.getModifiedTimestamp());
                        concurrentHashMap.put(Integer.valueOf(dBSleepDayStat2.getDate()), dBSleepDayStat2);
                    }
                }
            }
            this.sleepDayStatDao.a(CollectionsKt.distinct(concurrentHashMap.values()));
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        wm4.c("SyncSleepDayStat", "pullDataByVersion begin!");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = i0();
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncSleepDayStat$pullDataByVersion$1(intRef, this, new ArrayList(), longRef, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncSleepDayStat$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), null), 3, null);
    }

    public final boolean h0(SleepDayStatPOJO dataPojo) {
        List<SleepPiece> sleepUnitDataList;
        if (dataPojo.getDate() > h55.i(System.currentTimeMillis())) {
            return false;
        }
        SleepMainData sleepMainData = dataPojo.getSleepMainData();
        if (sleepMainData != null && (sleepUnitDataList = sleepMainData.getSleepUnitDataList()) != null && k0(sleepUnitDataList)) {
            return false;
        }
        Iterator<T> it = dataPojo.getSleepDayFrgDataList().iterator();
        while (it.hasNext()) {
            if (k0(((SleepDayFrgData) it.next()).getSleepUnitDataList())) {
                return false;
            }
        }
        return true;
    }

    public final e2j j0() {
        Object objB = k3h.b(e2j.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (e2j) objB;
    }

    public final boolean k0(List<SleepPiece> pieceList) {
        if (pieceList.size() >= 800) {
            return true;
        }
        for (SleepPiece sleepPiece : pieceList) {
            if (sleepPiece.getStartTimestamp() >= System.currentTimeMillis() || sleepPiece.getEndTimestamp() >= System.currentTimeMillis()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SLEEP_DAY_STAT";
    }

    public final Object m0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<SleepDayStatPOJO>>> continuation) {
        return j0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), pullSportHealthDataTimeParams, continuation);
    }

    public final Object p0(long j, Continuation<? super DBBaseResponse<List<SleepDayStatPOJO>>> continuation) {
        return j0().c(getVirtualSsoid(), getEncryptedFriendSsoid(), new PullHealthDataVersionParams(j), continuation);
    }

    public final List<DBSleepDayStat> q0(int startDate) {
        s1j s1jVar = this.sleepDayStatDao;
        int i = h55.i(System.currentTimeMillis());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSleepDayStat> listF = s1jVar.f(startDate, i, 200, 0, ssoid);
        wm4.a("SyncSleepDayStat", "getUploadData ssoid: " + this.b);
        return listF;
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int i;
        wm4.c("SyncSleepDayStat", "pushData() enter!");
        int i2 = 20190101;
        do {
            List<DBSleepDayStat> listQ0 = q0(i2);
            if (listQ0.isEmpty()) {
                wm4.c("SyncSleepDayStat", "pushData has no data");
                i = 0;
            } else {
                List listV = v(listQ0, 300);
                Intrinsics.checkNotNullExpressionValue(listV, "splitList(...)");
                Iterator it = listV.iterator();
                while (it.hasNext()) {
                    o0((List) it.next());
                }
                int size = listQ0.size();
                int date = listQ0.get(size - 1).getDate();
                wm4.c("SyncSleepDayStat", "pushData startDate:" + date);
                i = size;
                i2 = date;
            }
        } while (i >= 200);
    }

    public final void s0(SleepDayStatPOJO data) {
        String str;
        String str2 = this.b;
        for (SleepDayFrgData sleepDayFrgData : data.getSleepDayFrgDataList()) {
            Iterator<T> it = sleepDayFrgData.getSleepUnitDataList().iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                SleepPiece sleepPiece = (SleepPiece) it.next();
                sleepPiece.setSsoid(str2 == null ? "" : str2);
                String deviceUniqueId = data.getDeviceUniqueId();
                if (deviceUniqueId != null) {
                    str = deviceUniqueId;
                }
                sleepPiece.setDeviceUniqueId(str);
            }
            sleepDayFrgData.setSsoid(str2 == null ? "" : str2);
            String deviceUniqueId2 = data.getDeviceUniqueId();
            if (deviceUniqueId2 != null) {
                str = deviceUniqueId2;
            }
            sleepDayFrgData.setDeviceUniqueId(str);
            sleepDayFrgData.setDate(data.getDate());
            sleepDayFrgData.setSource(data.getSource());
        }
        this.sleepFrgDataStore.c(data.getSleepDayFrgDataList());
    }

    public final void t0(SleepDayStatPOJO data) {
        String str;
        String str2 = this.b;
        SleepMainData sleepMainData = data.getSleepMainData();
        if (sleepMainData != null) {
            Iterator<T> it = sleepMainData.getSleepUnitDataList().iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                SleepPiece sleepPiece = (SleepPiece) it.next();
                sleepPiece.setSsoid(str2 == null ? "" : str2);
                String deviceUniqueId = data.getDeviceUniqueId();
                if (deviceUniqueId != null) {
                    str = deviceUniqueId;
                }
                sleepPiece.setDeviceUniqueId(str);
            }
            if (str2 == null) {
                str2 = "";
            }
            sleepMainData.setSsoid(str2);
            String deviceUniqueId2 = data.getDeviceUniqueId();
            sleepMainData.setDeviceUniqueId(deviceUniqueId2 != null ? deviceUniqueId2 : "");
            sleepMainData.setDate(data.getDate());
            sleepMainData.setSource(data.getSource());
        }
        this.sleepMainDataStore.c(CollectionsKt.mutableListOf(data.getSleepMainData()));
    }

    public final void u0(Map<Integer, DBSleepDayStat> map, SleepDayStatPOJO data) {
        s0(data);
        t0(data);
        Integer numValueOf = Integer.valueOf(data.getDate());
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        String deviceUniqueId = data.getDeviceUniqueId();
        if (deviceUniqueId == null) {
            deviceUniqueId = "";
        }
        map.put(numValueOf, new DBSleepDayStat(ssoid, deviceUniqueId, data.getDate(), data.getSleepInTime(), data.getSleepOutTime(), data.getTotalSleepTime(), data.getTotalDeepSleepTime(), data.getTotalLightlySleepTime(), data.getTotalREMSleepTime(), data.getTotalWakeTime(), data.getWakeCount(), data.getCalibration(), data.getScore(), nk8.g(data.getSleepMainData()), nk8.g(data.getSleepDayFrgDataList()), data.getDataVersion(), data.getSource(), data.getStandardTime(), data.getRestInTime(), data.getRestOutTime(), 1, data.getModifiedTimestamp(), 0));
    }

    public final void v0(List<SleepDayStatPOJO> sleepDayStatPOJOList, DBSleepDayStat data) {
        SleepDayStatPOJO sleepDayStatPOJO = new SleepDayStatPOJO();
        sleepDayStatPOJO.setSsoid(data.getSsoid());
        sleepDayStatPOJO.setDeviceUniqueId(data.getDeviceUniqueId());
        sleepDayStatPOJO.setDate(RangesKt.coerceAtLeast(data.getDate(), 20190101));
        sleepDayStatPOJO.setSleepInTime(RangesKt.coerceAtLeast(data.getSleepInTime(), SlicePageUtil.CHART_DETAILS_START_TIME));
        sleepDayStatPOJO.setSleepOutTime(RangesKt.coerceAtLeast(data.getSleepOutTime(), SlicePageUtil.CHART_DETAILS_START_TIME));
        sleepDayStatPOJO.setTotalSleepTime(RangesKt.coerceIn(data.getTotalSleepTime(), 0, 1440));
        sleepDayStatPOJO.setTotalDeepSleepTime(RangesKt.coerceIn(data.getTotalDeepSleepTime(), 0, 1440));
        sleepDayStatPOJO.setTotalLightlySleepTime(RangesKt.coerceIn(data.getTotalLightlySleepTime(), 0, 1440));
        sleepDayStatPOJO.setTotalREMSleepTime(RangesKt.coerceIn(data.getTotalREMSleepTime(), 0, 1440));
        sleepDayStatPOJO.setTotalWakeTime(RangesKt.coerceIn(data.getTotalWakeTime(), 0, 1440));
        sleepDayStatPOJO.setWakeCount(RangesKt.coerceIn(data.getWakeCount(), 0, 1440));
        sleepDayStatPOJO.setCalibration(data.getCalibrated());
        sleepDayStatPOJO.setScore(RangesKt.coerceIn(data.getScore(), 0, 100));
        sleepDayStatPOJO.setSleepMainData((SleepMainData) nk8.a(data.getSleepMainData(), SleepMainData.class));
        List<SleepDayFrgData> listD = nk8.d(data.getSleepDayFrgDataList(), SleepDayFrgData.class);
        Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
        sleepDayStatPOJO.setSleepDayFrgDataList(listD);
        sleepDayStatPOJO.setDataVersion(RangesKt.coerceIn(data.getDataVersion(), 0, 100));
        sleepDayStatPOJO.setSource(RangesKt.coerceAtLeast(data.getSource(), 1));
        sleepDayStatPOJO.setStandardTime(RangesKt.coerceAtLeast(data.getStandardTime(), 0));
        sleepDayStatPOJO.setRestInTime(RangesKt.coerceAtLeast(data.getRestInTime(), SlicePageUtil.CHART_DETAILS_START_TIME));
        sleepDayStatPOJO.setRestOutTime(RangesKt.coerceAtLeast(data.getRestOutTime(), SlicePageUtil.CHART_DETAILS_START_TIME));
        sleepDayStatPOJO.setModifiedTimestamp(data.getModifiedTimestamp());
        if (h0(sleepDayStatPOJO)) {
            sleepDayStatPOJOList.add(sleepDayStatPOJO);
            return;
        }
        wm4.c("SyncSleepDayStat", "data is invalid, date:" + sleepDayStatPOJO.getDate());
    }

    public final Object w0(List<SleepDayStatPOJO> list, Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation) {
        return j0().a(list, continuation);
    }
}
