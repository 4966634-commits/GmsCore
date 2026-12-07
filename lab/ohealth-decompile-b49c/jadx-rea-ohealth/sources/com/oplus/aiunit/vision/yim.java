package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.network.core.BaseResponse;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public class yim {
    public lv9 a;

    public class a extends yb1<zim> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("SystemVersionHelper", "preQuerySystemVersion | onFailure, errMsg = " + str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(zim zimVar) {
            f2b.c("SystemVersionHelper", "preQuerySystemVersion | onSuccess, result.systemVersionCode = " + zimVar.a);
        }
    }

    public static final class b {
        public static yim a = new yim();
    }

    public static yim b() {
        return b.a;
    }

    public final lv9 a() {
        if (this.a == null) {
            if (i1f.c()) {
                this.a = new w5f();
            } else {
                this.a = new v5f();
            }
        }
        return this.a;
    }

    public int c() {
        return a().b();
    }

    public boolean d() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        int iO = xim.o();
        int iC = b().c();
        f2b.c("SystemVersionHelper", "isSystemVersionSupported, currSystemVersion = " + iO + ", supportSystemVersion = " + iC);
        return iO >= iC;
    }

    public void e(LifecycleOwner lifecycleOwner) {
        f(lifecycleOwner, new a());
    }

    public void f(LifecycleOwner lifecycleOwner, bed<BaseResponse<zim>> bedVar) {
        a().a(lifecycleOwner, bedVar);
    }
}
