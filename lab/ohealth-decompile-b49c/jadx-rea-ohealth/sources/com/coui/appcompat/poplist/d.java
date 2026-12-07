package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.poplist.a;
import com.oplus.aiunit.vision.mre;
import com.oplus.aiunit.vision.uxn;
import com.support.poplist.R$dimen;

/* loaded from: classes9.dex */
public class d extends com.coui.appcompat.poplist.a {
    public final int f;
    public final int g;
    public com.coui.appcompat.animation.dynamicanimation.b j;
    public com.coui.appcompat.animation.dynamicanimation.b k;
    public com.coui.appcompat.animation.dynamicanimation.b l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float w;
    public float x;
    public float y;
    public static final FloatPropertyCompat<d> z = new a("subMenuTransition");
    public static final FloatPropertyCompat<d> A = new b("mainMenuTScaletransition");
    public static final FloatPropertyCompat<d> B = new c("mainMenuAlphaTransition");
    public final COUIDynamicAnimation.q h = new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.wgj
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
            com.coui.appcompat.poplist.d.p(this.a, cOUIDynamicAnimation, z2, f, f2);
        }
    };
    public final COUIDynamicAnimation.q i = new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.xgj
        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
            com.coui.appcompat.poplist.d.o(this.a, cOUIDynamicAnimation, z2, f, f2);
        }
    };
    public float s = 0.0f;
    public float t = 0.0f;
    public float u = 0.0f;
    public float v = 1.0f;

    public class a extends FloatPropertyCompat<d> {
        public a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(d dVar) {
            return dVar.C();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(d dVar, float f) {
            dVar.F(f);
        }
    }

    public class b extends FloatPropertyCompat<d> {
        public b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(d dVar) {
            return dVar.B();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(d dVar, float f) {
            dVar.E(f);
        }
    }

    public class c extends FloatPropertyCompat<d> {
        public c(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(d dVar) {
            return dVar.A();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(d dVar, float f) {
            dVar.D(f);
        }
    }

    public d(Context context) {
        this.f = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        this.g = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_padding_vertical);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float A() {
        return this.t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float B() {
        return this.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float C() {
        return this.u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(float f) {
        this.t = f;
        float f2 = f / 10000.0f;
        View view = this.c;
        if (view == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Skip animation update");
            return;
        }
        if (view.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        float fI = uxn.i(0.01f, 1.0f, f2);
        this.v = fI;
        this.b.setAlpha(fI);
        View view2 = this.c;
        if ((view2 instanceof RoundFrameLayout) && ((RoundFrameLayout) view2).getUseBackgroundBlur()) {
            this.c.setAlpha(this.v);
        }
        View view3 = this.d;
        if ((view3 instanceof RoundFrameLayout) && ((RoundFrameLayout) view3).getUseBackgroundBlur()) {
            this.d.setAlpha(this.v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(float f) {
        if (this.s != 0.0f && this.t == 0.0f && this.j.y()) {
            this.s = 0.0f;
        } else {
            this.s = f;
        }
        float f2 = this.s / 10000.0f;
        View view = this.c;
        if (view == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Skip animation update");
            return;
        }
        if (view.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        this.b.setScaleX(uxn.i(0.0f, 1.0f, f2));
        this.b.setScaleY(uxn.i(0.0f, 1.0f, f2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(float f) {
        this.u = f;
        float f2 = f / 10000.0f;
        int iRound = Math.round(uxn.i(this.m, this.n, f2));
        View view = this.d;
        if (view instanceof RoundFrameLayout) {
            if (view.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
            this.d.setTranslationY(iRound);
            int i = (int) uxn.i(this.o, this.p, f2);
            ((RoundFrameLayout) this.d).s(0, i, this.e.e.width(), i + ((int) uxn.i(this.q, this.r, f2)), f2);
            View childAt = ((RoundFrameLayout) this.d).getChildAt(0);
            if (childAt instanceof ListView) {
                int i2 = 1;
                while (true) {
                    ListView listView = (ListView) childAt;
                    if (i2 > listView.getChildCount()) {
                        break;
                    }
                    View childAt2 = listView.getChildAt(i2);
                    if (childAt2 != null) {
                        childAt2.setAlpha(f2);
                    }
                    i2++;
                }
            }
        }
        View view2 = this.c;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).getChildAt(0).setAlpha(uxn.i(1.0f, this.w, f2));
        }
        this.c.setScaleX(uxn.i(1.0f, this.x, f2));
        this.c.setScaleY(uxn.i(1.0f, this.y, f2));
        G(f2, iRound);
    }

    public static /* synthetic */ void o(d dVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
        if (z2) {
            a.InterfaceC0178a interfaceC0178a = dVar.a;
            if (interfaceC0178a != null) {
                interfaceC0178a.h();
                return;
            }
            return;
        }
        if (f == 0.0f) {
            a.InterfaceC0178a interfaceC0178a2 = dVar.a;
            if (interfaceC0178a2 != null) {
                interfaceC0178a2.i();
                return;
            }
            return;
        }
        a.InterfaceC0178a interfaceC0178a3 = dVar.a;
        if (interfaceC0178a3 != null) {
            interfaceC0178a3.a();
        }
    }

    public static /* synthetic */ void p(d dVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
        if (z2) {
            a.InterfaceC0178a interfaceC0178a = dVar.a;
            if (interfaceC0178a != null) {
                interfaceC0178a.b();
                return;
            }
            return;
        }
        if (f == 0.0f) {
            a.InterfaceC0178a interfaceC0178a2 = dVar.a;
            if (interfaceC0178a2 != null) {
                interfaceC0178a2.d();
                return;
            }
            return;
        }
        a.InterfaceC0178a interfaceC0178a3 = dVar.a;
        if (interfaceC0178a3 != null) {
            interfaceC0178a3.g();
        }
    }

    private void y() {
        if (this.j == null || this.k == null) {
            com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar.i(0.2f);
            cVar.l(0.35f);
            com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, A);
            this.j = bVar;
            bVar.E(cVar);
            com.coui.appcompat.animation.dynamicanimation.c cVar2 = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar2.i(0.2f);
            cVar2.l(0.35f);
            com.coui.appcompat.animation.dynamicanimation.b bVar2 = new com.coui.appcompat.animation.dynamicanimation.b(this, B);
            this.k = bVar2;
            bVar2.E(cVar2);
            this.k.a(this.h);
        }
    }

    private void z() {
        if (this.l != null) {
            return;
        }
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.35f);
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, z);
        this.l = bVar;
        bVar.E(cVar);
        this.l.a(this.i);
    }

    public final void G(float f, int i) {
        if (this.e.e.isEmpty()) {
            this.c.setTranslationY(0.0f);
            return;
        }
        mre mreVar = this.e;
        int i2 = mreVar.c.top;
        int i3 = this.f;
        int i4 = i2 + i3;
        int i5 = mreVar.e.top;
        if (i4 > i5) {
            this.c.setTranslationY((int) uxn.i(0.0f, (i5 - i3) - i2, f));
        } else if (i2 + i3 > i5 + i) {
            this.c.setTranslationY((i5 + i) - (i2 + i3));
        } else {
            this.c.setTranslationY(0.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.a
    public void a() {
        View view = this.d;
        if (view instanceof RoundFrameLayout) {
            view.setTranslationY(0.0f);
            ((RoundFrameLayout) this.d).m();
        }
    }

    @Override // com.coui.appcompat.poplist.a
    public void c(View view) {
        y();
        this.s = 0.0f;
        this.t = 0.0f;
        super.c(view);
    }

    @Override // com.coui.appcompat.poplist.a
    public void e(View view) {
        z();
        if (this.l.i() && this.l.y()) {
            if (view == this.d) {
                this.l.c();
            } else {
                this.l.F();
            }
        }
        mre mreVar = this.e;
        int i = mreVar.g.top - mreVar.e.top;
        this.m = i;
        if (!mreVar.l) {
            this.m = i - this.g;
        }
        this.n = 0;
        super.e(view);
    }

    @Override // com.coui.appcompat.poplist.a
    public void g(boolean z2) {
        if (this.c == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        this.b.setTranslationY(0.0f);
        this.b.setPivotX(this.e.e());
        this.b.setPivotY(this.e.f());
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.j();
        }
        this.j.A().l(0.35f);
        this.j.A().i(0.2f);
        this.j.r(this.s);
        this.j.x(10000.0f);
        if (!z2 && this.j.y()) {
            this.j.F();
        }
        this.k.A().l(0.35f);
        this.k.A().i(0.2f);
        this.k.r(this.t);
        this.k.x(10000.0f);
        if (z2 || !this.k.y()) {
            return;
        }
        this.k.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void i(boolean z2) {
        if (this.c == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.f();
        }
        this.j.A().l(0.3f);
        this.j.A().i(0.0f);
        this.j.r(this.s);
        this.j.x(0.0f);
        if (!z2 && this.j.y()) {
            this.j.F();
        }
        this.k.A().l(0.25f);
        this.k.A().i(0.0f);
        this.k.r(this.t);
        this.k.x(0.0f);
        if (z2 || !this.k.y()) {
            return;
        }
        this.k.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void k(boolean z2) {
        if (this.c == null) {
            Log.e("PopupMenuAnimCtrl-S", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.d == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        w();
        x();
        this.d.setAlpha(this.v);
        this.l.r(this.u);
        this.l.x(10000.0f);
        if (z2 || !this.l.y()) {
            return;
        }
        this.l.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void m(boolean z2) {
        z();
        if (this.l.i()) {
            Log.w("PopupMenuAnimCtrl-S", "Sub menu is exiting!");
        }
        if (this.d == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.c();
        }
        this.l.r(this.u);
        this.l.x(0.0f);
        if (z2 || !this.l.y()) {
            return;
        }
        this.l.F();
    }

    @Override // com.coui.appcompat.poplist.a
    public void n() {
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.j;
        if (bVar != null) {
            bVar.c();
            E(0.0f);
            D(0.0f);
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar2 = this.l;
        if (bVar2 != null) {
            bVar2.c();
            F(0.0f);
        }
    }

    public final void w() {
        this.w = 0.3f;
        float fWidth = this.e.d.width() / this.e.c.width();
        this.x = fWidth;
        this.y = fWidth;
        mre mreVar = this.e;
        Rect rect = mreVar.c;
        int i = rect.left;
        Rect rect2 = mreVar.d;
        if (i == rect2.left) {
            this.c.setPivotX(0.0f);
        } else if (rect.right == rect2.right) {
            this.c.setPivotX(r0.getWidth());
        } else {
            this.c.setPivotX(r0.getWidth() / 2.0f);
        }
        this.c.setPivotY(0.0f);
    }

    public final void x() {
        a.InterfaceC0178a interfaceC0178a = this.a;
        if (interfaceC0178a != null) {
            interfaceC0178a.e();
        }
        this.o = this.g * 2;
        this.p = 0;
        this.q = this.e.g.height() - this.o;
        this.r = this.e.e.height();
        View view = this.d;
        if (view instanceof RoundFrameLayout) {
            ((RoundFrameLayout) view).s(0, this.o, this.e.e.width(), this.q, 1.0f);
        }
    }
}
