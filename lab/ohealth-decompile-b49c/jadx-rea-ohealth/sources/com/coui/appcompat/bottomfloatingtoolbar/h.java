package com.coui.appcompat.bottomfloatingtoolbar;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbar;
import com.oplus.aiunit.vision.lp9;

/* loaded from: classes9.dex */
public class h implements lp9 {
    public final COUIBottomFloatingToolbarMenuView k;
    public com.coui.appcompat.animation.dynamicanimation.b l;
    public com.coui.appcompat.animation.dynamicanimation.b m;
    public COUIBottomFloatingToolbar.b o;
    public boolean q;
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public boolean n = true;
    public float p = 0.0f;

    public class a extends FloatPropertyCompat<h> {
        public final /* synthetic */ c a;
        public final /* synthetic */ d b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, c cVar, d dVar) {
            super(str);
            this.a = cVar;
            this.b = dVar;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(h hVar) {
            return this.a.a(hVar);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(h hVar, float f) {
            this.b.a(hVar, f);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = h.this.k.getParent();
            if (parent instanceof COUIBottomFloatingToolbar) {
                h.this.o = ((COUIBottomFloatingToolbar) parent).getAnimationCounter();
            }
            if (!h.this.l.i() && h.this.o != null) {
                h.this.o.h(true, "HorizontalAnimation from doHorizontalAnim");
            }
            h.this.l.r(h.this.i.left);
            h.this.l.x(this.i);
            h.this.n = false;
        }
    }

    public interface c<T extends h> {
        float a(T t);
    }

    public interface d<T extends h> {
        void a(T t, float f);
    }

    public h(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        this.k = cOUIBottomFloatingToolbarMenuView;
        B();
    }

    public static /* synthetic */ void d(h hVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUIBottomFloatingToolbar.b bVar = hVar.o;
        if (bVar != null) {
            bVar.g(true, "HorizontalAnimation");
        }
    }

    public static /* synthetic */ void g(h hVar, boolean z) {
        COUIBottomFloatingToolbar.b bVar;
        if (!hVar.m.i() && (bVar = hVar.o) != null) {
            bVar.h(true, "ScaleAnimation from updateAttachState");
        }
        hVar.m.A().l(z ? 0.5f : 0.25f);
        hVar.m.A().i(z ? 0.4f : 0.0f);
        hVar.m.r(hVar.k.getScaleX() * 10000.0f);
        hVar.m.x(z ? 10000.0f : 0.0f);
    }

    public static /* synthetic */ void h(h hVar, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        hVar.A(f);
        COUIBottomFloatingToolbar.b bVar = hVar.o;
        if (bVar != null) {
            bVar.g(true, "ScaleAnimation");
        }
    }

    public final void A(float f) {
        if (f == 0.0f) {
            this.k.b();
            ViewParent parent = this.k.getParent();
            if (parent instanceof COUIBottomFloatingToolbar) {
                ((COUIBottomFloatingToolbar) parent).t(this.k);
            }
            this.j.setEmpty();
            this.i.setEmpty();
        }
    }

    public final void B() {
        this.l = t("horizontal", new com.coui.appcompat.animation.dynamicanimation.c().l(0.5f).i(0.4f), new c() { // from class: com.oplus.aiunit.vision.r3c
            @Override // com.coui.appcompat.bottomfloatingtoolbar.h.c
            public final float a(com.coui.appcompat.bottomfloatingtoolbar.h hVar) {
                return hVar.w();
            }
        }, new d() { // from class: com.oplus.aiunit.vision.s3c
            @Override // com.coui.appcompat.bottomfloatingtoolbar.h.d
            public final void a(com.coui.appcompat.bottomfloatingtoolbar.h hVar, float f) {
                hVar.H(f);
            }
        }, null, new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.t3c
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                com.coui.appcompat.bottomfloatingtoolbar.h.d(this.a, cOUIDynamicAnimation, z, f, f2);
            }
        });
        this.m = t("scale", new com.coui.appcompat.animation.dynamicanimation.c().l(0.5f).i(0.4f), new c() { // from class: com.oplus.aiunit.vision.u3c
            @Override // com.coui.appcompat.bottomfloatingtoolbar.h.c
            public final float a(com.coui.appcompat.bottomfloatingtoolbar.h hVar) {
                return hVar.z();
            }
        }, new d() { // from class: com.oplus.aiunit.vision.v3c
            @Override // com.coui.appcompat.bottomfloatingtoolbar.h.d
            public final void a(com.coui.appcompat.bottomfloatingtoolbar.h hVar, float f) {
                hVar.I(f);
            }
        }, null, new COUIDynamicAnimation.q() { // from class: com.oplus.aiunit.vision.w3c
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
            public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                com.coui.appcompat.bottomfloatingtoolbar.h.h(this.a, cOUIDynamicAnimation, z, f, f2);
            }
        });
    }

    public final void C() {
        if (this.k.getParent() instanceof View) {
            ((View) this.k.getParent()).invalidate();
        }
    }

    public final boolean D(float f, int i, int i2) {
        return E(f) && F(i) && G(i2);
    }

    public final boolean E(float f) {
        return (this.j.centerX() == f || this.i.centerX() == f) ? false : true;
    }

    public final boolean F(int i) {
        float f = i;
        return (this.j.left == f || this.i.left == f) ? false : true;
    }

    public final boolean G(int i) {
        float f = i;
        return (this.j.right == f || this.i.right == f) ? false : true;
    }

    public final void H(float f) {
        RectF rectF = this.i;
        rectF.offsetTo(f, rectF.top);
        this.k.setX(this.i.left);
        C();
    }

    public final void I(float f) {
        this.p = f / 10000.0f;
        this.k.setPivotX(r3.getWidth() / 2.0f);
        this.k.setPivotY(r3.getHeight() / 2.0f);
        this.k.setScaleX(this.p);
        this.k.setScaleY(this.p);
    }

    @Override // com.oplus.aiunit.vision.lp9
    public void a(final boolean z, boolean z2) {
        this.q = z;
        this.k.setPivotX(r0.getWidth() / 2.0f);
        this.k.setPivotY(r0.getHeight() / 2.0f);
        if (!z2) {
            this.k.setScaleX(z ? 1.0f : 0.0f);
            this.k.setScaleY(z ? 1.0f : 0.0f);
            return;
        }
        ViewParent parent = this.k.getParent();
        if (parent instanceof COUIBottomFloatingToolbar) {
            this.o = ((COUIBottomFloatingToolbar) parent).getAnimationCounter();
        }
        this.k.m();
        this.k.B(new Runnable() { // from class: com.oplus.aiunit.vision.x3c
            @Override // java.lang.Runnable
            public final void run() {
                com.coui.appcompat.bottomfloatingtoolbar.h.g(this.i, z);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lp9
    public void b() {
        this.j.setEmpty();
        this.i.setEmpty();
    }

    @Override // com.oplus.aiunit.vision.lp9
    public void c(int i, int i2, int i3, int i4, boolean z) {
        this.n = true;
        RectF rectF = this.j;
        float f = i;
        if (rectF.left == f && rectF.top == i2 && rectF.right == i3 && rectF.bottom == i4) {
            this.k.y = true;
            return;
        }
        float f2 = (i + i3) / 2.0f;
        if (rectF.isEmpty()) {
            this.i.set(f, i2, i3, i4);
        } else {
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.k;
            if (cOUIBottomFloatingToolbarMenuView.y) {
                ViewParent parent = cOUIBottomFloatingToolbarMenuView.getParent();
                if ((parent instanceof COUIBottomFloatingToolbar) && ((COUIBottomFloatingToolbar) parent).getGroupAlignStyle() == 1 && z) {
                    u(i);
                } else if (z && D(f2, i, i3)) {
                    u(i);
                }
            } else {
                this.i.set(f, i2, i3, i4);
            }
        }
        this.j.set(f, i2, i3, i4);
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = this.k;
        cOUIBottomFloatingToolbarMenuView2.y = true;
        if (cOUIBottomFloatingToolbarMenuView2.A) {
            return;
        }
        cOUIBottomFloatingToolbarMenuView2.setRight((int) this.j.right);
    }

    public void q() {
        if (this.l.i()) {
            this.l.c();
            H(this.j.left);
        }
    }

    public void r() {
        q();
        s();
    }

    public void s() {
        if (this.m.i()) {
            this.m.c();
            float f = this.q ? 10000.0f : 0.0f;
            I(f);
            A(f);
        }
    }

    public final com.coui.appcompat.animation.dynamicanimation.b t(@NonNull String str, @NonNull com.coui.appcompat.animation.dynamicanimation.c cVar, @NonNull c<h> cVar2, @NonNull d<h> dVar, COUIDynamicAnimation.r rVar, COUIDynamicAnimation.q qVar) {
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, new a(str, cVar2, dVar));
        bVar.E(cVar);
        if (rVar != null) {
            bVar.b(rVar);
        }
        if (qVar != null) {
            bVar.a(qVar);
        }
        return bVar;
    }

    public final void u(int i) {
        this.k.setX(this.i.left);
        this.k.E(new b(i));
    }

    public RectF v() {
        return this.i;
    }

    public final float w() {
        return this.i.left;
    }

    public boolean x() {
        return this.n;
    }

    public RectF y() {
        return this.j;
    }

    public final float z() {
        return this.p * 10000.0f;
    }
}
