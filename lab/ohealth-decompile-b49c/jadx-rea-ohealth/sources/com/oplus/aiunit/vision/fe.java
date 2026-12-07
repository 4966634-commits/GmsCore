package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.open.core.interceptor.AcOpenCorePreHeaderInterceptor;
import com.platform.usercenter.ac.env.AccountUrlManager;
import java.util.List;
import okhttp3.Interceptor;

/* loaded from: classes11.dex */
public class fe extends n9 {
    public static volatile fe a;

    public fe(Context context) {
        super(context, AccountUrlManager.getTrackHost());
    }

    public static fe a(Context context) {
        if (a == null) {
            synchronized (fe.class) {
                try {
                    if (a == null) {
                        a = new fe(context);
                    }
                } finally {
                }
            }
        }
        return a;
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
        interceptors.add(new md(context));
        interceptors.add(new AcOpenCorePreHeaderInterceptor(context));
        interceptors.add(new w9());
        return interceptors;
    }

    @Override // com.oplus.aiunit.vision.n9
    public String getRegion() {
        return lj.c().d();
    }
}
