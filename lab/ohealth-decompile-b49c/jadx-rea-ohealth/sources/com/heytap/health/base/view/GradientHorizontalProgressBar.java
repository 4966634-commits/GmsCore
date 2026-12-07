package com.heytap.health.base.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.heytap.health.base.R$styleable;

/* loaded from: classes8.dex */
public class GradientHorizontalProgressBar extends ProgressBar {
    public static final int t = Color.argb(12, 0, 0, 0);
    public static final int u = Color.parseColor("#FF2AD181");
    public int[] i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Paint m;
    public RectF n;
    public RectF o;
    public int p;
    public Path q;
    public Path r;
    public LinearGradient s;

    public GradientHorizontalProgressBar(Context context) {
        this(context, null);
    }

    public final int a(ColorStateList colorStateList, int i) {
        return colorStateList == null ? i : colorStateList.getColorForState(getDrawableState(), i);
    }

    public boolean b() {
        return getLayoutDirection() == 1;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        try {
            this.r.reset();
            this.q.reset();
            this.m.reset();
            this.m.setDither(true);
            this.m.setAntiAlias(true);
            setLayerType(1, this.m);
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            this.m.setColor(a(this.j, t));
            this.n.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            RectF rectF = this.n;
            int i = this.p;
            canvas.drawRoundRect(rectF, i, i, this.m);
            Path path = this.q;
            RectF rectF2 = this.n;
            int i2 = this.p;
            Path.Direction direction = Path.Direction.CCW;
            path.addRoundRect(rectF2, i2, i2, direction);
            this.m.setColor(a(this.k, u));
            float progress = getProgress() / getMax();
            if (b()) {
                float f = width;
                float width2 = (getWidth() - getPaddingRight()) - (progress * f);
                float width3 = (getWidth() - getPaddingRight()) - height;
                float f2 = (width2 <= width3 || width2 >= ((float) (getWidth() - getPaddingRight()))) ? width2 : width3;
                this.o.set(f2, getPaddingTop(), f + f2, getHeight() - getPaddingBottom());
                this.s = new LinearGradient(f2, getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop(), this.i, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                float f3 = width;
                float paddingLeft = getPaddingLeft() - ((1.0f - progress) * f3);
                float f4 = f3 + paddingLeft;
                float paddingLeft2 = getPaddingLeft() + height;
                float f5 = (f4 >= paddingLeft2 || f4 <= 0.0f) ? f4 : paddingLeft2;
                this.o.set(paddingLeft, getPaddingTop(), f5, getHeight() - getPaddingBottom());
                LinearGradient linearGradient = new LinearGradient(getPaddingLeft(), getPaddingTop(), f5, getPaddingTop(), this.i, (float[]) null, Shader.TileMode.CLAMP);
                this.s = linearGradient;
                this.m.setShader(linearGradient);
            }
            Path path2 = this.r;
            RectF rectF3 = this.o;
            int i3 = this.p;
            path2.addRoundRect(rectF3, i3, i3, direction);
            this.r.op(this.q, Path.Op.INTERSECT);
            canvas.drawPath(this.r, this.m);
        } catch (Throwable th) {
            throw th;
        }
    }

    public GradientHorizontalProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GradientHorizontalProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new int[]{Color.parseColor("#FF2AD181"), Color.parseColor("#FF44D56E")};
        this.m = new Paint();
        this.n = new RectF();
        this.o = new RectF();
        this.p = Integer.MAX_VALUE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.lib_base_gradientHorizontalProgressBar, i, 0);
        this.j = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.lib_base_gradientHorizontalProgressBar_lib_base_progress_background_color);
        this.k = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.lib_base_gradientHorizontalProgressBar_lib_base_progress_start_color);
        this.l = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.lib_base_gradientHorizontalProgressBar_lib_base_progress_end_color);
        ColorStateList colorStateList = this.k;
        if (colorStateList != null) {
            this.i[0] = a(colorStateList, u);
        }
        ColorStateList colorStateList2 = this.l;
        if (colorStateList2 != null) {
            this.i[1] = a(colorStateList2, u);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.q = new Path();
        this.r = new Path();
    }
}
