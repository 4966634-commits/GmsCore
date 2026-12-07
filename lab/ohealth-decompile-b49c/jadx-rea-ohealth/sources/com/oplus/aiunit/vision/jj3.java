package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.js9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@mia(method = "system_setting")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/jj3;", "Lcom/oplus/aiunit/vision/ks9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "execute", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "", Constants.EXTRA_INTENT_ACTION, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Z", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class jj3 implements ks9 {
    public final boolean a(String action) {
        return Intrinsics.areEqual("android.settings.APPLICATION_DETAILS_SETTINGS", action);
    }

    @Override // com.oplus.aiunit.vision.ks9
    public void execute(@NotNull ls9 fragment, @NotNull com.heytap.webview.extension.jsapi.a apiArguments, @NotNull js9 callback) {
        Intent intent;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strD = apiArguments.d(Constants.EXTRA_INTENT_ACTION);
        if (TextUtils.isEmpty(strD)) {
            callback.a(2, "illegal argument!");
            return;
        }
        String str = "android.settings." + strD;
        if (a(str)) {
            String packageName = fragment.getActivity().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "fragment.activity.packageName");
            intent = new Intent(str, Uri.fromParts("package", apiArguments.e(DBTableConstants.DisturbSleep.PACKAGE_NAME, packageName), null));
        } else {
            intent = new Intent(str);
        }
        if (fragment.getActivity().getPackageManager().resolveActivity(intent, 0) != null) {
            callback.a(1, "unsupported operation!");
        } else {
            fragment.getActivity().startActivity(intent);
            js9.a.a(callback, null, 1, null);
        }
    }
}
