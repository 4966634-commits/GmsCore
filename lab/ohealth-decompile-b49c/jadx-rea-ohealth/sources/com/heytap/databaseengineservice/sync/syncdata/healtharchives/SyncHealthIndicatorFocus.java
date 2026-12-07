package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorFocus;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthIndicatorFocusPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorFocus;
import com.oplus.aiunit.vision.ex8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ps8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.s2m;
import com.oplus.aiunit.vision.um4;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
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

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 :2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\fJ-\u0010\u0011\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00020\u00022\u0006\u0010\r\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010#R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00109\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthIndicatorFocus;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorFocusPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorFocus;", "list", "", "i0", "(Ljava/util/List;)V", TtmlNode.TAG_BODY, "j0", "", "pojoList", "k0", "(Ljava/util/List;Ljava/util/List;)V", "", TypedValues.CycleType.S_WAVE_OFFSET, "b0", "(I)Ljava/util/List;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "c0", "(Ljava/util/List;Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "d0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "", "startTime", "endTime", "c", "(JJ)V", "r", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/ex8;", "Lcom/oplus/aiunit/vision/ex8;", "mDao", "Lcom/oplus/aiunit/vision/ps8;", "n", "Lcom/oplus/aiunit/vision/ps8;", "mService", "o", "mCommonService", "a0", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncHealthIndicatorFocus extends w2m<List<? extends HealthIndicatorFocusPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ex8 mDao;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ps8 mService;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ps8 mCommonService;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthIndicatorFocus$b", "Lcom/oplus/aiunit/vision/um4;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "result", "", "e", "(Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends um4<PushSportHealthDataRspBody> {
        public final /* synthetic */ List<List<DBHealthIndicatorFocus>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends List<DBHealthIndicatorFocus>> list) {
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.um4
        public void b(Throwable e, String errMsg) {
            Intrinsics.checkNotNullParameter(e, "e");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            wm4.b("SyncHealthArchiveRecord", "pushData onFailure: " + errMsg);
        }

        @Override // com.oplus.aiunit.vision.um4
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(PushSportHealthDataRspBody result) {
            Intrinsics.checkNotNullParameter(result, "result");
            SyncHealthIndicatorFocus.this.c0(this.j, result);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthIndicatorFocus(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("SyncHealthIndicatorFocus")));
        ex8 ex8VarS = this.d.S();
        Intrinsics.checkNotNullExpressionValue(ex8VarS, "healthIndicatorFocusDao(...)");
        this.mDao = ex8VarS;
        q42 q42Var = q42.a;
        this.mService = (ps8) q42Var.j().Y(ps8.class);
        this.mCommonService = (ps8) q42Var.j().H(ps8.class);
    }

    private final long a0() {
        ex8 ex8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        long jC = ex8Var.c(ssoid);
        wm4.c("SyncHealthArchiveRecord", "localMaxVersion:" + jC);
        return jC;
    }

    private final List<DBHealthIndicatorFocus> b0(int offset) {
        ex8 ex8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBHealthIndicatorFocus> listD = ex8Var.d(ssoid, 20, offset);
        wm4.a("SyncHealthArchiveRecord", "getUploadData ssoid: " + this.b);
        return listD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(List<? extends List<DBHealthIndicatorFocus>> list, PushSportHealthDataRspBody body) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBHealthIndicatorFocus>> it = list.iterator();
        while (it.hasNext()) {
            for (DBHealthIndicatorFocus dBHealthIndicatorFocus : it.next()) {
                dBHealthIndicatorFocus.setSyncStatus(1);
                dBHealthIndicatorFocus.setModifiedTimestamp(body.getModifiedTime());
                dBHealthIndicatorFocus.setUpdated(0);
                arrayList.add(dBHealthIndicatorFocus);
            }
        }
        wm4.c("SyncHealthArchiveRecord", "onPushDataSuccess mf: " + body.getModifiedTime());
        this.mDao.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object d0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<HealthIndicatorFocusPOJO>>> continuation) {
        return this.mService.m(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd e0(SyncHealthIndicatorFocus syncHealthIndicatorFocus, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncHealthIndicatorFocus.mCommonService.b(it);
    }

    public static final ocd f0(SyncHealthIndicatorFocus syncHealthIndicatorFocus, long j, long j2) {
        return syncHealthIndicatorFocus.mService.q(new PullHealthDataVersionParams(j));
    }

    public static final Unit g0(SyncHealthIndicatorFocus syncHealthIndicatorFocus, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncHealthIndicatorFocus.j0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((HealthIndicatorFocusPOJO) it.get(0)).getModifiedTimestamp()));
    }

    private final void i0(List<? extends List<DBHealthIndicatorFocus>> list) {
        wm4.c("SyncHealthArchiveRecord", "pushData start!");
        wm4.a("SyncHealthArchiveRecord", "pushData resReq: " + list);
        ArrayList arrayList = new ArrayList();
        Iterator<? extends List<DBHealthIndicatorFocus>> it = list.iterator();
        while (it.hasNext()) {
            k0(arrayList, it.next());
        }
        ocd<DBBaseResponse<PushSportHealthDataRspBody>> ocdVarP = this.mService.p(arrayList);
        Objects.requireNonNull(ocdVarP);
        ocdVarP.D0(s2m.INSTANCE.a()).subscribe(new b(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(List<HealthIndicatorFocusPOJO> body) {
        List<HealthIndicatorFocusPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncHealthArchiveRecord", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthArchiveRecord", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        for (HealthIndicatorFocusPOJO healthIndicatorFocusPOJO : body) {
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBHealthIndicatorFocus(strB, healthIndicatorFocusPOJO.getName(), healthIndicatorFocusPOJO.getIndicatorDetail(), healthIndicatorFocusPOJO.getOwner(), healthIndicatorFocusPOJO.getSummary(), healthIndicatorFocusPOJO.getDataCreatedTimestamp(), 1, 0, healthIndicatorFocusPOJO.getDel(), healthIndicatorFocusPOJO.getModifiedTimestamp(), 128, null));
        }
        this.mDao.a(arrayList);
    }

    private final void k0(List<HealthIndicatorFocusPOJO> pojoList, List<DBHealthIndicatorFocus> list) {
        List<DBHealthIndicatorFocus> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SyncHealthArchiveRecord", "setPOJO list is empty");
            return;
        }
        for (DBHealthIndicatorFocus dBHealthIndicatorFocus : list) {
            String indicatorName = dBHealthIndicatorFocus.getIndicatorName();
            String indicatorDetail = dBHealthIndicatorFocus.getIndicatorDetail();
            String owner = dBHealthIndicatorFocus.getOwner();
            long dataCreatedTimestamp = dBHealthIndicatorFocus.getDataCreatedTimestamp();
            pojoList.add(new HealthIndicatorFocusPOJO(indicatorName, indicatorDetail, owner, dBHealthIndicatorFocus.getSummary(), dataCreatedTimestamp, dBHealthIndicatorFocus.getModifiedTimestamp(), dBHealthIndicatorFocus.getDeleted()));
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, a0(), new Function1() { // from class: com.oplus.aiunit.vision.e5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorFocus.e0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.f5m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncHealthIndicatorFocus.f0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.g5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorFocus.g0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.h5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorFocus.h0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncHealthIndicatorFocus$pullDataByTime$1(this, new PullSportHealthDataTimeParams(a0(), System.currentTimeMillis()), startTime, endTime, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEALTH_INDICATOR_FOCUS";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
        int size;
        wm4.c("SyncHealthArchiveRecord", "pushData() enter!");
        int i = 0;
        do {
            List<DBHealthIndicatorFocus> listB0 = b0(i * 5000);
            List<DBHealthIndicatorFocus> list = listB0;
            if (list == null || list.isEmpty()) {
                wm4.c("SyncHealthArchiveRecord", "have not record data to upload");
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
