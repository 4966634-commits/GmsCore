package com.coui.appcompat.imageview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.aiunit.vision.jf2;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$styleable;

/* loaded from: classes9.dex */
public class COUIRoundImageView extends AppCompatImageView {
    public int A;
    public Paint B;
    public Paint C;
    public int D;
    public int E;
    public Matrix F;
    public BitmapShader G;
    public int H;
    public float I;
    public Drawable L;
    public Bitmap M;
    public float Q;
    public int R;
    public Paint W;
    public int d0;
    public final RectF i;
    public final RectF j;
    public int k;
    public Context l;
    public boolean m;
    public boolean n;
    public int o;
    public RectF p;
    public RectF q;
    public Drawable r;
    public Bitmap s;
    public int t;
    public int u;
    public int v;
    public int w;
    public BitmapShader x;
    public int y;
    public int z;

    public COUIRoundImageView(Context context) {
        super(context);
        this.i = new RectF();
        this.j = new RectF();
        this.E = 2;
        this.F = new Matrix();
        this.l = context;
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        f();
        Paint paint2 = new Paint();
        this.C = paint2;
        paint2.setAntiAlias(true);
        this.C.setColor(getResources().getColor(R$color.coui_roundimageview_outcircle_color));
        this.C.setStrokeWidth(1.0f);
        this.C.setStyle(Paint.Style.STROKE);
        this.k = 0;
        this.H = getResources().getDimensionPixelSize(R$dimen.coui_roundimageview_default_radius);
        setupShader(getDrawable());
    }

    private void setupShader(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        this.L = drawable2;
        if (drawable2 == null || drawable == null) {
            return;
        }
        if (drawable2 != drawable) {
            this.L = drawable;
        }
        this.y = this.L.getIntrinsicWidth();
        this.z = this.L.getIntrinsicHeight();
        this.M = e(this.L);
        if (this.k == 2) {
            this.s = d();
            Bitmap bitmap = this.s;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.x = new BitmapShader(bitmap, tileMode, tileMode);
        }
        Bitmap bitmap2 = this.M;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        Bitmap bitmap3 = this.M;
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        this.G = new BitmapShader(bitmap3, tileMode2, tileMode2);
    }

