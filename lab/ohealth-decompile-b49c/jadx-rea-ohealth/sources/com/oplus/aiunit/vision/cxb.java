package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.menstrualcycle.MenstrualCyclePOJO;
import com.heytap.databaseengineservice.sync.responsebean.menstrualcycle.MenstrualCycleSymptomPOJO;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J*\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\t\u0010\u0007J*\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\n\u0010\u0007J\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\f\u0010\u0007J*\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u000e\u0010\u0007J$\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u000f\u0010\u0007J*\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0010\u0010\u0007J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0011\u0010\u0007¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/cxb;", "", TtmlNode.TAG_BODY, "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/MenstrualCyclePOJO;", "d", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/databaseengineservice/sync/responsebean/menstrualcycle/MenstrualCycleSymptomPOJO;", "e", "c", "g", "b", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface cxb {
    @x1e("v4/c2s/health/physiological/queryPhysiologicalCycleVersion")
    @Nullable
    Object a(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation);

    @x1e("v4/c2s/health/physiological/syncPhysiologicalCycleSymptoms")
    @Nullable
    Object b(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation);

    @x1e("v4/c2s/health/physiological/queryPhysiologicalCycleSymptomsVersion")
    @Nullable
    Object c(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<VersionListRspBodyNewModify>> continuation);

    @x1e("v4/c2s/health/physiological/pullPhysiologicalCycleData")
    @Nullable
    Object d(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<MenstrualCyclePOJO>>> continuation);

    @x1e("v4/c2s/health/physiological/pullPhysiologicalCycleSymptomsData")
    @Nullable
    Object e(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<MenstrualCycleSymptomPOJO>>> continuation);

    @x1e("v4/c2s/health/physiological/queryPhysiologicalCycleData")
    @Nullable
    Object f(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<MenstrualCyclePOJO>>> continuation);

    @x1e("v4/c2s/health/physiological/queryPhysiologicalCycleSymptomsData")
    @Nullable
    Object g(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<MenstrualCycleSymptomPOJO>>> continuation);

    @x1e("v4/c2s/health/physiological/syncPhysiologicalCycle")
    @Nullable
    Object h(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation);
}
