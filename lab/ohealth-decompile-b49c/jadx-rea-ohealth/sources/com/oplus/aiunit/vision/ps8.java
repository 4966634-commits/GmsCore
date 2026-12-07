package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthArchiveRecordPOJO;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthDiseaseRiskPOJO;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthIndicatorFocusPOJO;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthIndicatorPOJO;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthIndicatorStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.healtharchive.HealthReviewPlanPOJO;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\n\u0010\u0007J*\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000e\u0010\u0007J-\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\b0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0010\u0010\u0007J*\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0011\u0010\rJ'\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0012\u0010\u0007J-\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0014\u0010\u0007J*\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0015\u0010\rJ'\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0017\u0010\u0007J'\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0018\u0010\u0007J-\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\b0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u001a\u0010\u0007J*\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u001b\u0010\rJ'\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u001c\u0010\u0007J'\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u001d\u0010\u0007J-\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\b0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u001f\u0010\u0007J*\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000b0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b \u0010\rJ'\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b!\u0010\u0007J'\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\"\u0010\u0007J-\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\b0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b$\u0010\u0007J*\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\u000b0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b%\u0010\r¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ps8;", "", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthArchiveRecordPOJO;", "r", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorPOJO;", "n", "c", "j", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorStatPOJO;", "o", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthIndicatorFocusPOJO;", "q", CmcdData.OBJECT_TYPE_MANIFEST, TtmlNode.TAG_P, "f", "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthDiseaseRiskPOJO;", "k", "g", "t", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/databaseengineservice/sync/responsebean/healtharchive/HealthReviewPlanPOJO;", "d", "u", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ps8 {
    @x1e("v1/c2s/ai_health/indicator/syncIndicatorStat")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/queryIndicatorFocusVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> b(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/pullIndicatorDetailData")
    @Nullable
    Object c(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<HealthIndicatorPOJO>>> continuation);

    @x1e("v1/c2s/ai_health/review/plan/queryReviewPlanData")
    @NotNull
    ocd<DBBaseResponse<List<HealthReviewPlanPOJO>>> d(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/queryIndicatorDetailVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> e(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/disease_risk/queryDiseaseRiskVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> f(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/disease_risk/pullDiseaseRiskData")
    @Nullable
    Object g(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<HealthDiseaseRiskPOJO>>> continuation);

    @x1e("v1/c2s/ai_health/review/plan/queryReviewPlanVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> h(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/document/queryHealthDocumentVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> i(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/queryIndicatorStatVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> j(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/disease_risk/queryDiseaseRiskData")
    @NotNull
    ocd<DBBaseResponse<List<HealthDiseaseRiskPOJO>>> k(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/document/pullHealthDocumentData")
    @Nullable
    Object l(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<HealthArchiveRecordPOJO>>> continuation);

    @x1e("v1/c2s/ai_health/indicator/pullIndicatorFocusData")
    @Nullable
    Object m(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<HealthIndicatorFocusPOJO>>> continuation);

    @x1e("v1/c2s/ai_health/indicator/queryIndicatorDetailData")
    @NotNull
    ocd<DBBaseResponse<List<HealthIndicatorPOJO>>> n(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/queryIndicatorStatData")
    @NotNull
    ocd<DBBaseResponse<List<HealthIndicatorStatPOJO>>> o(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/syncIndicatorFocus")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> p(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/queryIndicatorFocusData")
    @NotNull
    ocd<DBBaseResponse<List<HealthIndicatorFocusPOJO>>> q(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/document/queryHealthDocumentData")
    @NotNull
    ocd<DBBaseResponse<List<HealthArchiveRecordPOJO>>> r(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/indicator/pullIndicatorStatData")
    @Nullable
    Object s(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<HealthIndicatorStatPOJO>>> continuation);

    @x1e("v1/c2s/ai_health/disease_risk/syncDiseaseRisk")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> t(@gy1 @Nullable Object body);

    @x1e("v1/c2s/ai_health/review/plan/pullReviewPlanData")
    @Nullable
    Object u(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<HealthReviewPlanPOJO>>> continuation);
}
