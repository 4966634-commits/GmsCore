package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$styleable;
import com.oplus.aiunit.vision.hnp;

/* loaded from: classes2.dex */
public class HandPaintColorPickThumbView extends View {
    public static final int[] s = {-1229250, -243, -13842644, -13052202, -14211083, -252164, -1229250};
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public Paint p;
    public Paint q;
    public boolean r;

    public HandPaintColorPickThumbView(Context context) {
        super(context);
        this.r = false;
        c(null, 0);
    }

    public final void a() {
        int iMin;
        if (this.m && (iMin = Math.min(getWidth(), getHeight()) / 2) > 0) {
            int i = this.l;
            this.k = iMin - (i / 2);
            if (this.n) {
                return;
            }
            this.j = Math.max(0, (iMin - i) - this.o);
        }
    }

    public void b() {
        this.r = false;
        invalidate();
    }

    public final void c(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.WatchFaceColorPickThumbView, i, 0);
        Resources resources = getContext().getResources();
        try {
            try {
                int i2 = R$styleable.WatchFaceColorPickThumbView_thumb_out_color_radius;
                this.m = !typedArrayObtainStyledAttributes.hasValue(i2);
                int i3 = R$styleable.WatchFaceColorPickThumbView_thumb_center_color_radius;
                this.n = typedArrayObtainStyledAttributes.hasValue(i3);
                this.o = resources.getDimensionPixelSize(R$dimen.watch_face_width_1);
                int i4 = R$styleable.WatchFaceColorPickThumbView_thumb_color_wheel_thickness;
                int i5 = R$dimen.watch_face_margin_8;
                this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, resources.getDimensionPixelSize(i5));
                if (this.m) {
                    this.k = 0;
                } else {
                    this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(i2, resources.getDimensionPixelSize(R$dimen.watch_face_radius_18)) - (this.l / 2);
                }
                if (!this.m || this.n) {
                    this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, resources.getDimensionPixelSize(i5));
                } else {
                    this.j = 0;
                }
            } catch (Exception e) {
                hnp.b("HandPaintColorPickThumbView", "[init] --> " + e.getMessage());
            }
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            this.p = paint;
            paint.setStyle(Paint.Style.FILL);
            this.p.setColor(this.i);
            Paint paint2 = new Paint(1);
            this.q = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            this.q.setStrokeWidth(this.l);
            this.q.setShader(new SweepGradient(0.0f, 0.0f, s, (float[]) null));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void d(int i, boolean z) {
        this.i = i;
        this.p.setColor(i);
        this.r = z;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        canvas.save();
        canvas.translate(width, height);
        canvas.drawCircle(0.0f, 0.0f, this.k, this.q);
        if (this.r) {
            canvas.drawCircle(0.0f, 0.0f, this.j, this.p);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    public HandPaintColorPickThumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = false;
        c(attributeSet, 0);
    }

    public HandPaintColorPickThumbView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = false;
        c(attributeSet, i);
    }
}
