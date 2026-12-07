package com.oplus.accountsdk.open.core.interceptor;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.m9;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

@Keep
/* loaded from: classes11.dex */
public class AcOpenCorePreHeaderInterceptor extends m9 {
    private static final String TAG = "AcIntercept._AcOpenSdkPreHeaderInterceptor";

    public AcOpenCorePreHeaderInterceptor(Context context) {
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws IOException {
        String bizAppI = "";
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        try {
            AcBasicInfoBean acBasicInfoBeanB = bd.c().b();
            if (acBasicInfoBeanB != null) {
                builderNewBuilder.addHeader("X-Biz-Package", acBasicInfoBeanB.getPkgName());
                builderNewBuilder.addHeader("X-Biz-Version", acBasicInfoBeanB.getPkgVersion());
                builderNewBuilder.addHeader("X-Biz-Version-Code", acBasicInfoBeanB.getPkgVersionCode() + "");
                builderNewBuilder.addHeader(AcBaseConstants.a.a, acBasicInfoBeanB.getBizAppK() == null ? "" : acBasicInfoBeanB.getBizAppK());
                String str = AcBaseConstants.a.b;
                if (acBasicInfoBeanB.getBizAppI() != null) {
                    bizAppI = acBasicInfoBeanB.getBizAppI();
                }
                builderNewBuilder.addHeader(str, bizAppI);
            }
            builderNewBuilder.addHeader("X-SDK-TYPE", TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
            builderNewBuilder.addHeader("X-SDK-VERSION", "30007");
        } catch (Exception e) {
            AcLogUtil.e(TAG, "intercept exception e = " + e);
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
