package com.oplus.aiunit.vision;

import com.heytap.health.home.datacard.DataPresenter;
import com.heytap.health.home.datacard.UserRankBean;
import com.heytap.health.home.rankpage.RankListBean;
import com.heytap.health.home.rankpage.RankPresenter;
import com.heytap.health.network.core.BaseResponse;

/* loaded from: classes10.dex */
public interface flf {
    @x1e("v1/c2s/sport/location/reportRegion")
    ocd<BaseResponse<UserRankBean>> a(@gy1 DataPresenter.RankReqParams rankReqParams);

    @x1e("v1/c2s/sport/location/queryRegionRank")
    ocd<BaseResponse<RankListBean>> b(@gy1 RankPresenter.RankListParams rankListParams);
}
