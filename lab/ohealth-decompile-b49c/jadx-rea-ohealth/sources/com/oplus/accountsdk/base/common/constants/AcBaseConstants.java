package com.oplus.accountsdk.base.common.constants;

import android.os.Build;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.hk;
import com.oplus.aiunit.vision.yb;
import com.platform.account.webview.constant.Constants;

@Keep
/* loaded from: classes11.dex */
public class AcBaseConstants {
    public static final long TIMEOUT_REQ = 10000;

    public enum RequestApiType {
        AC_LOGIN("login"),
        AC_GET_ACCOUNT_TOKEN("getAccountToken"),
        AC_GET_ACCOUNT_INFO("getAccountInfo"),
        AC_REFRESH(Constants.JsbConstants.METHOD_REFRESH),
        AC_GET_V1_TOKEN("getV1Token"),
        AC_BACKUP_REQ_EYPID("requestEncryptSsoid"),
        AC_BACKUP_SILENT_LOGIN("silentlyLogin");

        public final String apiName;

        RequestApiType(String str) {
            this.apiName = str;
        }
    }

    public static class a {
        public static final String a = hk.a("P%Jar%IxxCmq");
        public static final String b = hk.a("P%Jar%IxxAl");
    }

    public static final class b {
        public static String a = "ac_settings_token_hash_value";
        public static String b = "ac_settings_hash_file";
        public static String c = "ac_settings_info_hash_value";
        public static String d = "ac_settings_token_hash_mock_file";
        public static String e = "ac_settings_info_hash_mock_file";
        public static String f = "ac_settings_login_state_value";
    }

    public static class c {
        public static final String a = hk.b("kge&gxd}{&g{&Gxd}{J}adl", 8);
        public static final String b = hk.b("om|Gxd}{G[^MZ[AGF", 8);
        public static final String c = hk.a("zg&gxd}{&xaxmdafm&zmoagf");
        public static final String d = hk.a("zg&~mflgz&gxd}{&zmoagfeizc");
        public static final String e = hk.a("zg&gxxg&zmoagfeizc");
        public static final String f = hk.a("zg&gxxg&in|mz{idm&zmoagf");
        public static final String g = hk.a("gxd}{&{gn|\u007fizm&xe{W{mddeglm");
        public static final String h = hk.a("gxxg&{xmkaid~mz{agf&mpx&{mddeglm");
        public static final String i = hk.a("gxxg&~mz{agf&mpx");
        public static final String j = hk.a("zg&gxxg&~mz{agf");
        public static final String k = hk.a("kge&gfmxd}{&egjadmx`gfm");
        public static final String l = hk.a("gfmxd}{");
        public static final String m = hk.a("kge&gfmxd}{&ikkg}f|");

        public static String a() {
            return Build.VERSION.SDK_INT >= 30 ? a : hk.a("kge&kgdgz&g{&KgdgzJ}adl");
        }

        public static String b() {
            return Build.VERSION.SDK_INT >= 30 ? b : hk.a("om|KgdgzG[^MZ[AGF");
        }

        public static String c() {
            return yb.a() >= 24 ? c : Build.VERSION.SDK_INT >= 30 ? d : e;
        }
    }
}
