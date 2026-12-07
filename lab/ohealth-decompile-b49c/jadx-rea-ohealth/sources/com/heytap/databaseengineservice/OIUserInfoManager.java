package com.heytap.databaseengineservice;

import android.os.Binder;
import com.heytap.databaseengine.apiv2.IUserInfoManager;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bz8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xwa;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class OIUserInfoManager extends IUserInfoManager.Stub {
    private static final String TAG = "OIUserInfoManager";

    @Override // com.heytap.databaseengine.apiv2.IUserInfoManager
    public void readUserInfo(ICommonListener iCommonListener) {
        xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE, null);
    }

    @Override // com.heytap.databaseengine.apiv2.IUserInfoManager
    public void readV2(ICommonListener iCommonListener) {
        if (new bz8(iCommonListener).b(q42.operationAuth.j())) {
            xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, null);
            q42.trackReport.o("UserInfo_readV2", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
            return;
        }
        String[] packagesForUid = q42.common.c().getPackageManager().getPackagesForUid(Binder.getCallingUid());
        ArrayList arrayList = new ArrayList();
        DataSet.b bVarI = q42.operationAuth.i(packagesForUid);
        try {
            if (bVarI.c().getDataPoints().isEmpty()) {
                iCommonListener.onFailure(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, new ArrayList());
                q42.trackReport.o("UserInfo_readV2", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
                return;
            }
            arrayList.add(bVarI.c());
            try {
                iCommonListener.onSuccess(0, arrayList);
                q42.trackReport.o("UserInfo_readV2", Binder.getCallingUid(), String.valueOf(0), "");
            } catch (Exception e) {
                wm4.b(TAG, e.toString());
            }
        } catch (Exception e2) {
            wm4.b(TAG, e2.toString());
        }
    }
}
