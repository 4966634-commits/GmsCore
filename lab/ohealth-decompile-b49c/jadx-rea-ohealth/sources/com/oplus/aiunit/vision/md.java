package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class md extends m9 {
    public Context a;

    public md(Context context) {
        this.a = context;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        try {
            AcOpenStorageHelper acOpenStorageHelper = AcOpenStorageHelper.getInstance(this.a);
            pb pbVar = (pb) xa.a(request, pb.class);
            ob obVar = (ob) xa.a(request, ob.class);
            sb sbVar = (sb) xa.a(request, sb.class);
            AcOpenAccountToken acOpenAccountToken = (pbVar == null && obVar == null && sbVar == null) ? null : acOpenStorageHelper.getAcOpenAccountToken();
            if (pbVar != null && acOpenAccountToken != null && acOpenAccountToken.getIdToken() != null) {
                builderNewBuilder.addHeader("X-AcIdToken", acOpenAccountToken.getIdToken());
            }
            if (obVar != null && acOpenAccountToken != null) {
                builderNewBuilder.addHeader("X-Token", acOpenAccountToken.getAccessToken());
            }
            if (sbVar != null && acOpenAccountToken != null) {
                builderNewBuilder.addHeader("X-AcRefreshToken", acOpenAccountToken.getRefreshToken());
            }
            if (((rb) xa.a(request, rb.class)) != null) {
                String refreshTicket = acOpenStorageHelper.getRefreshTicket();
                if (!TextUtils.isEmpty(refreshTicket)) {
                    builderNewBuilder.addHeader("X-AcRefreshTicket", refreshTicket);
                }
            }
            if (((qb) xa.a(request, qb.class)) != null) {
                String primaryToken = acOpenStorageHelper.getPrimaryToken();
                if (!TextUtils.isEmpty(primaryToken)) {
                    builderNewBuilder.addHeader("X-AcPrimaryToken", primaryToken);
                }
            }
            AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
            StringBuilder sb = new StringBuilder();
            sb.append(!TextUtils.equals(acOpenCoreConfigA.getCountry(), "CN"));
            sb.append("");
            builderNewBuilder.addHeader("X-App-OverseaClient", sb.toString());
            builderNewBuilder.addHeader("X-Context-Country", acOpenCoreConfigA.getCountry());
            builderNewBuilder.addHeader("X-Context-MaskRegion", acOpenCoreConfigA.getCountry());
            builderNewBuilder.addHeader("X-Device-Brand", acOpenCoreConfigA.getBrand());
            builderNewBuilder.addHeader("X-App-AcPackage", nd.a);
            builderNewBuilder.addHeader("X-App-AcVersion", "30007");
            builderNewBuilder.addHeader("X-App-DeviceId", acOpenStorageHelper.getDeviceId());
            builderNewBuilder.addHeader("X-Sys-DUID", acOpenStorageHelper.getOpenId(this.a.getPackageName()));
            builderNewBuilder.addHeader("X-Sys-TalkBackState", String.valueOf(ke.c(this.a.getApplicationContext())));
        } catch (Exception e) {
            AcLogUtil.e("Core_AcCommonHeaderInterceptor", e.getMessage());
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
