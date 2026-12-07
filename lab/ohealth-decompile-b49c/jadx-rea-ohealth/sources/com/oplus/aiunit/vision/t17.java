package com.oplus.aiunit.vision;

import android.net.ParseException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.HttpException;

/* loaded from: classes10.dex */
public class t17 {
    public static String a(HttpException httpException) {
        String strMessage = httpException.message();
        ResponseBody responseBodyD = httpException.response().d();
        if (responseBodyD != null) {
            try {
                strMessage = responseBodyD.get$this_asResponseBody().D();
                JSONObject jSONObject = new JSONObject(strMessage);
                return jSONObject.optInt("errorCode") + ":" + jSONObject.optString("message");
            } catch (IOException | JSONException unused) {
                f2b.g("ExceptionUtil", "convert status code occur exception");
            }
        }
        return strMessage;
    }

    public static String b(Throwable th) {
        String string = jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_unknown_error);
        if (th instanceof UnknownHostException) {
            return jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_network_unavailable);
        }
        if (th instanceof SocketTimeoutException) {
            return jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_network_timeout);
        }
        if (th instanceof HttpException) {
            return a((HttpException) th);
        }
        if ((th instanceof ParseException) || (th instanceof JSONException)) {
            return jf8.a().getString(com.heytap.health.base.R$string.lib_base_http_exception_data_parse_error);
        }
        f2b.v("ExceptionUtil", "exceptionHandler:" + th);
        v2b.j("ExceptionUtil", "exceptionHandler:" + th.getStackTrace());
        return string;
    }
}
