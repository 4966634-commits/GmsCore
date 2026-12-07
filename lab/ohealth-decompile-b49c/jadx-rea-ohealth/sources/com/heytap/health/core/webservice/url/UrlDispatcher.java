package com.heytap.health.core.webservice.url;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.heytap.health.core.webservice.utils.HideStrUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qmd;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class UrlDispatcher {
    private static final String TAG = "UrlDispatcher";
    private List<IUrlInterceptor> urlInterceptorList;

    public static class FileHandler implements IUrlInterceptor {
        @Override // com.heytap.health.core.webservice.url.IUrlInterceptor
        public boolean onIntercept(WebView webView, String str) {
            if (!str.endsWith(".pdf") && !str.endsWith(".apk")) {
                return false;
            }
            webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return true;
        }

        private FileHandler() {
        }
    }

    public static class IntentHandler implements IUrlInterceptor {
        @Override // com.heytap.health.core.webservice.url.IUrlInterceptor
        public boolean onIntercept(WebView webView, String str) throws URISyntaxException {
            try {
                if (str.startsWith("intent://")) {
                    Intent uri = Intent.parseUri(str, 1);
                    uri.addCategory("android.intent.category.BROWSABLE");
                    boolean zHasExtra = uri.hasExtra("browser_fallback_url");
                    String stringExtra = zHasExtra ? uri.getStringExtra("browser_fallback_url") : "";
                    f2b.o("IntentHandler", "onHandle | intentUrl=" + stringExtra + " hasExtra=" + zHasExtra);
                    if (zHasExtra) {
                        webView.loadUrl(stringExtra);
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                f2b.f(e.getMessage());
                return false;
            }
        }

        private IntentHandler() {
        }
    }

    public static class LinkHandler implements IUrlInterceptor {
        @Override // com.heytap.health.core.webservice.url.IUrlInterceptor
        public boolean onIntercept(WebView webView, String str) {
            f2b.c(UrlDispatcher.TAG, "LinkHandler onIntercept:" + HideStrUtils.getHideStr(str));
            boolean z = false;
            if (!TextUtils.isEmpty(str)) {
                try {
                    Uri uri = Uri.parse(str);
                    if (uri != null && uri.getScheme() != null && uri.getScheme().startsWith("healthap")) {
                        z = true;
                    }
                    if (z) {
                        qmd.c().a(uri, null);
                    }
                } catch (Exception unused) {
                }
            }
            return z;
        }

        private LinkHandler() {
        }
    }

    public static class SchemaHandler implements IUrlInterceptor {
        private List<String> schemaList;

        public SchemaHandler(String[] strArr) {
            this.schemaList = Arrays.asList(strArr);
        }

        @Override // com.heytap.health.core.webservice.url.IUrlInterceptor
        public boolean onIntercept(WebView webView, String str) {
            try {
                if (!this.schemaList.contains(Uri.parse(str).getScheme())) {
                    return false;
                }
                webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            } catch (Exception e) {
                f2b.f(e.getMessage());
                return false;
            }
        }
    }

    public UrlDispatcher(IUrlInterceptor... iUrlInterceptorArr) {
        ArrayList arrayList = new ArrayList();
        this.urlInterceptorList = arrayList;
        if (iUrlInterceptorArr != null) {
            arrayList.addAll(Arrays.asList(iUrlInterceptorArr));
        }
        addJsHandler(new FileHandler());
        addJsHandler(new IntentHandler());
        addJsHandler(new LinkHandler());
        addJsHandler(new SchemaHandler(new String[]{"alipays", "weixin", "hap", "mailto"}));
    }

    public void addJsHandler(IUrlInterceptor iUrlInterceptor) {
        if (this.urlInterceptorList.contains(iUrlInterceptor)) {
            return;
        }
        this.urlInterceptorList.add(iUrlInterceptor);
    }

    public boolean dispatch(WebView webView, String str) {
        List<IUrlInterceptor> list;
        if (!TextUtils.isEmpty(str) && (list = this.urlInterceptorList) != null) {
            Iterator<IUrlInterceptor> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().onIntercept(webView, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void removeJsHandler(IUrlInterceptor iUrlInterceptor) {
        if (this.urlInterceptorList.contains(iUrlInterceptor)) {
            this.urlInterceptorList.remove(iUrlInterceptor);
        }
    }
}
