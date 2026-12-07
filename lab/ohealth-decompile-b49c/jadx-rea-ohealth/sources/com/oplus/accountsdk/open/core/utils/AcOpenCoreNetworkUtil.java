package com.oplus.accountsdk.open.core.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.accountsdk.base.common.net.interceptor.AcSdkCode301Interceptor;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.interceptor.AcOpenCorePreHeaderInterceptor;
import com.oplus.accountsdk.open.core.interceptor.AcOpenCoreTokenExpiredInterceptor;
import com.oplus.accountsdk.open.core.interceptor.AcOpenTokenInvalidInterceptor;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.lj;
import com.oplus.aiunit.vision.md;
import com.oplus.aiunit.vision.n9;
import com.oplus.aiunit.vision.nj;
import com.oplus.aiunit.vision.qc;
import com.oplus.aiunit.vision.qd;
import com.platform.usercenter.ac.env.AccountUrlManager;
import java.util.List;
import okhttp3.Interceptor;

@Keep
/* loaded from: classes11.dex */
public class AcOpenCoreNetworkUtil extends n9 {
    private static final String TAG = "AcOpenCoreNetworkUtil";
    private static volatile AcOpenCoreNetworkUtil mInstance = null;
    private static boolean needReset = false;

    private AcOpenCoreNetworkUtil(Context context) {
        super(context, AccountUrlManager.getServerUrl(qc.i()));
    }

    public static void discardClientCreatedBeforeInit() {
        synchronized (AcOpenCoreNetworkUtil.class) {
            try {
                if (mInstance != null) {
                    AcLogUtil.i(TAG, "discard network client created before init", true);
                    mInstance = null;
                }
                setNeedReset(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static AcOpenCoreNetworkUtil getInstance(Context context) {
        if (mInstance == null) {
            synchronized (AcOpenCoreNetworkUtil.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AcOpenCoreNetworkUtil(context);
                    }
                } finally {
                }
            }
        }
        if (needReset) {
            mInstance.reinit(context);
        }
        return mInstance;
    }

    private void reinit(Context context) {
        if (AcOpenStorageHelper.getInstance(context).getAcOpenAccountToken() == null) {
            setUserRegion(bd.c().a().getCountry());
        }
        setNeedReset(false);
    }

    public static void setNeedReset(boolean z) {
        needReset = z;
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getAppK() {
        return AccountUrlManager.getOpenAB();
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getAppSecret() {
        return AccountUrlManager.getOpenAS();
    }

    public String getHostByCurrentRegion() {
        String strA = lj.c().a();
        return TextUtils.isEmpty(strA) ? AccountUrlManager.getServerUrl() : strA;
    }

    @Override // com.oplus.aiunit.vision.n9
    public List<Interceptor> getInterceptors(Context context) {
        List<Interceptor> interceptors = super.getInterceptors(context);
        interceptors.add(new qd(context));
        interceptors.add(new AcOpenCoreTokenExpiredInterceptor(context));
        interceptors.add(new AcOpenCorePreHeaderInterceptor(context));
        interceptors.add(new md(context));
        interceptors.add(new nj(context, this));
        interceptors.add(new AcSdkCode301Interceptor(context));
        interceptors.add(new cj());
        interceptors.add(new AcOpenTokenInvalidInterceptor(context));
        return interceptors;
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getRegion() {
        return lj.c().d();
    }

    public String setRegionAndGetHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return AccountUrlManager.getServerUrl();
        }
        lj.c().g(str);
        return getHostByCurrentRegion();
    }

    public void setUserRegion(String str) {
        lj.c().g(str);
    }
}
