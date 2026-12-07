package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBHearingHealth;
import com.heytap.databaseengineservice.db.table.DBHearingHealthStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface p19 {
    @x1e("v2/c2s/health/audition/syncAuditionRecordDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 Object obj);

    @x1e("v2/c2s/health/audition/queryAuditionRecordDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 Object obj);

    @x1e("v2/c2s/health/audition/queryAuditionRecordDetailData")
    ocd<DBBaseResponse<List<DBHearingHealth>>> d(@gy1 Object obj);

    @x1e("v2/c2s/health/audition/syncAuditionRecordStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> e(@gy1 Object obj);

    @x1e("v2/c2s/health/audition/pullAuditionRecordDetailData")
    ocd<DBBaseResponse<List<DBHearingHealth>>> f(@gy1 Object obj);

    @x1e("v2/c2s/health/audition/queryAuditionRecordStatData")
    ocd<DBBaseResponse<List<DBHearingHealthStat>>> g(@gy1 Object obj);

    @x1e("v2/c2s/health/audition/queryAuditionRecordStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> h(@gy1 Object obj);
}
