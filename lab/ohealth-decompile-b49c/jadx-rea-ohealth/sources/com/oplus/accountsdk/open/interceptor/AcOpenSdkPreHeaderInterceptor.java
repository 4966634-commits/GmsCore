package com.oplus.accountsdk.open.interceptor;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.AcOpenAccountManager;
import com.oplus.aiunit.vision.g9;
import com.oplus.aiunit.vision.m9;
import com.oplus.aiunit.vision.y9;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

@Keep
/* loaded from: classes11.dex */
public class AcOpenSdkPreHeaderInterceptor extends m9 {
    private static final String TAG = "AcIntercept._AcOpenSdkPreHeaderInterceptor";
    private final Context mContext;

    public AcOpenSdkPreHeaderInterceptor(Context context) {
        this.mContext = context;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        try {
            AcOpenAccountConfig config = AcOpenAccountManager.getInstance().getConfig();
            StringBuilder sb = new StringBuilder();
            sb.append(!TextUtils.equals(config.getCountry(), "CN"));
            sb.append("");
            builderNewBuilder.addHeader("X-App-OverseaClient", sb.toString());
            builderNewBuilder.addHeader("X-Context-Country", config.getCountry());
            builderNewBuilder.addHeader("X-Context-MaskRegion", config.getCountry());
            builderNewBuilder.addHeader("X-Device-Brand", config.getBrand());
            builderNewBuilder.addHeader("X-Biz-Package", g9.a(this.mContext));
            builderNewBuilder.addHeader("X-Biz-Version", y9.e(this.mContext));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            Context context = this.mContext;
            sb2.append(g9.b(context, context.getPackageName()));
            builderNewBuilder.addHeader("X-Biz-Version-Code", sb2.toString());
            builderNewBuilder.addHeader("X-SDK-VERSION", "30007");
            builderNewBuilder.addHeader("X-SDK-TYPE", "OPEN_SDK");
        } catch (Exception e) {
            AcLogUtil.e(TAG, "intercept exception e = " + e);
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
