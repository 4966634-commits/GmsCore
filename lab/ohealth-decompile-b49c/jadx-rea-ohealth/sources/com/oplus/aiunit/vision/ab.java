package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.account.config.AcAccountConfig;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class ab {
    public final Context a;
    public final WeakReference<Context> b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final String i;

    public static final class b {
        public final Context a;
        public final WeakReference<Context> b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public int h;
        public String i;

        public b j(String str) {
            this.d = str;
            return this;
        }

        public b k(String str) {
            this.e = str;
            return this;
        }

        public ab l() {
            return new ab(this);
        }

        public b m(String str) {
            this.f = str;
            return this;
        }

        public b n(String str) {
            this.g = str;
            return this;
        }

        public b o(int i) {
            this.h = i;
            return this;
        }

        public b p(String str) {
            this.i = str;
            return this;
        }

        public b q(String str) {
            this.c = str;
            return this;
        }

        public b(Context context, WeakReference<Context> weakReference) {
            this.a = context;
            this.b = weakReference;
        }
    }

    public static ab a(Context context, WeakReference<Context> weakReference, String str, String str2, String str3) {
        String appK = "";
        AcAccountConfig acAccountConfigA = r9.a(str2 != null ? str2 : "");
        if (acAccountConfigA != null && acAccountConfigA.getAppK() != null) {
            appK = acAccountConfigA.getAppK();
        }
        return b(context, weakReference, str, str2, appK, str3);
    }

    public static ab b(Context context, WeakReference<Context> weakReference, String str, String str2, String str3, String str4) {
        b bVar = new b(context, weakReference);
        if (str == null) {
            str = "";
        }
        b bVarQ = bVar.q(str);
        if (str2 == null) {
            str2 = "";
        }
        b bVarJ = bVarQ.j(str2);
        if (str3 == null) {
            str3 = "";
        }
        b bVarO = bVarJ.k(str3).m(y9.d(context)).n(y9.e(context)).o(y9.f(context));
        if (str4 == null) {
            str4 = "";
        }
        return bVarO.p(str4).l();
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public Context e() {
        return this.a;
    }

    public String f() {
        return this.f;
    }

    public String g() {
        return this.g;
    }

    public int h() {
        return this.h;
    }

    public String i() {
        return this.i;
    }

    public String j() {
        return this.c;
    }

    public WeakReference<Context> k() {
        return this.b;
    }

    public ab(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
    }
}
