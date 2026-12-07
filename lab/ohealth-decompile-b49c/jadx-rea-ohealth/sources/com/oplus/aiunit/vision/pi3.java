package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.heytap.sporthealth.blib.Consistents;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class pi3 implements sr9 {
    @Override // com.oplus.aiunit.vision.sr9
    public void a(ls9 ls9Var, com.heytap.webview.extension.jsapi.a aVar, js9 js9Var, String str) {
        String strD = aVar.d(Constants.KEY_WEB_URL);
        if (TextUtils.isEmpty(strD)) {
            lm.c("CommonOpenImpl", str + ", url is empty");
            js9Var.a(2, "url is empty");
            return;
        }
        Uri uri = Uri.parse(strD);
        String strE = aVar.e("style", "default");
        if (b(uri) && !"browser".equals(strE)) {
            new xfp().e(uri).d(strE).a(d(aVar.getJsonObject())).g(ls9Var.getActivity());
            js9Var.b(new JSONObject());
        } else {
            if (c(ls9Var.getActivity(), uri, str)) {
                js9Var.b(new JSONObject());
                return;
            }
            lm.c("CommonOpenImpl", str + ", unsupported operation");
            js9Var.a(1, "unsupported operation!");
        }
    }

    public final boolean b(Uri uri) {
        if (uri == null) {
            return false;
        }
        return URLUtil.isNetworkUrl(uri.toString()) || URLUtil.isFileUrl(uri.toString());
    }

    public final boolean c(Context context, Uri uri, String str) {
        if (uri == null) {
            return false;
        }
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", uri));
            return true;
        } catch (Exception e) {
            lm.c("CommonOpenImpl", str + Consistents.SPLIT_DOS + e.getMessage());
            return false;
        }
    }

    public final Bundle d(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bundle.putString(next, jSONObject.optString(next));
        }
        return bundle;
    }
}
