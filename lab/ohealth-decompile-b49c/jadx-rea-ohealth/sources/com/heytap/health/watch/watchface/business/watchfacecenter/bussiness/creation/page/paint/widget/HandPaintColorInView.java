package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.ContextCompat;

/* loaded from: classes2.dex */
public class HandPaintColorInView extends View {
    public Paint i;
    public RectF j;
    public int[] k;
    public Drawable l;
    public Matrix m;
    public Paint n;
    public boolean o;
    public boolean p;

    public HandPaintColorInView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.i.setAntiAlias(true);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setStrokeWidth(0.0f);
        this.m = new Matrix();
        this.n = new Paint();
    }

    public void b(int i, int i2) {
        this.o = true;
        this.p = true;
        this.k = new int[]{i, i2};
        invalidate();
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (!this.o) {
            Drawable drawable = this.l;
            if (drawable != null) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                this.m.setScale((measuredWidth * 1.0f) / bitmap.getWidth(), (measuredHeight * 1.0f) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, this.m, this.n);
                return;
            }
            return;
        }
        float f = measuredWidth;
        float f2 = measuredHeight;
        this.j.set(0.0f, 0.0f, f, f2);
        if (this.p) {
            float f3 = f / 2.0f;
            this.i.setShader(new LinearGradient(f3, 0.0f, f3, f2, this.k, (float[]) null, Shader.TileMode.CLAMP));
            float f4 = f2 / 2.0f;
            canvas.rotate(-45.0f, f3, f4);
            canvas.drawRoundRect(this.j, f3, f4, this.i);
            this.i.setShader(null);
            return;
        }
        int[] iArr = this.k;
        if (iArr.length == 2) {
            this.i.setColor(iArr[0]);
            canvas.drawArc(this.j, 135.0f, 180.0f, true, this.i);
            this.i.setColor(this.k[1]);
            canvas.drawArc(this.j, 315.0f, 180.0f, true, this.i);
            return;
        }
        if (iArr.length == 3) {
            this.i.setColor(iArr[1]);
            canvas.drawRoundRect(this.j, f / 2.0f, f2 / 2.0f, this.i);
            this.i.setColor(this.k[0]);
            canvas.drawArc(this.j, 157.5f, 135.0f, false, this.i);
            this.i.setColor(this.k[2]);
            canvas.drawArc(this.j, 337.5f, 135.0f, false, this.i);
        }
    }

    public void setClipColor(int[] iArr) {
        this.o = true;
        this.p = false;
        this.k = iArr;
        invalidate();
    }

    public void setDrawable(int i) {
        this.o = false;
        this.l = ContextCompat.getDrawable(getContext(), i);
        invalidate();
    }

    public void setGradientColor(int[] iArr) {
        if (iArr.length == 1) {
            int i = iArr[0];
            b(i, i);
        } else {
            this.o = true;
            this.p = true;
            this.k = iArr;
            invalidate();
        }
    }

    public HandPaintColorInView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public HandPaintColorInView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new Paint();
        this.j = new RectF();
        this.k = new int[2];
        this.p = true;
        a();
    }
}
