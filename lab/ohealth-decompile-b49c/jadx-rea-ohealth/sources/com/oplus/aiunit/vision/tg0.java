package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import com.heytap.health.base.reflect.ReflectException;
import com.platform.account.webview.constant.Constants;

/* loaded from: classes8.dex */
public interface tg0 {
    public static final String a = jf8.a().getPackageName();
    public static final boolean b = ((Boolean) get("DEBUG")).booleanValue();
    public static final String c = (String) get("BUILD_TYPE");
    public static final String d = (String) get("VERSION_NAME");
    public static final int e = ((Integer) get("VERSION_CODE")).intValue();
    public static final String f = (String) a("STATIC");
    public static final String g = (String) a("DYNAMIC");
    public static final String h = (String) get("sdkCallerList");
    public static final String i = (String) a("db");
    public static final String j = (String) a("appSignature");
    public static final String k = (String) a("appSignatureR");
    public static final String l = (String) a("appSignatureR_N");
    public static final String m = (String) a("http");
    public static final String n = (String) get("versionNameShort");
    public static final String o = (String) a("app_id");
    public static final String p = (String) get("TEST_HOST_OVERSEA");
    public static final String q = (String) get("TEST_HOST_OVERSEA_AI");
    public static final String r = (String) get("TEST_HOST_EU");
    public static final String s = (String) get("TEST_ACCOUNT_SEE_MORE_URL");
    public static final String t = (String) get("TEST_ONEPLUS_ACCOUNT_INFO_URL");
    public static final String u = (String) get("TEST_ACCOUNT_DELETION_URL_OPPO");
    public static final String v = (String) get("TEST_ACCOUNT_DELETION_URL_ONEPLUS");
    public static final String w = (String) get("TEST_HOST_OVERSEA_WF_STORE");
    public static final String x = (String) a("GPS2GPX_NAME");
    public static final String y = (String) a("public");
    public static final String z = (String) a("test_documents_dir");
    public static final String A = (String) a("ST");
    public static final String B = (String) a("branch");
    public static final String C = (String) a("log_k");
    public static final String D = (String) a("log_s");
    public static final String E = (String) a(Constants.PRODUCT);
    public static final String F = (String) a("account_k");
    public static final String G = (String) a("account_s");
    public static final String H = (String) get("accountTicketOpen");
    public static final String I = (String) get("accountTicketOpenTest");
    public static final String J = (String) a("track_app_k");
    public static final String K = (String) a("track_app_s");
    public static final String L = (String) a("opStravaClientId");
    public static final String M = (String) a("opStravaClientS");
    public static final String N = (String) a("opStravaClientIdNew");
    public static final String O = (String) a("opStravaClientSNew");
    public static final String P = (String) a("devinf");
    public static final String Q = (String) a("dm_characters");
    public static final String R = (String) a("logkitPubKey");
    public static final String S = (String) get("wfResKeyDebug");
    public static final String T = (String) get("wfResKeyRelease");
    public static final String U = (String) get("wfRequestKeyDebug");
    public static final String V = (String) get("wfRequestKeyRelease");
    public static final String W = (String) get("wfPayKeyDebug");
    public static final String X = (String) get("wfPayKeyRelease");
    public static final String Y = (String) get("app_store_oak");
    public static final String Z = (String) get("app_store_secret");
    public static final String a0 = (String) get("app_store_key");

    static <T> T a(String str) {
        Context contextA = jf8.a();
        try {
            return (T) contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128).metaData.getString(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return "not_found";
        }
    }

    static <T> T get(String str) {
        try {
            return (T) xqg.l(a + ".BuildConfig").d(str).g();
        } catch (ReflectException unused) {
            f2b.f("AppConfigUtils " + str + " not found!!!");
            return "not_found";
        }
    }
}
