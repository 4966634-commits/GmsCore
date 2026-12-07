package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.physicalmental.PhysicalMentalPOJO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JE\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\n\u0010\u000bJE\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\f0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\r\u0010\u000bJ?\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000f\u0010\u000bJ'\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00070\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nle;", "", "", "vSsoid", "fSsoid", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/physicalmental/PhysicalMentalPOJO;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "", "e", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "b", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface nle {
    @x1e("v4/c2s/health/physical/mental/queryPhysicalMentalHealthDetailVersion")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);

    @x1e("v4/c2s/health/physical/mental/syncPhysicalMentalHealthDetail")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> b(@gy1 @Nullable Object body);

    @x1e("v4/c2s/health/physical/mental/pullPhysicalMentalHealthDetailData")
    @NotNull
    ocd<DBBaseResponse<List<PhysicalMentalPOJO>>> c(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);

    @x1e("v4/c2s/health/physical/mental/queryPhysicalMentalHealthDetailData")
    @NotNull
    ocd<DBBaseResponse<List<PhysicalMentalPOJO>>> e(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);
}
