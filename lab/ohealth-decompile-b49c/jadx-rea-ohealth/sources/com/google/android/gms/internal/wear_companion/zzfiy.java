package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

/* loaded from: classes3.dex */
public class zzfiy implements CookieJar {
    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl httpUrl) {
        List<Cookie> listZzu = zzfit.zzu();
        ArrayList arrayList = new ArrayList();
        if (listZzu != null && !listZzu.isEmpty()) {
            for (Cookie cookie : listZzu) {
                if (cookie.expiresAt() > System.currentTimeMillis()) {
                    arrayList.add(cookie);
                    OdsaLog.d("HTTPCookieJar : load : " + cookie.name() + zzfjs.zzaO + cookie.value());
                }
            }
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
        zzfit.zzt(list);
    }
}
