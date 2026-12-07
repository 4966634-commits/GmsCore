package com.heytap.health.watchpair.watchconnect.pair.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.heytap.health.watchpair.R$color;
import com.heytap.health.watchpair.R$string;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.wgd;
import java.math.BigDecimal;

/* loaded from: classes2.dex */
public class HorizontalScaleView extends View {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public Shader I;
    public Shader L;
    public Paint M;
    public Context Q;
    public String R;
    public String W;
    public VelocityTracker d0;
    public float e0;
    public float f0;
    public boolean g0;
    public boolean h0;
    public int i;
    public wgd i0;
    public int j;
    public Handler j0;
    public final int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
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

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (HorizontalScaleView.this.i0 != null) {
                HorizontalScaleView.this.i0.a((int) (HorizontalScaleView.this.F * 10.0f));
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float f;
            if (HorizontalScaleView.this.e0 > 0.0f && HorizontalScaleView.this.g0) {
                HorizontalScaleView.this.e0 -= 50.0f;
                HorizontalScaleView.this.C += (HorizontalScaleView.this.e0 * HorizontalScaleView.this.e0) / HorizontalScaleView.this.f0;
                HorizontalScaleView.this.A += (HorizontalScaleView.this.e0 * HorizontalScaleView.this.e0) / HorizontalScaleView.this.f0;
                f = HorizontalScaleView.this.e0;
            } else if (HorizontalScaleView.this.e0 >= 0.0f || !HorizontalScaleView.this.g0) {
                f = 0.0f;
            } else {
                HorizontalScaleView.this.e0 += 50.0f;
                HorizontalScaleView.this.C -= (HorizontalScaleView.this.e0 * HorizontalScaleView.this.e0) / HorizontalScaleView.this.f0;
                HorizontalScaleView.this.A -= (HorizontalScaleView.this.e0 * HorizontalScaleView.this.e0) / HorizontalScaleView.this.f0;
                f = -HorizontalScaleView.this.e0;
            }
            HorizontalScaleView.this.o();
            HorizontalScaleView.this.p();
            HorizontalScaleView.this.postInvalidate();
            if (HorizontalScaleView.this.g0 && f > 0.0f) {
                HorizontalScaleView.this.post(this);
            } else {
                HorizontalScaleView.this.g0 = false;
                HorizontalScaleView.this.t();
            }
        }
    }

    public HorizontalScaleView(Context context) {
        super(context);
        this.k = 6;
        this.l = 40;
        this.R = "体重";
        this.W = "公斤";
        this.f0 = 1000000.0f;
        this.j0 = new a();
        this.Q = context;
        s();
    }

    public final void o() {
        float f = this.A - this.B;
        int i = this.s;
        float fIntValue = ((int) (f / i)) + (new BigDecimal((f % i) / (this.r + this.j)).setScale(0, 4).intValue() * 0.1f);
        float f2 = this.E;
        float f3 = f2 - fIntValue;
        int i2 = this.w;
        if (f3 > i2) {
            this.F = i2;
        } else {
            float f4 = f2 - fIntValue;
            int i3 = this.x;
            if (f4 < i3) {
                this.F = i3;
            } else {
                this.F = f2 - fIntValue;
            }
        }
        this.j0.sendEmptyMessage(0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.M.setShader(null);
        this.M.setColor(Color.parseColor("#FF2AD181"));
        this.M.setTextSize(bc6.c(this.Q, 24.0f));
        String str = String.valueOf((int) (this.F * 10.0f)) + this.Q.getResources().getString(R$string.oobe_unit_kg);
        Rect rect = new Rect();
        this.M.getTextBounds(str, 0, str.length(), rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        canvas.drawText(str, (this.u / 2) - (iWidth / 2), iHeight, this.M);
        Path path = new Path();
        path.moveTo((this.u / 2) - bc6.a(this.Q, 4.0f), bc6.a(this.Q, 16.0f) + iHeight);
        path.lineTo(this.u / 2, bc6.a(this.Q, 26.0f) + iHeight);
        path.lineTo((this.u / 2) + bc6.a(this.Q, 4.0f), bc6.a(this.Q, 16.0f) + iHeight);
        path.close();
        canvas.drawPath(path, this.M);
        float fA = iHeight + bc6.a(this.Q, 34.0f);
        int i = this.x;
        while (i <= this.w) {
            this.M.setStrokeWidth(this.i);
            Shader shader = this.I;
            if (shader != null) {
                this.M.setShader(shader);
            } else {
                this.M.setColor(this.G);
            }
            float f = this.C;
            int i2 = this.x;
            int i3 = this.s;
            Canvas canvas2 = canvas;
            canvas2.drawLine(f + ((i - i2) * i3), fA, f + ((i - i2) * i3), fA + this.o, this.M);
            Rect rect2 = new Rect();
            String strValueOf = String.valueOf(i * 10);
            Shader shader2 = this.L;
            if (shader2 != null) {
                this.M.setShader(shader2);
            } else {
                this.M.setColor(this.H);
            }
            this.M.setTextSize(bc6.c(this.Q, 12.0f));
            this.M.getTextBounds(strValueOf, 0, strValueOf.length(), rect2);
            int iWidth2 = rect2.width();
            rect2.height();
            canvas2.drawText(strValueOf, ((this.C + ((i - this.x) * this.s)) - (iWidth2 / 2)) - (this.i / 2), this.o + fA + bc6.a(this.Q, 16.0f), this.M);
            if (i != this.w) {
                Shader shader3 = this.I;
                if (shader3 != null) {
                    this.M.setShader(shader3);
                } else {
                    this.M.setColor(this.G);
                }
                this.M.setStrokeWidth(this.j);
                float f2 = this.C;
                int i4 = this.x;
                int i5 = this.s;
                canvas2.drawLine(((i - i4) * i5) + f2 + (i5 / 2), fA, f2 + ((i - i4) * i5) + (i5 / 2), fA + this.p, this.M);
                for (int i6 = 1; i6 < 10; i6++) {
                    if (i6 != 5) {
                        float f3 = this.C;
                        int i7 = this.x;
                        int i8 = this.s;
                        int i9 = this.j;
                        int i10 = this.r;
                        canvas2.drawLine(((i - i7) * i8) + f3 + ((i9 + i10) * i6), fA, f3 + ((i - i7) * i8) + ((i9 + i10) * i6), fA + this.q, this.M);
                    }
                }
            }
            i++;
            canvas = canvas2;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h0) {
            return;
        }
        this.u = getMeasuredWidth();
        this.t = getMeasuredHeight();
        int iA = bc6.a(this.Q, 60.0f);
        this.v = iA;
        this.o = iA;
        this.p = bc6.a(this.Q, 46.7f);
        this.q = bc6.a(this.Q, 36.7f);
        int iA2 = bc6.a(this.Q, 6.7f);
        this.r = iA2;
        int i3 = (iA2 * 10) + this.i + (this.j * 9);
        this.s = i3;
        this.m = i3;
        this.n = i3 / 2;
        int i4 = this.u;
        int i5 = this.w;
        float f = this.E;
        this.y = (i4 / 2) - ((i5 - ((int) f)) * i3);
        int i6 = this.x;
        this.z = (i4 / 2) + ((((int) f) - i6) * i3);
        float f2 = i4 / 2;
        this.A = f2;
        this.B = f2;
        this.C = f2 - ((f - i6) * i3);
        this.h0 = true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == 0 || i2 == 0) {
            return;
        }
        int iR = r(this.G);
        float f = i2 / 2;
        float f2 = i;
        int i5 = this.G;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.I = new LinearGradient(0.0f, f, f2, f, new int[]{iR, i5, i5, iR}, new float[]{0.0f, 0.1f, 0.9f, 1.0f}, tileMode);
        int iR2 = r(this.H);
        int i6 = this.H;
        this.L = new LinearGradient(0.0f, f, f2, f, new int[]{iR2, i6, i6, iR2}, new float[]{0.0f, 0.1f, 0.9f, 1.0f}, tileMode);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.D = x;
            this.g0 = false;
            VelocityTracker velocityTracker = this.d0;
            if (velocityTracker == null) {
                this.d0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (action == 1) {
            p();
            this.d0.computeCurrentVelocity(1000);
            this.e0 = this.d0.getXVelocity();
            if (Math.abs(this.e0) > ViewConfiguration.get(this.Q).getScaledMinimumFlingVelocity()) {
                this.g0 = true;
                q();
            } else {
                t();
                this.d0.recycle();
                this.d0 = null;
            }
        } else if (action == 2) {
            this.d0.addMovement(motionEvent);
            float f = (int) (this.D - x);
            this.C -= f;
            this.A -= f;
            o();
            invalidate();
            this.D = x;
        } else if (action == 3) {
            this.d0.recycle();
            this.d0 = null;
        }
        return true;
    }

    public final void p() {
        float f = this.A;
        int i = this.y;
        if (f < i) {
            this.A = i;
            this.C = (this.u / 2) - ((this.w - this.x) * this.s);
            postInvalidate();
        } else {
            int i2 = this.z;
            if (f > i2) {
                this.A = i2;
                this.C = this.u / 2;
                postInvalidate();
            }
        }
    }

    public final void q() {
        new Thread(new b()).start();
    }

    public final int r(int i) {
        return Color.argb(0, Color.red(i), Color.green(i), Color.blue(i));
    }

    public final void s() {
        Paint paint = new Paint();
        this.M = paint;
        paint.setAntiAlias(true);
        this.M.setDither(true);
        u(30, 200);
        this.G = getResources().getColor(R$color.horizontal_scale_line_color);
        this.H = getResources().getColor(R$color.horizontal_scale_num_color);
        int iA = bc6.a(getContext(), 0.7f);
        this.j = iA;
        this.i = iA;
    }

    public void setDescri(String str) {
        this.R = str;
    }

    public void setOnValueChangeListener(wgd wgdVar) {
        this.i0 = wgdVar;
    }

    public void setUnit(String str) {
        this.W = str;
    }

    public final void t() {
        float fIntValue = ((this.A - this.B) % this.s) - (new BigDecimal(r0 / (this.r + this.j)).setScale(0, 4).intValue() * (this.r + this.j));
        if (fIntValue == 0.0f) {
            return;
        }
        this.A -= fIntValue;
        this.C -= fIntValue;
        o();
        postInvalidate();
    }

    public void u(int i, int i2) {
        this.x = i / 10;
        this.w = i2 / 10;
        this.E = 6.0f;
        this.F = 6.0f;
    }

    public HorizontalScaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = 6;
        this.l = 40;
        this.R = "体重";
        this.W = "公斤";
        this.f0 = 1000000.0f;
        this.j0 = new a();
        this.Q = context;
        s();
    }

    public HorizontalScaleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = 6;
        this.l = 40;
        this.R = "体重";
        this.W = "公斤";
        this.f0 = 1000000.0f;
        this.j0 = new a();
        this.Q = context;
        s();
    }
}
