package com.oplus.aiunit.vision;

import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class bz8 {
    public IDataReadResultListener a;
    public ICommonListener b;
    public IDataOperateListener c;
    public final List<Object> d;
    public boolean e;

    public bz8() {
        this.e = false;
        this.d = new ArrayList();
    }

    public final void a(int i) {
        ICommonListener iCommonListener = this.b;
        if (iCommonListener != null) {
            xwa.a(iCommonListener, i, this.d);
        }
        IDataReadResultListener iDataReadResultListener = this.a;
        if (iDataReadResultListener != null) {
            xwa.c(iDataReadResultListener, this.d, i, 2);
        }
        IDataOperateListener iDataOperateListener = this.c;
        if (iDataOperateListener != null) {
            xwa.b(iDataOperateListener, i, this.d);
        }
    }

    public boolean b(String str) {
        try {
            if (q42.com.platform.account.webview.constant.Constants.PRODUCT java.lang.String.b()) {
                wm4.d("HealthPlatformChecker", "do not grant login");
                a(iz6.a(this.e, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE));
                return true;
            }
            wm4.c("HealthPlatformChecker", "read: start table is " + str);
            if (q42.operationAuth.h(str)) {
                return false;
            }
            wm4.c("HealthPlatformChecker", "read: read authority deny. Table: " + str);
            a(iz6.a(this.e, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE));
            return true;
        } catch (Exception e) {
            wm4.b("HealthPlatformChecker", "read data e = " + e.getMessage());
            a(iz6.a(this.e, 101006));
            return true;
        }
    }

    public void c(boolean z) {
        this.e = z;
    }

    public bz8(IDataReadResultListener iDataReadResultListener) {
        this();
        this.a = iDataReadResultListener;
    }

    public bz8(ICommonListener iCommonListener) {
        this();
        this.b = iCommonListener;
    }

    public bz8(IDataOperateListener iDataOperateListener) {
        this();
        this.c = iDataOperateListener;
    }
}
