package com.heytap.health.base.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.R$integer;
import com.heytap.health.base.R$styleable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pqc;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class ViewPagerTabLayout extends FrameLayout {
    public b A;
    public int B;
    public float i;
    public ColorStateList j;
    public String k;
    public Drawable l;
    public float m;
    public float n;
    public String[] o;
    public ViewPager p;
    public ViewPager2 q;
    public int r;
    public LinearLayoutCompat s;
    public ImageView t;
    public int u;
    public Drawable v;
    public int w;
    public float x;
    public Typeface y;
    public c z;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ View i;
        public final /* synthetic */ View j;

        public a(View view, View view2) {
            this.i = view;
            this.j = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f2b.o("ViewpagerTabLayout", "onAnimationEnd");
            this.i.setSelected(false);
            this.j.setSelected(true);
            ViewPagerTabLayout.this.B--;
        }
    }

    public interface b {
        void a(int i);
    }

    public static class c extends ViewPager2.OnPageChangeCallback implements ViewPager.OnPageChangeListener {
        public final WeakReference<ViewPagerTabLayout> i;

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            if (this.i.get() == null) {
                return;
            }
            if (this.i.get().B > 0) {
                f2b.o("ViewpagerTabLayout", "animation resume");
                return;
            }
            if (f == 0.0f) {
                View childAt = this.i.get().s.getChildAt(this.i.get().r);
                if (childAt != null) {
                    childAt.setSelected(false);
                }
                View childAt2 = this.i.get().s.getChildAt(i);
                if (childAt2 != null) {
                    childAt2.setSelected(true);
                }
                this.i.get().r = i;
            }
            this.i.get().w = i;
            this.i.get().x = f;
            this.i.get().t.requestLayout();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
        }

        public c(ViewPagerTabLayout viewPagerTabLayout) {
            this.i = new WeakReference<>(viewPagerTabLayout);
        }
    }

    public ViewPagerTabLayout(@NonNull Context context) {
        super(context);
        this.o = new String[]{"1", "2", "3", "4", "5"};
        this.A = null;
        this.B = 0;
        l(context, null);
    }

    public int getCurrentPosition() {
        return this.r;
    }

    public final void h() {
        ViewPager viewPager = this.p;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(this.z);
            return;
        }
        ViewPager2 viewPager2 = this.q;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(this.z);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public View i(@NonNull Context context) {
        this.t = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.m, (int) this.n);
        layoutParams.gravity = 16;
        this.t.setLayoutParams(layoutParams);
        this.t.setForceDarkAllowed(false);
        this.t.setImageDrawable(this.l);
        return this.t;
    }

    public final float j(int i, float f) {
        int childCount = this.s.getChildCount();
        if (childCount == 0) {
            return 0.0f;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= childCount) {
            i = childCount - 1;
        }
        float fK = k(this.s.getChildAt(i));
        int i2 = i + 1;
        return (f <= 0.0f || i2 >= childCount) ? fK : fK + ((k(this.s.getChildAt(i2)) - fK) * f);
    }

    public final float k(View view) {
        if (view == null || this.t == null) {
            return 0.0f;
        }
        return this.s.getLeft() + view.getLeft() + ((view.getWidth() - this.t.getMeasuredWidth()) / 2.0f);
    }

    public void l(@NonNull Context context, AttributeSet attributeSet) {
        this.z = new c();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.lib_base_ViewPagerTabLayout);
        this.i = typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_base_ViewPagerTabLayout_tabTextSize, (context.getResources().getDisplayMetrics().scaledDensity * 12.0f) + 0.5f);
        this.j = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.lib_base_ViewPagerTabLayout_tabTextColor);
        this.l = typedArrayObtainStyledAttributes.getDrawable(R$styleable.lib_base_ViewPagerTabLayout_sliderSrc);
        this.m = typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_base_ViewPagerTabLayout_sliderWidth, (context.getResources().getDisplayMetrics().density * 64.0f) + 0.5f);
        this.n = typedArrayObtainStyledAttributes.getDimension(R$styleable.lib_base_ViewPagerTabLayout_sliderHeight, (context.getResources().getDisplayMetrics().density * 24.0f) + 0.5f);
        this.u = typedArrayObtainStyledAttributes.getResourceId(R$styleable.lib_base_ViewPagerTabLayout_bindViewPager, -1);
        this.k = typedArrayObtainStyledAttributes.getString(R$styleable.lib_base_ViewPagerTabLayout_tabTextFontFamily);
        this.v = typedArrayObtainStyledAttributes.getDrawable(R$styleable.lib_base_ViewPagerTabLayout_contentBackground);
        typedArrayObtainStyledAttributes.recycle();
        View view = new View(context);
        view.setBackground(this.v);
        addView(view);
        addView(i(context));
        this.s = new LinearLayoutCompat(context);
        this.s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.s.setGravity(16);
        this.s.setOrientation(0);
        addView(this.s);
        p();
    }

    public final void m(View view) throws Resources.NotFoundException {
        if (view.getTag() instanceof Integer) {
            this.B++;
            int iIntValue = ((Integer) view.getTag()).intValue();
            View childAt = this.s.getChildAt(this.r);
            this.r = iIntValue;
            float fK = k(view);
            f2b.c("ViewpagerTabLayout", "itemClick view.getLeft:" + view.getLeft());
            this.t.animate().setDuration((long) jf8.a().getResources().getInteger(R$integer.lib_base_home_card_animate_common_time)).x(fK).setListener(new a(childAt, view));
            b bVar = this.A;
            if (bVar != null) {
                bVar.a(this.r);
            }
            pqc.a().a("moduleid", 1).a("position1", Integer.valueOf(this.r + 1)).b();
            ViewPager viewPager = this.p;
            if (viewPager != null) {
                viewPager.setCurrentItem(this.r, false);
            } else {
                ViewPager2 viewPager2 = this.q;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(this.r, false);
                }
            }
            o();
        }
    }

    public void n(int i, boolean z) {
        this.r = i;
        this.w = i;
        p();
        ViewPager2 viewPager2 = this.q;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(i, z);
        }
        ViewPager viewPager = this.p;
        if (viewPager != null) {
            viewPager.setCurrentItem(i, z);
        }
        this.t.requestLayout();
    }

    public final void o() {
        Typeface typeface;
        int childCount = this.s.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.s.getChildAt(i);
            if (childAt instanceof TextView) {
                if (i != this.r || (typeface = this.y) == null) {
                    ((TextView) childAt).setTypeface(Typeface.DEFAULT);
                } else {
                    ((TextView) childAt).setTypeface(typeface);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q();
        if (this.p != null || this.q != null || this.u == -1 || getRootView() == null) {
            return;
        }
        View viewFindViewById = getRootView().findViewById(this.u);
        if (viewFindViewById instanceof ViewPager) {
            this.p = (ViewPager) viewFindViewById;
        } else if (viewFindViewById instanceof ViewPager2) {
            this.q = (ViewPager2) viewFindViewById;
        }
        h();
    }

    public void p() {
        Typeface typeface;
        if (this.o == null) {
            return;
        }
        this.s.removeAllViews();
        int i = 0;
        while (i < this.o.length) {
            LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(0, -1);
            ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
            ((LinearLayout.LayoutParams) layoutParams).weight = 1.0f;
            TextView textView = new TextView(getContext());
            textView.setLayoutParams(layoutParams);
            textView.setGravity(17);
            textView.setTextSize(0, this.i);
            textView.setTextColor(this.j);
            textView.setText(this.o[i]);
            if (!TextUtils.isEmpty(this.k)) {
                textView.setTypeface(Typeface.create(this.k, 0));
            }
            textView.setTag(Integer.valueOf(i));
            if (i == this.r && (typeface = this.y) != null) {
                textView.setTypeface(typeface);
            }
            textView.setSelected(i == this.r);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jlo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    this.i.m(view);
                }
            });
            this.s.addView(textView);
            i++;
        }
    }

    public final void q() {
        ImageView imageView;
        String[] strArr = this.o;
        if (strArr == null || strArr.length == 0 || (imageView = this.t) == null) {
            return;
        }
        imageView.setX(j(this.w, this.x));
    }

    public void setCurrentPosition(int i) {
        n(i, true);
    }

    public void setItemClickListener(b bVar) {
        this.A = bVar;
    }

    public void setSelectedTypeface(Typeface typeface) {
        this.y = typeface;
    }

    public void setSliderDrawable(Drawable drawable) {
        this.l = drawable;
        ImageView imageView = this.t;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setSliderHeight(float f) {
        this.n = f;
        ImageView imageView = this.t;
        if (imageView != null) {
            imageView.getLayoutParams().height = (int) f;
        }
    }

    public void setSliderWidth(float f) {
        this.m = f;
        ImageView imageView = this.t;
        if (imageView != null) {
            imageView.getLayoutParams().width = (int) f;
        }
    }

    public void setTabsText(String[] strArr) {
        this.o = strArr;
        p();
    }

    public ViewPagerTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = new String[]{"1", "2", "3", "4", "5"};
        this.A = null;
        this.B = 0;
        l(context, attributeSet);
    }

    public ViewPagerTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new String[]{"1", "2", "3", "4", "5"};
        this.A = null;
        this.B = 0;
        l(context, attributeSet);
    }
}
