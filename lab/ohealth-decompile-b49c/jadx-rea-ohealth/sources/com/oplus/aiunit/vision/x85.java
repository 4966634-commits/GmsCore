package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class x85 extends erh {
    @Override // com.oplus.aiunit.vision.iw9
    public boolean b(String str) {
        return "deeplink".equalsIgnoreCase(str);
    }

    @Override // com.oplus.aiunit.vision.erh
    public void d(Uri uri, String str, Intent intent) {
        f2b.c("DeeplinkSchemeInterceptor", "childDispatcher uri = " + uri.toString());
        String strReplaceAll = uri.toString().replaceAll(" +", "");
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.addCategory("android.intent.category.BROWSABLE");
        if (strReplaceAll.contains("jumpUrl")) {
            f2b.o("DeeplinkSchemeInterceptor", "config jumpUrl");
            String strSubstring = strReplaceAll.substring(strReplaceAll.indexOf("jumpUrl") + 8);
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            intent2.setData(Uri.parse(strSubstring));
            intent2.setComponent(null);
        }
        intent2.addFlags(268435456);
        if (f(jf8.a(), intent2)) {
            jf8.a().startActivity(intent2);
            return;
        }
        Log.e("deepLink", "activity is not exist");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qmd.c().a(Uri.parse(str), null);
    }

    public final boolean f(Context context, Intent intent) {
        boolean z = false;
        if (context != null && intent != null) {
            try {
                if (context.getApplicationContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                    z = true;
                }
            } catch (Exception e) {
                f2b.f(e.getMessage());
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("isActivityExists intent=");
        sb.append(intent != null ? intent.toString() : AbstractJsonLexerKt.NULL);
        sb.append(",result=");
        sb.append(z);
        f2b.c("DeeplinkSchemeInterceptor", sb.toString());
        return z;
    }
}
