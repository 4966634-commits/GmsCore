package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video;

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
import com.oplus.aiunit.vision.trj;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.xio;
import java.util.HashMap;
import java.util.List;

@Interceptor(name = "VideoRouterInterceptor", priority = 4)
/* loaded from: classes2.dex */
public class VideoRouterInterceptor implements IInterceptor {

    public class a implements bk6 {
        public final /* synthetic */ String i;
        public final /* synthetic */ InterceptorCallback j;
        public final /* synthetic */ Postcard k;

        public a(String str, InterceptorCallback interceptorCallback, Postcard postcard) {
            this.i = str;
            this.j = interceptorCallback;
            this.k = postcard;
        }

        @Override // com.oplus.aiunit.vision.bk6
        public void A7() {
            this.j.onInterrupt(new Throwable("onUseless"));
        }

        @Override // com.oplus.aiunit.vision.bk6
        @NonNull
        public DownloadConfig K7() {
            return new DownloadConfig(true, true, this.i, this.k.getContext().getString(R$string.watch_face_video_download_tip));
        }

        @Override // com.oplus.aiunit.vision.bk6
        public boolean T4(ResourceBean resourceBean) {
            return !TextUtils.equals(resourceBean.getResPackageMd5(), hnh.m("sp_name_video_resource_download").t(this.i));
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void f5(List<ResourceBean> list, boolean z) {
            hnh.m("sp_name_video_resource_download").B(this.i, list.get(0).getResPackageMd5());
            if (z) {
                this.j.onContinue(this.k);
            } else {
                this.j.onInterrupt(new Throwable("action cancel"));
            }
            hnp.d("VideoRouterInterceptor", "onSuccess, start to load library");
            xio.a.d(this.k.getContext(), trj.a);
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void k4(float f) {
        }

        @Override // com.oplus.aiunit.vision.ik6
        public void onFail(String str) {
            this.j.onInterrupt(new Throwable(str));
            iin.e(this.k.getContext().getString(com.heytap.health.base.R$string.lib_base_network_error_common));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.alibaba.android.arouter.facade.template.IInterceptor
    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!TextUtils.equals("/watch_face/main/VideoCustomActivity", postcard.getPath())) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        if (ph6.c()) {
            hnp.b("VideoRouterInterceptor", "double click");
            interceptorCallback.onInterrupt(new Throwable("double click"));
            return;
        }
        u51 u51VarK = onp.l().k(lo4.managerApi.getCurrentConnectId());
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
        String str = trj.a() ? "resource_own_video_so_v8" : "resource_own_video_so_v7";
        HashMap map2 = new HashMap(map);
        map2.put("materialType", str);
        map2.put("deviceType", 1);
        gk6.g().f(new a(str, interceptorCallback, postcard), new ak6(trj.a, "own_video_so.zip", true, map2));
    }
}
