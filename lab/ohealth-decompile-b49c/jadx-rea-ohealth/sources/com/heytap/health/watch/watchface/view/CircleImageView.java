package com.heytap.health.watch.watchface.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.heytap.health.base.R$styleable;
import com.oplus.aiunit.vision.hnp;

/* loaded from: classes2.dex */
public class CircleImageView extends AppCompatImageView {
    public static final ImageView.ScaleType I = ImageView.ScaleType.CENTER_CROP;
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public boolean F;
    public boolean G;
    public RectF H;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final Matrix l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public final Paint p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public CircleImageView(Context context) {
        this(context, null);
    }

    private Bitmap d(Drawable drawable) {
        if (drawable == null) {
            hnp.g("CircleImageView", "getBitmapFromDrawable drawable == null.");
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError e) {
            hnp.g("CircleImageView", "OutOfMemoryError " + e);
            return null;
        }
    }

    private void e() {
        if (!this.F) {
            this.G = true;
            return;
        }
        Bitmap bitmapD = d(getDrawable());
        if (bitmapD == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapD, tileMode, tileMode);
        this.m.setAntiAlias(true);
        this.m.setShader(bitmapShader);
        this.n.setStyle(Paint.Style.STROKE);
        this.n.setAntiAlias(true);
        this.n.setColor(this.s);
        this.n.setStrokeWidth(this.v);
        if (this.x != 0 && this.y != 0 && this.H != null) {
            this.n.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.H.bottom, this.x, this.y, tileMode));
        }
        this.o.setStyle(Paint.Style.FILL_AND_STROKE);
        this.o.setAntiAlias(true);
        this.o.setColor(this.t);
        this.o.setStrokeWidth(this.w);
        this.p.setStyle(Paint.Style.FILL);
        this.p.setAntiAlias(true);
        this.p.setColor(this.u);
        this.A = bitmapD.getHeight();
        this.z = bitmapD.getWidth();
        this.j.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF rectF = this.i;
        int i = this.v;
        int i2 = this.w;
        rectF.set(i + i2, i + i2, this.j.width() - (this.v + this.w), this.j.height() - (this.v + this.w));
        int i3 = this.q;
        if (i3 == 0) {
            this.D = (this.j.width() - this.v) / 2.0f;
            this.C = this.i.width() / 2.0f;
            this.E = (((this.j.width() - (this.v * 2)) - this.w) / 2.0f) - 0.5f;
        } else if (i3 == 1) {
            RectF rectF2 = this.j;
            int i4 = this.v;
            rectF2.set(i4 / 2, i4 / 2, getWidth() - (this.v / 2), getHeight() - (this.v / 2));
            float f = this.v + (this.w / 2);
            this.k.set(f, f, getWidth() - r0, getHeight() - r0);
        }
        f(bitmapShader);
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f(BitmapShader bitmapShader) {
        float f;
        float fMin;
        float f2;
        float f3;
        float fHeight;
        float fWidth = this.i.width();
        float fHeight2 = this.i.height();
        int i = this.q;
        float f4 = 1.0f;
        if (i == 0) {
            f2 = (fWidth * 1.0f) / this.z;
            f3 = (fHeight2 * 1.0f) / this.A;
            fMin = Math.min(f2, f3);
        } else {
            if (i != 1) {
                f = 1.0f;
                fMin = 1.0f;
                float fWidth2 = 0.0f;
                if (f4 <= f) {
                    fHeight = (this.i.height() - (this.A * fMin)) * 0.5f;
                } else {
                    fWidth2 = (this.i.width() - (this.z * fMin)) * 0.5f;
                    fHeight = 0.0f;
                }
                this.l.set(null);
                this.l.setScale(fMin, fMin);
                Matrix matrix = this.l;
                int i2 = (int) fWidth2;
                int i3 = this.v;
                int i4 = this.w;
                matrix.postTranslate(i2 + i3 + i4, ((int) fHeight) + i3 + i4);
                bitmapShader.setLocalMatrix(this.l);
            }
            f2 = (fWidth * 1.0f) / this.z;
            f3 = (fHeight2 * 1.0f) / this.A;
            fMin = Math.min(f2, f3);
        }
        float f5 = f3;
        f4 = f2;
        f = f5;
        float fWidth22 = 0.0f;
        if (f4 <= f) {
        }
        this.l.set(null);
        this.l.setScale(fMin, fMin);
        Matrix matrix2 = this.l;
        int i22 = (int) fWidth22;
        int i32 = this.v;
        int i42 = this.w;
        matrix2.postTranslate(i22 + i32 + i42, ((int) fHeight) + i32 + i42);
        bitmapShader.setLocalMatrix(this.l);
    }

    private void init() {
        super.setScaleType(I);
        this.F = true;
        if (this.G) {
            e();
            this.G = false;
        }
    }

    public int getBorderColor() {
        return this.s;
    }

    public int getBorderWidth() {
        return this.v;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return I;
    }

    public int getType() {
        return this.q;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getDrawable() == null) {
            return;
        }
        int i = this.q;
        if (i != 1) {
            if (i == 0) {
                if (this.v != 0) {
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.D, this.n);
                }
                if (this.w != 0) {
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.E, this.o);
                }
                if (this.u != 0) {
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.C, this.p);
                }
                canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.C, this.m);
                return;
            }
            return;
        }
        if (this.v != 0) {
            RectF rectF = this.j;
            int i2 = this.r;
            int i3 = this.w;
            canvas.drawRoundRect(rectF, i2 + i3 + (r0 / 2), i2 + i3 + (r0 / 2), this.n);
        }
        if (this.w != 0) {
            RectF rectF2 = this.k;
            int i4 = this.r;
            canvas.drawRoundRect(rectF2, (r0 / 2) + i4, i4 + (r0 / 2), this.o);
        }
        if (this.u != 0) {
            RectF rectF3 = this.i;
            int i5 = this.r;
            canvas.drawRoundRect(rectF3, i5, i5, this.p);
        }
        RectF rectF4 = this.i;
        int i6 = this.r;
        canvas.drawRoundRect(rectF4, i6, i6, this.m);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.q == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.B = iMin;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.H = new RectF(0.0f, 0.0f, i, i2);
        e();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (i == this.u) {
            return;
        }
        this.u = i;
        this.p.setColor(i);
        invalidate();
    }

    public void setBorderColor(int i) {
        if (i == this.s) {
            return;
        }
        this.s = i;
        this.n.setColor(i);
        invalidate();
    }

    public void setBorderWidth(int i) {
        if (i == this.v) {
            return;
        }
        this.v = i;
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        e();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        e();
    }

    public void setInterBorderColor(int i) {
        if (i == this.t) {
            return;
        }
        this.t = i;
        this.o.setColor(i);
        invalidate();
    }

    public void setInterBorderWidth(int i) {
        if (i == this.w) {
            return;
        }
        this.w = i;
        e();
    }

    public void setRoundRadius(int i) {
        if (i == this.r) {
            return;
        }
        this.r = i;
        e();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != I) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public void setType(int i) {
        if (this.q == i) {
            return;
        }
        this.q = i;
        requestLayout();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Matrix();
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        this.p = new Paint();
        this.r = 10;
        this.s = ViewCompat.MEASURED_STATE_MASK;
        this.t = ViewCompat.MEASURED_STATE_MASK;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleImageView, i, 0);
        this.q = typedArrayObtainStyledAttributes.getInt(R$styleable.CircleImageView_civ_type, 0);
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CircleImageView_civ_round_radius, 10);
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CircleImageView_civ_border_width, 0);
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CircleImageView_civ_inter_border_width, 0);
        this.s = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_border_color, ViewCompat.MEASURED_STATE_MASK);
        this.t = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_inter_border_color, ViewCompat.MEASURED_STATE_MASK);
        this.u = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_background_color, 0);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }
}
