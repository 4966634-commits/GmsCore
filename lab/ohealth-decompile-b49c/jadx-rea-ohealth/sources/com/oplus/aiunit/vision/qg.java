package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.interceptor.AcSdkCode301Interceptor;
import com.oplus.accountsdk.open.AcOpenAccountManager;
import com.oplus.accountsdk.open.interceptor.AcOpenSdkPreHeaderInterceptor;
import com.platform.usercenter.ac.env.AccountUrlManager;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes11.dex */
public class qg extends n9 {
    public static volatile qg a;

    public qg(Context context) {
        super(context, AccountUrlManager.getServerUrl(AcOpenAccountManager.getInstance().isOverseaOnePlus()));
    }

    public static qg a(Context context) {
        if (a == null) {
            synchronized (qg.class) {
                try {
                    if (a == null) {
                        a = new qg(context);
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public void b(Context context, String str) {
        lj.c().g(str);
        pf.y().w(context, str);
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getAppK() {
        return AccountUrlManager.getOpenAB();
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getAppSecret() {
        return AccountUrlManager.getOpenAS();
    }

    @Override // com.oplus.aiunit.vision.n9
    public List<Interceptor> getInterceptors(Context context) {
        List<Interceptor> interceptors = super.getInterceptors(context);
        interceptors.add(new AcOpenSdkPreHeaderInterceptor(context));
        interceptors.add(new nj(context, this));
        interceptors.add(new AcSdkCode301Interceptor(context));
        interceptors.add(new cj());
        return interceptors;
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getRegion() {
        return lj.c().d();
    }
}
