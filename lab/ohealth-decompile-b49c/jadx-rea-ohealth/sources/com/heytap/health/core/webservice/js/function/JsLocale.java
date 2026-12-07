package com.heytap.health.core.webservice.js.function;

import android.content.Context;
import android.os.LocaleList;
import android.webkit.JavascriptInterface;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.f2b;
import java.util.Locale;

@JsNameSpace(namespace = "AppLocale")
/* loaded from: classes10.dex */
public class JsLocale {
    private Context mContext;
    private String TAG = JsLocale.class.getSimpleName();
    private final Locale LOCALE_EN = Locale.ENGLISH;

    public JsLocale(Context context) {
        this.mContext = context;
    }

    @JavascriptInterface
    public String onFetchLocale() {
        f2b.c(this.TAG, "onFetchLocale");
        Locale locale = this.LOCALE_EN;
        LocaleList locales = this.mContext.getApplicationContext().getResources().getConfiguration().getLocales();
        if (locales != null && locales.size() > 0) {
            locale = locales.get(0);
        }
        f2b.c(this.TAG, "onFetchLocale---language: " + locale.getLanguage() + "-" + locale.getCountry());
        return locale.getLanguage() + "-" + locale.getCountry();
    }
}
