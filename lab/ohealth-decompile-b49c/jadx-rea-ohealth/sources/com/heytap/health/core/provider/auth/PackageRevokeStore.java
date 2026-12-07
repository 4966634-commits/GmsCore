package com.heytap.health.core.provider.auth;

import android.os.RemoteException;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.health.core.provider.auth.struct.AuthCallerBody;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nk8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class PackageRevokeStore {
    private static final String TAG = "PackageRevokeStore";

    private void revokeSyncToCloud(String str, ICommonListener iCommonListener) {
    }

    public void revoke(String str, ICommonListener iCommonListener) {
        Map<String, AuthCallerBody> authCallerMap = ThirdAuthScopeList.getAuthCallerMap();
        if (!authCallerMap.containsKey(str)) {
            try {
                iCommonListener.onFailure(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, new ArrayList());
                return;
            } catch (RemoteException e) {
                f2b.g(TAG, e.getMessage());
                return;
            }
        }
        AuthCallerBody authCallerBody = authCallerMap.get(str);
        Objects.requireNonNull(authCallerBody);
        String clientId = authCallerBody.getClientId();
        List<AuthCallerBody.ScopeBean> scope = authCallerBody.getScope();
        new ScopeMigrate().syncStatusToOldConfig(jf8.a(), str, "READ_DAILY_ACTIVITY", false);
        boolean z = false;
        for (AuthCallerBody.ScopeBean scopeBean : scope) {
            if (scopeBean.isSelected()) {
                scopeBean.setSelected(false);
                z = true;
            }
        }
        if (z) {
            authCallerBody.setUpdateTimestamp(0L);
            authCallerBody.setAuthorized(false);
            hnh.m("health_scopes_completed_list" + bm.a().getSsoid()).B(clientId, nk8.g(authCallerBody));
            revokeSyncToCloud(clientId, iCommonListener);
            return;
        }
        f2b.o(TAG, "do not authorize.");
        try {
            iCommonListener.onFailure(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, new ArrayList());
        } catch (RemoteException e2) {
            f2b.g(TAG, "RemoteException e = " + e2.getMessage());
        }
    }
}
