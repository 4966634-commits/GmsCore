package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.sunshine.SunshineStatPOJO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JC\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\b0\u00072\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\b0\u00072\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jwl;", "", "", "vSsoid", "fSsoid", "Lcom/heytap/databaseengineservice/sync/responsebean/PullDataVersionsParams;", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/sunshine/SunshineStatPOJO;", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengineservice/sync/responsebean/PullDataVersionsParams;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "b", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface jwl {
    @x1e("v5/c2s/health/sunshine/querySunshineStatVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);

    @x1e("v5/c2s/health/sunshine/syncSunshine")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> b(@gy1 @Nullable Object body);

    @x1e("v5/c2s/health/sunshine/pullSunshineStatPageList")
    @NotNull
    ocd<DBBaseResponse<ResponseVersionsData<SunshineStatPOJO>>> c(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @NotNull PullDataVersionsParams body);
}
