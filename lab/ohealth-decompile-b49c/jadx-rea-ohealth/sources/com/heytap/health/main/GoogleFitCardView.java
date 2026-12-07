package com.heytap.health.main;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$styleable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.xg3;

/* loaded from: classes10.dex */
public class GoogleFitCardView extends FrameLayout {
    public ConstraintLayout i;
    public ImageView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public FrameLayout o;
    public Integer p;

    public GoogleFitCardView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Context context, TypedArray typedArray) {
        Drawable drawable = typedArray.getDrawable(R$styleable.health_common_card_view_health_logo);
        String string = typedArray.getString(R$styleable.health_common_card_view_health_title);
        String string2 = typedArray.getString(R$styleable.health_common_card_view_health_subtitle);
        boolean z = typedArray.getBoolean(R$styleable.health_common_card_view_health_showLogo, true);
        boolean z2 = typedArray.getBoolean(R$styleable.health_common_card_view_health_showDesc, false);
        int color = typedArray.getColor(R$styleable.health_common_card_view_health_title_color, getResources().getColor(R$color.lib_base_color_text_black_F0));
        int color2 = typedArray.getColor(R$styleable.health_common_card_view_health_subtitle_color, getResources().getColor(R$color.lib_base_color_text_black_4D));
        float dimension = typedArray.getDimension(R$styleable.health_common_card_view_health_title_size, TypedValue.applyDimension(0, 14.0f, context.getResources().getDisplayMetrics()));
        float dimension2 = typedArray.getDimension(R$styleable.health_common_card_view_health_subtitle_size, TypedValue.applyDimension(0, 12.0f, context.getResources().getDisplayMetrics()));
        View.inflate(getContext(), R$layout.health_card_view_google_fit, this);
        this.i = (ConstraintLayout) findViewById(R$id.layout_card_view_root);
        this.j = (ImageView) findViewById(R$id.iv_card_view_logo);
        this.k = (TextView) findViewById(R$id.tv_card_view_title);
        this.l = (TextView) findViewById(R$id.tv_card_view_subtitle);
        this.m = (ImageView) findViewById(R$id.tv_card_view_arrow);
        this.n = (TextView) findViewById(R$id.tv_card_view_description);
        this.o = (FrameLayout) findViewById(R$id.fl_card_view_custom);
        this.j.setImageDrawable(drawable);
        this.k.setText(string);
        this.l.setText(string2);
        this.k.setTextColor(color);
        this.l.setTextColor(color2);
        this.k.setTextSize(2, dimension);
        this.l.setTextSize(2, dimension2);
        this.j.setVisibility(z ? 0 : 8);
        this.n.setVisibility(z2 ? 0 : 8);
        this.m.setImageResource(R$drawable.lib_base_ic_arrow_right);
        b();
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        this.o.removeAllViews();
        this.o.addView(view);
    }

    public final void b() {
        ConstraintLayout constraintLayout;
        if (ml0.o(getContext())) {
            Integer numA = xg3.a();
            f2b.c("GoogleFitCardView", "handleDarkBackGround() color = " + numA + "; mLastColor = " + this.p);
            if (numA == null || numA.equals(this.p) || (constraintLayout = this.i) == null) {
                return;
            }
            Drawable background = constraintLayout.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(numA.intValue());
                this.p = numA;
            }
        }
    }

    public FrameLayout getFlCustomView() {
        return this.o;
    }

    public ImageView getIvLogo() {
        return this.j;
    }

    public TextView getTvDescription() {
        return this.n;
    }

    public TextView getTvSubTitle() {
        return this.l;
    }

    public TextView getTvTitle() {
        return this.k;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        b();
    }

    public GoogleFitCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GoogleFitCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public GoogleFitCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.p = null;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.health_common_card_view, i2, i2);
        a(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}
