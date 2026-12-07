package com.heytap.databaseengineservice.sync.syncdata;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.DBSedentary;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SedentaryPOJO;
import com.heytap.databaseengineservice.sync.syncdata.SyncSedentary;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.oplus.aiunit.vision.evh;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pvh;
import com.oplus.aiunit.vision.s2m;
import com.oplus.aiunit.vision.svh;
import com.oplus.aiunit.vision.um4;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 C2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0012\u001a*\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u000ej\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010`\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\fJ-\u0010\u0017\u001a\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001e\u001a\u00020\n2\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010#\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00100\"2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010(J\u001f\u0010,\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\n2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\b\u00102\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b3\u00104J/\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u00022\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0006\u00105\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010>R\u0014\u0010B\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/SyncSedentary;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SedentaryPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengineservice/db/table/DBSedentary;", "list", "", "k0", "(Ljava/util/List;)V", "dbDataDetails", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "c0", "(Ljava/util/List;)Ljava/util/HashMap;", TtmlNode.TAG_BODY, "m0", "pojoList", "o0", "(Ljava/util/List;Ljava/util/List;)V", "", "startTimestamp", "l0", "(J)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "e0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "f0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "r", "startTime", "endTime", "c", "(JJ)V", "Lcom/oplus/aiunit/vision/svh;", "d0", "()Lcom/oplus/aiunit/vision/svh;", "dbDataList", "data", "n0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/SedentaryPOJO;)V", "minStartTime", "Lcom/heytap/databaseengineservice/sync/responsebean/SedentaryPOJO$SedentaryData;", "a0", "(Ljava/util/List;J)Ljava/util/List;", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/evh;", "Lcom/oplus/aiunit/vision/evh;", "mDao", "b0", "()J", "localMaxVersion", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncSedentary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncSedentary.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSedentary\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,280:1\n739#2,9:281\n37#3:290\n36#3,3:291\n*S KotlinDebug\n*F\n+ 1 SyncSedentary.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncSedentary\n*L\n98#1:281,9\n99#1:290\n99#1:291,3\n*E\n"})
/* loaded from: classes8.dex */
public final class SyncSedentary extends w2m<List<? extends SedentaryPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final evh mDao;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/databaseengineservice/sync/syncdata/SyncSedentary$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBSedentary>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends List<DBSedentary>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncSedentary", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            SyncSedentary.this.e0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncSedentary(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(fw8.a.e().plus(new CoroutineName("SyncSedentary")));
        evh evhVarU0 = this.d.u0();
        Intrinsics.checkNotNullExpressionValue(evhVarU0, "sedentaryDao(...)");
        this.mDao = evhVarU0;
    }

    private final long b0() {
        evh evhVar = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return i(evhVar.h(ssoid, w(), System.currentTimeMillis()));
    }

    private final HashMap<String, List<DBSedentary>> c0(List<DBSedentary> dbDataDetails) {
        HashMap<String, List<DBSedentary>> map = new HashMap<>();
        if (!l80.b(dbDataDetails)) {
            for (DBSedentary dBSedentary : dbDataDetails) {
                List<DBSedentary> list = map.get(dBSedentary.getDeviceUniqueId() + "_" + h55.i(dBSedentary.getStartTimestamp()));
                if (list != null) {
                    list.add(dBSedentary);
                } else {
                    map.put(dBSedentary.getDeviceUniqueId() + "_" + h55.i(dBSedentary.getStartTimestamp()), new ArrayList(CollectionsKt.listOf(dBSedentary)));
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0(List<? extends List<DBSedentary>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBSedentary>> it = list.iterator();
        while (it.hasNext()) {
            for (DBSedentary dBSedentary : it.next()) {
                Intrinsics.checkNotNull(dBSedentary);
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBSedentary.setSsoid(ssoid);
                dBSedentary.setSyncStatus(1);
                dBSedentary.setModifiedTimestamp(body.getModifiedTime());
                arrayList.add(dBSedentary);
            }
        }
        wm4.c("SyncSedentary", "onPushDataSuccess mf: " + body.getModifiedTime());
        this.mDao.b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<SedentaryPOJO>>> continuation) {
        return d0().d(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd g0(SyncSedentary syncSedentary, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncSedentary.d0().b(it);
    }

    public static final ocd h0(SyncSedentary syncSedentary, long j, long j2) {
        return syncSedentary.d0().a(new PullHealthDataVersionParams(j));
    }

    public static final Unit i0(SyncSedentary syncSedentary, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncSedentary.m0(it);
        return Unit.INSTANCE;
    }

    public static final List j0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((SedentaryPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void k0(List<? extends List<DBSedentary>> list) {
        wm4.c("SyncSedentary", "pushData start!");
        wm4.a("SyncSedentary", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBSedentary>> it = list.iterator();
        while (it.hasNext()) {
            o0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarC = d0().c(arrayList);
        Objects.requireNonNull(ocdVarC);
        ocdVarC.D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    private final List<DBSedentary> l0(long startTimestamp) {
        evh evhVar = this.mDao;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBSedentary> listE = evhVar.e(startTimestamp, jCurrentTimeMillis, 5000, 0, ssoid);
        wm4.a("SyncSedentary", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(List<SedentaryPOJO> body) {
        List<SedentaryPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncSedentary", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncSedentary", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        Iterator<SedentaryPOJO> it = body.iterator();
        while (it.hasNext()) {
            n0(arrayList, it.next());
        }
        new pvh().d(arrayList);
    }

    private final void o0(List<SedentaryPOJO> pojoList, List<DBSedentary> list) {
        List<DBSedentary> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SyncSedentary", "setPOJO list is empty");
            return;
        }
        long startTimestamp = list.get(0).getStartTimestamp();
        long endTimestamp = list.get(0).getEndTimestamp();
        for (DBSedentary dBSedentary : list) {
            startTimestamp = RangesKt.coerceAtMost(dBSedentary.getStartTimestamp(), startTimestamp);
            endTimestamp = RangesKt.coerceAtLeast(dBSedentary.getEndTimestamp(), endTimestamp);
        }
        SedentaryPOJO sedentaryPOJO = new SedentaryPOJO();
        sedentaryPOJO.setDataClient(list.get(0).getDataClient());
        sedentaryPOJO.setStartTimestamp(startTimestamp);
        sedentaryPOJO.setEndTimestamp(endTimestamp);
        sedentaryPOJO.setModelDataList(a0(list, startTimestamp));
        pojoList.add(sedentaryPOJO);
    }

    public final List<SedentaryPOJO.SedentaryData> a0(List<DBSedentary> list, long minStartTime) {
        ArrayList arrayList = new ArrayList();
        for (DBSedentary dBSedentary : list) {
            SedentaryPOJO.SedentaryData sedentaryData = new SedentaryPOJO.SedentaryData();
            Intrinsics.checkNotNull(dBSedentary);
            sedentaryData.setStartTimeOffset((int) (dBSedentary.getStartTimestamp() - minStartTime));
            sedentaryData.setEndTimeOffset((int) (dBSedentary.getEndTimestamp() - minStartTime));
            arrayList.add(sedentaryData);
        }
        wm4.c("SyncSedentary", "buildDataList:" + arrayList);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.zam
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncSedentary.g0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.abm
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncSedentary.h0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.bbm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncSedentary.i0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.cbm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncSedentary.j0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncSedentary$pullDataByTime$1(this, new PullSportHealthDataTimeParams(startTime, endTime), startTime, endTime, null), 3, null);
    }

    public final svh d0() {
        Object objB = k3h.b(svh.class);
        Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
        return (svh) objB;
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "SEDENTARY";
    }

    public final void n0(List<DBSedentary> dbDataList, SedentaryPOJO data) {
        Intrinsics.checkNotNull(data);
        if (l80.b(data.getModelDataList())) {
            wm4.d("SyncSedentary", "saveResult data list is empty");
            return;
        }
        String dataClient = data.getDataClient();
        long startTimestamp = data.getStartTimestamp();
        long modifiedTimestamp = data.getModifiedTimestamp();
        Iterator<SedentaryPOJO.SedentaryData> it = data.getModelDataList().iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                DBSedentary dBSedentary = new DBSedentary(null, 0L, 0L, null, 0, 0, 0L, 127, null);
                String ssoid = this.b;
                Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
                dBSedentary.setSsoid(ssoid);
                dBSedentary.setDataClient(dataClient);
                dBSedentary.setStartTimestamp(r6.getStartTimeOffset() + startTimestamp);
                dBSedentary.setEndTimestamp(r6.getEndTimeOffset() + startTimestamp);
                dBSedentary.setValue(1);
                dBSedentary.setSyncStatus(1);
                dBSedentary.setModifiedTimestamp(modifiedTimestamp);
                dbDataList.add(dBSedentary);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        List listEmptyList;
        wm4.c("SyncSedentary", "pushData() enter!");
        long startTimestamp = 1640966400000L;
        do {
            List<DBSedentary> listL0 = l0(startTimestamp);
            size = 0;
            if (listL0.isEmpty()) {
                wm4.c("SyncSedentary", "have not detail data to upload");
            } else {
                HashMap<String, List<DBSedentary>> mapC0 = c0(listL0);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, List<DBSedentary>> entry : mapC0.entrySet()) {
                    String key = entry.getKey();
                    List<DBSedentary> value = entry.getValue();
                    int size2 = mapC0.size();
                    List<String> listSplit = new Regex("_").split(key, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    wm4.c("SyncSedentary", "pushData realCalculateData size need push days is:" + size2 + ", current date is:" + ((String[]) listEmptyList.toArray(new String[0]))[1]);
                    List listV = v(value, 500);
                    Intrinsics.checkNotNull(listV);
                    arrayList.addAll(listV);
                }
                int size3 = arrayList.size();
                while (size < size3) {
                    int i = size + 1;
                    k0(arrayList.subList(size, RangesKt.coerceAtMost(i, size3)));
                    size = i;
                }
                size = listL0.size();
                startTimestamp = listL0.get(size - 1).getStartTimestamp();
                wm4.c("SyncSedentary", "pushData startTimestamp:" + startTimestamp);
            }
        } while (size >= 5000);
    }
}
