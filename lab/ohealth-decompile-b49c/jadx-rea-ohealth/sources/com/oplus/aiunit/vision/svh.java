package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SedentaryPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\b2\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\u00030\b2\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\b2\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000f\u0010\u000b¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/svh;", "", TtmlNode.TAG_BODY, "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/SedentaryPOJO;", "d", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "b", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "c", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface svh {
    @x1e("v5/c2s/health/sedentary/querySedentaryDetailData")
    @NotNull
    ocd<DBBaseResponse<List<SedentaryPOJO>>> a(@gy1 @Nullable Object body);

    @x1e("v1/c2s/health/sedentary/querySedentaryDetailVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> b(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/sedentary/syncSedentaryDetail")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> c(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/sedentary/pullSedentaryDetailData")
    @Nullable
    Object d(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<SedentaryPOJO>>> continuation);
}
