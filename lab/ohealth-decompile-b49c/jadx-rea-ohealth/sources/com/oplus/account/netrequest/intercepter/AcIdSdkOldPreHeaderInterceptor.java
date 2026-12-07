package com.oplus.account.netrequest.intercepter;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.m9;
import com.oplus.aiunit.vision.u9;
import com.oplus.aiunit.vision.vb;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

@Keep
/* loaded from: classes4.dex */
public class AcIdSdkOldPreHeaderInterceptor extends m9 {
    private static boolean IS_PKG_ACCOUNT_OVERSEA = false;
    private static final String TAG = "AcIntercept._AcIdSdkPreHeaderInterceptor";
    private Context mContext;

    public AcIdSdkOldPreHeaderInterceptor(Context context) {
        this.mContext = context;
    }

    public static void setIsPkgAccountOversea(boolean z) {
        IS_PKG_ACCOUNT_OVERSEA = z;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        try {
            builderNewBuilder.addHeader("X-App-OverseaClient", "" + IS_PKG_ACCOUNT_OVERSEA);
            builderNewBuilder.addHeader("X-Context-Country", u9.A());
            builderNewBuilder.addHeader("X-Context-MaskRegion", u9.z());
            builderNewBuilder.addHeader("X-Device-Brand", URLEncoder.encode("" + u9.f(), StandardCharsets.UTF_8.name()));
            builderNewBuilder.addHeader("X-App-AcPackage", "" + u9.a(this.mContext));
            builderNewBuilder.addHeader("X-App-AcVersion", "" + u9.b(this.mContext));
        } catch (Exception e) {
            vb.a(TAG, "intercept exception e = " + e.getMessage());
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
