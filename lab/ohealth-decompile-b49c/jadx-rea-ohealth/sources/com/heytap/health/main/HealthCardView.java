package com.heytap.health.main;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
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
import com.heytap.health.base.R$string;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$styleable;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes10.dex */
public class HealthCardView extends FrameLayout {
    public Drawable i;
    public String j;
    public String k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public float p;
    public float q;
    public ConstraintLayout r;
    public ImageView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public ImageView w;
    public TextView x;
    public FrameLayout y;

    public HealthCardView(@NonNull Context context) {
        this(context, null);
    }

    public final void a(Context context, TypedArray typedArray) {
        this.i = typedArray.getDrawable(R$styleable.health_common_card_view_health_logo);
        this.j = typedArray.getString(R$styleable.health_common_card_view_health_title);
        this.k = typedArray.getString(R$styleable.health_common_card_view_health_subtitle);
        this.l = typedArray.getBoolean(R$styleable.health_common_card_view_health_showLogo, true);
        this.m = typedArray.getBoolean(R$styleable.health_common_card_view_health_showDesc, false);
        this.n = typedArray.getColor(R$styleable.health_common_card_view_health_title_color, getResources().getColor(R$color.lib_base_color_text_black_F0));
        this.o = typedArray.getColor(R$styleable.health_common_card_view_health_subtitle_color, getResources().getColor(R$color.lib_base_color_text_black_4D));
        this.p = typedArray.getDimension(R$styleable.health_common_card_view_health_title_size, TypedValue.applyDimension(0, 14.0f, context.getResources().getDisplayMetrics()));
        this.q = typedArray.getDimension(R$styleable.health_common_card_view_health_subtitle_size, TypedValue.applyDimension(0, 12.0f, context.getResources().getDisplayMetrics()));
        View.inflate(getContext(), R$layout.health_card_view_common, this);
        this.r = (ConstraintLayout) findViewById(R$id.layout_card_view_root);
        this.s = (ImageView) findViewById(R$id.iv_card_view_logo);
        this.t = (TextView) findViewById(R$id.tv_card_view_title);
        this.u = (TextView) findViewById(R$id.tv_card_view_time);
        this.v = (TextView) findViewById(R$id.tv_card_view_subtitle);
        this.w = (ImageView) findViewById(R$id.tv_card_view_arrow);
        this.x = (TextView) findViewById(R$id.tv_card_view_description);
        this.y = (FrameLayout) findViewById(R$id.fl_card_view_custom);
        this.s.setImageDrawable(this.i);
        this.t.setText(this.j);
        this.v.setText(this.k);
        this.t.setTextColor(this.n);
        this.v.setTextColor(this.o);
        this.t.setTextSize(2, this.p);
        this.v.setTextSize(2, this.q);
        this.s.setVisibility(this.l ? 0 : 8);
        this.x.setVisibility(this.m ? 0 : 8);
        oth.a(jf8.a(), 16.0f);
        int iA = oth.a(jf8.a(), 22.0f);
        this.r.setPadding(0, iA, 0, iA);
        this.w.setImageResource(R$drawable.lib_base_ic_arrow_right);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        this.y.removeAllViews();
        this.y.addView(view);
    }

    public FrameLayout getFlCustomView() {
        return this.y;
    }

    public ImageView getIvLogo() {
        return this.s;
    }

    public TextView getTvDescription() {
        return this.x;
    }

    public TextView getTvSubTitle() {
        return this.v;
    }

    public TextView getTvTime() {
        return this.u;
    }

    public TextView getTvTitle() {
        return this.t;
    }

    public void setTime(long j) {
        this.u.setVisibility(0);
        if (op9.b(j, System.currentTimeMillis())) {
            this.u.setText(R$string.lib_base_chart_today);
        } else {
            this.u.setText(op9.d(j, "MMMd"));
        }
    }

    public HealthCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HealthCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public HealthCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.health_common_card_view, i2, i2);
        a(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }
}
