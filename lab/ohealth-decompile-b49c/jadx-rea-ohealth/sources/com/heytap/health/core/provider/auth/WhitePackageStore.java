package com.heytap.health.core.provider.auth;

import com.heytap.health.core.provider.auth.struct.PullWhiteCallerListParas;
import com.heytap.health.core.provider.auth.struct.WhiteCallerBody;
import com.heytap.health.network.core.BaseResponse;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.vse;
import com.oplus.aiunit.vision.yib;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
class WhitePackageStore {
    private static final String TAG = "WhitePackageStore";

    public static /* synthetic */ boolean b(BaseResponse baseResponse) {
        if (baseResponse == null) {
            f2b.o(TAG, "response is null");
            return false;
        }
        f2b.o(TAG, "get WhiteCallerList" + baseResponse);
        return baseResponse.getBody() != null;
    }

    public static /* synthetic */ boolean c(BaseResponse baseResponse) {
        f2b.o(TAG, "get WhiteCallerList errCode: " + baseResponse.getErrorCode());
        return baseResponse.getErrorCode() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$initWhitePackageInfo$2(BaseResponse baseResponse) throws Throwable {
        savePackageInfoToSp((WhiteCallerBody) baseResponse.getBody());
        return Boolean.TRUE;
    }

    private void savePackageInfoToSp(WhiteCallerBody whiteCallerBody) {
        if (whiteCallerBody.getSwitchStatus() != 1) {
            f2b.o(TAG, "switch status is " + whiteCallerBody.getSwitchStatus());
            return;
        }
        f2b.o(TAG, "start save package info to Sp.");
        List<WhiteCallerBody.ConfigBean> listD = nk8.d(whiteCallerBody.getConfig(), WhiteCallerBody.ConfigBean.class);
        if (listD == null) {
            return;
        }
        f2b.o(TAG, listD.toString());
        hnh.m("sdkWhiteCallerList").c();
        for (WhiteCallerBody.ConfigBean configBean : listD) {
            hnh.m("sdkWhiteCallerList").B(configBean.getPackageName(), nk8.g(configBean));
        }
    }

    public Map<String, WhiteCallerBody.ConfigBean> getCallerMap() {
        WhiteCallerBody.ConfigBean configBean;
        HashMap map = new HashMap();
        f2b.o(TAG, "load white list start.");
        String[] strArrF = hnh.m("sdkWhiteCallerList").f();
        f2b.c(TAG, "keySets: " + Arrays.toString(strArrF));
        for (String str : strArrF) {
            if (!str.equals(hnh.l().s()) && (configBean = (WhiteCallerBody.ConfigBean) nk8.a(hnh.m("sdkWhiteCallerList").t(str), WhiteCallerBody.ConfigBean.class)) != null) {
                map.put(configBean.getPackageName(), configBean);
            }
        }
        return map;
    }

    public yib<Boolean> initWhitePackageInfo() {
        return ((SyncAuthCallerlistService) k3h.b(SyncAuthCallerlistService.class)).queryWhiteCallerList(new PullWhiteCallerListParas(3)).y(mqh.d()).n(new vse() { // from class: com.heytap.health.core.provider.auth.a
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return WhitePackageStore.c((BaseResponse) obj);
            }
        }).e(new vse() { // from class: com.heytap.health.core.provider.auth.b
            @Override // com.oplus.aiunit.vision.vse
            public final boolean test(Object obj) {
                return WhitePackageStore.b((BaseResponse) obj);
            }
        }).i(new g98() { // from class: com.heytap.health.core.provider.auth.c
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$initWhitePackageInfo$2((BaseResponse) obj);
            }
        });
    }
}
