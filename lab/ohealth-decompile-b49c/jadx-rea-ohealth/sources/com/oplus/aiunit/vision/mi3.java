package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "network_state")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/mi3;", "Lcom/oplus/aiunit/vision/ks9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "execute", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Ljava/lang/String;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class mi3 implements ks9 {
    public final String a(Context context) {
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "NO";
        }
        String typeName = activeNetworkInfo.getTypeName();
        Intrinsics.checkNotNullExpressionValue(typeName, "networkInfo.typeName");
        String upperCase = typeName.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase()");
        if (StringsKt.equals("MOBILE", upperCase, true)) {
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (!TextUtils.isEmpty(extraInfo)) {
                Intrinsics.checkNotNullExpressionValue(extraInfo, "extraInfo");
                String upperCase2 = extraInfo.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase()");
                return upperCase2;
            }
        }
        return upperCase;
    }

    @Override // com.oplus.aiunit.vision.ks9
    public void execute(@NotNull ls9 fragment, @NotNull com.heytap.webview.extension.jsapi.a apiArguments, @NotNull js9 callback) throws JSONException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context applicationContext = fragment.getActivity().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "fragment.activity.applicationContext");
        JSONObject jSONObjectPut = new JSONObject().put("network_state", a(applicationContext));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(Const.C…orkState.NS, networkType)");
        callback.b(jSONObjectPut);
    }
}
