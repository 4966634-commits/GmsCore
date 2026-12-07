package com.coui.appcompat.input;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.b;
import com.coui.appcompat.animation.dynamicanimation.c;

/* loaded from: classes9.dex */
public class a {
    public final Matrix a;
    public final View b;
    public b c;
    public b d;
    public RadialGradient e;
    public RadialGradient f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public InterfaceC0176a l;

    /* renamed from: com.coui.appcompat.input.a$a, reason: collision with other inner class name */
    public interface InterfaceC0176a {
        default void onInnerLightUpdate(float f) {
        }
    }

    public a(View view) {
        this(view, 0.0f, 0.0f, null, null);
    }

    public static /* synthetic */ void a(a aVar, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        aVar.h = f;
        View view = aVar.b;
        if (view != null) {
            view.invalidate();
        }
    }

    public static /* synthetic */ void b(a aVar, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        aVar.g = f;
        InterfaceC0176a interfaceC0176a = aVar.l;
        if (interfaceC0176a != null) {
            interfaceC0176a.onInnerLightUpdate(f);
        }
        View view = aVar.b;
        if (view != null) {
            view.invalidate();
        }
    }

    public void c(Canvas canvas, float f, Path path, Paint paint, float f2, float f3) {
        if (paint == null || this.e == null || this.f == null) {
            return;
        }
        float f4 = this.k;
        float f5 = this.j;
        float f6 = (((this.h / 255.0f) * (f4 - f5)) + f5) / f4;
        this.a.reset();
        this.a.setScale(f6, f6, f2, f3);
        this.f.setLocalMatrix(this.a);
        paint.setShader(this.f);
        paint.setAlpha((int) this.h);
        paint.setBlendMode(BlendMode.LIGHTEN);
        canvas.drawPath(path, paint);
        this.a.reset();
        this.a.setScale(f, f, f2, f3);
        this.e.setLocalMatrix(this.a);
        paint.setShader(this.e);
        paint.setAlpha((int) this.g);
        canvas.drawCircle(f2, f3, this.i * f, paint);
    }

    public final void d() {
        if (this.c == null) {
            c cVar = new c();
            cVar.i(0.0f);
            cVar.l(0.3f);
            b bVar = new b(new FloatValueHolder(this.g));
            this.c = bVar;
            bVar.E(cVar);
            this.c.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.hua
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    com.coui.appcompat.input.a.b(this.a, cOUIDynamicAnimation, f, f2);
                }
            });
        }
        if (this.d == null) {
            c cVar2 = new c();
            cVar2.i(0.0f);
            cVar2.l(0.3f);
            b bVar2 = new b(new FloatValueHolder(this.h));
            this.d = bVar2;
            bVar2.E(cVar2);
            this.d.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.iua
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    com.coui.appcompat.input.a.a(this.a, cOUIDynamicAnimation, f, f2);
                }
            });
        }
    }

    public void e(boolean z) {
        d();
        this.c.x(z ? 255.0f : 0.0f);
        this.d.A().l(z ? 0.3f : 0.6f);
        this.d.x(z ? 255.0f : 0.0f);
    }

    public void f(InterfaceC0176a interfaceC0176a) {
        this.l = interfaceC0176a;
    }

    public void g(float f, float f2, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.i = f;
        this.j = 0.6f * f2;
        this.k = f2;
        this.e = radialGradient;
        this.f = radialGradient2;
    }

    public a(View view, float f, float f2, RadialGradient radialGradient, RadialGradient radialGradient2) {
        this.b = view;
        this.a = new Matrix();
        this.i = f;
        this.j = 0.6f * f2;
        this.k = f2;
        this.e = radialGradient;
        this.f = radialGradient2;
    }
}
