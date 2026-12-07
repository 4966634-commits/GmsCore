package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.js9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@mia(method = NotificationCompat.CATEGORY_CALL)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/bi3;", "Lcom/oplus/aiunit/vision/ks9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ls9;", "fragment", "Lcom/heytap/webview/extension/jsapi/a;", "apiArguments", "Lcom/oplus/aiunit/vision/js9;", "callback", "", "execute", "(Lcom/oplus/aiunit/vision/ls9;Lcom/heytap/webview/extension/jsapi/a;Lcom/oplus/aiunit/vision/js9;)V", "", "number", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ls9;Ljava/lang/String;)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class bi3 implements ks9 {
    public final void a(ls9 fragment, String number) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + number));
        intent.setFlags(268435456);
        fragment.getActivity().startActivity(intent);
    }

    @Override // com.oplus.aiunit.vision.ks9
    public void execute(@NotNull ls9 fragment, @NotNull com.heytap.webview.extension.jsapi.a apiArguments, @NotNull js9 callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(apiArguments, "apiArguments");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strD = apiArguments.d("number");
        if (TextUtils.isEmpty(strD)) {
            callback.a(2, "illegal argument!");
        } else {
            a(fragment, strD);
            js9.a.a(callback, null, 1, null);
        }
    }
}
