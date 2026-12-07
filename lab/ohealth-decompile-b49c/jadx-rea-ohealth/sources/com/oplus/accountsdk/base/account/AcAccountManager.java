package com.oplus.accountsdk.base.account;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import com.oplus.accountsdk.base.account.clients.AcAccountClientWrapper;
import com.oplus.accountsdk.base.account.config.AcAccountConfig;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.fo9;
import com.oplus.aiunit.vision.ko9;
import com.oplus.aiunit.vision.r9;
import com.oplus.aiunit.vision.sa;
import com.oplus.aiunit.vision.tj;
import com.oplus.aiunit.vision.ui;
import com.oplus.aiunit.vision.ws9;
import com.platform.usercenter.account.ams.ipc.utils.AcIpcLogUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Keep
/* loaded from: classes11.dex */
public class AcAccountManager {
    private static final String TAG = "AcAccountManager";
    private static sa accountManager = null;
    private static final ConcurrentHashMap<String, fo9> clientMap = new ConcurrentHashMap<>();
    private static AcAccountConfig hostConfig = null;
    private static boolean isGuest = false;

    public class a implements AcIpcLogUtil.IAcLogImpl {
        @Override // com.platform.usercenter.account.ams.ipc.utils.AcIpcLogUtil.IAcLogImpl
        public void d(String str, String str2) {
            AcLogUtil.d(str, str2);
        }

        @Override // com.platform.usercenter.account.ams.ipc.utils.AcIpcLogUtil.IAcLogImpl
        public void e(String str, String str2) {
            AcLogUtil.e(str, str2);
        }

        @Override // com.platform.usercenter.account.ams.ipc.utils.AcIpcLogUtil.IAcLogImpl
        public void i(String str, String str2) {
            AcLogUtil.i(str, str2);
        }

        @Override // com.platform.usercenter.account.ams.ipc.utils.AcIpcLogUtil.IAcLogImpl
        public void w(String str, String str2) {
            AcLogUtil.w(str, str2);
        }
    }

    public static Intent getAccountSettingIntent(Context context) {
        if (getAndAssertAccountManager("getAccountSettingIntent") != null) {
            return accountManager.getAccountSettingIntent(context);
        }
        return null;
    }

    private static sa getAndAssertAccountManager(String str) {
        if (accountManager == null) {
            AcLogUtil.i(TAG, "accountManager is null ,invoke method = " + str, true);
        }
        return accountManager;
    }

    public static fo9 getClient(String str) {
        fo9 acAccountClientWrapper;
        fo9 fo9VarCreateClient;
        AcLogUtil.i(TAG, "getClient,appI=" + str, true);
        ConcurrentHashMap<String, fo9> concurrentHashMap = clientMap;
        fo9 fo9Var = concurrentHashMap.get(str);
        if (fo9Var != null || getAndAssertAccountManager("getClient") == null) {
            return fo9Var;
        }
        synchronized (AcAccountManager.class) {
            try {
                acAccountClientWrapper = concurrentHashMap.get(str);
                if (acAccountClientWrapper == null && (fo9VarCreateClient = accountManager.createClient(str)) != null) {
                    acAccountClientWrapper = new AcAccountClientWrapper(fo9VarCreateClient);
                    concurrentHashMap.put(str, acAccountClientWrapper);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return acAccountClientWrapper;
    }

    public static int getSdkVersion() {
        if (getAndAssertAccountManager("getSdkVersion") != null) {
            return accountManager.getSdkVersion();
        }
        return 0;
    }

    public static void init(Context context, AcAccountConfig acAccountConfig) {
        AcLogUtil.init(context);
        AcLogUtil.i(TAG, "init config=" + acAccountConfig.toString() + " pkg: " + context.getPackageName(), true);
        AcIpcLogUtil.setLogImpl(new a());
        boolean z = acAccountConfig instanceof AcOpenAccountConfig;
        Context applicationContext = context.getApplicationContext();
        r9.b(acAccountConfig.getAppI(), acAccountConfig);
        AcAccountConfig acAccountConfig2 = hostConfig;
        if (acAccountConfig2 != null && acAccountConfig2.isHost() && !acAccountConfig.isHost()) {
            AcLogUtil.i(TAG, "init is intercept ,hostConfig = " + hostConfig.toString(), true);
            return;
        }
        AcAccountConfig acAccountConfig3 = hostConfig;
        hostConfig = acAccountConfig;
        sa saVar = accountManager;
        if (saVar == null || saVar.isOpen() != z) {
            sa saVar2 = accountManager;
            if (saVar2 != null && saVar2.isOpen() != z && acAccountConfig3 != null) {
                r9.b.offer(tj.a(acAccountConfig3.getAppI(), acAccountConfig.getAppI()));
            }
            accountManager = (sa) ui.a(z ? "com.oplus.accountsdk.open.AcOpenAccountManager" : "com.oplus.accountsdk.service.account.AcIDAccountManager", sa.class);
        }
        if (getAndAssertAccountManager("init") == null) {
            return;
        }
        accountManager.init(applicationContext, acAccountConfig);
        resetClient();
    }

    public static boolean isGuest() {
        return isGuest;
    }

    public static void registerLoginCallback(ws9 ws9Var) {
        if (getAndAssertAccountManager("registerLoginCallback") != null) {
            accountManager.registerLoginCallback(ws9Var);
        }
    }

    public static void registerLogoutCallback(ILogoutCallback iLogoutCallback) {
        if (getAndAssertAccountManager("registerLogoutCallback") != null) {
            accountManager.registerLogoutCallback(iLogoutCallback);
        }
    }

    private static void resetClient() {
        sa saVar;
        for (Map.Entry<String, fo9> entry : clientMap.entrySet()) {
            String key = entry.getKey();
            fo9 value = entry.getValue();
            if ((value instanceof AcAccountClientWrapper) && (saVar = accountManager) != null) {
                fo9 fo9VarCreateClient = saVar.createClient(key);
                ((AcAccountClientWrapper) value).setClient(fo9VarCreateClient);
                AcLogUtil.i(TAG, "reset clientWrapper-" + key + " to " + fo9VarCreateClient.getClass().getName(), true);
            }
        }
    }

    public static void setAcNetAvailable(ko9 ko9Var) {
    }

    public static void setGuest(boolean z) {
        isGuest = z;
    }

    public static void unregisterLoginCallback(ws9 ws9Var) {
        if (getAndAssertAccountManager("unregisterLoginCallback") != null) {
            accountManager.unregisterLoginCallback(ws9Var);
        }
    }

    public static void unregisterLogoutCallback(ILogoutCallback iLogoutCallback) {
        if (getAndAssertAccountManager("unregisterLogoutCallback") != null) {
            accountManager.unregisterLogoutCallback(iLogoutCallback);
        }
    }
}
