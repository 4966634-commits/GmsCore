package com.heytap.health.base.crosscountry;

import android.content.Context;
import android.content.Intent;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.oplus.aiunit.vision.adi;
import com.oplus.aiunit.vision.aei;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.v9k;

@Interceptor(name = "ShareInterceptor", priority = 5)
/* loaded from: classes8.dex */
public class ShareInterceptor implements IInterceptor {
    public static boolean B3(String str) {
        f2b.o("ShareInterceptor", "needInterceptShareActivity className:" + str);
        return R(str) && nl0.a(v9k.a()).equals("CN");
    }

    public static boolean J2(Intent intent) {
        f2b.o("ShareInterceptor", "needInterceptShareActivity");
        return (intent == null || intent.getComponent() == null || !B3(intent.getComponent().getClassName())) ? false : true;
    }

    public static boolean R(String str) {
        try {
            return adi.class.isAssignableFrom(Class.forName(str));
        } catch (ClassNotFoundException unused) {
            f2b.g("ShareInterceptor", "isShareClass not found:" + str);
            return false;
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.alibaba.android.arouter.facade.template.IInterceptor
    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!B3(postcard.getDestination().getName())) {
            f2b.o("ShareInterceptor", "not shareFlag route, go");
            interceptorCallback.onContinue(postcard);
        } else {
            f2b.o("ShareInterceptor", "is shareFlag route, cn account");
            aei.a(null);
            interceptorCallback.onInterrupt(new Throwable("ShareInterceptor is cross country, do nothing"));
        }
    }
}
