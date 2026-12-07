package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthReviewPlanPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthReviewPlan;
import com.oplus.aiunit.vision.fz8;
import com.oplus.aiunit.vision.lz8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ps8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.w2m;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.z12;
import java.util.ArrayList;
import java.util.List;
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

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 -2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0016R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010,\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthReviewPlan;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthReviewPlanPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", TtmlNode.TAG_BODY, "", "f0", "(Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "a0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "", "startTime", "endTime", "c", "(JJ)V", "r", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/fz8;", "Lcom/oplus/aiunit/vision/fz8;", "mDao", "Lcom/oplus/aiunit/vision/ps8;", "n", "Lcom/oplus/aiunit/vision/ps8;", "mService", "o", "mCommonService", "Z", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncHealthReviewPlan extends w2m<List<? extends HealthReviewPlanPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final fz8 mDao;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ps8 mService;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ps8 mCommonService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthReviewPlan(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("SyncHealthReviewPlan")));
        fz8 fz8VarV = this.d.V();
        Intrinsics.checkNotNullExpressionValue(fz8VarV, "healthReviewPlanDao(...)");
        this.mDao = fz8VarV;
        q42 q42Var = q42.a;
        this.mService = (ps8) q42Var.j().Y(ps8.class);
        this.mCommonService = (ps8) q42Var.j().H(ps8.class);
    }

    private final long Z() {
        fz8 fz8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return fz8Var.c(ssoid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<HealthReviewPlanPOJO>>> continuation) {
        return this.mService.u(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd b0(SyncHealthReviewPlan syncHealthReviewPlan, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncHealthReviewPlan.mCommonService.h(it);
    }

    public static final ocd c0(SyncHealthReviewPlan syncHealthReviewPlan, long j, long j2) {
        return syncHealthReviewPlan.mService.d(new PullHealthDataVersionParams(j));
    }

    public static final Unit d0(SyncHealthReviewPlan syncHealthReviewPlan, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncHealthReviewPlan.f0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((HealthReviewPlanPOJO) it.get(0)).getModifiedTimestamp()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(List<HealthReviewPlanPOJO> body) {
        String calendarRemind;
        int i;
        List<HealthReviewPlanPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncHealthReviewPlan", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthReviewPlan", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (HealthReviewPlanPOJO healthReviewPlanPOJO : body) {
            fz8 fz8Var = this.mDao;
            qm qmVar = qm.a;
            String strB = qmVar.b();
            Intrinsics.checkNotNull(strB);
            List listD = fz8.d(fz8Var, strB, Long.valueOf(healthReviewPlanPOJO.getDataId()), null, null, null, null, null, null, 252, null);
            List list2 = listD;
            if (list2 == null || list2.isEmpty()) {
                calendarRemind = null;
                i = 0;
            } else {
                int ignoreState = ((DBHealthReviewPlan) listD.get(0)).getIgnoreState();
                calendarRemind = ((DBHealthReviewPlan) listD.get(0)).getCalendarRemind();
                i = ignoreState;
            }
            String str = calendarRemind;
            String strB2 = qmVar.b();
            Intrinsics.checkNotNull(strB2);
            long dataId = healthReviewPlanPOJO.getDataId();
            String owner = healthReviewPlanPOJO.getOwner();
            if (owner == null) {
                owner = "";
            }
            arrayList.add(new DBHealthReviewPlan(strB2, dataId, owner, healthReviewPlanPOJO.getDocId(), healthReviewPlanPOJO.getCategory(), healthReviewPlanPOJO.getTitle(), healthReviewPlanPOJO.getIndicatorName(), healthReviewPlanPOJO.getDepartment(), healthReviewPlanPOJO.getReviewTime(), healthReviewPlanPOJO.getDesc(), str, healthReviewPlanPOJO.getState(), healthReviewPlanPOJO.getSource(), i, 1, 0, healthReviewPlanPOJO.getDeleted(), healthReviewPlanPOJO.getModifiedTimestamp(), 32768, null));
            if (healthReviewPlanPOJO.getDeleted() == 0) {
                z = true;
            }
        }
        if (new lz8().d(arrayList) && z) {
            z12.l(this.a);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, Z(), new Function1() { // from class: com.oplus.aiunit.vision.y5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthReviewPlan.b0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.z5m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncHealthReviewPlan.c0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.a6m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthReviewPlan.d0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.b6m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthReviewPlan.e0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncHealthReviewPlan$pullDataByTime$1(this, new PullSportHealthDataTimeParams(Z(), System.currentTimeMillis()), startTime, endTime, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEALTH_REVIEW_PLAN";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
    }
}
