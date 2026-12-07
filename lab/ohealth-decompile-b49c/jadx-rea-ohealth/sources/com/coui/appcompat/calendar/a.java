package com.coui.appcompat.calendar;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.media.AudioAttributes;
import android.os.Parcelable;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewAnimator;
import androidx.annotation.RequiresApi;
import com.coui.appcompat.calendar.COUICalendarDayPickerView;
import com.coui.appcompat.calendar.COUICalendarPicker;
import com.coui.appcompat.calendar.COUICalendarYearView;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.calendar.R$dimen;
import com.support.calendar.R$id;
import com.support.calendar.R$layout;
import com.support.calendar.R$styleable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes9.dex */
public class a extends COUICalendarPicker.AbstractDatePickerDelegate {
    public ValueAnimator f;
    public ValueAnimator g;
    public ViewGroup h;
    public TextView i;
    public ImageButton j;
    public ImageButton k;
    public COUIRotateView l;
    public LinearLayout m;
    public ViewAnimator n;
    public COUICalendarDayPickerView o;
    public COUICalendarYearView p;
    public int q;
    public final Calendar r;
    public final Calendar s;
    public final Calendar t;
    public int u;
    public final SimpleDateFormat v;
    public final COUICalendarDayPickerView.d w;
    public final COUICalendarYearView.b x;
    public final View.OnClickListener y;
    public static final int[] z = {R.attr.textColor};
    public static final PathInterpolator A = new yd2();
    public static final PathInterpolator B = new fc2();
    public static final AudioAttributes C = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();

