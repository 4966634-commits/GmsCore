package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.graphics.OplusPathAdapter;

/* loaded from: classes9.dex */
public class cg2 extends Drawable {
    public static final ArgbEvaluator j = new ArgbEvaluator();
    public final Rect a = new Rect();
    public final Path b;
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public float g;
    public OplusPathAdapter h;
    public RectF i;

    public cg2() {
        Path path = new Path();
        this.b = path;
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.g = 0.0f;
        if (c()) {
            this.h = new OplusPathAdapter(path, 1);
            this.i = new RectF();
        }
    }

    public int a() {
        return this.e;
    }

    public Path b() {
        return this.b;
    }

    public final boolean c() {
        return d6h.a() == 1;
    }

    public void d(Rect rect) {
        if (c()) {
            this.i.set(rect);
            this.b.reset();
            OplusPathAdapter oplusPathAdapter = this.h;
            RectF rectF = this.i;
            oplusPathAdapter.addSmoothRoundRect(rectF, rectF.height() / 2.0f, this.i.height() / 2.0f, Path.Direction.CCW);
        } else {
            og2.b(this.b, new RectF(rect), (rect.bottom - rect.top) / 2.0f, true, true, true, true);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (c()) {
            canvas.save();
            canvas.clipPath(this.b);
            this.c.setStyle(Paint.Style.FILL);
            this.c.setColor(this.e);
            canvas.drawColor(this.c.getColor());
            canvas.restore();
        } else {
            this.c.setStyle(Paint.Style.FILL);
            this.c.setColor(this.e);
            canvas.drawPath(this.b, this.c);
        }
        this.d.setColor(((Integer) j.evaluate(this.g, 0, Integer.valueOf(this.f))).intValue());
        canvas.drawRect(this.a, this.d);
    }

    public void e(int i) {
        this.f = i;
        invalidateSelf();
    }

    public void f(int i) {
        this.e = i;
        invalidateSelf();
    }

    public void g(float f) {
        this.g = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h(Rect rect) {
        this.a.set(rect);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        invalidateSelf();
    }
}
