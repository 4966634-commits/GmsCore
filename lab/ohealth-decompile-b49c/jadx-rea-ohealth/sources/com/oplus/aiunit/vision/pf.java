package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.AcOpenAccountManager;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;

/* loaded from: classes11.dex */
public class pf extends jb {
    public static volatile pf e = null;
    public static final Object f = new Object();
    public static long g = 600000;

    public pf() {
        super("OPEN_SDK");
    }

    public static pf y() {
        if (e == null) {
            synchronized (pf.class) {
                try {
                    if (e == null) {
                        e = new pf();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public void A(Context context, long j) {
        rg.e().a(context).c("key_account_info_last_request_time", Long.valueOf(j));
    }

    @Override // com.oplus.aiunit.vision.jb
    public void c(Context context, String str) {
        super.c(context, str);
        rg.e().b(context).a(context);
        AcOpenAccountConfig config = AcOpenAccountManager.getInstance().getConfig();
        if (config != null) {
            qg.a(context).b(context, config.getCountry());
        } else {
            qg.a(context).b(context, "");
        }
    }

    @Override // com.oplus.aiunit.vision.jb
    public void p(Context context, AcAuthResponse acAuthResponse, String str) {
        AcOpenAccountConfig config;
        String strC = si.c(acAuthResponse);
        if (TextUtils.isEmpty(strC) && !TextUtils.isEmpty(acAuthResponse.getIdToken()) && (config = AcOpenAccountManager.getInstance().getConfig()) != null) {
            strC = config.getCountry();
        }
        acAuthResponse.setIdToken(si.a(acAuthResponse));
        qg.a(context).b(context, strC);
        String strC2 = lc.c(context);
        if (strC2 != null && !"0".equals(strC2)) {
            v(context, strC2);
        }
        q(context, acAuthResponse, f("AC_ACCOUNT_AUTH_FILE_NAME"), str);
    }

    @Override // com.oplus.aiunit.vision.jb
    public void x(Context context, AcAccountInfo acAccountInfo) {
        if (acAccountInfo == null) {
            AcLogUtil.e("AcOpenLocalCacheUtils", "saveUserInfoCache info, but is null");
            return;
        }
        if (!lc.j(context)) {
            AcLogUtil.i("AcOpenLocalCacheUtils", "saveUserInfoCache account info not changed");
            return;
        }
        String country = "";
        if (TextUtils.isEmpty(acAccountInfo.getCountry())) {
            AcOpenAccountConfig config = AcOpenAccountManager.getInstance().getConfig();
            if (config != null) {
                country = config.getCountry();
            } else {
                AcLogUtil.e("AcOpenLocalCacheUtils", "config is null");
            }
        } else {
            country = acAccountInfo.getCountry();
        }
        qg.a(context).b(context, country);
        String strD = lc.d(context);
        if (strD == null || "0".equals(strD)) {
            AcLogUtil.i("AcOpenLocalCacheUtils", "saveUserInfoCache ac version not support");
            o();
            return;
        }
        synchronized (f) {
            try {
                if (!lc.j(context)) {
                    AcLogUtil.i("AcOpenLocalCacheUtils", "saveUserInfoCache account info not changed synchronized");
                    return;
                }
                t(context, strD);
                s(context, acAccountInfo);
                o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long z(Context context) {
        return ((Long) rg.e().a(context).b("key_account_info_last_request_time", 0L)).longValue();
    }
}
