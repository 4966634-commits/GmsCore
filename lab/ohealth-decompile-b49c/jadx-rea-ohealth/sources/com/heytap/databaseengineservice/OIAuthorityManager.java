package com.heytap.databaseengineservice;

import android.os.Binder;
import com.heytap.databaseengine.apiv2.IAuthorityManager;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xwa;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class OIAuthorityManager extends IAuthorityManager.Stub {
    private static final String TAG = "OIAuthorityManager";
    private final List<Object> blanketDataReturn = new ArrayList();

    @Override // com.heytap.databaseengine.apiv2.IAuthorityManager
    public void revoke(ICommonListener iCommonListener) {
        if (q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.b()) {
            wm4.d(TAG, "ssoid is null!");
            xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE, this.blanketDataReturn);
            q42.trackReport.o("revoke", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE), "");
            return;
        }
        String[] packagesForUid = q42.common.c().getPackageManager().getPackagesForUid(Binder.getCallingUid());
        if (packagesForUid == null) {
            q42.trackReport.o("revoke", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
            xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, this.blanketDataReturn);
            return;
        }
        for (String str : packagesForUid) {
            ArrayList arrayList = new ArrayList();
            q42 q42Var = q42.a;
            if (q42Var.g().f(str, arrayList)) {
                q42Var.g().e(str, iCommonListener);
                q42.trackReport.o("revoke", Binder.getCallingUid(), String.valueOf(0), "");
                return;
            }
        }
        xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, this.blanketDataReturn);
        q42.trackReport.o("revoke", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
    }

    @Override // com.heytap.databaseengine.apiv2.IAuthorityManager
    public void valid(ICommonListener iCommonListener) {
        try {
            if (q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.b()) {
                wm4.d(TAG, "ssoid is null!");
                xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE, this.blanketDataReturn);
                q42.trackReport.o("valid", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE), "");
                return;
            }
            String[] packagesForUid = q42.common.c().getPackageManager().getPackagesForUid(Binder.getCallingUid());
            if (packagesForUid == null) {
                xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, this.blanketDataReturn);
                q42.trackReport.o("valid", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
                return;
            }
            for (String str : packagesForUid) {
                ArrayList arrayList = new ArrayList();
                if (q42.a.g().f(str, arrayList)) {
                    xwa.d(iCommonListener, 0, arrayList);
                    q42.trackReport.o("valid", Binder.getCallingUid(), String.valueOf(0), "");
                    return;
                }
            }
            xwa.a(iCommonListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE, this.blanketDataReturn);
            q42.trackReport.o("valid", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
        } catch (Exception e) {
            wm4.b(TAG, "read data e = " + e.getMessage());
            xwa.a(iCommonListener, 101002, this.blanketDataReturn);
            q42.trackReport.o("valid", Binder.getCallingUid(), String.valueOf(101002), "");
        }
    }
}
