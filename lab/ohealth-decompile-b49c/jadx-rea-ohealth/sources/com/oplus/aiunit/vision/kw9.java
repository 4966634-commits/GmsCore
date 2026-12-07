package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IInterface;
import java.io.PrintWriter;
import java.lang.reflect.Constructor;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class kw9 {
    public final String a;
    public final Class<? extends vo9<? extends IInterface>> b;
    public vo9<? extends IInterface> c;

    public kw9(String str, Class<? extends vo9<? extends IInterface>> cls) {
        this.a = str;
        this.b = cls;
    }

    public final String a(String str) {
        return this.a + ": " + str;
    }

    public synchronized void b(PrintWriter printWriter, String[] strArr) {
        vo9<? extends IInterface> vo9Var;
        synchronized (this) {
            vo9Var = this.c;
        }
        if (vo9Var != null) {
            vo9Var.dump(printWriter, strArr);
        }
    }

    public synchronized vo9<? extends IInterface> c() {
        return this.c;
    }

    public synchronized vo9<? extends IInterface> d(Context context) {
        try {
            vo9<? extends IInterface> vo9Var = this.c;
            if (vo9Var != null) {
                return vo9Var;
            }
            Constructor<?> constructor = null;
            Constructor<?> constructor2 = null;
            for (Constructor<?> constructor3 : this.b.getDeclaredConstructors()) {
                Class<?>[] parameterTypes = constructor3.getParameterTypes();
                if (parameterTypes.length == 0) {
                    constructor2 = constructor3;
                } else if (parameterTypes.length == 1 && parameterTypes[0] == Context.class) {
                    constructor = constructor3;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                vo9<? extends IInterface> vo9Var2 = constructor != null ? (vo9) constructor.newInstance(context) : constructor2 != null ? (vo9) constructor2.newInstance(null) : null;
                if (vo9Var2 == null) {
                    f2b.v("IApiProvider", a("getIService: not find Constructor method"));
                    return null;
                }
                f2b.o("IApiProvider", a("getIService: IApiProvider#Constructor"));
                try {
                    vo9Var2.b(context);
                    this.c = vo9Var2;
                    f2b.o("IApiProvider", a("getService: IApiProvider#onCreate delay=" + (System.currentTimeMillis() - jCurrentTimeMillis)));
                } catch (Exception e) {
                    f2b.v("IApiProvider", a("getService: IApiProvider#onCreate error " + e));
                    try {
                        vo9Var2.a(context);
                    } catch (Exception e2) {
                        f2b.v("IApiProvider", a("getService: IApiProvider#onDestroy error " + e2));
                    }
                }
                return this.c;
            } catch (Exception e3) {
                f2b.v("IApiProvider", a("getService: IApiProvider#Constructor error " + e3));
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e(Context context) {
        try {
            vo9<? extends IInterface> vo9Var = this.c;
            if (vo9Var != null) {
                vo9Var.a(context);
            }
            this.c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        return "{" + this.a + "#" + Integer.toHexString(hashCode()) + AbstractJsonLexerKt.END_OBJ;
    }
}
