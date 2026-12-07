package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import javax.crypto.SecretKey;

/* loaded from: classes11.dex */
public abstract class jb {
    public static final Object d = new Object();
    public final String a;
    public AcAccountInfo b = null;
    public SecretKey c;

    public class a implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;

        public a(Context context, String str) {
            this.i = context;
            this.j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            jb.this.d(this.i, this.j);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;
        public final /* synthetic */ String l;

        public b(Context context, String str, String str2, String str3) {
            this.i = context;
            this.j = str;
            this.k = str2;
            this.l = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            lb.j(this.i, this.j, this.k, this.l);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;
        public final /* synthetic */ String l;

        public c(Context context, String str, String str2, String str3) {
            this.i = context;
            this.j = str;
            this.k = str2;
            this.l = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            lb.j(this.i, this.j, this.k, this.l);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;
        public final /* synthetic */ String l;

        public d(Context context, String str, String str2, String str3) {
            this.i = context;
            this.j = str;
            this.k = str2;
            this.l = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            lb.j(this.i, this.j, this.k, this.l);
        }
    }

    public jb(String str) {
        this.a = str;
    }

    public void b(Context context) {
        lb.b(context, f("AC_ACCOUNT_AUTH_FILE_NAME"));
        lb.b(context, f(AcBaseConstants.b.b));
        o();
    }

    public void c(Context context, String str) {
        if (zj.a().d()) {
            zj.a().g(new a(context, str));
        } else {
            d(context, str);
        }
    }

    public final void d(Context context, String str) {
        e(context, f("AC_ACCOUNT_AUTH_FILE_NAME"), str);
        e(context, f(AcBaseConstants.b.b), AcBaseConstants.b.a);
        o();
    }

    public final void e(Context context, String str, String str2) {
        lb.c(context, str, str2);
    }

    public String f(String str) {
        return this.a.toLowerCase() + "_" + str;
    }

    @WorkerThread
    public AcAuthResponse g(Context context, String str) {
        return (AcAuthResponse) j(context, f("AC_ACCOUNT_AUTH_FILE_NAME"), str, AcAuthResponse.class);
    }

    @WorkerThread
    public String h(Context context, String str) {
        return lb.e(context, f("AC_ACCOUNT_DEFAULT_CACHE"), str);
    }

    @WorkerThread
    public String i(Context context, String str, String str2) {
        String strE = lb.e(context, str, str2);
        if (TextUtils.isEmpty(strE)) {
            AcLogUtil.e("AcLocalCacheInstance", "load cache " + str + " , content is null");
            return null;
        }
        AcLogUtil.i("AcLocalCacheInstance", "load cache " + str + " finish");
        return strE;
    }

    @WorkerThread
    public <T> T j(Context context, String str, String str2, Class<T> cls) {
        String strE = lb.e(context, str, str2);
        if (TextUtils.isEmpty(strE)) {
            AcLogUtil.e("AcLocalCacheInstance", "load cache " + str + " , content is null");
            return null;
        }
        T t = (T) ib.c(strE, cls);
        StringBuilder sb = new StringBuilder();
        sb.append("load cache ");
        sb.append(str);
        sb.append(" finish, bean is null? ");
        sb.append(t == null);
        AcLogUtil.i("AcLocalCacheInstance", sb.toString());
        return t;
    }

    @WorkerThread
    public String k(Context context) {
        String strE = lb.e(context, f(AcBaseConstants.b.b), AcBaseConstants.b.c);
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        return strE;
    }

    @WorkerThread
    public String l(Context context) {
        return i(context, f(AcBaseConstants.b.b), AcBaseConstants.b.a);
    }

    @WorkerThread
    public String m(Context context) {
        return h(context, "user_region_key");
    }

    public AcAccountInfo n(Context context, String str) {
        if (this.b != null) {
            AcLogUtil.i("AcLocalCacheInstance", "return local info cache", str);
            return this.b;
        }
        if (this.c == null) {
            AcLogUtil.i("AcLocalCacheInstance", "sSecretKey not init", str);
            return null;
        }
        String str2 = (String) j(context, f("AC_ACCOUNT_INFO_FILE_NAME"), "account_info_key", String.class);
        if (TextUtils.isEmpty(str2)) {
            AcLogUtil.i("AcLocalCacheInstance", "encrypt is null", str);
            return null;
        }
        synchronized (d) {
            try {
                if (this.b != null) {
                    AcLogUtil.i("AcLocalCacheInstance", "return local info cache synchronized", str);
                    return this.b;
                }
                AcAccountInfo acAccountInfo = (AcAccountInfo) ib.c(y8.a(str2, this.c), AcAccountInfo.class);
                this.b = acAccountInfo;
                return acAccountInfo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        this.b = null;
    }

    public abstract void p(Context context, AcAuthResponse acAuthResponse, String str);

    public void q(Context context, Object obj, String str, String str2) {
        String str3;
        Exception exc;
        try {
            String strD = ib.d(obj);
            if (!zj.a().d()) {
                try {
                    lb.j(context, str, str2, strD);
                    return;
                } catch (Exception e) {
                    exc = e;
                    str3 = str;
                    AcLogUtil.e("AcLocalCacheInstance", ("write " + str3 + " error") + ":" + exc.getMessage());
                }
            }
            str3 = str;
            try {
                zj.a().g(new c(context, str3, str2, strD));
            } catch (Exception e2) {
                e = e2;
                exc = e;
                AcLogUtil.e("AcLocalCacheInstance", ("write " + str3 + " error") + ":" + exc.getMessage());
            }
        } catch (Exception e3) {
            e = e3;
            str3 = str;
        }
    }

    public void r(Context context, String str, String str2) {
        String strF = f("AC_ACCOUNT_DEFAULT_CACHE");
        if (zj.a().d()) {
            zj.a().g(new b(context, strF, str, str2));
        } else {
            lb.j(context, strF, str, str2);
        }
    }

    public void s(Context context, AcAccountInfo acAccountInfo) {
        this.b = acAccountInfo;
        if (this.c == null) {
            AcLogUtil.i("AcLocalCacheInstance", "sSecretKey not init");
            return;
        }
        String strB = y8.b(ib.d(acAccountInfo), this.c);
        if (TextUtils.isEmpty(strB)) {
            AcLogUtil.e("AcLocalCacheInstance", "encrypt fail, isEmpty");
        } else {
            q(context, strB, f("AC_ACCOUNT_INFO_FILE_NAME"), "account_info_key");
        }
    }

    public void t(Context context, String str) {
        if (str == null) {
            return;
        }
        u(context, str, f(AcBaseConstants.b.b), AcBaseConstants.b.c);
    }

    public void u(Context context, String str, String str2, String str3) {
        String str4;
        Exception exc;
        try {
            if (!zj.a().d()) {
                try {
                    lb.j(context, str2, str3, str);
                    return;
                } catch (Exception e) {
                    exc = e;
                    str4 = str2;
                    AcLogUtil.e("AcLocalCacheInstance", ("write " + str4 + " error") + ":" + exc.getMessage());
                }
            }
            str4 = str2;
            try {
                zj.a().g(new d(context, str4, str3, str));
            } catch (Exception e2) {
                e = e2;
                exc = e;
                AcLogUtil.e("AcLocalCacheInstance", ("write " + str4 + " error") + ":" + exc.getMessage());
            }
        } catch (Exception e3) {
            e = e3;
            str4 = str2;
        }
    }

    public void v(Context context, String str) {
        if (str == null) {
            return;
        }
        u(context, str, f(AcBaseConstants.b.b), AcBaseConstants.b.a);
    }

    public void w(Context context, String str) {
        r(context, "user_region_key", str);
    }

    public abstract void x(Context context, AcAccountInfo acAccountInfo);
}
