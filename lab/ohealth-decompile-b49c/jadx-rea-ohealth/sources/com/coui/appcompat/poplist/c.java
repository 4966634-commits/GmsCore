package com.coui.appcompat.poplist;

import android.util.Log;
import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.poplist.a;
import com.oplus.aiunit.vision.uxn;

/* loaded from: classes9.dex */
public class c extends com.coui.appcompat.poplist.a {
    public static final FloatPropertyCompat<c> o = new a("subMenuTransition");
    public static final FloatPropertyCompat<c> p = new b("mainMenuScaleTransition");
    public static final FloatPropertyCompat<c> q = new C0180c("mainMenuAlphaTransition");
    public com.coui.appcompat.animation.dynamicanimation.b h;
    public com.coui.appcompat.animation.dynamicanimation.b i;
    public com.coui.appcompat.animation.dynamicanimation.b j;
    public final COUIDynamicAnimation.q f = new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.df5
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            com.coui.appcompat.poplist.c.p(this.a, cOUIDynamicAnimation, z, f, f2);
        }
    };
    public final COUIDynamicAnimation.q g = new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.ef5
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            com.coui.appcompat.poplist.c.o(this.a, cOUIDynamicAnimation, z, f, f2);
        }
    };
    public float k = 0.0f;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = 1.0f;

    public class a extends FloatPropertyCompat<c> {
        public a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(c cVar) {
            return cVar.A();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(c cVar, float f) {
            cVar.D(f);
        }
    }

    public class b extends FloatPropertyCompat<c> {
        public b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(c cVar) {
            return cVar.z();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(c cVar, float f) {
            cVar.C(f);
        }
    }

    /* renamed from: com.coui.appcompat.poplist.c$c, reason: collision with other inner class name */
    public class C0180c extends FloatPropertyCompat<c> {
        public C0180c(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(c cVar) {
            return cVar.y();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(c cVar, float f) {
            cVar.B(f);
        }
    }

    public static /* synthetic */ void o(c cVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (z) {
            a.InterfaceC0178a interfaceC0178a = cVar.a;
            if (interfaceC0178a != null) {
                interfaceC0178a.h();
                return;
            }
            return;
        }
        if (f == 0.0f) {
            a.InterfaceC0178a interfaceC0178a2 = cVar.a;
            if (interfaceC0178a2 != null) {
                interfaceC0178a2.i();
                return;
            }
            return;
        }
        a.InterfaceC0178a interfaceC0178a3 = cVar.a;
        if (interfaceC0178a3 != null) {
            interfaceC0178a3.a();
        }
    }

    public static /* synthetic */ void p(c cVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (z) {
            a.InterfaceC0178a interfaceC0178a = cVar.a;
            if (interfaceC0178a != null) {
                interfaceC0178a.b();
                return;
            }
            return;
        }
        if (f == 0.0f) {
            a.InterfaceC0178a interfaceC0178a2 = cVar.a;
            if (interfaceC0178a2 != null) {
                interfaceC0178a2.d();
                return;
            }
            return;
        }
        a.InterfaceC0178a interfaceC0178a3 = cVar.a;
        if (interfaceC0178a3 != null) {
            interfaceC0178a3.g();
        }
    }

    public final float A() {
        return this.m;
    }

    public final void B(float f) {
        this.l = f;
        float f2 = f / 10000.0f;
        View view = this.c;
        if (view == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Skip animation update");
            return;
        }
        if (view.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        float fI = uxn.i(0.01f, 1.0f, f2);
        this.n = fI;
        this.b.setAlpha(fI);
        View view2 = this.c;
        if ((view2 instanceof RoundFrameLayout) && ((RoundFrameLayout) view2).getUseBackgroundBlur()) {
            this.c.setAlpha(this.n);
        }
        View view3 = this.d;
        if ((view3 instanceof RoundFrameLayout) && ((RoundFrameLayout) view3).getUseBackgroundBlur()) {
            this.d.setAlpha(this.n);
        }
    }

    public final void C(float f) {
        if (this.k != 0.0f && this.l == 0.0f && this.h.y()) {
            this.k = 0.0f;
        } else {
            this.k = f;
        }
        float f2 = this.k / 10000.0f;
        View view = this.c;
        if (view == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Skip animation update");
            return;
        }
        if (view.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        this.b.setScaleX(uxn.i(0.0f, 1.0f, f2));
        this.b.setScaleY(uxn.i(0.0f, 1.0f, f2));
    }

    public final void D(float f) {
        this.m = f;
        float f2 = f / 10000.0f;
        View view = this.d;
        if (view != null) {
            if (view.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
            float fI = uxn.i(0.01f, 1.0f, f2);
            View view2 = this.d;
            if ((view2 instanceof RoundFrameLayout) && ((RoundFrameLayout) view2).getUseBackgroundBlur()) {
                this.d.setVisibility(fI <= 0.1f ? 8 : 0);
            }
            this.d.setAlpha(fI * this.n);
            this.d.setScaleX(uxn.i(0.0f, 1.0f, f2));
            this.d.setScaleY(uxn.i(0.0f, 1.0f, f2));
        }
    }

    @Override // com.coui.appcompat.poplist.a
    public void a() {
        View view = this.d;
        if (view instanceof RoundFrameLayout) {
            view.setAlpha(1.0f);
            this.d.setScaleX(1.0f);
            this.d.setScaleY(1.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.a
    public void c(View view) {
        this.k = 0.0f;
        this.l = 0.0f;
        super.c(view);
        w();
    }

    @Override // com.coui.appcompat.poplist.a
    public void e(View view) {
        x();
        if (this.j.i() && this.j.y()) {
            this.j.c();
        }
        super.e(view);
    }

    @Override // com.coui.appcompat.poplist.a
    public void g(boolean z) {
        if (this.c == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        this.b.setPivotX(this.e.e());
        this.b.setPivotY(this.e.f());
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.j();
        }
        this.h.A().l(0.35f);
        this.h.A().i(0.2f);
        this.h.r(this.k);
        this.h.x(10000.0f);
        if (!z && this.h.y()) {
            this.h.F();
        }
        this.i.A().l(0.35f);
        this.i.A().i(0.2f);
        this.i.r(this.l);
        this.i.x(10000.0f);
        if (z || !this.i.y()) {
            return;
        }
        this.i.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void i(boolean z) {
        if (this.c == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        this.b.setPivotX(this.e.e());
        this.b.setPivotY(this.e.f());
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.f();
        }
        this.h.A().l(0.3f);
        this.h.A().i(0.0f);
        this.h.r(this.k);
        this.h.x(0.0f);
        if (!z && this.h.y()) {
            this.h.F();
        }
        this.i.A().l(0.25f);
        this.i.A().i(0.0f);
        this.i.r(this.l);
        this.i.x(0.0f);
        if (z || !this.i.y()) {
            return;
        }
        this.i.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void k(boolean z) {
        if (this.c == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.d == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.e();
        }
        this.d.setPivotX(this.e.g());
        this.d.setPivotY(this.e.h());
        this.j.r(this.m);
        this.j.x(10000.0f);
        if (z || !this.j.y()) {
            return;
        }
        this.j.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void m(boolean z) {
        if (this.c == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.d == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.c();
        }
        x();
        this.j.r(this.m);
        this.j.x(0.0f);
        if (z || !this.j.y()) {
            return;
        }
        this.j.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void n() {
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.h;
        if (bVar != null) {
            bVar.c();
            C(0.0f);
            B(0.0f);
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar2 = this.j;
        if (bVar2 != null) {
            bVar2.c();
            D(0.0f);
        }
    }

    public final void w() {
        if (this.h == null || this.i == null) {
            com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar.i(0.2f);
            cVar.l(0.35f);
            com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, p);
            this.h = bVar;
            bVar.E(cVar);
            com.coui.appcompat.animation.dynamicanimation.c cVar2 = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar2.i(0.2f);
            cVar2.l(0.35f);
            com.coui.appcompat.animation.dynamicanimation.b bVar2 = new com.coui.appcompat.animation.dynamicanimation.b(this, q);
            this.i = bVar2;
            bVar2.E(cVar2);
            this.i.a(this.f);
        }
    }

    public final void x() {
        if (this.j != null) {
            return;
        }
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.35f);
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, o);
        this.j = bVar;
        bVar.E(cVar);
        this.j.a(this.g);
    }

    public final float y() {
        return this.l;
    }

    public final float z() {
        return this.k;
    }
}
