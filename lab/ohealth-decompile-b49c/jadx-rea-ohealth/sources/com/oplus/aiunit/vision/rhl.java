package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullDataVersionsParams;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.gymstrengthtraining.StrengthTrainingActionPOJO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\t\u0010\nJC\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00070\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00070\u00062\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/rhl;", "", "", "vSsoid", "fSsoid", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/responsebean/PullDataVersionsParams;", "Lcom/heytap/databaseengineservice/sync/responsebean/ResponseVersionsData;", "Lcom/heytap/databaseengineservice/sync/responsebean/gymstrengthtraining/StrengthTrainingActionPOJO;", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengineservice/sync/responsebean/PullDataVersionsParams;)Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "b", "(Ljava/util/List;)Lcom/oplus/aiunit/vision/ocd;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface rhl {
    @x1e("v5/c2s/health/strengthTrainingAction/version")
    @NotNull
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @Nullable Object body);

    @x1e("v5/c2s/health/strengthTrainingAction/sync")
    @NotNull
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> b(@gy1 @NotNull List<StrengthTrainingActionPOJO> body);

    @x1e("v5/c2s/health/strengthTrainingAction/page")
    @NotNull
    ocd<DBBaseResponse<ResponseVersionsData<StrengthTrainingActionPOJO>>> c(@uq8("virtual-ssoid") @Nullable String vSsoid, @uq8("encrypt-friend-ssoid") @Nullable String fSsoid, @gy1 @NotNull PullDataVersionsParams body);
}
