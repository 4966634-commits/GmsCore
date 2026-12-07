package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class cpd {
    public Constructor a;
    public Method b;
    public Method c;
    public Method d;

    @SuppressLint({"PrivateApi"})
    public cpd() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.app.OppoWhiteListManager");
            this.a = cls.getConstructor(Context.class);
            this.b = cls.getMethod("addStageProtectInfo", String.class, Long.TYPE);
            this.c = cls.getMethod("getStageProtectListFromPkg", String.class, Integer.TYPE);
            this.d = cls.getMethod("removeStageProtectInfo", String.class);
        } catch (Exception e) {
            f2b.g("OppoSelfSafe", e.toString());
        }
    }

    public final boolean a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Context contextA = jf8.a();
        try {
            this.b.invoke(this.a.newInstance(contextA), contextA.getPackageName(), Long.valueOf(SDKConfig.ACCOUNT_INTERVAL_TIME));
            f2b.o("OppoSelfSafe", "oppo white list has OHealth: " + b());
            return true;
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            f2b.g("OppoSelfSafe", e.toString());
            return false;
        }
    }

    public final boolean b() {
        ArrayList arrayList;
        Context contextA = jf8.a();
        try {
            arrayList = (ArrayList) this.c.invoke(this.a.newInstance(contextA), contextA.getPackageName(), 0);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            f2b.g("OppoSelfSafe", e.toString());
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            f2b.g("OppoSelfSafe", "white names is null or empty");
            return false;
        }
        f2b.o("OppoSelfSafe", arrayList.toString());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(contextA.getPackageName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean c() {
        return this.a == null || this.b == null || this.c == null || this.d == null;
    }

    public boolean d() {
        if (!xim.E()) {
            f2b.o("OppoSelfSafe", "only keep alive on oppo system");
            return false;
        }
        if (c()) {
            return false;
        }
        return a();
    }
}
