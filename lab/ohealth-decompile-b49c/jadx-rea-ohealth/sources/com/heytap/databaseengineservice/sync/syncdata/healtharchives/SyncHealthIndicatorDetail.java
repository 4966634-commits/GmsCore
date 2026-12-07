package com.heytap.databaseengineservice.sync.syncdata.healtharchives;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParams;
import com.heytap.databaseengineservice.sync.responsebean.PullHealthDataVersionParamsNew;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataTimeParams;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthIndicatorPOJO;
import com.heytap.databaseengineservice.sync.syncdata.base.SyncData;
import com.heytap.databaseengineservice.sync.syncdata.healtharchives.SyncHealthIndicatorDetail;
import com.oplus.aiunit.vision.cx8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.ps8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.vw8;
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

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 -2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f0\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0016R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010,\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/heytap/databaseengineservice/sync/syncdata/healtharchives/SyncHealthIndicatorDetail;", "Lcom/oplus/aiunit/vision/w2m;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorPOJO;", "Lcom/heytap/databaseengine/option/DataSyncOption;", "option", "<init>", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", TtmlNode.TAG_BODY, "", "f0", "(Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;", "param", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "a0", "(Lcom/heytap/databaseengineservice/sync/responsebean/PullSportHealthDataTimeParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/String;", "b", "()V", "", "startTime", "endTime", "c", "(JJ)V", "r", "Lkotlinx/coroutines/CoroutineScope;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", "Lcom/oplus/aiunit/vision/vw8;", "Lcom/oplus/aiunit/vision/vw8;", "mDao", "Lcom/oplus/aiunit/vision/ps8;", "n", "Lcom/oplus/aiunit/vision/ps8;", "mService", "o", "mCommonService", "Z", "()J", "localMaxVersion", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SyncHealthIndicatorDetail extends w2m<List<? extends HealthIndicatorPOJO>> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final vw8 mDao;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ps8 mService;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final ps8 mCommonService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncHealthIndicatorDetail(@NotNull DataSyncOption option) {
        super(option.getSsoid());
        Intrinsics.checkNotNullParameter(option, "option");
        this.mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("SyncHealthIndicatorDetail")));
        vw8 vw8VarR = this.d.R();
        Intrinsics.checkNotNullExpressionValue(vw8VarR, "healthIndicatorDetailDao(...)");
        this.mDao = vw8VarR;
        q42 q42Var = q42.a;
        this.mService = (ps8) q42Var.j().Y(ps8.class);
        this.mCommonService = (ps8) q42Var.j().H(ps8.class);
    }

    private final long Z() {
        vw8 vw8Var = this.mDao;
        String ssoid = this.b;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        return vw8Var.c(ssoid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a0(PullSportHealthDataTimeParams pullSportHealthDataTimeParams, Continuation<? super DBBaseResponse<List<HealthIndicatorPOJO>>> continuation) {
        return this.mService.c(pullSportHealthDataTimeParams, continuation);
    }

    public static final ocd b0(SyncHealthIndicatorDetail syncHealthIndicatorDetail, PullHealthDataVersionParamsNew it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return syncHealthIndicatorDetail.mCommonService.e(it);
    }

    public static final ocd c0(SyncHealthIndicatorDetail syncHealthIndicatorDetail, long j, long j2) {
        return syncHealthIndicatorDetail.mService.n(new PullHealthDataVersionParams(j));
    }

    public static final Unit d0(SyncHealthIndicatorDetail syncHealthIndicatorDetail, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        syncHealthIndicatorDetail.f0(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.listOf(Long.valueOf(((HealthIndicatorPOJO) it.get(0)).getModifiedTimestamp()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(List<HealthIndicatorPOJO> body) {
        List<HealthIndicatorPOJO> list = body;
        if (list == null || list.isEmpty()) {
            wm4.d("SyncHealthIndicatorDetail", "saveDownloadData data is null or empty!");
            return;
        }
        wm4.a("SyncHealthIndicatorDetail", "saveDownloadData list: " + body);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (HealthIndicatorPOJO healthIndicatorPOJO : body) {
            long dataId = healthIndicatorPOJO.getDataId();
            String strB = qm.a.b();
            Intrinsics.checkNotNull(strB);
            arrayList.add(new DBIndicatorStat(dataId, strB, healthIndicatorPOJO.getDocId(), healthIndicatorPOJO.getFileIndex(), healthIndicatorPOJO.getBodySystem(), healthIndicatorPOJO.getCategory(), healthIndicatorPOJO.getOwner(), null, healthIndicatorPOJO.getName(), healthIndicatorPOJO.getUniformName(), healthIndicatorPOJO.getValue(), healthIndicatorPOJO.getUniformValue(), healthIndicatorPOJO.getUnit(), healthIndicatorPOJO.getUniformUnit(), healthIndicatorPOJO.getRefer(), healthIndicatorPOJO.getUniformReferMan(), healthIndicatorPOJO.getUniformReferWoman(), healthIndicatorPOJO.getRemind(), healthIndicatorPOJO.getUniformRemind(), healthIndicatorPOJO.getValueState(), healthIndicatorPOJO.getType(), healthIndicatorPOJO.getDataCreatedTimestamp(), healthIndicatorPOJO.getDescriptionUrl(), healthIndicatorPOJO.getSort(), healthIndicatorPOJO.getUniformValueType(), healthIndicatorPOJO.isUniform(), healthIndicatorPOJO.getRiskRank(), healthIndicatorPOJO.getExplain(), healthIndicatorPOJO.getDataExtends(), 1, 0, healthIndicatorPOJO.getDel(), healthIndicatorPOJO.getModifiedTimestamp(), 1073741952, 0, null));
            if (healthIndicatorPOJO.getDel() == 0) {
                z = true;
            }
        }
        if (new cx8().d(arrayList) && z) {
            z12.i(this.a);
        }
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void b() {
        SyncData.M(this, Z(), new Function1() { // from class: com.oplus.aiunit.vision.a5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorDetail.b0(this.i, (PullHealthDataVersionParamsNew) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.b5m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SyncHealthIndicatorDetail.c0(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.c5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorDetail.d0(this.i, (List) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.d5m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SyncHealthIndicatorDetail.e0((List) obj);
            }
        }, false, 32, null);
    }

    @Override // com.oplus.aiunit.vision.b1m
    public void c(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new SyncHealthIndicatorDetail$pullDataByTime$1(this, new PullSportHealthDataTimeParams(Z(), System.currentTimeMillis()), startTime, endTime, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.v8
    @NotNull
    public String m() {
        return "HEALTH_INDICATOR_DETAIL";
    }

    @Override // com.oplus.aiunit.vision.v8
    public void r() {
    }
}
