package com.heytap.health.account_impl;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.router.libcore.LibCoreRrouterService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;

@Route(path = "/lib_core/LibCoreRrouterService")
/* loaded from: classes8.dex */
public class LibCoreRrouterServiceImpl implements LibCoreRrouterService {
    @Override // com.heytap.health.base.router.libcore.LibCoreRrouterService
    public String E3() {
        String strA = bm.a().a();
        f2b.c("LibCoreRrouterServiceImpl", "getHeyToken | token=" + strA);
        return strA;
    }

    @Override // com.heytap.health.base.router.libcore.LibCoreRrouterService
    public String f() {
        String strF = bm.a().f();
        f2b.c("LibCoreRrouterServiceImpl", "accountCountry | country=" + strF);
        return strF;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.heytap.health.base.router.libcore.LibCoreRrouterService
    public boolean isLogin() {
        boolean zIsLogin = bm.a().isLogin();
        f2b.o("LibCoreRrouterServiceImpl", "isLogin | login=" + zIsLogin);
        return zIsLogin;
    }
}
