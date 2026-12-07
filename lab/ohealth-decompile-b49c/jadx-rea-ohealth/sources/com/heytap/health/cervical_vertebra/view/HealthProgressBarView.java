package com.heytap.health.cervical_vertebra.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import com.heytap.health.cervical_vertebra.R$color;
import com.heytap.health.cervical_vertebra.R$drawable;
import com.heytap.health.cervical_vertebra.R$styleable;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class HealthProgressBarView extends View {
    public int A;
    public float B;
    public float C;
    public float D;
    public int E;
    public float F;
    public final String i;
    public List<ProgressSegment> j;
    public DescribeTextType k;
    public CurSorType l;
    public CursorStyle m;
    public Paint n;
    public int o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public int u;
    public Paint v;
    public float w;
    public float x;
    public boolean y;
    public Paint z;

    public enum CurSorType {
        CENTER,
        TRULY
    }

    public enum CursorStyle {
        DEFAULT,
        INCLUDE
    }

    public enum DescribeTextType {
        CENTER,
        INTERVAL,
        PADDING
    }

    public HealthProgressBarView(Context context) {
        super(context);
        this.i = HealthProgressBarView.class.getSimpleName();
        this.j = new ArrayList();
        this.k = DescribeTextType.INTERVAL;
        this.l = CurSorType.CENTER;
        this.m = CursorStyle.DEFAULT;
        this.y = true;
        this.E = -1;
        this.F = 1.0f;
        g(null);
    }

    public static int a(Paint paint, String str) {
        return (int) paint.measureText(str);
    }

    public final void b(Canvas canvas) {
        float f;
        float f2;
        if (this.j.size() <= 0) {
            f2b.g(this.i, "no data");
            return;
        }
        this.n.setStyle(Paint.Style.FILL);
        this.n.setAntiAlias(true);
        this.n.setColor(SupportMenu.CATEGORY_MASK);
        int i = 0;
        float startValue = this.j.get(0).getStartValue();
        List<ProgressSegment> list = this.j;
        float endValue = list.get(list.size() - 1).getEndValue();
        float fAbs = this.o / Math.abs(endValue - startValue);
        f2b.c(this.i, "drawBackground width:" + this.o + "/minValue:" + startValue + "/maxValue:" + endValue + "/unit:" + fAbs);
        int startValue2 = 0;
        while (i < this.j.size()) {
            ProgressSegment progressSegment = this.j.get(i);
            if (startValue2 <= 0) {
                startValue2 = (int) ((progressSegment.getStartValue() - startValue) * fAbs);
            }
            int endValue2 = (int) ((progressSegment.getEndValue() - startValue) * fAbs);
            if (i != 0) {
                f = startValue2;
                f2 = this.s / 2.0f;
            } else {
                f = startValue2;
                f2 = this.C;
            }
            int i2 = (int) (f + f2);
            int i3 = (int) (i != this.j.size() - 1 ? endValue2 - (this.s / 2.0f) : endValue2 - this.C);
            progressSegment.setStartValueXPoint(i2);
            progressSegment.setEndValueXPoint(i3);
            if (this.y && this.D >= progressSegment.getStartValue() && this.A <= progressSegment.getEndValue()) {
                if (this.l == CurSorType.CENTER) {
                    this.E = ((i3 - i2) / 2) + i2;
                } else {
                    int i4 = (int) ((this.D - startValue) * fAbs);
                    this.E = i4;
                    float f3 = i4;
                    float f4 = this.C;
                    if (f3 < f4) {
                        this.E = (int) Math.ceil(f4);
                    } else {
                        if (i4 > this.o - f4) {
                            this.E = (int) Math.ceil(r8 - f4);
                        }
                    }
                }
            }
            f2b.c(this.i, "startX:" + i2 + "/endX:" + i3);
            this.n.reset();
            this.n.setColor(progressSegment.getColor());
            canvas.drawRect(new Rect(i2, (int) this.q, i3, (int) this.r), this.n);
            i++;
            startValue2 = i3;
        }
        c(canvas);
        e(canvas);
    }

    public final void c(Canvas canvas) {
        this.v.setStyle(Paint.Style.FILL);
        this.v.setAntiAlias(true);
        this.v.setStrokeWidth(0.0f);
        this.v.setTextAlign(Paint.Align.LEFT);
        this.v.setTextSize(this.t);
        this.v.setColor(this.u);
        Rect rect = new Rect();
        this.v.getTextBounds("0", 0, 1, rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        f2b.c(this.i, "text w=" + iWidth + "  h=" + iHeight);
        this.w = this.r + this.x + ((float) iHeight);
        for (int i = 0; i < this.j.size(); i++) {
            ProgressSegment progressSegment = this.j.get(i);
            if (progressSegment.getStartValueXPoint() == 0.0f && progressSegment.getEndValueXPoint() == 0.0f) {
                f2b.c(this.i, "x y == 0");
            } else {
                String startText = progressSegment.getStartText();
                DescribeTextType describeTextType = this.k;
                if (describeTextType == DescribeTextType.INTERVAL) {
                    float startValueXPoint = progressSegment.getStartValueXPoint();
                    if (i != 0) {
                        startValueXPoint = (startValueXPoint - (a(this.v, startText) / 2.0f)) - (this.s / 2.0f);
                    }
                    d(canvas, startText, startValueXPoint, this.w);
                    if (i == this.j.size() - 1) {
                        d(canvas, progressSegment.getEndText(), progressSegment.getEndValueXPoint() - a(this.v, r3), this.w);
                    }
                } else if (describeTextType == DescribeTextType.CENTER) {
                    this.v.setTextAlign(Paint.Align.CENTER);
                    d(canvas, startText, progressSegment.getStartValueXPoint() + ((progressSegment.getEndValueXPoint() - progressSegment.getStartValueXPoint()) / 2.0f), this.w);
                } else {
                    d(canvas, startText, progressSegment.getStartValueXPoint(), this.w);
                    d(canvas, progressSegment.getEndText(), progressSegment.getEndValueXPoint() - a(this.v, r3), this.w);
                }
            }
        }
    }

    public final void d(Canvas canvas, String str, float f, float f2) {
        f2b.c(this.i, "drawText x:" + f + "/y:" + f2 + "/textStr:" + str);
        String[] strArrSplit = str.split("\n");
        Paint.FontMetrics fontMetrics = this.v.getFontMetrics();
        float f3 = fontMetrics.descent - fontMetrics.ascent;
        int length = strArrSplit.length;
        int i = 0;
        while (i < length) {
            canvas.drawText(strArrSplit[i], f, f2, this.v);
            f2 += f3;
            i++;
            f3 = 0.0f;
        }
    }

    public final void e(Canvas canvas) {
        if (this.E < 0) {
            f2b.c(this.i, "Don't draw cursor");
            return;
        }
        if (this.m == CursorStyle.INCLUDE) {
            canvas.drawBitmap(f(jf8.a().getResources().getDrawable(R$drawable.health_cervical_vertebra_mobility_ic_cursor, null)), (Rect) null, AnimatorUtil.getAnimatedRectFByPhaseY(this.F, this.E - (r0.getWidth() / 2.0f), (this.r - this.p) - ((r0.getHeight() - this.p) / 2.0f), this.E + (r0.getWidth() / 2.0f), this.r + ((r0.getHeight() - this.p) / 2.0f)), this.z);
            return;
        }
        this.z.setStyle(Paint.Style.FILL);
        this.z.setAntiAlias(true);
        this.z.setStrokeWidth(0.0f);
        this.z.setColor(this.A);
        float f = this.C;
        float f2 = f / 2.0f;
        canvas.drawCircle(this.E, this.B + f2, f, this.z);
        int i = this.E;
        canvas.drawRect(new Rect((int) (i - f2), (int) this.B, (int) (i + f2), (int) this.r), this.z);
    }

    public Bitmap f(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final void g(AttributeSet attributeSet) {
        this.n = new Paint();
        this.v = new Paint();
        this.z = new Paint();
        this.p = UIUtil.dip(getContext(), 18.0f);
        this.q = UIUtil.dip(getContext(), 9.0f);
        this.s = UIUtil.dip(getContext(), 4.0f);
        this.t = UIUtil.dip(getContext(), 10.0f);
        this.u = ContextCompat.getColor(getContext(), R$color.health_cervical_vertebra_FF4D4D4D);
        this.x = UIUtil.dip(getContext(), 3.0f);
        this.y = true;
        this.A = ContextCompat.getColor(getContext(), R$color.health_cervical_vertebra_FFEC3E50);
        this.B = UIUtil.dip(getContext(), 1.33f);
        this.C = UIUtil.dip(getContext(), 2.5f);
        TypedArray typedArrayObtainStyledAttributes = attributeSet == null ? null : getContext().obtainStyledAttributes(attributeSet, R$styleable.health_cervical_vertebra_HealthProgressBarAttrs);
        if (typedArrayObtainStyledAttributes != null) {
            this.p = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_bgHeight, this.p);
            this.q = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_bgMarginTop, this.q);
            this.s = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_intervalPx, this.s);
            this.t = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_textSize, this.t);
            this.u = typedArrayObtainStyledAttributes.getColor(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_textColor, this.u);
            this.x = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_textMarginTop, this.x);
            this.y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_isDrawCursor, this.y);
            this.A = typedArrayObtainStyledAttributes.getColor(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_cursorColor, this.A);
            this.B = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_cursorMarginTop, this.B);
            this.C = typedArrayObtainStyledAttributes.getDimension(R$styleable.health_cervical_vertebra_HealthProgressBarAttrs_cursorRadius, this.C);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.r = this.q + this.p;
    }

    public float getPhaseY() {
        return this.F;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.o = getMeasuredWidth();
        f2b.c(this.i, "width:" + this.o + "/height:" + getMeasuredHeight());
        b(canvas);
    }

    public void setCurSorType(CurSorType curSorType) {
        this.l = curSorType;
    }

    public void setCursorColor(int i) {
        this.A = i;
    }

    public void setCursorStyle(CursorStyle cursorStyle) {
        this.m = cursorStyle;
    }

    public void setData(List<ProgressSegment> list) {
        this.j = list;
        requestLayout();
    }

    public void setDescribeType(DescribeTextType describeTextType) {
        this.k = describeTextType;
    }

    public void setDrawCursor(boolean z) {
        this.y = z;
    }

    public void setIntervalPx(int i) {
        this.s = i;
    }

    public void setPhaseY(float f) {
        this.F = Math.max(0.2f, f);
        invalidate();
    }

    public HealthProgressBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = HealthProgressBarView.class.getSimpleName();
        this.j = new ArrayList();
        this.k = DescribeTextType.INTERVAL;
        this.l = CurSorType.CENTER;
        this.m = CursorStyle.DEFAULT;
        this.y = true;
        this.E = -1;
        this.F = 1.0f;
        g(attributeSet);
    }

    public HealthProgressBarView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = HealthProgressBarView.class.getSimpleName();
        this.j = new ArrayList();
        this.k = DescribeTextType.INTERVAL;
        this.l = CurSorType.CENTER;
        this.m = CursorStyle.DEFAULT;
        this.y = true;
        this.E = -1;
        this.F = 1.0f;
        g(attributeSet);
    }
}
