package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider;

/* loaded from: classes11.dex */
public class nf implements IAcIpcUriProvider {
    @Override // com.platform.usercenter.account.ams.ipc.support.IAcIpcUriProvider
    public ContentProviderClient getProviderClient(Context context) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(Uri.parse("content://" + context.getPackageName() + ".account.open.sdk.AcOpenCoreProvider"));
        } catch (Throwable th) {
            AcLogUtil.e("AcOpenIpcUriProvider", "Failed to acquire provider for authority: " + th);
            return null;
        }
    }
}
