package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gf5 implements e8i {
    public final String a;
    public final in9 b;
    public final m2b c;

    public gf5(String str, in9 in9Var) {
        this(str, in9Var, m2b.f());
    }

    @Override // com.oplus.aiunit.vision.e8i
    public JSONObject a(d8i d8iVar, boolean z) {
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapF = f(d8iVar);
            dn9 dn9VarB = b(d(mapF), d8iVar);
            this.c.b("Requesting settings from " + this.a);
            this.c.i("Settings query params were: " + mapF);
            return g(dn9VarB.c());
        } catch (IOException e) {
            this.c.e("Settings request failed.", e);
            return null;
        }
    }

    public final dn9 b(dn9 dn9Var, d8i d8iVar) {
        c(dn9Var, "X-CRASHLYTICS-GOOGLE-APP-ID", d8iVar.a);
        c(dn9Var, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(dn9Var, "X-CRASHLYTICS-API-CLIENT-VERSION", w94.i());
        c(dn9Var, "Accept", FileSyncModel.JsonMime);
        c(dn9Var, "X-CRASHLYTICS-DEVICE-MODEL", d8iVar.b);
        c(dn9Var, "X-CRASHLYTICS-OS-BUILD-VERSION", d8iVar.c);
        c(dn9Var, "X-CRASHLYTICS-OS-DISPLAY-VERSION", d8iVar.d);
        c(dn9Var, "X-CRASHLYTICS-INSTALLATION-ID", d8iVar.e.a().c());
        return dn9Var;
    }

    public final void c(dn9 dn9Var, String str, String str2) {
        if (str2 != null) {
            dn9Var.d(str, str2);
        }
    }

    public dn9 d(Map<String, String> map) {
        return this.b.a(this.a, map).d("User-Agent", "Crashlytics Android SDK/" + w94.i()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    public final JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            this.c.l("Failed to parse settings JSON from " + this.a, e);
            this.c.k("Settings response " + str);
            return null;
        }
    }

    public final Map<String, String> f(d8i d8iVar) {
        HashMap map = new HashMap();
        map.put("build_version", d8iVar.h);
        map.put("display_version", d8iVar.g);
        map.put("source", Integer.toString(d8iVar.i));
        String str = d8iVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public JSONObject g(ln9 ln9Var) {
        int iB = ln9Var.b();
        this.c.i("Settings response code was: " + iB);
        if (h(iB)) {
            return e(ln9Var.a());
        }
        this.c.d("Settings request failed; (status: " + iB + ") from " + this.a);
        return null;
    }

    public boolean h(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    public gf5(String str, in9 in9Var, m2b m2bVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.c = m2bVar;
        this.b = in9Var;
        this.a = str;
    }
}
