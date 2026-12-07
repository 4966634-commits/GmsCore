package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class pa extends m9 {
    public String a;
    public String b;
    public Context c;

    public pa(Context context, String str, String str2) {
        this.c = context;
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ String a(Map.Entry entry) {
        return ((String) entry.getKey()) + zzfjs.zzaO + ((String) entry.getValue());
    }

    public static /* synthetic */ boolean b(Map.Entry entry) {
        return entry.getValue() != null;
    }

    public static String c(RequestBody requestBody) throws NoSuchAlgorithmException {
        byte[] bArrS = null;
        if (requestBody != null) {
            try {
                l22 l22Var = new l22();
                requestBody.writeTo(l22Var);
                bArrS = l22Var.getBuffer().s();
                l22Var.close();
            } catch (IOException e) {
                Log.e("AcIntercept.AcHeader", "calculateBodyMd5 Exception " + e.getMessage());
            }
        }
        if (bArrS == null) {
            Log.e("AcIntercept.AcHeader", "calculateBodyMd5 readByteArray empty");
            return "";
        }
        String strA = kb.a(bArrS);
        Log.i("AcIntercept.AcHeader", "calculate  bytes.length:" + bArrS.length + ", md5:" + strA);
        return strA;
    }

    public static String f(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Charset charset = StandardCharsets.UTF_8;
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(charset), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            return Base64.encodeToString(mac.doFinal(str.getBytes(charset)), 2);
        } catch (Exception e) {
            Log.e("AcIntercept.AcHeader", "hmacSHA1Encrypt Exception " + e.getMessage());
            return "";
        }
    }

    public final String d(Request request) {
        AcNeedEncrypt acNeedEncrypt = (AcNeedEncrypt) xa.a(request, AcNeedEncrypt.class);
        return acNeedEncrypt != null ? acNeedEncrypt.version() : "V1";
    }

    public String e(Request request, String str, String str2) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("signAlgorithm", str);
        treeMap.put("requestBody", c(request.body()));
        treeMap.put("requestTime", str2);
        String str3 = (String) treeMap.entrySet().stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.na
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return pa.b((Map.Entry) obj);
            }
        }).map(new Function() { // from class: com.oplus.aiunit.vision.oa
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pa.a((Map.Entry) obj);
            }
        }).collect(Collectors.joining(SmartXAxisRenderer.STR));
        if ("HMAC1_SK".equalsIgnoreCase(str)) {
            str3 = str3 + this.a;
        }
        return f(str3, this.b);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        String str = "" + u9.j();
        Charset charset = StandardCharsets.UTF_8;
        builderNewBuilder.addHeader("X-Device-Model", URLEncoder.encode(str, charset.name()));
        builderNewBuilder.addHeader("X-Device-HT", "" + u9.x(this.c));
        builderNewBuilder.addHeader("X-Device-WD", "" + u9.y(this.c));
        builderNewBuilder.addHeader("X-Device-HardwareType", URLEncoder.encode("" + u9.g(this.c), charset.name()));
        builderNewBuilder.addHeader("X-Device-LSD", "" + u9.C(this.c));
        builderNewBuilder.addHeader("X-Context-TimeZone", u9.B());
        builderNewBuilder.addHeader("X-Context-Locale", u9.p());
        builderNewBuilder.addHeader("X-Sys-RomVersion", URLEncoder.encode("" + u9.r(), charset.name()));
        builderNewBuilder.addHeader("X-Sys-OsVersion", u9.c());
        builderNewBuilder.addHeader("X-Sys-AndroidVersion", u9.d());
        builderNewBuilder.addHeader("X-Sys-OsVersionCode", "" + u9.s());
        builderNewBuilder.addHeader("X-Sys-OsBuildTime", "" + u9.t());
        builderNewBuilder.addHeader("X-Sys-RpName", URLEncoder.encode("" + u9.v(), charset.name()));
        builderNewBuilder.addHeader("X-Sys-Rotaver", URLEncoder.encode("" + u9.u(), charset.name()));
        builderNewBuilder.addHeader("X-App-HostPackage", u9.m(this.c));
        builderNewBuilder.addHeader("X-App-HostVersion", u9.n(this.c));
        builderNewBuilder.addHeader("X-App-FoldMode", u9.l(this.c));
        builderNewBuilder.addHeader("X-Safety-DeviceName", URLEncoder.encode("" + u9.k(this.c), charset.name()));
        builderNewBuilder.addHeader("X-Safety-MarketName", URLEncoder.encode("" + u9.w(), charset.name()));
        builderNewBuilder.addHeader("X-Envelope-Version", d(request));
        builderNewBuilder.addHeader("X-Sign-Key", this.a);
        builderNewBuilder.addHeader("X-App-AcAppKey", this.a);
        builderNewBuilder.addHeader("X-Sign-Algorithm", "HMAC1_SK");
        long jCurrentTimeMillis = System.currentTimeMillis();
        builderNewBuilder.addHeader("X-RequestTime", "" + jCurrentTimeMillis);
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(e(request, "HMAC1_SK", "" + jCurrentTimeMillis));
        builderNewBuilder.addHeader("X-Sign", sb.toString());
        builderNewBuilder.addHeader("X-LanguageTag", "" + u9.i());
        builderNewBuilder.addHeader("Accept-Language", "" + u9.h(this.c));
        return chain.proceed(builderNewBuilder.build());
    }
}
