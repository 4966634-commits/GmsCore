package com.heytap.health.core.webservice.js.httpproxy;

import android.text.TextUtils;
import android.util.Base64;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k3h;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

@JsNameSpace(namespace = "")
/* loaded from: classes10.dex */
public class AjaxRouter {
    private final String TAG = AjaxRouter.class.getSimpleName();

    public void onAjaxRequest(JSONObject jSONObject, final CompletionHandler completionHandler) throws JSONException {
        f2b.c(this.TAG, "onAjaxRequest");
        final HashMap map = new HashMap();
        try {
            final boolean z = false;
            map.put("statusCode", 0);
            String str = "";
            String strOptString = jSONObject.optString("responseType");
            if (strOptString != null && strOptString.equals("stream")) {
                z = true;
            }
            Request.Builder builder = new Request.Builder();
            String strOptString2 = jSONObject.optString(Constants.KEY_WEB_URL);
            builder.url(strOptString2);
            f2b.c(this.TAG, "onAjaxRequest url=" + strOptString2);
            JSONObject jSONObject2 = jSONObject.getJSONObject("headers");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject2.getString(next);
                if (!next.equalsIgnoreCase("cookie")) {
                    if (next.equalsIgnoreCase("content-type")) {
                        str = string;
                    }
                    builder.header(next, string);
                }
            }
            if (jSONObject.getString(HttpHeaders.METHOD).equals(ShareTarget.METHOD_POST)) {
                builder.post(RequestBody.create(MediaType.parse(str), jSONObject.optString(TtmlNode.TAG_BODY)));
            }
            k3h.e().newCall(builder.build()).enqueue(new Callback() { // from class: com.heytap.health.core.webservice.js.httpproxy.AjaxRouter.1
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    f2b.c(AjaxRouter.this.TAG, "onAjaxRequest---onFailure: " + iOException.getMessage());
                    try {
                        map.put("responseText", new JSONObject().put("statusMessage", iOException.getMessage()));
                    } catch (JSONException e) {
                        f2b.g(AjaxRouter.this.TAG, e.getMessage());
                    }
                    completionHandler.onFailed(new JSONObject(map));
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) throws IOException {
                    f2b.c(AjaxRouter.this.TAG, "onAjaxRequest---onResponse");
                    if (response == null || response.body() == null) {
                        completionHandler.onFailed(new JSONObject(map));
                        return;
                    }
                    String strEncodeToString = z ? Base64.encodeToString(response.body().bytes(), 0) : response.body().string();
                    try {
                        map.put("statusCode", Integer.valueOf(response.code()));
                        map.put("statusMessage", response.message());
                        if (!TextUtils.isEmpty(strEncodeToString)) {
                            map.put("responseText", new JSONObject(strEncodeToString));
                        }
                        if (response.headers() != null) {
                            map.put("headers", response.headers().toMultimap());
                        }
                        completionHandler.onCompleted(new JSONObject(map));
                    } catch (JSONException e) {
                        f2b.g(AjaxRouter.this.TAG, e.getMessage());
                        completionHandler.onFailed(new JSONObject(map));
                    }
                }
            });
        } catch (Exception e) {
            f2b.c(this.TAG, "onAjaxRequest---Exception: " + e.getMessage());
        }
    }
}
