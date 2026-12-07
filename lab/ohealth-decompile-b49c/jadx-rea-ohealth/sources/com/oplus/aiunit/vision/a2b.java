package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public class a2b {
    public com.heytap.log.a a;
    public boolean b = ll0.i();
    public String c;
    public String d;

    public a2b(com.heytap.log.a aVar) {
        this.a = aVar;
        if (aVar != null) {
            try {
                this.c = aVar.p().c();
                this.d = ll0.v(aVar.m());
            } catch (Throwable unused) {
            }
        }
    }

    public void a(int i, String str, String str2) {
        com.heytap.log.a aVar = this.a;
        if ((aVar == null || aVar.h || this.b) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (!TextUtils.isEmpty(str2) && str2.contains("http") && this.b && !this.a.h) {
                str2 = ipl.a(str2);
            }
            if (str.contains("NearX-HLog_")) {
                str = str.replace("NearX-HLog_", "");
            }
            String strSubstring = "HLog-" + str;
            if (strSubstring.length() > 22) {
                strSubstring = strSubstring.substring(0, 22);
            }
            String str3 = "[" + this.c + "]" + str2;
            if (i == 1) {
                Log.v(strSubstring, str3);
                return;
            }
            if (i == 2) {
                Log.d(strSubstring, str3);
                return;
            }
            if (i == 3) {
                Log.i(strSubstring, str3);
            } else if (i == 4) {
                Log.w(strSubstring, str3);
            } else {
                if (i != 5) {
                    return;
                }
                Log.e(strSubstring, str3);
            }
        }
    }

    public void b(int i, String str, String str2) {
        com.heytap.log.a aVar = this.a;
        if ((aVar == null || aVar.h) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (!TextUtils.isEmpty(str2) && str2.contains("http") && this.b && !this.a.h) {
                str2 = ipl.a(str2);
            }
            if (str.contains("NearX-HLog_")) {
                str = str.replace("NearX-HLog_", "");
            }
            String strSubstring = "HLog-" + str;
            if (strSubstring.length() > 22) {
                strSubstring = strSubstring.substring(0, 22);
            }
            String str3 = "[" + this.c + "]" + str2;
            if (i == 1) {
                Log.v(strSubstring, str3);
                return;
            }
            if (i == 2) {
                Log.d(strSubstring, str3);
                return;
            }
            if (i == 3) {
                Log.i(strSubstring, str3);
            } else if (i == 4) {
                Log.w(strSubstring, str3);
            } else {
                if (i != 5) {
                    return;
                }
                Log.e(strSubstring, str3);
            }
        }
    }

    public boolean c() {
        return this.b;
    }
}
