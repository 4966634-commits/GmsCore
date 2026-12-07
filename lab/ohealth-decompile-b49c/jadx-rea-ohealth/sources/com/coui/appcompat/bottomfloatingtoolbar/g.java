package com.coui.appcompat.bottomfloatingtoolbar;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbar;
import com.coui.appcompat.bottomfloatingtoolbar.GradientStroke;
import com.coui.appcompat.bottomfloatingtoolbar.d;
import com.coui.appcompat.bottomfloatingtoolbar.e;
import com.coui.appcompat.bottomfloatingtoolbar.f;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.th2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.os.OplusBuild;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.support.appcompat.R$attr;
import com.support.bottomnavigation.R$color;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class g {
    public final WeakReference<Context> a;
    public final Paint b;
    public final Path c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public f.a g;
    public e.a h;
    public d.a i;
    public GradientStroke j;
    public COUIBottomFloatingToolbar.d k;
    public f l;
    public e m;
    public d n;

    public g(Context context) {
        this(context, new f.a(), new e.a(), new d.a());
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT <= 31) {
            return false;
        }
        if (th2.c() > 33) {
            return true;
        }
        return th2.c() >= 30 && OplusBuild.VERSION.SDK_SUB_VERSION >= 34;
    }

    public void a(View view) {
        if (view == null) {
            return;
        }
        view.setBackgroundColor(0);
        RenderEffect renderEffectC = c();
        if (!b()) {
            view.setBackgroundColor(zb2.a(e(), R$attr.couiColorBar));
        } else {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffectC, view);
            view.requestLayout();
        }
    }

    public final RenderEffect c() {
        Context contextE = e();
        if (contextE == null || Build.VERSION.SDK_INT < 31) {
            return null;
        }
        float f = this.n.a;
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.MIRROR);
        if (cc2.a(contextE)) {
            return RenderEffect.createColorFilterEffect(new BlendModeColorFilter(zb2.h(e(), R$color.coui_floating_toolbar_menu_background_color1), BlendMode.LUMINOSITY), RenderEffect.createColorFilterEffect(new BlendModeColorFilter(zb2.h(e(), R$color.coui_floating_toolbar_menu_background_color0), BlendMode.OVERLAY), renderEffectCreateBlurEffect));
        }
        return RenderEffect.createColorFilterEffect(new BlendModeColorFilter(zb2.h(e(), R$color.coui_floating_toolbar_menu_background_color1), BlendMode.COLOR_DODGE), RenderEffect.createColorFilterEffect(new BlendModeColorFilter(zb2.h(e(), R$color.coui_floating_toolbar_menu_background_color0), BlendMode.LUMINOSITY), renderEffectCreateBlurEffect));
    }

    public void d(Canvas canvas, RectF rectF, Path path, float f, float f2) {
        i(rectF, f, f2);
        if (Build.VERSION.SDK_INT >= 33) {
            canvas.drawPath(path, this.b);
        }
        canvas.drawPath(this.c, this.d);
        canvas.drawPath(this.c, this.e);
    }

    public final Context e() {
        return this.a.get();
    }

    public final void f() {
        this.k = new COUIBottomFloatingToolbar.d(this.c);
        h();
    }

    public final void g() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.j = new GradientStroke();
            if (this.k.b() == 1) {
                GradientStroke gradientStroke = this.j;
                GradientStroke.CornerType cornerType = GradientStroke.CornerType.SMOOTH;
                f fVar = this.l;
                gradientStroke.d(cornerType, fVar.p, fVar.q);
            } else {
                GradientStroke gradientStroke2 = this.j;
                GradientStroke.CornerType cornerType2 = GradientStroke.CornerType.FULL;
                f fVar2 = this.l;
                gradientStroke2.d(cornerType2, fVar2.p, fVar2.q);
            }
            this.j.c(this.l.a);
            this.j.r(this.l.c);
            GradientStroke gradientStroke3 = this.j;
            f fVar3 = this.l;
            gradientStroke3.u(Math.max(fVar3.d, fVar3.j) * 2.0f);
            this.j.k(this.l.e);
            this.j.p(this.l.d);
            this.j.l(this.l.f);
            this.j.m(this.l.g);
            this.j.n(this.l.h);
            this.j.o(this.l.i);
            this.j.e(this.l.k);
            this.j.j(this.l.j);
            this.j.f(this.l.l);
            this.j.g(this.l.m);
            this.j.h(this.l.n);
            this.j.i(this.l.o);
            this.b.setShader(this.j.a());
        }
        this.b.setAntiAlias(true);
        this.b.setStyle(Paint.Style.STROKE);
        Paint paint = this.b;
        f fVar4 = this.l;
        paint.setStrokeWidth(Math.max(fVar4.d, fVar4.j) * 2.0f);
        this.b.setAlpha(255);
        this.b.setBlendMode(BlendMode.OVERLAY);
    }

    public final void h() {
        this.m = this.h.p(zb2.h(e(), R$color.coui_floating_toolbar_menu_inner_shadow_color0)).q(zb2.h(e(), R$color.coui_floating_toolbar_menu_inner_shadow_color1)).o();
        this.d.setColor(0);
        Paint paint = this.d;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.d.setStrokeWidth(this.m.b);
        Paint paint2 = this.d;
        e eVar = this.m;
        paint2.setShadowLayer(eVar.c, eVar.d, eVar.e, Color.argb((int) (eVar.a * 255.0f), Color.red(eVar.f), Color.green(this.m.f), Color.blue(this.m.f)));
        this.e.setColor(0);
        this.e.setStyle(style);
        this.e.setStrokeWidth(this.m.h);
        Paint paint3 = this.e;
        e eVar2 = this.m;
        paint3.setShadowLayer(eVar2.i, eVar2.j, eVar2.k, Color.argb((int) (eVar2.g * 255.0f), Color.red(eVar2.l), Color.green(this.m.l), Color.blue(this.m.l)));
        if (cc2.a(e())) {
            Paint paint4 = this.d;
            BlendMode blendMode = BlendMode.COLOR_DODGE;
            paint4.setBlendMode(blendMode);
            this.e.setBlendMode(blendMode);
            return;
        }
        Paint paint5 = this.d;
        BlendMode blendMode2 = BlendMode.OVERLAY;
        paint5.setBlendMode(blendMode2);
        this.e.setBlendMode(blendMode2);
    }

    public final void i(RectF rectF, float f, float f2) {
        GradientStroke gradientStroke;
        if (Build.VERSION.SDK_INT >= 33 && (gradientStroke = this.j) != null) {
            gradientStroke.s((int) ((rectF.right - rectF.left) + (f * 2.0f)), (int) ((rectF.bottom - rectF.top) + (f2 * 2.0f)));
            this.j.q(f, f2);
            this.j.r((float) (((rectF.width() * 1.5d) + rectF.height()) / ((rectF.width() + rectF.height()) * 2.0f)));
        }
        RectF rectF2 = this.f;
        float f3 = rectF.left;
        e eVar = this.m;
        float f4 = eVar.m;
        rectF2.left = f3 - f4;
        float f5 = rectF.top;
        float f6 = eVar.n;
        rectF2.top = f5 - f6;
        rectF2.right = rectF.right + f4;
        rectF2.bottom = rectF.bottom + f6;
        this.c.reset();
        if (this.k.b() == 1) {
            OplusPathAdapter oplusPathAdapterA = this.k.a();
            RectF rectF3 = this.f;
            oplusPathAdapterA.addSmoothRoundRect(rectF3, rectF3.height() / 2.0f, this.f.height() / 2.0f, Path.Direction.CCW);
        } else {
            Path path = this.c;
            RectF rectF4 = this.f;
            path.addRoundRect(rectF4, rectF4.height() / 2.0f, this.f.height() / 2.0f, Path.Direction.CCW);
        }
    }

    public g(Context context, f.a aVar, e.a aVar2, d.a aVar3) {
        this.b = new Paint();
        this.c = new Path();
        this.d = new Paint();
        this.e = new Paint();
        this.f = new RectF();
        this.a = new WeakReference<>(context);
        this.g = aVar;
        this.h = aVar2;
        this.i = aVar3;
        this.l = aVar.r();
        this.m = aVar2.o();
        this.n = aVar3.b();
        f();
        g();
    }
}
