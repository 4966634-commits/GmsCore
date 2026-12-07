package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.physicalmental.PhysicalMentalAchievementPOJO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JE\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/uke;", "", "", "vSsoid", "fSsoid", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalAchievementPOJO;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "b", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface uke {
    @x1e("v4/c2s/health/physical/mental/queryPhysicalMentalHealthAchievementVersionList")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);

    @x1e("v4/c2s/health/physical/mental/syncPhysicalMentalHealthAchievement")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> b(@gy1 @Nullable Object body);

    @x1e("v1/c2s/health/physical/mental/pullAchievementVersionPageData")
    @NotNull
    ocd<DBBaseResponse<ResponseVersionsData<PhysicalMentalAchievementPOJO>>> c(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);
}
