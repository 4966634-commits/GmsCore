package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.widget.Toast;
import com.oplus.aiunit.vision.js9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@mia(method = "toast")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/kj3;", "Lcom/oplus/aiunit/vision/ks9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "execute", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class kj3 implements ks9 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    @Override // com.oplus.aiunit.vision.ks9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(@NotNull ls9 fragment, @NotNull com.heytap.webview.extension.jsapi.a apiArguments, @NotNull js9 callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strD = apiArguments.d("message");
        if (TextUtils.isEmpty(strD)) {
            callback.a(2, "message is nil");
            return;
        }
        String strE = apiArguments.e("duration", "SHORT");
        int iHashCode = strE.hashCode();
        int i = 0;
        if (iHashCode != 49) {
            if (iHashCode != 2342524) {
                if (iHashCode == 78875740) {
                    strE.equals("SHORT");
                }
            } else if (strE.equals("LONG")) {
                i = 1;
            }
        } else if (strE.equals("1")) {
        }
        Toast.makeText(fragment.getActivity().getApplicationContext(), strD, i).show();
        js9.a.a(callback, null, 1, null);
    }
}
