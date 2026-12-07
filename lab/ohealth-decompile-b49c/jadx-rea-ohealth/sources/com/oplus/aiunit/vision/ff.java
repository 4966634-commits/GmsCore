package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.platform.usercenter.ac.env.AccountUrlManager;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class ff extends yc {
    @Override // com.oplus.aiunit.vision.yc, com.oplus.aiunit.vision.io9
    public void a(Context context, AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, ResultReceiver resultReceiver) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        AcOpenCoreConfig acOpenCoreConfig = (AcOpenCoreConfig) ib.c(str2, AcOpenCoreConfig.class);
        if (acOpenCoreConfig == null) {
            AcLogUtil.i("AcOpenInitIpcExecutor", "init hostConfig is null", true);
            return;
        }
        AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
        if (acOpenCoreConfigA != null && acOpenCoreConfigA.isHost() && !acOpenCoreConfig.isHost()) {
            AcLogUtil.i("AcOpenInitIpcExecutor", "init is intercept ,hostConfig = " + acOpenCoreConfigA.toString(), true);
            return;
        }
        sj.c(context).i(AcOpenGetTokenExecutor.COUNTRY_KEY, acOpenCoreConfig.getCountry());
        sj.c(context).i("brand", acOpenCoreConfig.getBrand());
        sj.c(context).h("isHost", acOpenCoreConfig.isHost());
        bd.c().d(acOpenCoreConfig);
        bd.c().e(acBasicInfoBean);
        AccountUrlManager.init(context, qc.i());
        di.k(acOpenCoreConfig.getBrand(), acOpenCoreConfig.getCountry());
        AcOpenCoreNetworkUtil.discardClientCreatedBeforeInit();
        yc.h(resultReceiver, new Bundle());
    }

    @Override // com.oplus.aiunit.vision.yc
    public boolean f() {
        return false;
    }
}
