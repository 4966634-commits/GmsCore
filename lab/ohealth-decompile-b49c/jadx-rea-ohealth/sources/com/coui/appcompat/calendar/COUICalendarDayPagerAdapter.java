package com.coui.appcompat.calendar;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.coui.appcompat.calendar.COUIDateMonthView;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes9.dex */
public class COUICalendarDayPagerAdapter extends PagerAdapter {
    public final LayoutInflater d;
    public final int e;
    public final int f;
    public int h;
    public int i;
    public int j;
    public ColorStateList k;
    public int l;
    public ColorStateList m;
    public b n;
    public int o;
    public int p;
    public final Calendar a = Calendar.getInstance();
    public final Calendar b = Calendar.getInstance();
    public final SparseArray<c> c = new SparseArray<>();
    public Calendar g = null;
    public ArrayList<COUIDateMonthView> q = new ArrayList<>();
    public final COUIDateMonthView.d r = new a();

    public class a implements COUIDateMonthView.d {
        public a() {
        }

        @Override // com.coui.appcompat.calendar.COUIDateMonthView.d
        public void a(COUIDateMonthView cOUIDateMonthView, Calendar calendar) {
            if (calendar != null) {
                COUICalendarDayPagerAdapter.this.o(calendar);
                if (COUICalendarDayPagerAdapter.this.n != null) {
                    COUICalendarDayPagerAdapter.this.n.a(COUICalendarDayPagerAdapter.this, calendar);
                }
            }
        }
    }

    public interface b {
        void a(COUICalendarDayPagerAdapter cOUICalendarDayPagerAdapter, Calendar calendar);
    }

    public static class c {
        public final int a;
        public final View b;
        public final COUIDateMonthView c;

        public c(int i, View view, COUIDateMonthView cOUIDateMonthView) {
            this.a = i;
            this.b = view;
            this.c = cOUIDateMonthView;
        }
    }

    public COUICalendarDayPagerAdapter(@NonNull Context context, @LayoutRes int i, @IdRes int i2) {
        this.d = LayoutInflater.from(context);
        this.e = i;
        this.f = i2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorControlHighlight});
        this.m = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public ArrayList<COUIDateMonthView> b() {
        return this.q;
    }

    public int c() {
        return this.i;
    }

    public int d() {
        return this.j;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView(((c) obj).b);
        this.c.remove(i);
    }

    public int e() {
        return this.p;
    }

    public final int f(int i) {
        return (i + this.a.get(2)) % 12;
    }

    public final int g(Calendar calendar) {
        if (calendar == null) {
            return Integer.MIN_VALUE;
        }
        return ((calendar.get(1) - this.a.get(1)) * 12) + (calendar.get(2) - this.a.get(2));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.o;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return ((c) obj).a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        COUIDateMonthView cOUIDateMonthView = this.c.get(i).c;
        if (cOUIDateMonthView != null) {
            return cOUIDateMonthView.getMonthYearLabel();
        }
        return null;
    }

    public final int h(int i) {
        return ((i + this.a.get(2)) / 12) + this.a.get(1);
    }

    public void i(int i) {
        this.i = i;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewInflate = this.d.inflate(this.e, viewGroup, false);
        COUIDateMonthView cOUIDateMonthView = (COUIDateMonthView) viewInflate.findViewById(this.f);
        cOUIDateMonthView.setOnDayClickListener(this.r);
        cOUIDateMonthView.setMonthTextAppearance(this.h);
        cOUIDateMonthView.setDayOfWeekTextAppearance(this.i);
        cOUIDateMonthView.setDayTextAppearance(this.j);
        int i2 = this.l;
        if (i2 != 0) {
            cOUIDateMonthView.setDaySelectorColor(i2);
        }
        ColorStateList colorStateList = this.m;
        if (colorStateList != null) {
            cOUIDateMonthView.setDayHighlightColor(colorStateList);
        }
        ColorStateList colorStateList2 = this.k;
        if (colorStateList2 != null) {
            cOUIDateMonthView.setMonthTextColor(colorStateList2);
            cOUIDateMonthView.setDayOfWeekTextColor(this.k);
            cOUIDateMonthView.setDayTextColor(this.k);
        }
        int iF = f(i);
        int iH = h(i);
        Calendar calendar = this.g;
        int i3 = (calendar == null || calendar.get(2) != iF) ? Integer.MIN_VALUE : this.g.get(5);
        int i4 = (this.a.get(2) == iF && this.a.get(1) == iH) ? this.a.get(5) : 1;
        int i5 = (this.b.get(2) == iF && this.b.get(1) == iH) ? this.b.get(5) : 31;
        int i6 = this.p;
        Calendar calendar2 = this.g;
        cOUIDateMonthView.L(i3, iF, iH, i6, i4, i5, calendar2 != null && iH == calendar2.get(1));
        c cVar = new c(i, viewInflate, cOUIDateMonthView);
        this.c.put(i, cVar);
        viewGroup.addView(viewInflate);
        return cVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == ((c) obj).b;
    }

    public void j(int i) {
        this.l = i;
        notifyDataSetChanged();
    }

    public void k(int i) {
        this.j = i;
        notifyDataSetChanged();
    }

    public void l(int i) {
        this.p = i;
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.c.valueAt(i2).c.setFirstDayOfWeek(i);
        }
    }

    public void m(int i) {
        this.h = i;
        notifyDataSetChanged();
    }

    public void n(@NonNull Calendar calendar, @NonNull Calendar calendar2) {
        this.a.setTimeInMillis(calendar.getTimeInMillis());
        this.b.setTimeInMillis(calendar2.getTimeInMillis());
        this.o = (this.b.get(2) - this.a.get(2)) + ((this.b.get(1) - this.a.get(1)) * 12) + 1;
        notifyDataSetChanged();
    }

    public void o(Calendar calendar) {
        c cVar;
        int iG = g(this.g);
        int iG2 = g(calendar);
        if (iG >= 1) {
            for (int i = iG - 1; i <= iG + 1; i++) {
                c cVar2 = this.c.get(i, null);
                if (cVar2 != null) {
                    cVar2.c.N(Integer.MIN_VALUE, calendar.get(2), calendar.get(1));
                }
            }
        }
        if (iG2 >= 0 && (cVar = this.c.get(iG2, null)) != null) {
            cVar.c.N(calendar.get(5), calendar.get(2), calendar.get(1));
            cVar.c.M(this.g.get(5), this.g.get(2));
        }
        this.g = calendar;
    }

    public void setOnDaySelectedListener(b bVar) {
        this.n = bVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        this.q.clear();
        int i2 = i - 1;
        if (this.c.get(i2) != null && this.c.get(i2).c != null) {
            this.q.add(this.c.get(i2).c);
        }
        this.q.add(this.c.get(i).c);
        int i3 = i + 1;
        if (this.c.get(i3) == null || this.c.get(i3).c == null) {
            return;
        }
        this.q.add(this.c.get(i3).c);
    }
}