    public Bitmap d() {
        h();
        Bitmap bitmap = this.M;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.x = bitmapShader;
        bitmapShader.setLocalMatrix(this.F);
        this.B.setShader(this.x);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.t, this.u, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        this.o = this.v / 2;
        canvas.drawPath(jf2.a().c(this.i, this.o), this.B);
        this.r.setBounds(0, 0, this.t, this.u);
        this.r.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.L != null) {
            this.L.setState(getDrawableState());
            setupShader(this.L);
            invalidate();
        }
    }

    public final Bitmap e(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int iMax = Math.max(1, drawable.getIntrinsicHeight());
        int iMax2 = Math.max(1, drawable.getIntrinsicWidth());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax2, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, iMax2, iMax);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void f() {
        Paint paint = new Paint();
        this.W = paint;
        paint.setStrokeWidth(this.E);
        this.W.setStyle(Paint.Style.STROKE);
        this.W.setAntiAlias(true);
        this.W.setColor(getResources().getColor(R$color.coui_border));
    }

    public void g() {
        this.j.set(0.0f, 0.0f, this.t, this.u);
        this.A = this.t - this.v;
        this.i.set(this.j);
        RectF rectF = this.i;
        int i = this.A;
        rectF.inset(i / 2, i / 2);
    }

    public final void h() {
        this.F.reset();
        float f = (this.v * 1.0f) / this.y;
        float f2 = (this.w * 1.0f) / this.z;
        if (f <= 1.0f) {
            f = 1.0f;
        }
        float fMax = Math.max(f, f2 > 1.0f ? f2 : 1.0f);
        float f3 = (this.v - (this.y * fMax)) * 0.5f;
        float f4 = (this.w - (this.z * fMax)) * 0.5f;
        this.F.setScale(fMax, fMax);
        Matrix matrix = this.F;
        int i = this.A;
        matrix.postTranslate(((int) (f3 + 0.5f)) + (i / 2.0f), ((int) (f4 + 0.5f)) + (i / 2.0f));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        this.Q = 1.0f;
        Bitmap bitmap = this.M;
        if (bitmap != null && !bitmap.isRecycled()) {
            int i = this.k;
            if (i == 0) {
                int iMin = Math.min(this.M.getWidth(), this.M.getHeight());
                this.R = iMin;
                this.Q = (this.H * 1.0f) / iMin;
            } else if (i == 1) {
                this.Q = Math.max((getWidth() * 1.0f) / this.M.getWidth(), (getHeight() * 1.0f) / this.M.getHeight());
            } else if (i == 2) {
                this.Q = Math.max((getWidth() * 1.0f) / this.t, (getHeight() * 1.0f) / this.u);
                this.F.reset();
                Matrix matrix = this.F;
                float f = this.Q;
                matrix.setScale(f, f);
                this.x.setLocalMatrix(this.F);
                this.B.setShader(this.x);
                canvas.drawRect(this.p, this.B);
                return;
            }
            float width = ((float) getWidth()) < ((float) this.M.getWidth()) * this.Q ? (getWidth() - (this.M.getWidth() * this.Q)) / 2.0f : 0.0f;
            float height = ((float) getHeight()) < ((float) this.M.getHeight()) * this.Q ? (getHeight() - (this.M.getHeight() * this.Q)) / 2.0f : 0.0f;
            Matrix matrix2 = this.F;
            float f2 = this.Q;
            matrix2.setScale(f2, f2);
            this.F.postTranslate(width, height);
            BitmapShader bitmapShader = this.G;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(this.F);
                this.B.setShader(this.G);
            }
        }
        int i2 = this.k;
        if (i2 == 0) {
            if (!this.m) {
                float f3 = this.I;
                canvas.drawCircle(f3, f3, f3, this.B);
                return;
            } else {
                float f4 = this.I;
                canvas.drawCircle(f4, f4, f4, this.B);
                float f5 = this.I;
                canvas.drawCircle(f5, f5, f5 - 0.5f, this.C);
                return;
            }
        }
        if (i2 == 1) {
            if (this.p == null) {
                this.p = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            }
            if (this.q == null) {
                int i3 = this.E;
                this.q = new RectF(i3 / 2.0f, i3 / 2.0f, getWidth() - (this.E / 2.0f), getHeight() - (this.E / 2.0f));
            }
            if (!this.m) {
                canvas.drawPath(jf2.a().c(this.p, this.o), this.B);
            } else {
                canvas.drawPath(jf2.a().c(this.p, this.o), this.B);
                canvas.drawPath(jf2.a().c(this.q, this.o - (this.E / 2.0f)), this.C);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.k == 0) {
            int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
            if (iMin == 0) {
                iMin = this.H;
            }
            this.H = iMin;
            this.I = iMin / 2.0f;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.k;
        if (i5 == 1 || i5 == 2) {
            this.p = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            int i6 = this.E;
            this.q = new RectF(i6 / 2.0f, i6 / 2.0f, getWidth() - (this.E / 2.0f), getHeight() - (this.E / 2.0f));
        }
    }

    public void setBorderRectRadius(int i) {
        this.o = i;
        invalidate();
    }

    public void setHasBorder(boolean z) {
        this.m = z;
    }

    public void setHasDefaultPic(boolean z) {
        this.n = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        setupShader(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        setupShader(AppCompatResources.getDrawable(this.l, i));
    }

    public void setOutCircleColor(int i) {
        this.D = i;
        this.C.setColor(i);
        invalidate();
    }

    public void setType(int i) {
        if (this.k != i) {
            this.k = i;
            if (i == 0) {
                int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
                if (iMin == 0) {
                    iMin = this.H;
                }
                this.H = iMin;
                this.I = iMin / 2.0f;
            }
            invalidate();
        }
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.i = new RectF();
        this.j = new RectF();
        this.E = 2;
        if (attributeSet != null) {
            this.d0 = attributeSet.getStyleAttribute();
        }
        this.F = new Matrix();
        this.l = context;
        Paint paint = new Paint();
        this.B = paint;
        paint.setAntiAlias(true);
        this.B.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        f();
        Paint paint2 = new Paint();
        this.C = paint2;
        paint2.setAntiAlias(true);
        this.C.setStrokeWidth(this.E);
        this.C.setStyle(Paint.Style.STROKE);
        Drawable drawable = context.getResources().getDrawable(R$drawable.coui_round_image_view_shadow);
        this.r = drawable;
        this.t = drawable.getIntrinsicWidth();
        this.u = this.r.getIntrinsicHeight();
        int dimension = (int) context.getResources().getDimension(R$dimen.coui_roundimageView_src_width);
        this.v = dimension;
        this.w = dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIRoundImageView);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRoundImageView_couiBorderRadius, (int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics()));
        this.k = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIRoundImageView_couiType, 0);
        this.m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasBorder, false);
        this.n = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRoundImageView_couiHasDefaultPic, true);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIRoundImageView_couiRoundImageViewOutCircleColor, getResources().getColor(R$color.coui_roundimageview_outcircle_color_dark));
        this.D = color;
        this.C.setColor(color);
        g();
        setupShader(getDrawable());
        typedArrayObtainStyledAttributes.recycle();
    }

    public COUIRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new RectF();
        this.j = new RectF();
        this.E = 2;
        g();
    }
}
