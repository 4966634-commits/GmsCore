package com.heytap.health.router;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.heytap.health.base.constant.LaunchConstant;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.u1;

@Interceptor(name = "RouterInterceptor", priority = 1)
/* loaded from: classes11.dex */
public class RouterInterceptor implements IInterceptor {
    public static final String i = "RouterInterceptor";

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.o(i, "RouterInterceptor init()");
    }

    @Override // com.alibaba.android.arouter.facade.template.IInterceptor
    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        String str = i;
        f2b.o(str, "RouterInterceptor process()");
        int iP = hnh.l().p(LaunchConstant.LAUNCH_TYPE_CLOUD_TYPE, -1);
        if (postcard.getPath().equals("/app/LaunchActivity")) {
            if (hnh.l().h(LaunchConstant.IS_OOBE_FINISH, false) && iP == 4) {
                hnh.l().z(LaunchConstant.LAUNCH_TYPE_CLOUD_TYPE, -1);
                u1.c().a("/settings/PrivacyDataSettingActivity").withInt("extra_data_type", 1).navigation();
                return;
            } else {
                f2b.o(str, "RouterInterceptor launch activity not intercept");
                interceptorCallback.onContinue(postcard);
                return;
            }
        }
        if (!postcard.getPath().equals("/app/MainActivity")) {
            f2b.o(str, "RouterInterceptor other activity not intercept");
            interceptorCallback.onContinue(postcard);
            return;
        }
        f2b.o(str, "RouterInterceptor intercept main activity");
        if (iP != 4) {
            f2b.o(str, "RouterInterceptor main activity not intercept");
            interceptorCallback.onContinue(postcard);
        } else {
            f2b.o(str, "RouterInterceptor intercept launch type equals 4");
            interceptorCallback.onInterrupt(null);
            hnh.l().z(LaunchConstant.LAUNCH_TYPE_CLOUD_TYPE, -1);
            u1.c().a("/settings/PrivacyDataSettingActivity").withInt("extra_data_type", 1).navigation();
        }
    }
}
