package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.Node;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public abstract class gy4 {
    public static final ExecutorService k = Executors.newSingleThreadExecutor();
    public a b;
    public volatile String e;
    public volatile int h;
    public volatile int i;
    public final int a = 60000;
    public gz0 c = gz0.s();
    public volatile boolean d = false;
    public volatile boolean f = false;
    public volatile boolean g = false;
    public volatile boolean j = false;

    public interface a {
        void a(gy4 gy4Var, int i);
    }

    public int j(int i, String str) {
        double d;
        int i2;
        if (((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.dy4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).F7());
            }
        })).booleanValue() || ((Boolean) ur5.d(str).a(new Function1() { // from class: com.oplus.aiunit.vision.ey4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).j8());
            }
        })).booleanValue()) {
            d = 60.0d;
            i2 = 30;
        } else {
            d = 15360.0d;
            i2 = 15;
        }
        return (int) (Math.max(i / d, i2) * 1000.0d);
    }

    public boolean k() {
        Node nodeW = gz0.s().w();
        boolean z = false;
        if (nodeW == null) {
            return false;
        }
        this.e = gz0.t(nodeW);
        ip4 ip4Var = lo4.managerApi;
        if (((Boolean) ur5.d(ip4Var.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.cy4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).P7());
            }
        })).booleanValue() && ip4Var.isStubModule()) {
            z = true;
        }
        this.f = z;
        this.j = y9k.a(this.e).f5();
        return true;
    }

    public void l() {
        this.b = null;
    }

    public String m(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "RESULT_TIMEOUT" : "RESULT_SAVE_FAIL" : "RESULT_ERROR_DATA" : "RESULT_ERROR_BT" : "RESULT_SUCCESS";
    }

    public int n() {
        return this.i;
    }

    public int o() {
        return this.h;
    }

    public boolean p() {
        return this.g;
    }

    public void q(int i) {
        f2b.o("Data-Sync", getClass().getSimpleName() + " Fetch complete, result=" + m(i));
        this.d = false;
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(this, i);
        }
    }

    public void r(int i, int i2) {
        g25.f(i, this.e, i2, this.f);
    }

    public void s(a aVar) {
        this.b = aVar;
    }

    public void t(boolean z) {
        this.g = z;
    }

    public void u(int i) {
        this.i = i;
    }

    public void v(int i) {
        if (this.h == 0) {
            this.h = i;
        }
    }

    public abstract void w();
}
