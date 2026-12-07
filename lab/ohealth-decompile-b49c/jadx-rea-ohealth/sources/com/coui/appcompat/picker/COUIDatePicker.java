package com.coui.appcompat.picker;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import com.coui.appcompat.picker.COUINumberPicker;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.cc2;
import com.support.picker.R$array;
import com.support.picker.R$attr;
import com.support.picker.R$dimen;
import com.support.picker.R$id;
import com.support.picker.R$layout;
import com.support.picker.R$string;
import com.support.picker.R$style;
import com.support.picker.R$styleable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes9.dex */
public class COUIDatePicker extends FrameLayout {
    public static char[] M = {'d', 'M', 'y'};
    public c A;
    public c B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public Date I;
    public int L;
    public final LinearLayout i;
    public final COUINumberPicker j;
    public final COUINumberPicker k;
    public final COUINumberPicker l;
    public final DateFormat m;
    public int n;
    public int o;
    public Context p;
    public Locale q;
    public e r;
    public String[] s;
    public int t;
    public d u;
    public Calendar v;
    public Calendar w;
    public d x;
    public boolean y;
    public c z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        private final int mDay;
        private final int mMonth;
        private final int mYear;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mYear);
            parcel.writeInt(this.mMonth);
            parcel.writeInt(this.mDay);
        }

        public /* synthetic */ SavedState(Parcelable parcelable, int i, int i2, int i3, a aVar) {
            this(parcelable, i, i2, i3);
        }

        private SavedState(Parcelable parcelable, int i, int i2, int i3) {
            super(parcelable);
            this.mYear = i;
            this.mMonth = i2;
            this.mDay = i3;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mYear = parcel.readInt();
            this.mMonth = parcel.readInt();
            this.mDay = parcel.readInt();
        }
    }

    public class a implements COUINumberPicker.f {
        public a() {
        }

        @Override // com.coui.appcompat.picker.COUINumberPicker.f
        public void a(COUINumberPicker cOUINumberPicker, int i, int i2) {
            COUIDatePicker.this.u.o(COUIDatePicker.this.x);
            if (cOUINumberPicker == COUIDatePicker.this.j) {
                COUIDatePicker.this.u.l(5, i2);
            } else if (cOUINumberPicker == COUIDatePicker.this.k) {
                COUIDatePicker.this.u.l(2, i2);
            } else {
                if (cOUINumberPicker != COUIDatePicker.this.l) {
                    throw new IllegalArgumentException();
                }
                COUIDatePicker.this.u.l(1, i2);
            }
            COUIDatePicker cOUIDatePicker = COUIDatePicker.this;
            cOUIDatePicker.setDate(cOUIDatePicker.u);
            COUIDatePicker.this.B();
            COUIDatePicker.this.y();
            COUIDatePicker.this.u();
        }
    }

    public class b implements COUINumberPicker.e {
        public b() {
        }

        @Override // com.coui.appcompat.picker.COUINumberPicker.e
        public void a() {
            COUIDatePicker cOUIDatePicker = COUIDatePicker.this;
            cOUIDatePicker.announceForAccessibility(cOUIDatePicker.n());
        }
    }

    public class c implements COUINumberPicker.c {
        public int a;
        public String b;

        public c(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // com.coui.appcompat.picker.COUINumberPicker.c
        public String a(int i) {
            if (this.b.equals("MONTH")) {
                COUIDatePicker.this.I.setMonth(i);
                return DateUtils.formatDateTime(COUIDatePicker.this.getContext(), COUIDatePicker.this.I.getTime(), 65576);
            }
            if (!Locale.getDefault().getLanguage().equals("zh")) {
                Formatter formatter = new Formatter(new StringBuilder(), COUIDatePicker.this.q);
                if (this.b.equals("YEAR")) {
                    formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i));
                    return formatter.toString();
                }
                if (this.b.equals("DAY")) {
                    formatter.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i));
                    return formatter.toString();
                }
            }
            return i + COUIDatePicker.this.getResources().getString(this.a);
        }
    }

    public static class d {
        public Calendar a;
        public boolean b;

        public d(Locale locale) {
            this.a = Calendar.getInstance(locale);
        }

        public boolean c(Calendar calendar) {
            if (this.b) {
                return false;
            }
            return this.a.after(calendar);
        }

        public boolean d(Calendar calendar) {
            if (this.b) {
                return false;
            }
            return this.a.before(calendar);
        }

        public void e(Calendar calendar, Calendar calendar2) {
            if (this.b) {
                return;
            }
            if (this.a.before(calendar)) {
                l(1, calendar.get(1));
                l(2, calendar.get(2));
                l(5, calendar.get(5));
            } else if (this.a.after(calendar2)) {
                l(1, calendar2.get(1));
                l(2, calendar2.get(2));
                l(5, calendar2.get(5));
            }
        }

        public int f(int i) {
            int actualMaximum = this.a.getActualMaximum(5);
            return i > actualMaximum ? actualMaximum : i;
        }

        public void g() {
            this.a.clear();
            this.b = false;
        }

        public int h(int i) {
            if (this.b && i != 5 && i != 2 && i == 1) {
                return Integer.MIN_VALUE;
            }
            return this.a.get(i);
        }

        public int i(int i) {
            return this.a.getActualMaximum(i);
        }

        public int j(int i) {
            return this.a.getActualMinimum(i);
        }

        public long k() {
            return this.a.getTimeInMillis();
        }

        public void l(int i, int i2) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        this.a.set(5, f(i2));
                        return;
                    }
                    return;
                } else {
                    int i3 = this.a.get(1);
                    int i4 = this.a.get(5);
                    this.a.clear();
                    this.a.set(1, i3);
                    this.a.set(2, i2);
                    this.a.set(5, f(i4));
                    return;
                }
            }
            if (i2 != Integer.MIN_VALUE) {
                this.b = false;
                int i5 = this.a.get(2);
                int i6 = this.a.get(5);
                this.a.clear();
                this.a.set(1, i2);
                this.a.set(2, i5);
                this.a.set(5, f(i6));
                return;
            }
            this.b = true;
            int i7 = this.a.get(2);
            int i8 = this.a.get(5);
            this.a.clear();
            this.a.set(i, 2020);
            this.a.set(2, i7);
            this.a.set(5, f(i8));
        }

        public void m(int i, int i2, int i3) {
            l(1, i);
            l(2, i2);
            l(5, i3);
        }

        public void n(long j) {
            this.a.setTimeInMillis(j);
            this.b = false;
        }

        public void o(d dVar) {
            this.a.setTimeInMillis(dVar.a.getTimeInMillis());
            this.b = dVar.b;
        }
    }

    public interface e {
        void a(COUIDatePicker cOUIDatePicker, int i, int i2, int i3);
    }

    public COUIDatePicker(Context context) {
        this(context, null);
    }

    private void setCurrentLocale(Locale locale) {
        if (locale.equals(this.q)) {
            return;
        }
        this.q = locale;
        this.u = o(this.u, locale);
        this.v = p(this.v, locale);
        this.w = p(this.w, locale);
        this.x = o(this.x, locale);
        int i = this.u.i(2) + 1;
        this.t = i;
        this.s = new String[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDate(d dVar) {
        this.x.o(dVar);
        m();
    }

    public final void A() {
        int i = this.C;
        if (i != -1) {
            this.j.setPickerNormalColor(i);
            this.k.setPickerNormalColor(this.C);
            this.l.setPickerNormalColor(this.C);
        }
        int i2 = this.D;
        if (i2 != -1) {
            this.j.setPickerFocusColor(i2);
            this.k.setPickerFocusColor(this.D);
            this.l.setPickerFocusColor(this.D);
        }
    }

    public final void B() {
        this.k.setFormatter(this.A);
        if (this.x.h(1) == this.v.get(1) && this.x.h(1) != this.w.get(1)) {
            this.k.setMinValue(this.v.get(2));
            this.k.setMaxValue(this.v.getActualMaximum(2));
            this.k.setWrapSelectorWheel(this.v.get(2) == 0);
        } else if (this.x.h(1) != this.v.get(1) && this.x.h(1) == this.w.get(1)) {
            this.k.setMinValue(0);
            this.k.setMaxValue(this.w.get(2));
            this.k.setWrapSelectorWheel(this.w.get(2) == this.w.getActualMaximum(2));
        } else if (this.x.h(1) == this.v.get(1) && this.x.h(1) == this.w.get(1)) {
            this.k.setMinValue(this.v.get(2));
            this.k.setMaxValue(this.w.get(2));
            this.k.setWrapSelectorWheel(this.w.get(2) == this.w.getActualMaximum(2) && this.v.get(2) == 0);
        } else {
            this.k.setMinValue(this.x.j(2));
            this.k.setMaxValue(this.x.i(2));
            this.k.setWrapSelectorWheel(true);
        }
        if (this.x.h(1) == this.v.get(1) && this.x.h(2) == this.v.get(2) && (this.x.h(1) != this.w.get(1) || this.x.h(2) != this.w.get(2))) {
            this.j.setMinValue(this.v.get(5));
            this.j.setMaxValue(this.v.getActualMaximum(5));
            this.j.setWrapSelectorWheel(this.v.get(5) == 1);
        } else if (!(this.x.h(1) == this.v.get(1) && this.x.h(2) == this.v.get(2)) && this.x.h(1) == this.w.get(1) && this.x.h(2) == this.w.get(2)) {
            this.j.setMinValue(1);
            this.j.setMaxValue(this.w.get(5));
            this.j.setWrapSelectorWheel(this.w.get(5) == this.w.getActualMaximum(5));
        } else if (this.x.h(1) == this.v.get(1) && this.x.h(2) == this.v.get(2) && this.x.h(1) == this.w.get(1) && this.x.h(2) == this.w.get(2)) {
            this.j.setMinValue(this.v.get(5));
            this.j.setMaxValue(this.w.get(5));
            COUINumberPicker cOUINumberPicker = this.j;
            if (this.w.get(5) == this.w.getActualMaximum(5) && this.v.get(5) == 1) {
                z = true;
            }
            cOUINumberPicker.setWrapSelectorWheel(z);
        } else {
            this.j.setMinValue(this.x.j(5));
            this.j.setMaxValue(this.x.i(5));
            this.j.setWrapSelectorWheel(true);
        }
        this.l.setMinValue(this.v.get(1));
        this.l.setMaxValue(this.w.get(1));
        this.l.setWrapSelectorWheel(true);
        this.l.setFormatter(this.z);
        this.l.setValue(this.x.h(1));
        this.k.setValue(this.x.h(2));
        this.j.setValue(this.x.h(5));
        this.j.setFormatter(this.B);
        if (this.j.getValue() > 27) {
            this.j.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(this.j.getBackgroundColor());
        canvas.drawRect(this.F, (int) ((getHeight() / 2.0f) - this.E), getWidth() - this.F, r0 + this.G, paint);
        canvas.drawRect(this.F, (int) ((getHeight() / 2.0f) + this.E), getWidth() - this.F, r8 + this.G, paint);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public CalendarView getCalendarView() {
        return null;
    }

    public boolean getCalendarViewShown() {
        return false;
    }

    public int getDayOfMonth() {
        return this.x.h(5);
    }

    public COUINumberPicker getDaySpinner() {
        return this.j;
    }

    public long getMaxDate() {
        return this.w.getTimeInMillis();
    }

    public long getMinDate() {
        return this.v.getTimeInMillis();
    }

    public int getMonth() {
        return this.x.h(2);
    }

    public COUINumberPicker getMonthSpinner() {
        return this.k;
    }

    public e getOnDateChangedListener() {
        return this.r;
    }

    public boolean getSpinnersShown() {
        return this.i.isShown();
    }

    public int getYear() {
        return this.x.h(1);
    }

    public COUINumberPicker getYearSpinner() {
        return this.l;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.y;
    }

    public final void m() {
        this.x.e(this.v, this.w);
    }

    public final String n() {
        return !this.x.b ? DateUtils.formatDateTime(this.p, this.x.a.getTimeInMillis(), 20) : DateUtils.formatDateTime(this.p, this.x.a.getTimeInMillis(), 24);
    }

    public final d o(d dVar, Locale locale) {
        if (dVar == null) {
            return new d(locale);
        }
        d dVar2 = new d(locale);
        if (dVar.b) {
            dVar2.o(dVar);
            return dVar2;
        }
        dVar2.n(dVar.k());
        return dVar2;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setCurrentLocale(configuration.locale);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.L;
        if (i3 > 0 && size > i3) {
            size = i3;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, mode);
        this.j.clearNumberPickerPadding();
        this.k.clearNumberPickerPadding();
        this.l.clearNumberPickerPadding();
        t(this.j, i, i2);
        t(this.k, i, i2);
        t(this.l, i, i2);
        int measuredWidth = (((size - this.j.getMeasuredWidth()) - this.k.getMeasuredWidth()) - this.l.getMeasuredWidth()) / 2;
        if (this.i.getChildAt(this.n) instanceof COUINumberPicker) {
            ((COUINumberPicker) this.i.getChildAt(this.n)).setNumberPickerPaddingLeft(measuredWidth);
        }
        if (this.i.getChildAt(this.o) instanceof COUINumberPicker) {
            ((COUINumberPicker) this.i.getChildAt(this.o)).setNumberPickerPaddingRight(measuredWidth);
        }
        super.onMeasure(iMakeMeasureSpec, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        x(savedState.mYear, savedState.mMonth, savedState.mDay);
        B();
        y();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), getYear(), getMonth(), getDayOfMonth(), null);
    }

    public final Calendar p(Calendar calendar, Locale locale) {
        if (calendar == null) {
            return Calendar.getInstance(locale);
        }
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.setTimeInMillis(timeInMillis);
        return calendar2;
    }

    public void q(int i, int i2, int i3, e eVar) {
        x(i, i2, i3);
        B();
        y();
        this.r = eVar;
    }

    public boolean r() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public final boolean s(int i, int i2, int i3) {
        return (this.x.h(1) == i && this.x.h(2) == i2 && this.x.h(5) == i3) ? false : true;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setCalendarViewShown(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.y == z) {
            return;
        }
        super.setEnabled(z);
        this.j.setEnabled(z);
        this.k.setEnabled(z);
        this.l.setEnabled(z);
        this.y = z;
    }

    public void setFocusColor(@ColorInt int i) {
        this.D = i;
        A();
    }

    public void setMaxDate(long j) {
        this.u.n(j);
        if (this.u.h(1) != this.w.get(1) || this.u.h(6) == this.w.get(6)) {
            this.w.setTimeInMillis(j);
            if (this.x.c(this.w)) {
                this.x.n(this.w.getTimeInMillis());
                y();
            }
            B();
        }
    }

    public void setMinDate(long j) {
        this.u.n(j);
        if (this.u.h(1) != this.v.get(1) || this.u.h(6) == this.v.get(6)) {
            this.v.setTimeInMillis(j);
            if (this.x.d(this.v)) {
                this.x.n(this.v.getTimeInMillis());
                y();
            }
            B();
        }
    }

    public void setNormalColor(@ColorInt int i) {
        this.C = i;
        A();
    }

    public void setNormalTextColor(int i) {
        COUINumberPicker cOUINumberPicker = this.j;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker2 = this.k;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker3 = this.l;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.setNormalTextColor(i);
        }
    }

    public void setOnDateChangedListener(e eVar) {
        this.r = eVar;
    }

    public void setSpinnersShown(boolean z) {
        this.i.setVisibility(z ? 0 : 8);
    }

    public void setVibrateIntensity(float f) {
        this.j.setVibrateIntensity(f);
        this.k.setVibrateIntensity(f);
        this.l.setVibrateIntensity(f);
    }

    public void setVibrateLevel(int i) {
        this.j.setVibrateLevel(i);
        this.k.setVibrateLevel(i);
        this.l.setVibrateLevel(i);
    }

    public final void t(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
    }

    public final void u() {
        e eVar = this.r;
        if (eVar != null) {
            eVar.a(this, getYear(), getMonth(), getDayOfMonth());
        }
    }

    public final boolean v(String str, Calendar calendar) {
        try {
            calendar.setTime(this.m.parse(str));
            return true;
        } catch (ParseException unused) {
            return false;
        }
    }

    public final void w() {
        String bestDateTimePattern = android.text.format.DateFormat.getBestDateTimePattern(Locale.getDefault(), "yyyyMMMMdd");
        if (r()) {
            bestDateTimePattern = TextUtils.getReverse(bestDateTimePattern, 0, bestDateTimePattern.length()).toString();
        }
        this.i.removeAllViews();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bestDateTimePattern.length(); i++) {
            char cCharAt = bestDateTimePattern.charAt(i);
            if (cCharAt != 'M') {
                if (cCharAt != 'd') {
                    if (cCharAt == 'y' && this.l.getParent() == null) {
                        this.i.addView(this.l);
                        arrayList.add("y");
                    }
                } else if (this.j.getParent() == null) {
                    this.i.addView(this.j);
                    arrayList.add("d");
                }
            } else if (this.k.getParent() == null) {
                this.i.addView(this.k);
                arrayList.add("M");
            }
            if (this.n == -1) {
                this.n = this.i.getChildCount() - 1;
            }
            this.o = this.i.getChildCount() - 1;
        }
    }

    public final void x(int i, int i2, int i3) {
        this.x.m(i, i2, i3);
        m();
    }

    public final void y() {
    }

    public void z(int i, int i2, int i3) {
        if (s(i, i2, i3)) {
            x(i, i2, i3);
            B();
            y();
            u();
        }
    }

    public COUIDatePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiDatePickerStyle);
    }

    public void setBackground(int i) {
        setBackgroundDrawable(getContext().getResources().getDrawable(i));
    }

    public COUIDatePicker(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.DatePickerStyle);
    }

    public COUIDatePicker(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.m = new SimpleDateFormat("MM/dd/yyyy");
        this.n = -1;
        this.o = -1;
        this.y = true;
        cc2.c(this, false);
        this.p = context;
        setCurrentLocale(Locale.getDefault());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIDatePicker, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIDatePicker_spinnerShown, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIDatePicker_calendarViewShown, true);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIDatePicker_beginYear, 1900);
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIDatePicker_endYear, 2100);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.COUIDatePicker_minDate);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIDatePicker_maxDate);
        this.s = getResources().getStringArray(R$array.coui_solor_mounth);
        this.C = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIDatePicker_calendarTextColor, -1);
        this.D = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIDatePicker_calendarSelectedTextColor, -1);
        int i5 = R$layout.coui_date_picker;
        this.H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIDatePicker_couiYearIgnorable, false);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPickersCommonAttrs, i, 0);
        this.L = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIPickersCommonAttrs_couiPickersMaxWidth, 0);
        typedArrayObtainStyledAttributes2.recycle();
        this.G = Math.max(getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_background_divider_height), 1);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(i5, (ViewGroup) this, true);
        a aVar = new a();
        b bVar = new b();
        this.i = (LinearLayout) findViewById(R$id.pickers);
        this.z = new c(R$string.coui_year, "YEAR");
        this.A = new c(R$string.coui_month, "MONTH");
        this.B = new c(R$string.coui_day, "DAY");
        this.I = new Date();
        COUINumberPicker cOUINumberPicker = (COUINumberPicker) findViewById(R$id.day);
        this.j = cOUINumberPicker;
        cOUINumberPicker.setOnLongPressUpdateInterval(100L);
        cOUINumberPicker.setOnValueChangedListener(aVar);
        cOUINumberPicker.setOnScrollingStopListener(bVar);
        COUINumberPicker cOUINumberPicker2 = (COUINumberPicker) findViewById(R$id.month);
        this.k = cOUINumberPicker2;
        cOUINumberPicker2.setMinValue(0);
        cOUINumberPicker2.setMaxValue(this.t - 1);
        cOUINumberPicker2.setOnLongPressUpdateInterval(200L);
        cOUINumberPicker2.setOnValueChangedListener(aVar);
        cOUINumberPicker2.setOnScrollingStopListener(bVar);
        COUINumberPicker cOUINumberPicker3 = (COUINumberPicker) findViewById(R$id.year);
        this.l = cOUINumberPicker3;
        cOUINumberPicker3.setOnLongPressUpdateInterval(100L);
        cOUINumberPicker3.setOnValueChangedListener(aVar);
        cOUINumberPicker3.setOnScrollingStopListener(bVar);
        cOUINumberPicker3.setIgnorable(this.H);
        A();
        if (!z && !z2) {
            setSpinnersShown(true);
        } else {
            setSpinnersShown(z);
            setCalendarViewShown(z2);
        }
        this.u.g();
        if (TextUtils.isEmpty(string) || !v(string, this.u.a)) {
            this.u.m(i3, 0, 1);
        }
        setMinDate(this.u.a.getTimeInMillis());
        this.u.g();
        if (TextUtils.isEmpty(string2) || !v(string2, this.u.a)) {
            this.u.m(i4, 11, 31);
        }
        setMaxDate(this.u.a.getTimeInMillis());
        this.x.n(System.currentTimeMillis());
        q(this.x.h(1), this.x.h(2), this.x.h(5), null);
        w();
        this.E = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_radius);
        this.F = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_horizontal_padding);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
