package com.oplus.accountsdk.open;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.accountsdk.base.account.ILogoutCallback;
import com.oplus.accountsdk.base.account.config.AcAccountConfig;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.AcOpenAccountManager;
import com.oplus.accountsdk.open.broadcast.AcOpenAccountOperateReceiver;
import com.oplus.accountsdk.open.clients.AcOpenInnerAccountClient;
import com.oplus.aiunit.vision.cd;
import com.oplus.aiunit.vision.fo9;
import com.oplus.aiunit.vision.lc;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.oc;
import com.oplus.aiunit.vision.pf;
import com.oplus.aiunit.vision.qg;
import com.oplus.aiunit.vision.sa;
import com.oplus.aiunit.vision.ws9;
import com.oplus.aiunit.vision.zj;

@Keep
/* loaded from: classes11.dex */
public class AcOpenAccountManager extends sa {
    private static final String TAG = "AcOpenAccountManager";
    private AcOpenAccountConfig currentOpenConfig;
    private Context mContext;
    AcOpenAccountOperateReceiver receiver;

    public static class a {
        public static final AcOpenAccountManager a = new AcOpenAccountManager();
    }

    public static /* synthetic */ void a(AcOpenAccountManager acOpenAccountManager, Context context, String str, AcAccountConfig acAccountConfig) {
        acOpenAccountManager.getClass();
        oc.i().l(context, str, acOpenAccountManager.currentOpenConfig, new o9() { // from class: com.oplus.aiunit.vision.hc
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                AcLogUtil.d(AcOpenAccountManager.TAG, "init end");
            }
        });
        String strM = pf.y().m(context);
        qg qgVarA = qg.a(context);
        if (TextUtils.isEmpty(strM)) {
            strM = ((AcOpenAccountConfig) acAccountConfig).getCountry();
        }
        qgVarA.b(context, strM);
    }

    public static AcOpenAccountManager getInstance() {
        return a.a;
    }

    private void registerLogoutReceiver(Context context) {
        if (this.receiver != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(cd.b());
        intentFilter.addAction(cd.a());
        this.receiver = new AcOpenAccountOperateReceiver();
        AcLogUtil.i(TAG, "registerLogoutReceiver, SDK >= 26");
        context.registerReceiver(this.receiver, intentFilter, 4);
    }

    @Override // com.oplus.aiunit.vision.sa
    public fo9 createClient(String str) {
        return new AcOpenInnerAccountClient(this.mContext, str);
    }

    @Override // com.oplus.aiunit.vision.sa
    public Intent getAccountSettingIntent(Context context) {
        return lc.e(context, "com.usercenter.action.activity.SDK_CORE_SETTING", AcBaseTraceHelper.d(getConfig().getAppI()), "user_center");
    }

    public AcOpenAccountConfig getConfig() {
        return this.currentOpenConfig;
    }

    @Override // com.oplus.aiunit.vision.sa
    public int getSdkVersion() {
        return 30007;
    }

    @Override // com.oplus.aiunit.vision.sa
    public void init(final Context context, final AcAccountConfig acAccountConfig) {
        final String strD = AcBaseTraceHelper.d(acAccountConfig.getAppI());
        AcLogUtil.i(TAG, "init invoke appid=" + acAccountConfig.getAppI() + "traceId=" + strD, true);
        this.mContext = context.getApplicationContext();
        AcLogUtil.i(TAG, "init start");
        this.currentOpenConfig = (AcOpenAccountConfig) acAccountConfig;
        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.ic
            @Override // java.lang.Runnable
            public final void run() {
                AcOpenAccountManager.a(this.i, context, strD, acAccountConfig);
            }
        });
        registerLogoutReceiver(context);
    }

    @Override // com.oplus.aiunit.vision.sa
    public boolean isOpen() {
        return true;
    }

    public boolean isOverseaOnePlus() {
        return (getConfig() == null || !AcOpenAccountConfig.Brand.BRAND_ONEPLUS.getName().equalsIgnoreCase(this.currentOpenConfig.getBrand()) || "CN".equalsIgnoreCase(this.currentOpenConfig.getCountry())) ? false : true;
    }

    @Override // com.oplus.aiunit.vision.sa
    public void registerLoginCallback(ws9 ws9Var) {
        if (ws9Var != null) {
            AcOpenAccountOperateReceiver.c.add(ws9Var);
        }
    }

    @Override // com.oplus.aiunit.vision.sa
    public void registerLogoutCallback(ILogoutCallback iLogoutCallback) {
        AcLogUtil.i(TAG, "registerLogoutCallback invoke ");
        if (iLogoutCallback != null) {
            AcOpenAccountOperateReceiver.b.add(iLogoutCallback);
        }
    }

    @Override // com.oplus.aiunit.vision.sa
    public void unregisterLoginCallback(ws9 ws9Var) {
        if (ws9Var != null) {
            AcOpenAccountOperateReceiver.c.remove(ws9Var);
        }
    }

    @Override // com.oplus.aiunit.vision.sa
    public void unregisterLogoutCallback(ILogoutCallback iLogoutCallback) {
        AcLogUtil.i(TAG, "unregisterLogoutCallback invoke ");
        if (iLogoutCallback != null) {
            AcOpenAccountOperateReceiver.b.remove(iLogoutCallback);
        }
    }
}
