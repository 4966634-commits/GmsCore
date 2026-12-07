package com.heytap.health.menstrual_period.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
import java.util.Arrays;

/* loaded from: classes10.dex */
public class SingleTabLayout extends FrameLayout {
    public int A;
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
    public c y;
    public float[] z;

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
            SingleTabLayout.this.A--;
        }
    }

    public interface b {
    }

    public static class c extends ViewPager2.OnPageChangeCallback implements ViewPager.OnPageChangeListener {
        public final WeakReference<SingleTabLayout> i;

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            if (this.i.get() == null) {
                return;
            }
            if (this.i.get().A > 0) {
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

        public c(SingleTabLayout singleTabLayout) {
            this.i = new WeakReference<>(singleTabLayout);
        }
    }

    public SingleTabLayout(@NonNull Context context) {
        super(context);
        this.o = new String[]{"1", "2", "3", "4", "5"};
        this.z = null;
        this.A = 0;
        j(context, null);
    }

    public int getCurrentPosition() {
        return this.r;
    }

    public View h(@NonNull Context context) {
        this.t = new ImageView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.m, (int) this.n);
        layoutParams.gravity = 16;
        this.t.setLayoutParams(layoutParams);
        this.t.setForceDarkAllowed(false);
        this.t.setImageDrawable(this.l);
        return this.t;
    }

    public final float i(float f) {
        this.z = new float[this.o.length];
        float measuredWidth = (this.s.getMeasuredWidth() * 1.0f) / this.o.length;
        for (int i = 0; i < this.o.length; i++) {
            this.z[i] = (i * measuredWidth) + ((measuredWidth - this.t.getMeasuredWidth()) / 2.0f) + getPaddingStart();
        }
        int i2 = 1;
        if (this.z.length < 1) {
            return -1.0f;
        }
        f2b.c("ViewpagerTabLayout", "getNearestStandardX sliderX:" + Arrays.toString(this.z));
        float fAbs = Math.abs(this.z[0] - f);
        float f2 = this.z[0];
        while (true) {
            float[] fArr = this.z;
            if (i2 >= fArr.length) {
                f2b.c("ViewpagerTabLayout", "getNearestStandardX nowX:" + f2 + ",eventX:" + f);
                return f2;
            }
            float fAbs2 = Math.abs(fArr[i2] - f);
            if (fAbs2 < fAbs) {
                f2 = this.z[i2];
                fAbs = fAbs2;
            }
            i2++;
        }
    }

    public void j(@NonNull Context context, AttributeSet attributeSet) {
        this.y = new c();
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
        addView(h(context));
        this.s = new LinearLayoutCompat(context);
        this.s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.s.setGravity(16);
        this.s.setOrientation(0);
        addView(this.s);
        m();
    }

    public final void k(View view) throws Resources.NotFoundException {
        if (view.getTag() instanceof Integer) {
            this.A++;
            int iIntValue = ((Integer) view.getTag()).intValue();
            View childAt = this.s.getChildAt(this.r);
            this.r = iIntValue;
            float fI = i(view.getLeft() + getPaddingStart());
            f2b.c("ViewpagerTabLayout", "itemClick view.getLeft:" + view.getLeft() + ",sliderX:" + Arrays.toString(this.z));
            this.t.animate().setDuration((long) jf8.a().getResources().getInteger(R$integer.lib_base_home_card_animate_common_time)).x(fI).setListener(new a(childAt, view));
            pqc.a().a("moduleid", 1).a("position1", Integer.valueOf(this.r + 1)).b();
            ViewPager viewPager = this.p;
            if (viewPager != null) {
                viewPager.setCurrentItem(this.r, false);
                return;
            }
            ViewPager2 viewPager2 = this.q;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(this.r, false);
            }
        }
    }

    public void l(int i, boolean z) throws Resources.NotFoundException {
        this.r = i;
        this.w = i;
        m();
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

    public void m() {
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
            textView.setSelected(i == this.r);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nli
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    this.i.k(view);
                }
            });
            this.s.addView(textView);
            i++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        String[] strArr = this.o;
        if (strArr != null && strArr.length > 0) {
            float measuredWidth = (this.s.getMeasuredWidth() * 1.0f) / this.o.length;
            this.t.setX((this.w * measuredWidth) + ((measuredWidth - this.t.getMeasuredWidth()) / 2.0f) + getPaddingStart() + (this.x * measuredWidth));
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setCurrentPosition(int i) throws Resources.NotFoundException {
        l(i, true);
    }

    public void setItemClickListener(b bVar) {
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
        m();
    }

    public SingleTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = new String[]{"1", "2", "3", "4", "5"};
        this.z = null;
        this.A = 0;
        j(context, attributeSet);
    }

    public SingleTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new String[]{"1", "2", "3", "4", "5"};
        this.z = null;
        this.A = 0;
        j(context, attributeSet);
    }
}
