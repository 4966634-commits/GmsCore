package com.heytap.health.watch.watchface.business.flexible;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.heytap.health.base.download.resource.DownloadConfig;
import com.heytap.health.base.download.resource.ResourceBean;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.ak6;
import com.oplus.aiunit.vision.bk6;
import com.oplus.aiunit.vision.gk6;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ut7;
import java.util.HashMap;
import java.util.List;

@Interceptor(name = "FlexibleRouterInterceptor", priority = 3)
/* loaded from: classes2.dex */
public class FlexibleRouterInterceptor implements IInterceptor {

    public class a implements bk6 {
        public final /* synthetic */ InterceptorCallback i;
        public final /* synthetic */ Postcard j;

        public a(InterceptorCallback interceptorCallback, Postcard postcard) {
            this.i = interceptorCallback;
            this.j = postcard;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
            this.i.onInterrupt(new Throwable("onUseless"));
        }

        @Override // com.oplus.aiunit.vision.bk6
        @NonNull
        public DownloadConfig K7() {
            return new DownloadConfig(true, true, "creation_v2_style_template", this.j.getContext().getString(R$string.watch_face_main_loading_resource));
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            return !TextUtils.equals(resourceBean.getResPackageMd5(), hnh.m("flexible_resource_download").t("creation_v2_style_template"));
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<ResourceBean> list, boolean z) {
            hnh.m("flexible_resource_download").B("creation_v2_style_template", list.get(0).getResPackageMd5());
            if (z) {
                this.i.onContinue(this.j);
            } else {
                this.i.onInterrupt(new Throwable("action cancel"));
            }
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float f) {
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String str) {
            this.i.onInterrupt(new Throwable(str));
            iin.e(this.j.getContext().getString(com.heytap.health.base.R$string.lib_base_network_error_common));
        }
    }

    public static void R() {
        hnh.m("flexible_resource_download").B("creation_v2_style_template", "");
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.alibaba.android.arouter.facade.template.IInterceptor
    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!TextUtils.equals("/watch_face/main/FlexibleHomeActivity", postcard.getPath())) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        if (ph6.c()) {
            hnp.b("VideoRouterInterceptor", "double click");
            interceptorCallback.onInterrupt(new Throwable("double click"));
            return;
        }
        u51 u51VarK = onp.l().k(lo4.managerApi.getCurrActiveMac());
        if (u51VarK == null || u51VarK.h() == null) {
            iin.e(postcard.getContext().getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            hnp.b("VideoRouterInterceptor", "dataManager is null");
            interceptorCallback.onInterrupt(new Throwable("dataManager is null"));
            return;
        }
        Proto.DeviceInfo deviceInfoH = u51VarK.h();
        HashMap map = new HashMap();
        map.put("os", 1);
        String strA = ut7.a(deviceInfoH.getFirmwareVersion());
        map.put("skuCode", deviceInfoH.getSku());
        map.put("firmwareId", strA);
        map.put("firmwareVersion", deviceInfoH.getFirmwareVersion());
        HashMap map2 = new HashMap(map);
        map2.put("materialType", "creation_v2_style_template");
        map2.put("deviceType", 3);
        gk6.g().f(new a(interceptorCallback, postcard), new ak6(u51VarK.n().B() + "flexible", "temp.zip", true, map2));
    }
}
