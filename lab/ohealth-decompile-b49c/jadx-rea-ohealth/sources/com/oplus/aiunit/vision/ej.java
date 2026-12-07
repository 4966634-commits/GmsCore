package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes4.dex */
public class ej extends m9 {
    public static byte[] c = a9.b;
    public static byte[] d = a9.c;
    public final MediaType a = MediaType.parse("application/json; charset=UTF-8");
    public final String b = "AES/CTR/NoPadding";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Decrypt", "ignore intercept!");
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        if (((AcNeedEncrypt) xa.a(request, AcNeedEncrypt.class)) == null) {
            vb.b("AcIntercept.Decrypt", "ignore intercept! AcNeedEncrypt null");
            return responseProceed;
        }
        if (isDebugSkipInterceptor(request)) {
            vb.b("AcIntercept.Decrypt", "ignore intercept! debug skip");
            return responseProceed;
        }
        if (responseProceed == null || 233 == responseProceed.code()) {
            StringBuilder sb = new StringBuilder();
            sb.append("not intercept!, response http code is: ");
            sb.append(responseProceed != null ? Integer.valueOf(responseProceed.code()) : AbstractJsonLexerKt.NULL);
            vb.b("AcIntercept.Decrypt", sb.toString());
            return responseProceed;
        }
        if (222 == responseProceed.code()) {
            return responseProceed;
        }
        String strA = a9.a("AES/CTR/NoPadding", responseProceed.body().string(), c, d);
        if (TextUtils.isEmpty(strA)) {
            vb.a("AcIntercept.Decrypt", "intercept decryptedBody is empty");
        }
        return responseProceed.newBuilder().body(ResponseBody.create(this.a, strA)).build();
    }
}
