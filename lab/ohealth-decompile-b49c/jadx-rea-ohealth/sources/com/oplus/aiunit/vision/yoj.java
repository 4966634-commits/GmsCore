package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.snore.SnoreOsaModelPOJO;
import com.heytap.databaseengineservice.sync.responsebean.snore.SnoreOsaSumPOJO;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J/\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\n\u0010\bJ-\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000b\u0010\bJ'\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\r\u0010\bJ(\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0011\u0010\bJ-\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0012\u0010\bJ\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yoj;", "", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaModelPOJO;", "d", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/databaseengineservice/sync/responsebean/snore/SnoreOsaSumPOJO;", "b", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "f", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface yoj {
    @x1e("v3/c2s/health/snore/queryOsaModelDetailVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/snore/pullOsaModelSumData")
    @Nullable
    Object b(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<List<SnoreOsaSumPOJO>>> continuation);

    @x1e("v5/c2s/health/snore/queryOsaModelDetailData")
    @NotNull
    ocd<DBBaseResponse<List<SnoreOsaModelPOJO>>> c(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/snore/pullOsaModelDetailData")
    @NotNull
    ocd<DBBaseResponse<List<SnoreOsaModelPOJO>>> d(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/snore/syncOsaModelSum")
    @Nullable
    Object e(@gy1 @Nullable Object obj, @NotNull Continuation<? super DBBaseResponse<PushSportHealthDataRspBody>> continuation);

    @x1e("v5/c2s/health/snore/queryOsaModelSumData")
    @NotNull
    ocd<DBBaseResponse<List<SnoreOsaSumPOJO>>> f(@gy1 @Nullable Object body);

    @x1e("v3/c2s/health/snore/queryOsaModelSumVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> g(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/snore/syncOsaModelDetail")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> h(@gy1 @Nullable Object body);
}
