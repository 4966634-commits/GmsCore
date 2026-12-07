package com.oplus.aiunit.vision;

import com.heytap.databaseengineservice.sync.network.DBBaseResponse;
import com.heytap.databaseengineservice.sync.responsebean.HrvCloudData;
import com.heytap.databaseengineservice.sync.responsebean.OsaResultPOJO;
import com.heytap.databaseengineservice.sync.responsebean.PushSportHealthDataRspBody;
import com.heytap.databaseengineservice.sync.responsebean.SnoreEnvNoisePOJO;
import com.heytap.databaseengineservice.sync.responsebean.SnoreFeaturePOJO;
import com.heytap.databaseengineservice.sync.responsebean.VersionListRspBodyNewModify;
import java.util.List;

/* loaded from: classes8.dex */
public interface erd {
    @x1e("v2/c2s/health/heartRateVar/syncHeartRateVarDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> a(@gy1 Object obj);

    @x1e("v2/c2s/health/snore/syncSnoreStat")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> b(@gy1 Object obj);

    @x1e("v2/c2s/health/heartRateVar/queryHeartRateVarDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> c(@gy1 Object obj);

    @x1e("v2/c2s/health/heartRateVar/queryHeartRateVarDetailData")
    ocd<DBBaseResponse<List<HrvCloudData>>> d(@gy1 Object obj);

    @x1e("v2/c2s/health/snore/querySnoreStatData")
    ocd<DBBaseResponse<List<OsaResultPOJO>>> e(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/heartRateVar/pullHeartRateVarDetailData")
    ocd<DBBaseResponse<List<HrvCloudData>>> f(@gy1 Object obj);

    @x1e("v3/c2s/health/snore/syncSnoreEnvNoiseDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> g(@gy1 Object obj);

    @x1e("v3/c2s/health/snore/pullSnoreEnvNoiseDetailData")
    ocd<DBBaseResponse<List<SnoreEnvNoisePOJO>>> h(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v2/c2s/health/snore/querySnoreStatVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> i(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/snore/pullSnoreFeatureDetailData")
    ocd<DBBaseResponse<List<SnoreFeaturePOJO>>> j(@gy1 Object obj);

    @x1e("v3/c2s/health/snore/querySnoreFeatureDetailData")
    ocd<DBBaseResponse<List<SnoreFeaturePOJO>>> k(@gy1 Object obj);

    @x1e("v3/c2s/health/snore/querySnoreEnvNoiseDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> l(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/snore/querySnoreEnvNoiseDetailData")
    ocd<DBBaseResponse<List<SnoreEnvNoisePOJO>>> m(@uq8("virtual-ssoid") String str, @uq8("encrypt-friend-ssoid") String str2, @gy1 Object obj);

    @x1e("v3/c2s/health/snore/querySnoreFeatureDetailVersion")
    ocd<DBBaseResponse<VersionListRspBodyNewModify>> n(@gy1 Object obj);

    @x1e("v3/c2s/health/snore/syncSnoreFeatureDetail")
    ocd<DBBaseResponse<PushSportHealthDataRspBody>> o(@gy1 Object obj);
}
