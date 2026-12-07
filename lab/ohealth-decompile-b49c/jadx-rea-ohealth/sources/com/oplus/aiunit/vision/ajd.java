package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBOneTimeSport;
import com.heytap.databaseengineservice.db.table.DBOneTimeSportStat;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PullSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNew;

/* loaded from: classes8.dex */
public interface ajd {
    @x1e("v3/c2s/sport/data/deleteSportRecord")
    ocd<DBBaseResponse<Object>> a(@gy1 Object obj);

    @x1e("v3/c2s/sport/data/querySportStatData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<DBOneTimeSportStat>>> b(@gy1 Object obj);

    @x1e("v3/c2s/sport/data/querySportRecordVersion")
    ocd<DBBaseResponse<VersionListRspBodyNew>> c(@gy1 Object obj);

    @x1e("v4/c2s/sport/data/querySportRecordData")
    ocd<DBBaseResponse<PullSportHealthDataRspBody<DBOneTimeSport>>> d(@gy1 Object obj);

    @x1e("v3/c2s/sport/data/querySportStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNew>> e(@gy1 Object obj);

    @x1e("v3/c2s/sport/data/syncSportStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> f(@gy1 Object obj);

    @x1e("v4/c2s/sport/data/syncSportRecord")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> g(@gy1 Object obj);
}
