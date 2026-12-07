package com.heytap.health.core.webservice.utils;

import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.heytap.accessory.constant.Constants;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fJ&\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0002¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/core/webservice/utils/CallJsUtils;", "", "<init>", "()V", NotificationCompat.CATEGORY_CALL, "", "webView", "Landroid/webkit/WebView;", "moduleName", "", "funcName", Constants.EXTRA_PARAMS, "", "getFormatJs", "lib_webservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CallJsUtils {
    private final String getFormatJs(String moduleName, String funcName, List<String> params) {
        StringBuilder sb = new StringBuilder();
        if (params.isEmpty()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("javascript:if(window.App.%s){window.App.%s.%s('%s');}", Arrays.copyOf(new Object[]{moduleName, moduleName, funcName, ""}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        Iterator<String> it = params.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Consistents.CONTACT_DOS);
        }
        sb.deleteCharAt(sb.length() - 1);
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("javascript:if(window.App.%s){window.App.%s.%s('%s');}", Arrays.copyOf(new Object[]{moduleName, moduleName, funcName, sb.toString()}, 4));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void call(@NotNull WebView webView, @NotNull String moduleName, @NotNull String funcName, @NotNull List<String> params) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(params, "params");
        String formatJs = getFormatJs(moduleName, funcName, params);
        f2b.o("CallJsUtils", "formatJs:" + formatJs);
        webView.evaluateJavascript(formatJs, null);
    }
}
