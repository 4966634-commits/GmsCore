package com.oplus.aiunit.vision;

import android.webkit.JavascriptInterface;
import com.customer.feedback.sdk.FeedbackThirdWebManager;
import com.customer.feedback.sdk.util.LogUtil;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class j8q {
    @JavascriptInterface
    @NotNull
    public final String invoke(@NotNull String method) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(method, "method");
        LogUtil.d("ThirdWebJsInterface", Intrinsics.stringPlus("invoke ->method:", method));
        String strInvoke = FeedbackThirdWebManager.getInstance().invoke(method);
        Intrinsics.checkNotNullExpressionValue(strInvoke, "getInstance().invoke(method)");
        return strInvoke;
    }

    @JavascriptInterface
    @NotNull
    public final String invokeWithParams(@NotNull String method, @NotNull String params) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        LogUtil.d("ThirdWebJsInterface", "invokeWithParams ->method:" + method + ";params:" + params);
        String strInvokeWithParams = FeedbackThirdWebManager.getInstance().invokeWithParams(method, params);
        Intrinsics.checkNotNullExpressionValue(strInvokeWithParams, "getInstance().invokeWithParams(method, params)");
        return strInvokeWithParams;
    }
}
