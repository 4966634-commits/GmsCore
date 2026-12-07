package com.oplus.aiunit.vision;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.AssessmentRecordPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0006\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\n\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\n\u0010\u0007J3\u0010\u000b\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b0\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u000b\u0010\u0007J+\u0010\r\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004\u0018\u00010\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\r\u0010\u0007¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/no0;", "", TtmlNode.TAG_BODY, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengineservice/sync/network/DBBaseResponse;", "Lcom/heytap/databaseengineservice/sync/responsebean/VersionListRspBodyNewModify;", "c", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengineservice/sync/responsebean/AssessmentRecordPOJO;", "f", "d", "Lcom/heytap/databaseengineservice/sync/responsebean/PushSportHealthDataRspBody;", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface no0 {
    @x1e("v3/c2s/health/cardiovascular/queryCardiovascularRecordVersion")
    @Nullable
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 @Nullable Object body);

    @x1e("v3/c2s/health/cardiovascular/queryCardiovascularRecordData")
    @Nullable
    ocd<DBBaseResponse<List<AssessmentRecordPOJO>>> d(@gy1 @Nullable Object body);

    @x1e("v3/c2s/health/cardiovascular/syncCardiovascularRecord")
    @Nullable
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> e(@gy1 @Nullable Object body);

    @x1e("v3/c2s/health/cardiovascular/pullCardiovascularRecordData")
    @Nullable
    ocd<DBBaseResponse<List<AssessmentRecordPOJO>>> f(@gy1 @Nullable Object body);
}
