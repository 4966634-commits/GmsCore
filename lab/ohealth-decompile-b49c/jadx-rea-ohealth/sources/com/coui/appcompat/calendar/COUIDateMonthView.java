package com.coui.appcompat.calendar;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.jib;
import com.oplus.aiunit.vision.me2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.calendar.R$dimen;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* loaded from: classes9.dex */
public class COUIDateMonthView extends View implements View.OnFocusChangeListener {
    public static final PathInterpolator C0 = new yd2();
    public static final PathInterpolator D0 = new fc2();
    public final int A;
    public boolean A0;
    public final int B;
    public Paint B0;
    public String C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int L;
    public float M;
    public float Q;
    public float R;
    public int W;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public final TextPaint i;
    public int i0;
    public final TextPaint j;
    public int j0;
    public final TextPaint k;
    public int k0;
    public final Paint l;
    public int l0;
    public final Paint m;
    public int m0;
    public final Paint n;
    public int n0;
    public final Paint o;
    public int o0;
    public final String[] p;
    public d p0;
    public final Calendar q;
    public ColorStateList q0;
    public final Locale r;

    /* renamed from: r0, reason: collision with root package name */
    public int f78r0;
    public final c s;
    public int s0;
    public final NumberFormat t;
    public boolean t0;
    public final int u;
    public Context u0;
    public final int v;
    public int v0;
    public final int w;
    public boolean w0;
    public final int x;
    public boolean x0;
    public final int y;
    public ValueAnimator y0;
    public final int z;
    public ValueAnimator z0;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            COUIDateMonthView.this.l.setAlpha((int) (255.0f * animatedFraction));
            COUIDateMonthView cOUIDateMonthView = COUIDateMonthView.this;
            cOUIDateMonthView.R = (cOUIDateMonthView.M * 0.8f) + (0.2f * animatedFraction * COUIDateMonthView.this.M);
            COUIDateMonthView.this.invalidate();
            if (animatedFraction == 1.0f) {
                COUIDateMonthView.this.x0 = false;
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIDateMonthView.this.m.setAlpha((int) ((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f));
        }
    }

    public class c extends ExploreByTouchHelper {
        public final Rect i;
        public final Calendar j;

        public c(View view) {
            super(view);
            this.i = new Rect();
            this.j = Calendar.getInstance();
        }

        public final CharSequence a(int i) {
            if (!COUIDateMonthView.this.F(i)) {
                return "";
            }
            this.j.set(COUIDateMonthView.this.E, COUIDateMonthView.this.D, i);
            return DateFormat.format(c() ? "MMMM dd 日 EE" : "EE dd MMMM", this.j.getTimeInMillis());
        }

        public final CharSequence b(int i) {
            if (COUIDateMonthView.this.F(i)) {
                return COUIDateMonthView.this.t.format(i);
            }
            return null;
        }

        public final boolean c() {
            String country = COUIDateMonthView.this.u0.getResources().getConfiguration().locale.getCountry();
            if (country != null) {
                return country.equalsIgnoreCase("CN") || country.equalsIgnoreCase("TW") || country.equalsIgnoreCase("HK");
            }
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            int iZ = COUIDateMonthView.this.z((int) (f + 0.5f), (int) (f2 + 0.5f));
            if (iZ != Integer.MIN_VALUE) {
                return iZ;
            }
            return Integer.MIN_VALUE;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            for (int i = 1; i <= COUIDateMonthView.this.l0; i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 16) {
                return false;
            }
            return COUIDateMonthView.this.J(i);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(a(i));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (!COUIDateMonthView.this.y(i, this.i)) {
                this.i.setEmpty();
                accessibilityNodeInfoCompat.setContentDescription("");
                accessibilityNodeInfoCompat.setBoundsInParent(this.i);
                accessibilityNodeInfoCompat.setVisibleToUser(false);
                return;
            }
            accessibilityNodeInfoCompat.setText(b(i));
            accessibilityNodeInfoCompat.setContentDescription(a(i));
            accessibilityNodeInfoCompat.setBoundsInParent(this.i);
            boolean zC = COUIDateMonthView.this.C(i);
            if (zC) {
                accessibilityNodeInfoCompat.addAction(16);
            }
            accessibilityNodeInfoCompat.setEnabled(zC);
            if (i == COUIDateMonthView.this.f0) {
                accessibilityNodeInfoCompat.setChecked(true);
            }
        }
    }

