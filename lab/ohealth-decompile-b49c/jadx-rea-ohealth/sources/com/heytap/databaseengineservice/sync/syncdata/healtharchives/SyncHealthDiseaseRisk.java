package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthDiseaseRisk;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthDiseaseRiskPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthDiseaseRisk;
import com.oplus.aiunit.vision.dw8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ps8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.s2m;
import com.oplus.aiunit.vision.um4;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xv8;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 :2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\fJ-\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u00022\u0006\u0010\r\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010#R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00109\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthDiseaseRisk;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthDiseaseRiskPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthDiseaseRisk;", "list", "", "i0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "j0", "", "pojoList", "k0", "(Ljava/util/List;Ljava/util/List;)V", "", TypedValues.CycleType.S_WAVE_OFFSET, "b0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "c0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "d0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "", "startTime", "endTime", "c", "(JJ)V", "r", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/xv8;", "Lcom/oplus/aiunit/vision/xv8;", "mDao", "Lcom/oplus/aiunit/vision/ps8;", "n", "Lcom/oplus/aiunit/vision/ps8;", "mService", "o", "mCommonService", "a0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncHealthDiseaseRisk extends w2m<List<? extends HealthDiseaseRiskPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final xv8 mDao;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ps8 mService;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ps8 mCommonService;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthDiseaseRisk$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBHealthDiseaseRisk>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends List<DBHealthDiseaseRisk>> list) {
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
            SyncHealthDiseaseRisk.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthDiseaseRisk(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("SyncHealthDiseaseRisk")));
        xv8 xv8VarQ = this.d.Q();
        Intrinsics.checkNotNullExpressionValue(xv8VarQ, "healthDiseaseRiskDao(...)");
        this.mDao = xv8VarQ;
        q42 q42Var = q42.a;
        this.mService = (ps8) q42Var.j().Y(ps8.class);
        this.mCommonService = (ps8) q42Var.j().H(ps8.class);
    }

    private final long a0() {
        xv8 xv8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return xv8Var.c(ssoid);
    }

    private final List<DBHealthDiseaseRisk> b0(int offset) {
        xv8 xv8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBHealthDiseaseRisk> listB = xv8Var.b(ssoid, 20, offset);
        wm4.a("SyncHealthIndicatorStat", "getUploadData ssoid: " + this.b);
        return listB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(List<? extends List<DBHealthDiseaseRisk>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBHealthDiseaseRisk>> it = list.iterator();
        while (it.hasNext()) {
            for (DBHealthDiseaseRisk dBHealthDiseaseRisk : it.next()) {
                dBHealthDiseaseRisk.setSyncStatus(1);
                dBHealthDiseaseRisk.setModifiedTimestamp(body.getModifiedTime());
                dBHealthDiseaseRisk.setUpdated(0);
                arrayList.add(dBHealthDiseaseRisk);
            }
        }
        wm4.c("SyncHealthIndicatorStat", "onPushDataSuccess mf: " + body.getModifiedTime());
        this.mDao.d(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<HealthDiseaseRiskPOJO>>> continuation) {
        return this.mService.g(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd e0(SyncHealthDiseaseRisk syncHealthDiseaseRisk, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncHealthDiseaseRisk.mCommonService.f(it);
    }

    public static final ocd f0(SyncHealthDiseaseRisk syncHealthDiseaseRisk, long j, long j2) {
        return syncHealthDiseaseRisk.mService.k(new PullHealthDataVersionParams(j));
    }

    public static final Unit g0(SyncHealthDiseaseRisk syncHealthDiseaseRisk, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncHealthDiseaseRisk.j0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((HealthDiseaseRiskPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void i0(List<? extends List<DBHealthDiseaseRisk>> list) {
        wm4.c("SyncHealthIndicatorStat", "pushData start!");
        wm4.a("SyncHealthIndicatorStat", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBHealthDiseaseRisk>> it = list.iterator();
        while (it.hasNext()) {
            k0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarT = this.mService.t(arrayList);
        Objects.requireNonNull(ocdVarT);
        ocdVarT.D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(List<HealthDiseaseRiskPOJO> body) {
        List<HealthDiseaseRiskPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncHealthIndicatorStat", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthIndicatorStat", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        for (HealthDiseaseRiskPOJO healthDiseaseRiskPOJO : body) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthDiseaseRisk(0L, strB, healthDiseaseRiskPOJO.getDiseaseType(), healthDiseaseRiskPOJO.getRiskRank(), healthDiseaseRiskPOJO.getSuggestion(), healthDiseaseRiskPOJO.getReferences(), healthDiseaseRiskPOJO.getDataCreatedTimestamp(), 1, 0, healthDiseaseRiskPOJO.getDel(), healthDiseaseRiskPOJO.getModifiedTimestamp(), 257, null));
        }
        if (new dw8().d(arrayList)) {
            z12.h(this.a);
        }
    }

    private final void k0(List<HealthDiseaseRiskPOJO> pojoList, List<DBHealthDiseaseRisk> list) {
        List<DBHealthDiseaseRisk> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SyncHealthIndicatorStat", "setPOJO list is empty");
            return;
        }
        for (DBHealthDiseaseRisk dBHealthDiseaseRisk : list) {
            pojoList.add(new HealthDiseaseRiskPOJO(dBHealthDiseaseRisk.getDiseaseType(), dBHealthDiseaseRisk.getRiskRank(), dBHealthDiseaseRisk.getAiSuggestions(), dBHealthDiseaseRisk.getReferences(), dBHealthDiseaseRisk.getDataCreatedTimestamp(), dBHealthDiseaseRisk.getDeleted(), dBHealthDiseaseRisk.getModifiedTimestamp()));
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.w4m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthDiseaseRisk.e0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.x4m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncHealthDiseaseRisk.f0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.y4m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthDiseaseRisk.g0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.z4m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthDiseaseRisk.h0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncHealthDiseaseRisk$pullDataByTime$1(this, new PullSportHealthDataTimeParams(a0(), System.currentTimeMillis()), startTime, endTime, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEALTH_DISEASE_RISK";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncHealthIndicatorStat", "pushData() enter!");
        int i = 0;
        do {
            List<DBHealthDiseaseRisk> listB0 = b0(i * 5000);
            List<DBHealthDiseaseRisk> list = listB0;
            if (list == null || list.isEmpty()) {
                wm4.c("SyncHealthIndicatorStat", "have not stat data to upload");
                size = 0;
            } else {
                size = listB0.size();
                ArrayList arrayList = new ArrayList();
                List listV = v(listB0, 300);
                Intrinsics.checkNotNull(listV);
                arrayList.addAll(listV);
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    int i3 = i2 + 1;
                    i0(arrayList.subList(i2, RangesKt.coerceAtMost(i3, size2)));
                    i2 = i3;
                }
                i++;
            }
        } while (size >= 5000);
    }
}
