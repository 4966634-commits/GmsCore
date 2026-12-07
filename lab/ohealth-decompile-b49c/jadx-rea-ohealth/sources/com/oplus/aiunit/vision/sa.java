package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import com.oplus.accountsdk.base.account.ILogoutCallback;
import com.oplus.accountsdk.base.account.config.AcAccountConfig;

/* loaded from: classes11.dex */
public abstract class sa {
    private static final String TAG = "AcIAccountManager";

    public abstract fo9 createClient(String str);

    public abstract Intent getAccountSettingIntent(Context context);

    public abstract int getSdkVersion();

    public abstract void init(Context context, AcAccountConfig acAccountConfig);

    public abstract boolean isOpen();

    public abstract void registerLoginCallback(ws9 ws9Var);

    public abstract void registerLogoutCallback(ILogoutCallback iLogoutCallback);

    public abstract void unregisterLoginCallback(ws9 ws9Var);

    public abstract void unregisterLogoutCallback(ILogoutCallback iLogoutCallback);
}
