package com.coui.appcompat.poplist;

import android.view.View;
import com.oplus.aiunit.vision.mre;

/* loaded from: classes9.dex */
public abstract class a {
    public InterfaceC0178a a = null;
    public View b;
    public View c;
    public View d;
    public mre e;

    /* renamed from: com.coui.appcompat.poplist.a$a, reason: collision with other inner class name */
    public interface InterfaceC0178a {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();

        void j();
    }

    public void a() {
    }

    public void b(mre mreVar) {
        this.e = mreVar;
    }

    public void c(View view) {
        this.c = view;
    }

    public void d(View view) {
        this.b = view;
    }

    public void e(View view) {
        this.d = view;
    }

    public final void f() {
        g(true);
    }

    public void g(boolean z) {
    }

    public final void h() {
        i(true);
    }

    public void i(boolean z) {
    }

    public final void j() {
        k(true);
    }

    public void k(boolean z) {
    }

    public final void l() {
        m(true);
    }

    public void m(boolean z) {
    }

    public void n() {
    }

    public void setOnSubMenuStateChangedListener(InterfaceC0178a interfaceC0178a) {
        this.a = interfaceC0178a;
    }
}