    public interface d {
        void a(COUIDateMonthView cOUIDateMonthView, Calendar calendar);
    }

    public COUIDateMonthView(Context context) {
        this(context, null);
    }

    public static int A(int i, int i2) {
        switch (i) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
                return 31;
            case 1:
                return i2 % 4 == 0 ? 29 : 28;
            case 3:
            case 5:
            case 8:
            case 10:
                return 30;
            default:
                throw new IllegalArgumentException("Invalid Month");
        }
    }

    public static boolean G(int i) {
        return i >= 1 && i <= 7;
    }

    public static boolean H(int i) {
        return i >= 0 && i <= 11;
    }

    @SuppressLint({"WrongConstant"})
    public final void B(Resources resources) throws Resources.NotFoundException {
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.calendar_picker_month_text_size);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.calendar_picker_day_of_week_text_size);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R$dimen.calendar_picker_day_text_size);
        int iF = (int) ua2.f(dimensionPixelSize, getContext().getResources().getConfiguration().fontScale);
        int iF2 = (int) ua2.f(dimensionPixelSize2, getContext().getResources().getConfiguration().fontScale);
        int iF3 = (int) ua2.f(dimensionPixelSize3, getContext().getResources().getConfiguration().fontScale);
        this.i.setAntiAlias(true);
        this.i.setTextSize(iF);
        TextPaint textPaint = this.i;
        Typeface typeface = Typeface.DEFAULT;
        textPaint.setTypeface(Typeface.create(typeface, 1));
        TextPaint textPaint2 = this.i;
        Paint.Align align = Paint.Align.CENTER;
        textPaint2.setTextAlign(align);
        TextPaint textPaint3 = this.i;
        Paint.Style style = Paint.Style.FILL;
        textPaint3.setStyle(style);
        this.j.setAntiAlias(true);
        this.j.setTextSize(iF2);
        this.j.setTypeface(Typeface.create(typeface, 1));
        this.j.setTextAlign(align);
        this.j.setStyle(style);
        this.l.setAntiAlias(true);
        this.l.setStyle(style);
        this.m.setAntiAlias(true);
        this.m.setStyle(style);
        this.n.setAntiAlias(true);
        this.n.setStyle(style);
        this.o.setAntiAlias(true);
        this.o.setStyle(style);
        this.k.setAntiAlias(true);
        this.k.setTextSize(iF3);
        this.k.setTypeface(Typeface.create(typeface, 1));
        this.k.setTextAlign(align);
        this.k.setStyle(style);
        Paint paint = new Paint();
        this.B0 = paint;
        paint.setAntiAlias(true);
        this.B0.setStyle(Paint.Style.STROKE);
        this.B0.setStrokeWidth(this.Q);
        q();
    }

    public final boolean C(int i) {
        return i >= this.n0 && i <= this.o0;
    }

    public final boolean D(int i) {
        return ((w() + i) - 1) % 7 == 0;
    }

    public final boolean E(int i) {
        return (w() + i) % 7 == 0;
    }

    public final boolean F(int i) {
        return i >= 1 && i <= this.l0;
    }

    public final boolean I(boolean z) {
        int i;
        int i2;
        t();
        if (z) {
            if (E(this.f78r0) || (i2 = this.f78r0) >= this.l0) {
                return false;
            }
            this.f78r0 = i2 + 1;
            return true;
        }
        if (D(this.f78r0) || (i = this.f78r0) <= 1) {
            return false;
        }
        this.f78r0 = i - 1;
        return true;
    }

    public final boolean J(int i) {
        if (i == this.f0) {
            return false;
        }
        this.x0 = true;
        if (this.p0 != null) {
            Calendar calendar = Calendar.getInstance();
            if (i <= 0) {
                int i2 = this.D;
                if (i2 > 0) {
                    int i3 = this.E;
                    calendar.set(i3, i2 - 1, A(i2 - 1, i3) + i);
                } else {
                    int i4 = this.E;
                    calendar.set(i4 - 1, 11, A(i2, i4 - 1) + i);
                }
            } else if (i > A(this.D, this.E)) {
                int i5 = this.D;
                if (i5 < 11) {
                    int i6 = this.E;
                    calendar.set(i6, i5 + 1, i - A(i5, i6));
                } else {
                    int i7 = this.E;
                    calendar.set(i7 + 1, 0, i - A(i5, i7));
                }
            } else {
                calendar.set(this.E, this.D, i);
            }
            if (calendar.get(1) < 1900 || calendar.get(1) > 2100) {
                return false;
            }
            this.p0.a(this, calendar);
        }
        this.s.sendEventForVirtualView(i, 1);
        return true;
    }

    public final boolean K(int i, Calendar calendar) {
        return this.E == calendar.get(1) && this.D == calendar.get(2) && i == calendar.get(5);
    }

    public void L(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.f0 = i;
        if (H(i2)) {
            this.D = i2;
        }
        this.E = i3;
        this.w0 = z;
        this.q.set(2, this.D);
        this.q.set(1, this.E);
        this.q.set(5, 1);
        this.m0 = this.q.get(7);
        if (G(i4)) {
            this.k0 = i4;
        } else {
            this.k0 = this.q.getFirstDayOfWeek();
        }
        Calendar calendar = Calendar.getInstance();
        this.j0 = Integer.MIN_VALUE;
        this.l0 = A(this.D, this.E);
        int i7 = 0;
        while (true) {
            int i8 = this.l0;
            if (i7 >= i8) {
                int iA = me2.a(i5, 1, i8);
                this.n0 = iA;
                this.o0 = me2.a(i6, iA, this.l0);
                P();
                O();
                this.s.invalidateRoot();
                invalidate();
                return;
            }
            i7++;
            if (K(i7, calendar)) {
                this.j0 = i7;
            }
        }
    }

    public void M(int i, int i2) {
        int i3 = this.f0;
        if (i3 == Integer.MIN_VALUE || i3 == i) {
            return;
        }
        this.h0 = i;
        this.i0 = i2;
    }

    public void N(int i, int i2, int i3) {
        this.f0 = i;
        this.g0 = i2;
        this.w0 = this.E == i3;
        this.s.invalidateRoot();
        this.y0.start();
        this.z0.start();
    }

    public final void O() {
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < 8; i++) {
            arrayList.add(DateUtils.getDayOfWeekString(i, 50));
        }
        for (int i2 = 0; i2 < 7; i2++) {
            this.p[i2] = (String) arrayList.get(((this.k0 + i2) - 1) % 7);
        }
    }

    public final void P() {
        this.C = new SimpleDateFormat(DateFormat.getBestDateTimePattern(this.r, "MMMMy"), this.r).format(this.q.getTime());
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.s.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    public int getCellWidth() {
        return this.L;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        int i = this.f78r0;
        if (i > 0) {
            y(i, rect);
        } else {
            super.getFocusedRect(rect);
        }
    }

    public int getMonthHeight() {
        return this.F;
    }

    public int getMonthWidth() {
        return this.G;
    }

    public String getMonthYearLabel() {
        return this.C;
    }

    public long getTimeMillis() {
        return this.q.getTimeInMillis();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.translate(getPaddingLeft(), getPaddingTop());
        s(canvas);
        r(canvas);
        canvas.translate(-r0, -r1);
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z || this.t0) {
            return;
        }
        this.s0 = this.f78r0;
        this.f78r0 = Integer.MIN_VALUE;
        invalidate();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            int iW = w();
            if (i == 17) {
                this.f78r0 = Math.min(this.l0, ((v(rect) + 1) * 7) - iW);
            } else if (i == 33) {
                int iU = u(rect);
                int i2 = this.l0;
                int i3 = (iU - iW) + (((iW + i2) / 7) * 7);
                int i4 = i3 + 1;
                if (i4 > i2) {
                    i4 = i3 - 6;
                }
                this.f78r0 = i4;
            } else if (i == 66) {
                int iV = v(rect);
                this.f78r0 = iV != 0 ? 1 + ((iV * 7) - iW) : 1;
            } else if (i == 130) {
                int iU2 = u(rect) - iW;
                int i5 = iU2 + 1;
                if (i5 < 1) {
                    i5 = iU2 + 8;
                }
                this.f78r0 = i5;
            }
            t();
            invalidate();
        }
        super.onFocusChanged(z, i, rect);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        boolean zI = false;
        if (keyCode == 61) {
            int i2 = keyEvent.hasNoModifiers() ? 2 : keyEvent.hasModifiers(1) ? 1 : 0;
            if (i2 != 0) {
                ViewParent parent = getParent();
                View viewFocusSearch = this;
                do {
                    viewFocusSearch = viewFocusSearch.focusSearch(i2);
                    if (viewFocusSearch == null || viewFocusSearch == this) {
                        break;
                    }
                } while (viewFocusSearch.getParent() == parent);
                if (viewFocusSearch != null) {
                    viewFocusSearch.requestFocus();
                    return true;
                }
            }
        } else if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                    if (keyEvent.hasNoModifiers()) {
                        t();
                        int i3 = this.f78r0;
                        if (i3 > 7) {
                            this.f78r0 = i3 - 7;
                            zI = true;
                            break;
                        }
                    }
                    break;
                case 20:
                    if (keyEvent.hasNoModifiers()) {
                        t();
                        int i4 = this.f78r0;
                        if (i4 <= this.l0 - 7) {
                            this.f78r0 = i4 + 7;
                            zI = true;
                            break;
                        }
                    }
                    break;
                case 21:
                    if (keyEvent.hasNoModifiers()) {
                        zI = I(me2.d(this));
                        break;
                    }
                    break;
                case 22:
                    if (keyEvent.hasNoModifiers()) {
                        zI = I(!me2.d(this));
                        break;
                    }
                    break;
                case 23:
                    int i5 = this.f78r0;
                    if (i5 != Integer.MIN_VALUE) {
                        J(i5);
                        break;
                    }
                    break;
            }
            return true;
        }
        if (!zI) {
            return super.onKeyDown(i, keyEvent);
        }
        invalidate();
        return true;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = getPaddingRight();
            int i7 = (i5 - paddingRight) - paddingLeft;
            int paddingBottom = (i6 - getPaddingBottom()) - paddingTop;
            if (i7 == this.W || paddingBottom == this.d0 || i7 < 0 || paddingBottom < 0) {
                return;
            }
            this.W = i7;
            this.d0 = paddingBottom;
            float measuredHeight = paddingBottom / ((getMeasuredHeight() - paddingTop) - r0);
            this.F = 0;
            this.G = (int) this.i.measureText(this.C);
            this.H = (int) (this.v * measuredHeight);
            this.I = (int) (this.w * measuredHeight);
            this.s.invalidateRoot();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int paddingTop = (this.w * 6) + this.v + this.u + getPaddingTop() + getPaddingBottom();
        int iResolveSize = View.resolveSize((this.x * 7) + getPaddingStart() + getPaddingEnd(), i);
        int iResolveSize2 = View.resolveSize(paddingTop, i2);
        this.L = ((iResolveSize - getPaddingRight()) - getPaddingLeft()) / 7;
        setMeasuredDimension(iResolveSize, iResolveSize2);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) (motionEvent.getX() + 0.5f);
        int y = (int) (motionEvent.getY() + 0.5f);
        int action = motionEvent.getAction();
        if (action == 0) {
            int iZ = z(x, y);
            this.t0 = true;
            if (this.f78r0 != iZ) {
                this.f78r0 = iZ;
                this.s0 = iZ;
                invalidate();
            }
            if (action == 0 && iZ == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action == 1) {
                int iZ2 = z(x, y);
                if (iZ2 != Integer.MIN_VALUE) {
                    J(iZ2);
                }
            } else if (action != 2) {
                if (action == 3) {
                }
            }
            this.f78r0 = Integer.MIN_VALUE;
            this.t0 = false;
            invalidate();
        }
        return true;
    }

    @SuppressLint({"WrongConstant"})
    public final ColorStateList p(Paint paint, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.u0.obtainStyledAttributes(null, R.styleable.TextAppearance, 0, i);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.TextAppearance_android_fontFamily);
        if (string != null) {
            paint.setTypeface(Typeface.create(string, 0));
        }
        paint.setTextSize((int) ua2.f(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, (int) paint.getTextSize()), getContext().getResources().getConfiguration().fontScale));
        ColorStateList colorStateListA = jib.a(getContext(), typedArrayObtainStyledAttributes, R.styleable.TextAppearance_android_textColor);
        if (colorStateListA != null) {
            paint.setColor(colorStateListA.getColorForState(View.ENABLED_STATE_SET, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return colorStateListA;
    }

    public final void q() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.y0 = valueAnimator;
        valueAnimator.setFloatValues(0.0f, 1.0f);
        this.y0.setDuration(280L);
        this.y0.setInterpolator(C0);
        this.y0.addUpdateListener(new a());
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.z0 = valueAnimator2;
        valueAnimator2.setFloatValues(0.0f, 1.0f);
        this.z0.setDuration(150L);
        this.z0.setInterpolator(D0);
        this.z0.addUpdateListener(new b());
    }

    public final void r(Canvas canvas) {
        float f;
        int i;
        int colorForState;
        TextPaint textPaint = this.k;
        int i2 = this.F + this.H;
        int iW = w();
        int i3 = 1;
        boolean z = A(this.D, this.E) + iW > 35;
        this.A0 = z;
        int i4 = this.I + (z ? 0 : this.y);
        int i5 = this.L;
        float f2 = 2.0f;
        float fAscent = (textPaint.ascent() + textPaint.descent()) / 2.0f;
        int i6 = i2 + (i4 / 2);
        if (iW >= 1) {
            int i7 = 1;
            while (i7 <= iW) {
                int i8 = (i5 / 2) + ((i7 - 1) * i5);
                if (me2.d(this)) {
                    i8 = (this.L * 7) - i8;
                }
                textPaint.setFakeBoldText(false);
                textPaint.setColor(this.z);
                float f3 = fAscent;
                canvas.drawText(this.t.format(((this.D == 0 ? A(11, this.E - i3) : A(r14 - 1, this.E)) - iW) + i7), i8, i6 - f3, textPaint);
                i7++;
                fAscent = f3;
                i3 = 1;
            }
        }
        float f4 = fAscent;
        int iA = (((this.A0 ? 6 : 5) * 7) - A(this.D, this.E)) - iW;
        int i9 = (i4 * 4) + i6;
        boolean z2 = this.A0;
        int i10 = i9 + (z2 ? i4 : 0);
        int iX = x(z2);
        int i11 = 1;
        while (i11 <= iA) {
            int i12 = (i5 / 2) + (i5 * iX);
            if (me2.d(this)) {
                i12 = (this.L * 7) - i12;
            }
            textPaint.setColor(this.z);
            int i13 = iA;
            canvas.drawText(this.t.format(i11), i12, i10 - f4, textPaint);
            iX++;
            if (iX == 7) {
                i10 += i4;
                iX = 0;
            }
            i11++;
            iA = i13;
        }
        int i14 = 1;
        while (i14 <= this.l0) {
            int i15 = (i5 * iW) + (i5 / 2);
            if (me2.d(this)) {
                i15 = (this.L * 7) - i15;
            }
            boolean zC = C(i14);
            int i16 = zC ? 8 : 0;
            boolean z3 = this.f0 == i14 && this.w0;
            boolean z4 = this.h0 == i14 && this.g0 == this.i0 && this.x0;
            boolean z5 = this.f78r0 == i14;
            if (z3) {
                i16 |= 32;
                f = f2;
                canvas.drawCircle(i15, i6, this.R / f, z5 ? this.o : this.l);
            } else {
                f = f2;
                if (z5) {
                    i16 |= 16;
                    if (zC) {
                        canvas.drawCircle(i15, i6, this.M / f, this.n);
                    }
                } else if (z4 && zC) {
                    canvas.drawCircle(i15, i6, this.M / f, this.m);
                }
            }
            if (this.j0 != i14 || z3) {
                int[] iArrC = me2.c(i16);
                i = 0;
                colorForState = this.q0.getColorForState(iArrC, 0);
            } else {
                colorForState = this.A;
                this.B0.setColor(colorForState);
                canvas.drawCircle(i15, i6, this.M / f, this.B0);
                i = 0;
            }
            textPaint.setColor(colorForState);
            canvas.drawText(this.t.format(i14), i15, i6 - f4, textPaint);
            iW++;
            if (iW == 7) {
                i6 += i4;
                iW = i;
            }
            i14++;
            f2 = f;
        }
    }

    public final void s(Canvas canvas) {
        TextPaint textPaint = this.j;
        int i = this.F;
        int i2 = this.H;
        int i3 = this.L;
        float fAscent = (textPaint.ascent() + textPaint.descent()) / 2.0f;
        int i4 = i + (i2 / 2);
        for (int i5 = 0; i5 < 7; i5++) {
            int i6 = (i3 * i5) + (i3 / 2);
            if (me2.d(this)) {
                i6 = (this.L * 7) - i6;
            }
            canvas.drawText(this.p[i5], i6, i4 - fAscent, textPaint);
        }
    }

    public void setDayHighlightColor(ColorStateList colorStateList) {
        this.n.setColor(colorStateList.getColorForState(me2.c(24), 0));
        invalidate();
    }

    public void setDayOfWeekTextAppearance(int i) {
        p(this.j, i);
        invalidate();
    }

    public void setDayOfWeekTextColor(ColorStateList colorStateList) {
        this.j.setColor(colorStateList.getColorForState(View.ENABLED_STATE_SET, 0));
        invalidate();
    }

    public void setDaySelectorColor(int i) {
        this.l.setColor(i);
        this.m.setColor(i);
        this.o.setColor(i);
        this.o.setAlpha(176);
        invalidate();
    }

    public void setDayTextAppearance(int i) {
        ColorStateList colorStateListP = p(this.k, i);
        if (colorStateListP != null) {
            this.q0 = colorStateListP;
        }
        invalidate();
    }

    public void setDayTextColor(ColorStateList colorStateList) {
        this.q0 = colorStateList;
        invalidate();
    }

    public void setFirstDayOfWeek(int i) {
        if (G(i)) {
            this.k0 = i;
        } else {
            this.k0 = this.q.getFirstDayOfWeek();
        }
        O();
        this.s.invalidateRoot();
        invalidate();
    }

    public void setMonthTextAlpha(int i) {
        int i2 = this.v0;
        if (Integer.toHexString(i2).length() > 2) {
            this.i.setColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}, new int[0]}, new int[]{new BigInteger(Integer.toHexString((i * new BigInteger(Integer.toHexString(i2).substring(0, 2), 16).intValue()) / 255) + Integer.toHexString(i2).substring(2), 16).intValue(), i2}).getColorForState(View.ENABLED_STATE_SET, 0));
            invalidate();
        }
    }

    public void setMonthTextAppearance(int i) {
        p(this.i, i);
        this.v0 = this.i.getColor();
        invalidate();
    }

    public void setMonthTextColor(ColorStateList colorStateList) {
        this.i.setColor(zb2.a(getContext(), R$attr.couiColorPrimary));
        invalidate();
    }

    public void setOnDayClickListener(d dVar) {
        this.p0 = dVar;
    }

    public final void t() {
        if (this.f78r0 != Integer.MIN_VALUE) {
            return;
        }
        int i = this.s0;
        if (i != Integer.MIN_VALUE) {
            this.f78r0 = i;
            return;
        }
        int i2 = this.f0;
        if (i2 != Integer.MIN_VALUE) {
            this.f78r0 = i2;
        } else {
            this.f78r0 = 1;
        }
    }

    public final int u(Rect rect) {
        if (rect == null) {
            return 3;
        }
        int iCenterX = rect.centerX() - getPaddingLeft();
        int i = this.L;
        if (i == 0) {
            return 3;
        }
        int iA = me2.a(iCenterX / i, 0, 6);
        return me2.d(this) ? 6 - iA : iA;
    }

    public final int v(Rect rect) {
        if (rect == null) {
            return 3;
        }
        int iCenterY = rect.centerY();
        TextPaint textPaint = this.k;
        int i = this.F + this.H;
        int iRound = Math.round(((int) (iCenterY - ((i + (r2 / 2)) - ((textPaint.ascent() + textPaint.descent()) / 2.0f)))) / this.I);
        int iW = w() + this.l0;
        return me2.a(iRound, 0, (iW / 7) - (iW % 7 == 0 ? 1 : 0));
    }

    public final int w() {
        int i = this.m0;
        int i2 = this.k0;
        int i3 = i - i2;
        return i < i2 ? i3 + 7 : i3;
    }

    public final int x(boolean z) {
        int iA = ((z ? 6 : 5) * 7) - (A(this.D, this.E) + w());
        return iA > 7 ? Math.abs(iA - 14) : Math.abs(iA - 7);
    }

    public boolean y(int i, Rect rect) {
        if (!F(i)) {
            return false;
        }
        int iW = (i - 1) + w();
        int i2 = iW % 7;
        int i3 = this.L;
        int width = me2.d(this) ? (getWidth() - getPaddingRight()) - ((i2 + 1) * i3) : getPaddingLeft() + (i2 * i3);
        int i4 = iW / 7;
        int i5 = this.I + (this.A0 ? 0 : this.y);
        int paddingTop = getPaddingTop() + this.F + this.H + (i4 * i5);
        rect.set(width, paddingTop, i3 + width, i5 + paddingTop);
        return true;
    }

    public final int z(int i, int i2) {
        int i3;
        int paddingTop;
        int paddingLeft = i - getPaddingLeft();
        if (paddingLeft < 0 || paddingLeft >= this.L * 7 || (paddingTop = i2 - getPaddingTop()) < (i3 = this.F + this.H) || paddingTop >= this.d0) {
            return Integer.MIN_VALUE;
        }
        if (me2.d(this)) {
            paddingLeft = (this.L * 7) - paddingLeft;
        }
        return (((paddingLeft / this.L) + (((paddingTop - i3) / (this.I + (this.A0 ? 0 : this.y))) * 7)) + 1) - w();
    }

    public COUIDateMonthView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.datePickerStyle);
    }

    public COUIDateMonthView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIDateMonthView(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        this.i = new TextPaint();
        this.j = new TextPaint();
        this.k = new TextPaint();
        this.l = new Paint();
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        this.p = new String[7];
        this.f0 = Integer.MIN_VALUE;
        this.g0 = Integer.MIN_VALUE;
        this.h0 = Integer.MIN_VALUE;
        this.i0 = Integer.MIN_VALUE;
        this.j0 = Integer.MIN_VALUE;
        this.k0 = 1;
        this.n0 = 1;
        this.o0 = 31;
        this.f78r0 = Integer.MIN_VALUE;
        this.s0 = Integer.MIN_VALUE;
        this.t0 = false;
        this.u0 = context;
        Resources resources = context.getResources();
        this.u = resources.getDimensionPixelSize(R$dimen.calendar_picker_month_height);
        this.e0 = resources.getDimensionPixelSize(R$dimen.calendar_picker_month_padding_start);
        this.v = resources.getDimensionPixelSize(R$dimen.calendar_picker_day_of_week_height);
        this.w = resources.getDimensionPixelSize(R$dimen.calendar_picker_day_height);
        this.y = resources.getDimensionPixelSize(R$dimen.calendar_picker_day_min_col_padding);
        this.x = resources.getDimensionPixelSize(R$dimen.calendar_picker_day_width);
        this.M = resources.getDimensionPixelSize(R$dimen.calendar_picker_current_day_radius);
        this.Q = resources.getDimensionPixelSize(R$dimen.calendar_picker_current_day_stroke_radius);
        this.R = this.M;
        this.z = zb2.a(context, R$attr.couiColorDisabledNeutral);
        this.A = zb2.a(context, R$attr.couiColorPrimary);
        this.B = zb2.a(context, R$attr.couiColorBackground);
        c cVar = new c(this);
        this.s = cVar;
        ViewCompat.setAccessibilityDelegate(this, cVar);
        setImportantForAccessibility(1);
        Locale locale = resources.getConfiguration().locale;
        this.r = locale;
        this.q = Calendar.getInstance(locale);
        this.t = NumberFormat.getIntegerInstance(locale);
        P();
        O();
        B(resources);
    }
}
