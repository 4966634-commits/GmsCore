package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.db.table.DBSleep;
import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.ResponseVersionsData;
import com.heytap.databaseengineservice.sync.responsebean.SleepIndexPOJO;
import com.heytap.databaseengineservice.sync.responsebean.SleepRRIntervalPOJO;
import com.heytap.databaseengineservice.sync.responsebean.SleepStatPOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import com.heytap.databaseengineservice.sync.responsebean.newsleep.SleepAdvicePOJO;
import com.heytap.databaseengineservice.sync.responsebean.newsleep.SleepHeartRateStatPOJO;
import java.util.List;

/* loaded from: classes8.dex */
public interface mfj {
    @x1e("v3/c2s/health/sleep/querySleepIndexStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> a(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepAdviceData")
    ocd<DBBaseResponse<List<SleepAdvicePOJO>>> b(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/syncSleepAdvice")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> c(@gy1 Object obj);

    @x1e("v5/c2s/health/sleep/syncSleepRRIntervalDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> d(@gy1 Object obj);

    @x1e("v5/c2s/health/sleep/querySleepRRIntervalDetailData")
    ocd<DBBaseResponse<List<SleepRRIntervalPOJO>>> e(@gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepStatusVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> f(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/syncSleepStat")
    ocd<DBBaseResponse<Long>> g(@gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepIndexStatData")
    ocd<DBBaseResponse<List<SleepIndexPOJO>>> h(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v1/c2s/health/sleep/querySleepHeartRateStatData")
    ocd<DBBaseResponse<List<SleepHeartRateStatPOJO>>> i(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepAdviceVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> j(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/syncSleepIndexStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> k(@gy1 Object obj);

    @x1e("v2/c2s/health/sleep/querySleepStatusData")
    ocd<DBBaseResponse<List<DBSleep>>> l(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/sleep/pullSleepStatusData")
    ocd<DBBaseResponse<List<DBSleep>>> m(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepHeartRateStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> n(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v5/c2s/health/sleep/pullSleepRRIntervalDetailData")
    ocd<DBBaseResponse<List<SleepRRIntervalPOJO>>> o(@gy1 Object obj);

    @x1e("v1/c2s/health/sleep/pullStatVersionPageData")
    ocd<DBBaseResponse<ResponseVersionsData<SleepStatPOJO>>> p(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/pullSleepAdviceData")
    ocd<DBBaseResponse<List<SleepAdvicePOJO>>> q(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/syncSleepHeartRateStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> r(@gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepStatVersionList")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> s(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/sleep/syncSleepStatus")
    ocd<DBBaseResponse<Long>> t(@gy1 Object obj);

    @x1e("v3/c2s/health/sleep/querySleepRRIntervalDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> u(@gy1 Object obj);
}
