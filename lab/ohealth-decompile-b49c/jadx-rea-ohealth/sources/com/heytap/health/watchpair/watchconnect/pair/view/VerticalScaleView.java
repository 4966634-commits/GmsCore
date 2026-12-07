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
public class VerticalScaleView extends View {
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public int F;
    public int G;
    public Shader H;
    public Shader I;
    public Paint L;
    public Context M;
    public String Q;
    public VelocityTracker R;
    public float W;
    public float d0;
    public boolean e0;
    public boolean f0;
    public wgd g0;
    public Handler h0;
    public int i;
    public int j;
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
    public float z;

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (VerticalScaleView.this.g0 != null) {
                VerticalScaleView.this.g0.a((int) (VerticalScaleView.this.E * 10.0f));
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float f;
            if (VerticalScaleView.this.W > 0.0f && VerticalScaleView.this.e0) {
                VerticalScaleView.this.W -= 50.0f;
                VerticalScaleView.this.B += (VerticalScaleView.this.W * VerticalScaleView.this.W) / VerticalScaleView.this.d0;
                VerticalScaleView.this.z += (VerticalScaleView.this.W * VerticalScaleView.this.W) / VerticalScaleView.this.d0;
                f = VerticalScaleView.this.W;
            } else if (VerticalScaleView.this.W >= 0.0f || !VerticalScaleView.this.e0) {
                f = 0.0f;
            } else {
                VerticalScaleView.this.W += 50.0f;
                VerticalScaleView.this.B -= (VerticalScaleView.this.W * VerticalScaleView.this.W) / VerticalScaleView.this.d0;
                VerticalScaleView.this.z -= (VerticalScaleView.this.W * VerticalScaleView.this.W) / VerticalScaleView.this.d0;
                f = -VerticalScaleView.this.W;
            }
            VerticalScaleView.this.o();
            VerticalScaleView.this.p();
            VerticalScaleView.this.postInvalidate();
            if (VerticalScaleView.this.e0 && f > 0.0f) {
                VerticalScaleView.this.post(this);
            } else {
                VerticalScaleView.this.e0 = false;
                VerticalScaleView.this.t();
            }
        }
    }

    public VerticalScaleView(Context context) {
        super(context);
        this.k = 6;
        this.l = 20;
        this.Q = "厘米";
        this.d0 = 1000000.0f;
        this.h0 = new a();
        this.M = context;
        s();
    }

    public final void o() {
        float f = this.A - this.z;
        int i = this.r;
        float fIntValue = ((int) (f / i)) + (new BigDecimal((f % i) / (this.q + this.j)).setScale(0, 4).intValue() * 0.1f);
        float f2 = this.D;
        float f3 = f2 + fIntValue;
        int i2 = this.v;
        if (f3 > i2) {
            this.E = i2;
        } else {
            float f4 = f2 + fIntValue;
            int i3 = this.w;
            if (f4 < i3) {
                this.E = i3;
            } else {
                this.E = f2 + fIntValue;
            }
        }
        this.h0.sendEmptyMessage(0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.L.setShader(null);
        this.L.setColor(Color.parseColor("#FF2AD181"));
        this.L.setTextSize(bc6.c(this.M, 24.0f));
        String str = String.valueOf((int) (this.E * 10.0f)) + this.M.getResources().getString(R$string.oobe_unit_cm);
        Rect rect = new Rect();
        this.L.getTextBounds(str, 0, str.length(), rect);
        int iWidth = rect.width();
        canvas.drawText(str, 0.0f, (this.s / 2) + (rect.height() / 3), this.L);
        Path path = new Path();
        path.moveTo(bc6.a(this.M, 20.0f) + iWidth, (this.s / 2) - bc6.a(this.M, 4.0f));
        path.lineTo(bc6.a(this.M, 20.0f) + iWidth + bc6.a(this.M, 10.0f), this.s / 2);
        path.lineTo(bc6.a(this.M, 20.0f) + iWidth, (this.s / 2) + bc6.a(this.M, 4.0f));
        path.close();
        canvas.drawPath(path, this.L);
        float fA = iWidth + bc6.a(this.M, 20.0f) + bc6.a(this.M, 10.0f) + bc6.a(this.M, 7.7f);
        int i = this.w;
        while (i <= this.v) {
            this.L.setStrokeWidth(this.i);
            Shader shader = this.H;
            if (shader != null) {
                this.L.setShader(shader);
            } else {
                this.L.setColor(this.F);
            }
            float f = this.B;
            int i2 = this.w;
            int i3 = this.r;
            Canvas canvas2 = canvas;
            canvas2.drawLine(fA, f + ((i - i2) * i3), fA + this.n, f + ((i - i2) * i3), this.L);
            Rect rect2 = new Rect();
            String strValueOf = String.valueOf(i * 10);
            Shader shader2 = this.I;
            if (shader2 != null) {
                this.L.setShader(shader2);
            } else {
                this.L.setColor(this.G);
            }
            this.L.setTextSize(bc6.c(this.M, 12.0f));
            this.L.getTextBounds(strValueOf, 0, strValueOf.length(), rect2);
            rect2.width();
            rect2.height();
            canvas2.drawText(strValueOf, this.n + fA + bc6.a(this.M, 8.0f), this.B + ((i - this.w) * this.r) + (this.q / 2), this.L);
            if (i != this.v) {
                Shader shader3 = this.H;
                if (shader3 != null) {
                    this.L.setShader(shader3);
                } else {
                    this.L.setColor(this.F);
                }
                this.L.setStrokeWidth(this.j);
                float f2 = this.B;
                int i4 = this.w;
                int i5 = this.r;
                canvas2.drawLine(fA, ((i - i4) * i5) + f2 + (i5 / 2), fA + this.o, f2 + ((i - i4) * i5) + (i5 / 2), this.L);
                for (int i6 = 1; i6 < 10; i6++) {
                    if (i6 != 5) {
                        float f3 = this.B;
                        int i7 = this.w;
                        int i8 = this.r;
                        int i9 = this.j;
                        int i10 = this.q;
                        canvas2.drawLine(fA, ((i - i7) * i8) + f3 + ((i9 + i10) * i6), this.p + fA, f3 + ((i - i7) * i8) + ((i9 + i10) * i6), this.L);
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
        if (this.f0) {
            return;
        }
        this.t = getMeasuredWidth();
        this.s = getMeasuredHeight();
        int iA = bc6.a(this.M, 60.0f);
        this.u = iA;
        this.n = iA;
        this.o = bc6.a(this.M, 46.7f);
        this.p = bc6.a(this.M, 36.7f);
        int iA2 = bc6.a(this.M, 6.7f);
        this.q = iA2;
        int i3 = (iA2 * 10) + this.i + (this.j * 9);
        this.r = i3;
        this.m = i3 / 2;
        int i4 = this.s;
        int i5 = this.v;
        float f = this.D;
        this.x = (i4 / 2) - ((i5 - ((int) f)) * i3);
        int i6 = this.w;
        this.y = (i4 / 2) + ((((int) f) - i6) * i3);
        float f2 = i4 / 2;
        this.z = f2;
        this.A = f2;
        this.B = f2 - ((f - i6) * i3);
        this.f0 = true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == 0 || i2 == 0) {
            return;
        }
        int iR = r(this.F);
        float f = i / 2;
        float f2 = i2;
        int i5 = this.F;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.H = new LinearGradient(f, 0.0f, f, f2, new int[]{iR, i5, i5, iR}, new float[]{0.0f, 0.1f, 0.9f, 1.0f}, tileMode);
        int iR2 = r(this.G);
        int i6 = this.G;
        this.I = new LinearGradient(f, 0.0f, f, f2, new int[]{iR2, i6, i6, iR2}, new float[]{0.0f, 0.1f, 0.9f, 1.0f}, tileMode);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.C = y;
            this.e0 = false;
            VelocityTracker velocityTracker = this.R;
            if (velocityTracker == null) {
                this.R = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (action == 1) {
            p();
            this.R.computeCurrentVelocity(1000);
            this.W = this.R.getYVelocity();
            if (Math.abs(this.W) > ViewConfiguration.get(this.M).getScaledMinimumFlingVelocity()) {
                this.e0 = true;
                q();
            } else {
                t();
                this.R.recycle();
                this.R = null;
            }
        } else if (action == 2) {
            this.R.addMovement(motionEvent);
            float f = (int) (this.C - y);
            this.B -= f;
            this.z -= f;
            o();
            invalidate();
            this.C = y;
        } else if (action == 3) {
            this.R.recycle();
            this.R = null;
        }
        return true;
    }

    public final void p() {
        float f = this.z;
        int i = this.x;
        if (f < i) {
            float f2 = i;
            this.z = f2;
            this.B = f2 - ((this.D - this.w) * this.r);
            this.E = this.v;
            postInvalidate();
            return;
        }
        int i2 = this.y;
        if (f > i2) {
            this.z = i2;
            this.B = this.s / 2;
            this.E = this.w;
            postInvalidate();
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
        this.L = paint;
        paint.setAntiAlias(true);
        this.L.setDither(true);
        u(60, 240);
        this.F = getResources().getColor(R$color.vertical_scale_line_color);
        this.G = getResources().getColor(R$color.vertical_scale_num_color);
        int iA = bc6.a(getContext(), 0.7f);
        this.i = iA;
        this.j = iA;
    }

    public void setOnValueChangeListener(wgd wgdVar) {
        this.g0 = wgdVar;
    }

    public void setUnit(String str) {
        this.Q = str;
    }

    public final void t() {
        float fIntValue = (new BigDecimal(r0 / (this.q + this.j)).setScale(0, 4).intValue() * (this.q + this.j)) - ((this.A - this.z) % this.r);
        if (fIntValue == 0.0f) {
            return;
        }
        this.z -= fIntValue;
        this.B -= fIntValue;
        o();
        postInvalidate();
    }

    public void u(int i, int i2) {
        this.w = i / 10;
        this.v = i2 / 10;
        this.D = 17.0f;
        this.E = 17.0f;
    }

    public VerticalScaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = 6;
        this.l = 20;
        this.Q = "厘米";
        this.d0 = 1000000.0f;
        this.h0 = new a();
        this.M = context;
        s();
    }

    public VerticalScaleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = 6;
        this.l = 20;
        this.Q = "厘米";
        this.d0 = 1000000.0f;
        this.h0 = new a();
        this.M = context;
        s();
    }
}
