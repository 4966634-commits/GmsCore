package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.IndicatorStatExtends;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthIndicatorStatPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorStat;
import com.oplus.aiunit.vision.lx8;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ps8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.s2m;
import com.oplus.aiunit.vision.tx8;
import com.oplus.aiunit.vision.um4;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.z12;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 >2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001?B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\fJ-\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\r\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010#J!\u0010,\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010=\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthIndicatorStat;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorStatPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat;", "list", "", "j0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "k0", "", "pojoList", "l0", "(Ljava/util/List;Ljava/util/List;)V", "", TypedValues.CycleType.S_WAVE_OFFSET, "c0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "d0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "e0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "", "startTime", "endTime", "c", "(JJ)V", "r", "existIndicatorStat", "data", "a0", "(Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorStat;Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorStatPOJO;)Ljava/lang/String;", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/lx8;", "Lcom/oplus/aiunit/vision/lx8;", "mDao", "Lcom/oplus/aiunit/vision/ps8;", "n", "Lcom/oplus/aiunit/vision/ps8;", "mService", "o", "mCommonService", "b0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncHealthIndicatorStat extends w2m<List<? extends HealthIndicatorStatPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final lx8 mDao;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ps8 mService;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ps8 mCommonService;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthIndicatorStat$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<DBHealthIndicatorStat> j;

        public b(List<DBHealthIndicatorStat> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncHealthIndicatorStat", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            SyncHealthIndicatorStat.this.d0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthIndicatorStat(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("SyncHealthIndicatorStat")));
        lx8 lx8VarT = this.d.T();
        Intrinsics.checkNotNullExpressionValue(lx8VarT, "healthIndicatorStatDao(...)");
        this.mDao = lx8VarT;
        q42 q42Var = q42.a;
        this.mService = (ps8) q42Var.j().Y(ps8.class);
        this.mCommonService = (ps8) q42Var.j().H(ps8.class);
    }

    private final long b0() {
        lx8 lx8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return lx8Var.c(ssoid);
    }

    private final List<DBHealthIndicatorStat> c0(int offset) {
        lx8 lx8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBHealthIndicatorStat> listE = lx8Var.e(ssoid, 20, offset);
        wm4.a("SyncHealthIndicatorStat", "getUploadData ssoid: " + this.b);
        return listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(List<DBHealthIndicatorStat> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        for (DBHealthIndicatorStat dBHealthIndicatorStat : list) {
            dBHealthIndicatorStat.setSyncStatus(1);
            dBHealthIndicatorStat.setModifiedTimestamp(body.getModifiedTime());
            dBHealthIndicatorStat.setUpdated(0);
            arrayList.add(dBHealthIndicatorStat);
        }
        wm4.c("SyncHealthIndicatorStat", "onPushDataSuccess mf: " + body.getModifiedTime());
        this.mDao.f(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<HealthIndicatorStatPOJO>>> continuation) {
        return this.mService.s(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd f0(SyncHealthIndicatorStat syncHealthIndicatorStat, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncHealthIndicatorStat.mCommonService.j(it);
    }

    public static final ocd g0(SyncHealthIndicatorStat syncHealthIndicatorStat, long j, long j2) {
        return syncHealthIndicatorStat.mService.o(new PullHealthDataVersionParams(j));
    }

    public static final Unit h0(SyncHealthIndicatorStat syncHealthIndicatorStat, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncHealthIndicatorStat.k0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((HealthIndicatorStatPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void j0(List<DBHealthIndicatorStat> list) {
        wm4.c("SyncHealthIndicatorStat", "pushData start!");
        wm4.a("SyncHealthIndicatorStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        l0(arrayList, list);
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarA = this.mService.a(arrayList);
        Objects.requireNonNull(ocdVarA);
        ocdVarA.D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(List<HealthIndicatorStatPOJO> body) {
        List<HealthIndicatorStatPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncHealthIndicatorStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthIndicatorStat", "saveDownloadData list size: " + body.size() + ", content: " + body);
        lx8 lx8Var = this.mDao;
        String strB = qm.a.b();
        Intrinsics.checkNotNull(strB);
        List listG = lx8.g(lx8Var, strB, null, null, null, null, 0, 30, null);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (HealthIndicatorStatPOJO healthIndicatorStatPOJO : body) {
            DBHealthIndicatorStat dBHealthIndicatorStat = null;
            if (listG != null) {
                Iterator it = listG.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    DBHealthIndicatorStat dBHealthIndicatorStat2 = (DBHealthIndicatorStat) next;
                    String owner = dBHealthIndicatorStat2.getOwner();
                    String owner2 = healthIndicatorStatPOJO.getOwner();
                    if (owner2 == null) {
                        owner2 = "";
                    }
                    if (Intrinsics.areEqual(owner, owner2) && Intrinsics.areEqual(dBHealthIndicatorStat2.getIndicatorName(), healthIndicatorStatPOJO.getName())) {
                        dBHealthIndicatorStat = next;
                        break;
                    }
                }
                dBHealthIndicatorStat = dBHealthIndicatorStat;
            }
            String strB2 = qm.a.b();
            Intrinsics.checkNotNull(strB2);
            String name = healthIndicatorStatPOJO.getName();
            String type = healthIndicatorStatPOJO.getType();
            String bodySystem = healthIndicatorStatPOJO.getBodySystem();
            String category = healthIndicatorStatPOJO.getCategory();
            String owner3 = healthIndicatorStatPOJO.getOwner();
            String str = owner3 == null ? "" : owner3;
            String trendList = healthIndicatorStatPOJO.getTrendList();
            int state = healthIndicatorStatPOJO.getState();
            String uniformValueType = healthIndicatorStatPOJO.getUniformValueType();
            int tag = dBHealthIndicatorStat != null ? dBHealthIndicatorStat.getTag() : healthIndicatorStatPOJO.getTag();
            String trendTag = healthIndicatorStatPOJO.getTrendTag();
            arrayList.add(new DBHealthIndicatorStat(strB2, name, type, bodySystem, category, trendList, str, state, uniformValueType, tag, trendTag == null ? "" : trendTag, healthIndicatorStatPOJO.getAnalysis(), healthIndicatorStatPOJO.getAnalysisTimestamp(), healthIndicatorStatPOJO.getSuggestion(), healthIndicatorStatPOJO.getGuessQuestions(), healthIndicatorStatPOJO.getExplain(), healthIndicatorStatPOJO.getDataUpdateTimestamp() == 0 ? healthIndicatorStatPOJO.getModifiedTimestamp() : healthIndicatorStatPOJO.getDataUpdateTimestamp(), a0(dBHealthIndicatorStat, healthIndicatorStatPOJO), dBHealthIndicatorStat != null ? dBHealthIndicatorStat.getSyncStatus() : 1, dBHealthIndicatorStat != null ? dBHealthIndicatorStat.getUpdated() : 0, healthIndicatorStatPOJO.getDel(), healthIndicatorStatPOJO.getModifiedTimestamp()));
            if (healthIndicatorStatPOJO.getDel() == 0) {
                z = true;
            }
        }
        if (new tx8().d(arrayList) && z) {
            z12.k(this.a);
        }
    }

    private final void l0(List<HealthIndicatorStatPOJO> pojoList, List<DBHealthIndicatorStat> list) {
        List<DBHealthIndicatorStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SyncHealthIndicatorStat", "setPOJO list is empty");
            return;
        }
        for (DBHealthIndicatorStat dBHealthIndicatorStat : list) {
            pojoList.add(new HealthIndicatorStatPOJO(dBHealthIndicatorStat.getIndicatorName(), dBHealthIndicatorStat.getCategory(), dBHealthIndicatorStat.getType(), dBHealthIndicatorStat.getBodySystem(), dBHealthIndicatorStat.getOwner(), dBHealthIndicatorStat.getTrendList(), dBHealthIndicatorStat.getState(), dBHealthIndicatorStat.getUniformValueType(), dBHealthIndicatorStat.getTag(), dBHealthIndicatorStat.getTrendTag(), dBHealthIndicatorStat.getAnalysis(), dBHealthIndicatorStat.getAnalysisTimestamp(), dBHealthIndicatorStat.getSuggestion(), dBHealthIndicatorStat.getGuessQuestions(), dBHealthIndicatorStat.getExplain(), dBHealthIndicatorStat.getDataUpdateTime(), dBHealthIndicatorStat.getDataExtends(), dBHealthIndicatorStat.getDeleted(), dBHealthIndicatorStat.getModifiedTimestamp()));
        }
    }

    public final String a0(DBHealthIndicatorStat existIndicatorStat, HealthIndicatorStatPOJO data) {
        IndicatorStatExtends indicatorStatExtends;
        String dataExtends;
        boolean z = existIndicatorStat != null && data.getAnalysisTimestamp() > existIndicatorStat.getAnalysisTimestamp();
        if (existIndicatorStat == null || (dataExtends = existIndicatorStat.getDataExtends()) == null || (indicatorStatExtends = (IndicatorStatExtends) nk8.a(dataExtends, IndicatorStatExtends.class)) == null) {
            indicatorStatExtends = new IndicatorStatExtends(0, 1, null);
        }
        if (indicatorStatExtends.isAnalysisNew() == 0 && z) {
            wm4.a("SyncHealthIndicatorStat", "createOrUpdateExtends update isAnalysisNew to 1");
            indicatorStatExtends.setAnalysisNew(1);
        }
        String strG = nk8.g(indicatorStatExtends);
        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
        return strG;
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, b0(), new Function1() { // from class: com.oplus.aiunit.vision.i5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorStat.f0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.j5m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncHealthIndicatorStat.g0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.k5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorStat.h0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.l5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorStat.i0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncHealthIndicatorStat$pullDataByTime$1(this, new PullSportHealthDataTimeParams(b0(), System.currentTimeMillis()), startTime, endTime, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEALTH_INDICATOR_STAT";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncHealthIndicatorStat", "pushData() enter!");
        int i = 0;
        do {
            List<DBHealthIndicatorStat> listC0 = c0(i * 20);
            List<DBHealthIndicatorStat> list = listC0;
            if (list == null || list.isEmpty()) {
                wm4.c("SyncHealthIndicatorStat", "have not stat data to upload");
                size = 0;
            } else {
                size = listC0.size();
                j0(listC0);
                i++;
            }
        } while (size >= 200);
    }
}
