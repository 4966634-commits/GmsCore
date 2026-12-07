package com.coui.appcompat.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.coui.appcompat.viewpager.COUIViewPager2.f.a;
import com.coui.appcompat.viewpager.COUIViewPager2.f.b;
import com.oplus.aiunit.vision.ed2;
import com.oplus.aiunit.vision.fd2;
import com.oplus.aiunit.vision.kd2;
import com.oplus.aiunit.vision.xg2;
import com.support.dialog.R$dimen;
import com.support.dialog.R$string;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Objects;

/* loaded from: classes9.dex */
public class COUIGuideLayoutContentView extends LinearLayout {
    public final c i;
    public COUIViewPager2 j;
    public COUIPageIndicator k;
    public com.coui.appcompat.dialog.a l;
    public ImageHeightStyle m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;

    public enum ImageHeightStyle {
        DEFAULT(328),
        HEIGHT_240DP(240);

        private final int mHeightDp;

        ImageHeightStyle(int i) {
            this.mHeightDp = i;
        }

        public int getHeightDp() {
            return this.mHeightDp;
        }
    }

    public class a implements c {
        public a() {
        }

        @Override // com.coui.appcompat.dialog.COUIGuideLayoutContentView.c
        public void a() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
            COUIGuideLayoutContentView.this.j.s(COUIGuideLayoutContentView.this.j.getCurrentItem() + 1, true);
        }
    }

    public class b extends ViewPager2.OnPageChangeCallback {
        public b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
            COUIGuideLayoutContentView.this.k.q(i);
            COUIGuideLayoutContentView.this.l.m(i);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            COUIGuideLayoutContentView.this.k.r(i, f, i2);
            COUIGuideLayoutContentView.this.l.n(i, f, i2);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            super.onPageSelected(i);
            COUIGuideLayoutContentView.this.k.s(i);
            COUIGuideLayoutContentView.this.l.o(i);
        }
    }

    public interface c {
        default void a() {
        }

        default void b() {
        }

        default void c() {
        }
    }

    public COUIGuideLayoutContentView(@NonNull Context context) {
        this(context, null);
    }

    private void setDefaultButtonText(int i) throws Resources.NotFoundException {
        String string = getResources().getString(R$string.coui_guide_dialog_skip_text);
        String string2 = getResources().getString(R$string.coui_guide_dialog_next_text);
        String string3 = getResources().getString(R$string.coui_guide_dialog_known_text);
        if (i <= 1) {
            this.l.h().B(string3);
            this.l.h().setText(string3);
            this.l.p(1);
        } else {
            this.l.i().setText(string);
            this.l.h().z(string2);
            this.l.h().B(string3);
            this.l.h().setText(string2);
            this.l.p(0);
        }
    }

    public void addButtonClickListener(@NonNull c cVar) {
        this.l.addButtonClickListener(cVar);
    }

    public COUIViewPager2.f d() {
        new kd2();
        xg2 xg2Var = new xg2(0.6000000238418579d, AudioStats.AUDIO_AMPLITUDE_NONE);
        COUIViewPager2.f fVar = new COUIViewPager2.f();
        COUIViewPager2.f.b bVar = fVar.new b(650, xg2Var);
        return fVar.e(bVar).d(fVar.new a(500, 1000, xg2Var, 2500.0f, 6000, 2.0f));
    }

    public final void e() throws Resources.NotFoundException {
        int dimensionPixelSize;
        RecyclerView.Adapter adapter = this.j.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        this.k.setDotsCount(itemCount);
        COUIPageIndicator cOUIPageIndicator = this.k;
        final COUIViewPager2 cOUIViewPager2 = this.j;
        Objects.requireNonNull(cOUIViewPager2);
        cOUIPageIndicator.setOnDotClickListener(new COUIPageIndicator.a() { // from class: com.oplus.aiunit.vision.dd2
            @Override // com.coui.appcompat.indicator.COUIPageIndicator.a
            public final void a(int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
                cOUIViewPager2.setCurrentItem(i);
            }
        });
        this.l.q(itemCount);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
        if (layoutParams != null) {
            if (itemCount <= 1) {
                this.j.setUserInputEnabled(false);
                this.k.setVisibility(8);
                dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_single_bottom);
            } else {
                this.j.setUserInputEnabled(true);
                this.k.setVisibility(0);
                dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_bottom);
            }
            layoutParams.setMargins(0, 0, 0, dimensionPixelSize);
            this.j.setLayoutParams(layoutParams);
        }
        if (this.r) {
            return;
        }
        setDefaultButtonText(itemCount);
    }

    public final void f() throws Resources.NotFoundException {
        setOrientation(1);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_padding_horizontal);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_viewpager2_margin_bottom);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_indicator_margin_bottom);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_margin_bottom);
        COUIViewPager2 cOUIViewPager2 = new COUIViewPager2(getContext());
        this.j = cOUIViewPager2;
        cOUIViewPager2.setClickable(false);
        this.j.setAnimationConfig(d());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams.setMargins(0, 0, 0, dimensionPixelSize2);
        addView(this.j, layoutParams);
        COUIPageIndicator cOUIPageIndicator = new COUIPageIndicator(getContext());
        this.k = cOUIPageIndicator;
        cOUIPageIndicator.setIsClickable(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, 0, 0, dimensionPixelSize3);
        layoutParams2.gravity = 1;
        addView(this.k, layoutParams2);
        com.coui.appcompat.dialog.a aVar = new com.coui.appcompat.dialog.a(getContext());
        this.l = aVar;
        aVar.setClipToPadding(false);
        this.l.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        this.l.setNextButtonClickListener(this.i);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 0, 0, dimensionPixelSize4);
        addView(this.l, layoutParams3);
    }

    public final void g() {
        this.j.setClickable(false);
        this.j.p(new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeButtonClickListener(this.i);
    }

    public void removeButtonClickListener(@NonNull c cVar) {
        this.l.removeButtonClickListener(cVar);
    }

    public void setButtonText(@NonNull CharSequence charSequence) {
        this.r = true;
        this.l.h().B(charSequence);
        this.l.h().setText(charSequence);
        this.l.p(1);
    }

    public void setGuidePages(@NonNull List<fd2> list) throws Resources.NotFoundException {
        ed2 ed2Var = new ed2(getContext(), list);
        ed2Var.w(this.n, this.o, this.p, this.q);
        ed2Var.v(this.m.getHeightDp());
        setViewPagerAdapter(ed2Var);
    }

    public void setImageHeightStyle(@NonNull ImageHeightStyle imageHeightStyle) {
        this.m = imageHeightStyle;
        COUIViewPager2 cOUIViewPager2 = this.j;
        RecyclerView.Adapter adapter = cOUIViewPager2 != null ? cOUIViewPager2.getAdapter() : null;
        if (adapter instanceof ed2) {
            ((ed2) adapter).v(imageHeightStyle.getHeightDp());
        }
    }

    public void setViewPagerAdapter(@NonNull RecyclerView.Adapter<?> adapter) throws Resources.NotFoundException {
        this.j.setAdapter(adapter);
        if (adapter instanceof ed2) {
            ((ed2) adapter).v(this.m.getHeightDp());
        }
        e();
    }

    public COUIGuideLayoutContentView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIGuideLayoutContentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.i = new a();
        this.m = ImageHeightStyle.DEFAULT;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = false;
        f();
        g();
    }
}
