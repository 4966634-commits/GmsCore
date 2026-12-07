package com.heytap.health.core.provider.auth;

import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.heytap.health.core.provider.auth.struct.PackageClientBody;
import com.heytap.health.core.provider.auth.struct.PackageInfoBody;
import com.heytap.health.core.provider.auth.struct.PullWhiteCallerListParas;
import com.heytap.health.core.provider.auth.struct.PushAuthCallerListParas;
import com.heytap.health.core.provider.auth.struct.WhiteCallerBody;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.ab8;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.h5f;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.x1e;
import java.util.List;

/* loaded from: classes10.dex */
public interface SyncAuthCallerlistService {
    @x1e("v1/app/deletePermission")
    ocd<BaseResponse<List<AuthCallerBody>>> deleteAuthCallerList(@h5f("clientId") String str);

    @x1e("v1/app/permission")
    ocd<BaseResponse<List<PushAuthCallerListParas>>> pushAuthCallerList(@gy1 List<PushAuthCallerListParas> list);

    @ab8("v1/permission")
    lki<BaseResponse<List<AuthCallerBody>>> queryAuthCallerList(@h5f("clientId") String str);

    @ab8("v1/app/client")
    lki<BaseResponse<List<PackageClientBody>>> queryClient();

    @ab8("v1/app/clientIds")
    lki<BaseResponse<List<PackageInfoBody>>> queryClientIdList();

    @x1e("v1/c2s/switch/querySwitchStatus")
    lki<BaseResponse<WhiteCallerBody>> queryWhiteCallerList(@gy1 PullWhiteCallerListParas pullWhiteCallerListParas);

    @x1e("v1/app/revoke")
    ocd<BaseResponse<List<AuthCallerBody>>> revokeAuthCallerList(@h5f("clientId") String str);
}