    /* renamed from: com.coui.appcompat.calendar.a$a, reason: collision with other inner class name */
    public class C0169a implements Animator.AnimatorListener {
        public C0169a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.j.setVisibility(a.this.o.q() ? 0 : 8);
            a.this.k.setVisibility(a.this.o.p() ? 0 : 8);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            a.this.j.setAlpha(animatedFraction);
            a.this.k.setAlpha(animatedFraction);
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.j.setVisibility(8);
            a.this.k.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
            a.this.j.setAlpha(animatedFraction);
            a.this.k.setAlpha(animatedFraction);
        }
    }

    public class e implements COUICalendarDayPickerView.d {
        public e() {
        }

        @Override // com.coui.appcompat.calendar.COUICalendarDayPickerView.d
        public void a(COUICalendarDayPickerView cOUICalendarDayPickerView, Calendar calendar) throws Resources.NotFoundException {
            a.this.c.setTimeInMillis(calendar.getTimeInMillis());
            a.this.B(true, true);
        }
    }

    public class f implements COUICalendarYearView.b {
        public f() {
        }

        @Override // com.coui.appcompat.calendar.COUICalendarYearView.b
        public void a(COUICalendarYearView cOUICalendarYearView, int i, int i2, int i3) {
            a.this.c.set(1, i);
            a.this.c.set(2, i2);
            a.this.c.set(5, i3);
            a.this.getClass();
            a.this.getClass();
            a.this.i.setText(a.this.v.format(a.this.c.getTime()));
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            if (a.this.q == 0) {
                a.this.C(1, false);
            } else if (a.this.q == 1) {
                a.this.C(0, false);
            } else {
                a.this.C(1, false);
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.p.requestFocus();
            a.this.p.clearFocus();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.n.setDisplayedChild(1);
        }
    }

    public a(COUICalendarPicker cOUICalendarPicker, Context context, AttributeSet attributeSet, int i2, int i3) throws Resources.NotFoundException {
        super(cOUICalendarPicker, context);
        this.q = 0;
        this.u = 0;
        e eVar = new e();
        this.w = eVar;
        f fVar = new f();
        this.x = fVar;
        g gVar = new g();
        this.y = gVar;
        Locale locale = this.d;
        this.c = Calendar.getInstance(locale);
        this.r = Calendar.getInstance(locale);
        Calendar calendar = Calendar.getInstance(locale);
        this.s = calendar;
        Calendar calendar2 = Calendar.getInstance(locale);
        this.t = calendar2;
        calendar.set(1900, 0, 1);
        calendar2.set(2100, 11, 31);
        TypedArray typedArrayObtainStyledAttributes = this.b.obtainStyledAttributes(attributeSet, R$styleable.COUICalendarPicker, i2, i3);
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.b.getSystemService("layout_inflater")).inflate(R$layout.coui_calendar_picker_material, (ViewGroup) this.a, false);
        this.h = viewGroup;
        viewGroup.setSaveFromParentEnabled(false);
        this.a.addView(this.h);
        ViewGroup viewGroup2 = (ViewGroup) this.h.findViewById(R$id.date_picker_header);
        this.l = (COUIRotateView) viewGroup2.findViewById(R$id.expand);
        this.j = (ImageButton) viewGroup2.findViewById(R$id.prev);
        this.k = (ImageButton) viewGroup2.findViewById(R$id.next);
        this.i = (TextView) viewGroup2.findViewById(R$id.date_picker_header_month);
        this.i.setTextSize(0, (int) ua2.f(context.getResources().getDimensionPixelSize(R$dimen.calendar_picker_month_text_size), context.getResources().getConfiguration().fontScale));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(context.getResources().getConfiguration().locale, "MMMMy"), context.getResources().getConfiguration().locale);
        this.v = simpleDateFormat;
        this.i.setText(simpleDateFormat.format(this.c.getTime()));
        LinearLayout linearLayout = (LinearLayout) viewGroup2.findViewById(R$id.date_picker_header_month_layout);
        this.m = linearLayout;
        linearLayout.setOnClickListener(gVar);
        this.l.setOnClickListener(gVar);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUICalendarPicker_android_headerMonthTextAppearance, 0);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = this.b.obtainStyledAttributes(null, z, 0, resourceId);
            typedArrayObtainStyledAttributes2.getColorStateList(0);
            typedArrayObtainStyledAttributes2.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        ViewAnimator viewAnimator = (ViewAnimator) this.h.findViewById(R$id.animator);
        this.n = viewAnimator;
        COUICalendarDayPickerView cOUICalendarDayPickerView = (COUICalendarDayPickerView) viewAnimator.findViewById(R$id.date_picker_day_picker);
        this.o = cOUICalendarDayPickerView;
        cOUICalendarDayPickerView.setFirstDayOfWeek(this.u);
        this.o.setMinDate(calendar.getTimeInMillis());
        this.o.setMaxDate(calendar2.getTimeInMillis());
        this.o.setDate(this.c.getTimeInMillis());
        this.o.setOnDaySelectedListener(eVar);
        this.o.setMonthView(this.i);
        this.o.setPrevButton(this.j);
        this.o.setNextButton(this.k);
        COUICalendarYearView cOUICalendarYearView = (COUICalendarYearView) this.n.findViewById(R$id.date_picker_year_picker);
        this.p = cOUICalendarYearView;
        cOUICalendarYearView.b(calendar, calendar2);
        this.p.setDate(this.c);
        this.p.setOnYearSelectedListener(fVar);
        z();
        n(this.d);
    }

    public final void A(boolean z2) {
        if (z2) {
            this.n.announceForAccessibility(m());
        }
    }

    public final void B(boolean z2, boolean z3) throws Resources.NotFoundException {
        this.c.get(1);
        this.o.t(this.c.getTimeInMillis(), this.e);
        this.p.setDate(this.c);
        A(z2);
    }

    @RequiresApi(api = 22)
    public final void C(int i2, boolean z2) throws Resources.NotFoundException {
        this.i.setText(this.v.format(this.c.getTime()));
        if (i2 == 0) {
            B(true, true);
            this.o.setDate(this.c.getTimeInMillis());
            if (this.q != i2) {
                this.i.setTextColor(zb2.a(this.b, R$attr.couiColorPrimaryNeutral));
                this.n.setDisplayedChild(0);
                this.l.g();
                this.q = i2;
                this.g.cancel();
                this.f.setCurrentFraction(this.j.getAlpha());
                this.f.start();
                return;
            }
            return;
        }
        if (i2 != 1) {
            return;
        }
        this.p.setDate(this.c);
        this.p.post(new h());
        if (this.q != i2) {
            this.i.setTextColor(zb2.a(this.b, R$attr.couiColorPrimary));
            if (z2) {
                this.n.setDisplayedChild(1);
                this.j.setVisibility(8);
                this.k.setVisibility(8);
                this.l.setExpanded(true);
            } else {
                this.n.postDelayed(new i(), 120L);
                this.f.cancel();
                this.g.start();
                this.l.h();
            }
            this.q = i2;
        }
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public Calendar a() {
        return this.t;
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void b(long j) throws Resources.NotFoundException {
        this.r.setTimeInMillis(j);
        if (this.r.get(1) == this.t.get(1) && this.r.get(6) == this.t.get(6)) {
            return;
        }
        if (this.c.after(this.r)) {
            this.c.setTimeInMillis(j);
            B(false, true);
        }
        this.t.setTimeInMillis(j);
        this.o.setMaxDate(j);
        this.p.b(this.s, this.t);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public Calendar c() {
        return this.s;
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate, com.coui.appcompat.calendar.COUICalendarPicker.b
    public /* bridge */ /* synthetic */ void d(long j) {
        super.d(j);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void e(int i2) {
        this.u = i2;
        this.o.setFirstDayOfWeek(i2);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate, com.coui.appcompat.calendar.COUICalendarPicker.b
    public /* bridge */ /* synthetic */ void f(COUICalendarPicker.d dVar) {
        super.f(dVar);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void g(long j) throws Resources.NotFoundException {
        this.r.setTimeInMillis(j);
        if (this.r.get(1) == this.s.get(1) && this.r.get(6) == this.s.get(6)) {
            return;
        }
        if (this.c.before(this.r)) {
            this.c.setTimeInMillis(j);
            B(false, true);
        }
        this.s.setTimeInMillis(j);
        this.o.setMinDate(j);
        this.p.b(this.s, this.t);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate, com.coui.appcompat.calendar.COUICalendarPicker.b
    public /* bridge */ /* synthetic */ long getDate() {
        return super.getDate();
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public int getMonth() {
        return this.c.get(2);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public int getYear() {
        return this.c.get(1);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void h(int i2, int i3, int i4) throws Resources.NotFoundException {
        this.c.set(1, i2);
        this.c.set(2, i3);
        this.c.set(5, i4);
        this.i.setText(this.v.format(this.c.getTime()));
        this.o.setClick(true);
        B(false, true);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public Parcelable i(Parcelable parcelable) {
        return new COUICalendarPicker.AbstractDatePickerDelegate.SavedState(parcelable, this.c.get(1), this.c.get(2), this.c.get(5), this.s.getTimeInMillis(), this.t.getTimeInMillis(), this.q, this.q == 0 ? this.o.getMostVisiblePosition() : Integer.MIN_VALUE, Integer.MIN_VALUE, this.o.getCurrentTimeMillis());
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public boolean isEnabled() {
        return this.h.isEnabled();
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public int j() {
        int i2 = this.u;
        return i2 != 0 ? i2 : this.c.getFirstDayOfWeek();
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public int k() {
        return this.c.get(5);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate, com.coui.appcompat.calendar.COUICalendarPicker.b
    public /* bridge */ /* synthetic */ void l(boolean z2) {
        super.l(z2);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate
    public void n(Locale locale) {
        A(false);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void onConfigurationChanged(Configuration configuration) {
        o(configuration.locale);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (parcelable instanceof COUICalendarPicker.AbstractDatePickerDelegate.SavedState) {
            COUICalendarPicker.AbstractDatePickerDelegate.SavedState savedState = (COUICalendarPicker.AbstractDatePickerDelegate.SavedState) parcelable;
            this.c.set(savedState.getSelectedYear(), savedState.getSelectedMonth(), savedState.getSelectedDay());
            this.s.setTimeInMillis(savedState.getMinDate());
            this.t.setTimeInMillis(savedState.getMaxDate());
            A(false);
            int currentView = savedState.getCurrentView();
            C(currentView, true);
            int listPosition = savedState.getListPosition();
            if (listPosition == Integer.MIN_VALUE || currentView != 0) {
                return;
            }
            this.o.setPosition(listPosition);
            this.i.setText(this.v.format(Long.valueOf(savedState.getCurrentTimeMillis())));
        }
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate, com.coui.appcompat.calendar.COUICalendarPicker.b
    public /* bridge */ /* synthetic */ void setAutoFillChangeListener(COUICalendarPicker.c cVar) {
        super.setAutoFillChangeListener(cVar);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
    public void setEnabled(boolean z2) {
        this.h.setEnabled(z2);
        this.o.setEnabled(z2);
        this.p.setEnabled(z2);
    }

    @Override // com.coui.appcompat.calendar.COUICalendarPicker.AbstractDatePickerDelegate, com.coui.appcompat.calendar.COUICalendarPicker.b
    public /* bridge */ /* synthetic */ void setOnDateChangedListener(COUICalendarPicker.c cVar) {
        super.setOnDateChangedListener(cVar);
    }

    public final void z() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f = valueAnimator;
        valueAnimator.setFloatValues(0.0f, 1.0f);
        this.f.setDuration(280L);
        this.f.setInterpolator(A);
        this.f.addListener(new C0169a());
        this.f.addUpdateListener(new b());
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.g = valueAnimator2;
        valueAnimator2.setFloatValues(0.0f, 1.0f);
        this.g.setDuration(150L);
        this.g.setInterpolator(B);
        this.g.addListener(new c());
        this.g.addUpdateListener(new d());
    }
}
