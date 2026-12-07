package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public abstract class m9 implements Interceptor {
    public static final String DEBUG_NEED_DISABLE_ENVELOPE = "DisableEnvelope";
    protected static final String TAG_BASE = "AcIntercept.";
    private Gson gson = new Gson();

    public boolean isDebugSkipInterceptor(Request request) {
        String str = request.headers().get(DEBUG_NEED_DISABLE_ENVELOPE);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Boolean.valueOf(str).booleanValue();
    }

    public boolean isIgnoreIntercept(Request request) {
        Class<? extends Interceptor>[] clsArrValue;
        AcIgnoreIntercept acIgnoreIntercept = (AcIgnoreIntercept) xa.a(request, AcIgnoreIntercept.class);
        if (acIgnoreIntercept == null || (clsArrValue = acIgnoreIntercept.value()) == null || clsArrValue.length == 0) {
            return false;
        }
        return Arrays.asList(clsArrValue).contains(getClass());
    }

    public q9 preParseResponse(Response response, Type type) {
        if (response == null || response.body() == null) {
            return null;
        }
        try {
            y22 y22Var = response.body().getSource();
            y22Var.request(Long.MAX_VALUE);
            l22 l22VarB = y22Var.b();
            return (q9) this.gson.fromJson(l22VarB.clone().x(StandardCharsets.UTF_8), type);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
