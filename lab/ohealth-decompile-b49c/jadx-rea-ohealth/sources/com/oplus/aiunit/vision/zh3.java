package com.oplus.aiunit.vision;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "app_info")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/zh3;", "Lcom/oplus/aiunit/vision/ks9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "execute", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class zh3 implements ks9 {
    @Override // com.oplus.aiunit.vision.ks9
    public void execute(@NotNull ls9 fragment, @NotNull com.heytap.webview.extension.jsapi.a apiArguments, @NotNull js9 callback) throws JSONException, PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            String packageName = fragment.getActivity().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "fragment.activity.packageName");
            String strE = apiArguments.e(DBTableConstants.DisturbSleep.PACKAGE_NAME, packageName);
            PackageInfo packageInfo = fragment.getActivity().getPackageManager().getPackageInfo(strE, 16384);
            JSONObject jSONObjectPut = new JSONObject().put("version_code", packageInfo.versionCode).put("version_name", packageInfo.versionName).put(DBTableConstants.DisturbSleep.PACKAGE_NAME, strE);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …ACKAGE_NAME, packageName)");
            callback.b(jSONObjectPut);
        } catch (PackageManager.NameNotFoundException unused) {
            callback.a(2, "illegal argument!");
        }
    }
}
