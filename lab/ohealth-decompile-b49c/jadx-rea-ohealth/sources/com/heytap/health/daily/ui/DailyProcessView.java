package com.heytap.health.daily.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.heytap.health.health_base.R$color;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes10.dex */
public class DailyProcessView extends View {
    public static final float r;
    public static final Paint s;
    public static final Paint t;
    public static final Paint u;
    public static final Paint v;
    public static final Paint w;
    public static final Paint x;
    public static final Paint y;
    public static final Paint z;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public final RectF n;
    public final RectF o;
    public final RectF p;
    public final RectF q;

    static {
        Paint paint = new Paint(1);
        s = paint;
        Paint paint2 = new Paint(1);
        t = paint2;
        Paint paint3 = new Paint(1);
        u = paint3;
        Paint paint4 = new Paint(1);
        v = paint4;
        Paint paint5 = new Paint(1);
        w = paint5;
        Paint paint6 = new Paint(1);
        x = paint6;
        Paint paint7 = new Paint(1);
        y = paint7;
        Paint paint8 = new Paint(1);
        z = paint8;
        float fA = oth.a(jf8.a(), 2.0f);
        r = fA;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(fA * 2.0f);
        paint.setColor(jf8.a().getColor(R$color.health_daily_activity_step_OPlus));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(fA * 2.0f);
        paint2.setColor(jf8.a().getColor(R$color.health_daily_activity_calories_OPlus));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(fA * 2.0f);
        paint3.setColor(jf8.a().getColor(R$color.health_daily_activity_exercise_duration_OPlus));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(fA * 2.0f);
        paint4.setColor(jf8.a().getColor(R$color.health_daily_activity_activity_frequency_OPlus));
        paint5.setStyle(style);
        paint5.setStrokeWidth(fA * 2.0f);
        paint5.setColor(jf8.a().getColor(R$color.health_daily_activity_step_calender));
        paint6.setStyle(style);
        paint6.setStrokeWidth(fA * 2.0f);
        paint6.setColor(jf8.a().getColor(R$color.health_daily_activity_calories_calender));
        paint7.setStyle(style);
        paint7.setStrokeWidth(fA * 2.0f);
        paint7.setColor(jf8.a().getColor(R$color.health_daily_activity_exercise_duration_calender));
        paint8.setStyle(style);
        paint8.setStrokeWidth(fA * 2.0f);
        paint8.setColor(jf8.a().getColor(R$color.health_daily_activity_activity_frequency_calender));
    }

    public DailyProcessView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = false;
        this.n = new RectF();
        this.o = new RectF();
        this.p = new RectF();
        this.q = new RectF();
    }

    public void a(float f, float f2, float f3, float f4) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        this.i = (int) (f * 360.0f);
        this.j = (int) (f2 * 360.0f);
        this.k = (int) (f3 * 360.0f);
        this.l = (int) (f4 * 360.0f);
        this.m = true;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (!this.m || getVisibility() == 8) {
            return;
        }
        if (this.i < 360) {
            canvas.drawArc(this.n, 0.0f, 360.0f, false, w);
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
        }
        if (this.j < 360) {
            canvas2.drawArc(this.o, 0.0f, 360.0f, false, x);
        }
        if (this.k < 360) {
            canvas2.drawArc(this.p, 0.0f, 360.0f, false, y);
        }
        if (this.l < 360) {
            canvas2.drawArc(this.q, 0.0f, 360.0f, false, z);
        }
        int i = this.i;
        if (i > 0) {
            canvas2.drawArc(this.n, -90.0f, i, false, s);
        }
        int i2 = this.j;
        if (i2 > 0) {
            canvas2.drawArc(this.o, -90.0f, i2, false, t);
        }
        int i3 = this.k;
        if (i3 > 0) {
            canvas2.drawArc(this.p, -90.0f, i3, false, u);
        }
        int i4 = this.l;
        if (i4 > 0) {
            canvas2.drawArc(this.q, -90.0f, i4, false, v);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float f = r;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - (2.5f * f);
        f2b.c("DailyProcessView", "onMeasure circleWidth is " + measuredWidth + ", width is " + getMeasuredWidth() + " sPadding is " + f);
        RectF rectF = this.n;
        rectF.top = f;
        rectF.left = f;
        rectF.right = f + measuredWidth;
        rectF.bottom = f + measuredWidth;
        RectF rectF2 = this.o;
        rectF2.top = f;
        rectF2.left = (f * 3.5f) + measuredWidth;
        float f2 = 2.0f * measuredWidth;
        rectF2.right = (f * 3.5f) + f2;
        rectF2.bottom = f + measuredWidth;
        RectF rectF3 = this.p;
        rectF3.top = (f * 3.5f) + measuredWidth;
        rectF3.left = f;
        rectF3.right = f + measuredWidth;
        rectF3.bottom = (f * 3.5f) + f2;
        RectF rectF4 = this.q;
        rectF4.top = (f * 3.5f) + measuredWidth;
        rectF4.left = (f * 3.5f) + measuredWidth;
        rectF4.right = (f * 3.5f) + f2;
        rectF4.bottom = (f * 3.5f) + f2;
    }
}
