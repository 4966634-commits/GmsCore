package com.heytap.health.main.card.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import com.heytap.health.base.R$string;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.xg3;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public class HealthCommonCardView extends FrameLayout {
    public static final int t = Color.argb(255, 36, 36, 36);
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public FrameLayout m;
    public LinearLayout n;
    public RelativeLayout o;
    public ImageView p;
    public int q;
    public int r;
    public Integer s;

    public HealthCommonCardView(Context context) {
        super(context);
        this.s = null;
        b();
    }

    public String a(long j, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int year = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault()).toLocalDate().getYear() - LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().getYear();
        int iR = (int) ((h55.r(jCurrentTimeMillis) - h55.r(j)) / 86400000);
        return iR == 0 ? z ? getContext().getString(R$string.lib_base_chart_today) : op9.d(Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).withSecond(0).withNano(0).toInstant().toEpochMilli(), "HH:mm") : iR == 1 ? getContext().getString(com.heytap.health.health.impl.R$string.health_yesterday) : year != 0 ? op9.d(j, "yyyMMMd") : op9.d(j, "MMMd");
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        this.m.removeAllViews();
        this.m.addView(view);
    }

    public final void b() {
        View.inflate(getContext(), R$layout.health_common_base_card, this);
        this.i = (TextView) findViewById(R$id.tv_title);
        this.k = (TextView) findViewById(R$id.tv_extend);
        this.j = (TextView) findViewById(R$id.tv_tip1);
        this.l = (TextView) findViewById(R$id.tv_tip2);
        this.n = (LinearLayout) findViewById(R$id.lin_guide);
        this.m = (FrameLayout) findViewById(R$id.frame_layout);
        this.o = (RelativeLayout) findViewById(R$id.view_parent);
        this.p = (ImageView) findViewById(R$id.iv_bg);
        this.q = this.o.getLayoutParams().height;
        this.r = this.i.getLayoutParams().height;
        c();
    }

    public final void c() {
        ImageView imageView;
        if (ml0.o(getContext())) {
            Integer numA = xg3.a();
            f2b.c("GoogleFitCardView", "handleDarkBackGround() color = " + numA + "; mLastColor = " + this.s);
            if (numA == null || numA.equals(this.s) || (imageView = this.p) == null) {
                return;
            }
            Drawable background = imageView.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(numA.intValue());
                this.s = numA;
            }
        }
    }

    public void d(String str, String str2, String str3) {
        e(str, str2, str3, true);
    }

    public void e(String str, String str2, String str3, boolean z) {
        ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
        if (z) {
            layoutParams.height = oth.a(this.i.getContext(), 89.33f);
        } else {
            layoutParams.height = -2;
        }
        this.n.setLayoutParams(layoutParams);
        this.i.setText(str);
        this.n.setVisibility(0);
        this.j.setText(str2);
        this.l.setText(str3);
        this.k.setVisibility(8);
    }

    public void f(TextView textView, long j) {
        g(textView, j, false);
    }

    public void g(TextView textView, long j, boolean z) {
        String strA = a(j, z);
        if (textView == null || TextUtils.isEmpty(strA)) {
            return;
        }
        textView.setVisibility(0);
        textView.setText(strA);
    }

    public FrameLayout getFrameLayout() {
        return this.m;
    }

    public String getTitle() {
        return this.i.getText().toString();
    }

    public TextView getTvTime() {
        return (TextView) findViewById(R$id.tv_time);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f2b.c("HealthCommonCardView", "onAttachedToWindow()");
        c();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f2b.c("HealthCommonCardView", "onConfigurationChanged()");
        c();
    }

    public void setCustomHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
        layoutParams.height = oth.a(getContext(), i);
        this.o.setLayoutParams(layoutParams);
    }

    public void setDataModel(String str) {
        this.i.setText(str);
        this.n.setVisibility(8);
        this.k.setVisibility(8);
    }

    public void setExtendStr(String str) {
        this.k.setVisibility(0);
        this.k.setText(str);
    }

    public void setGuideModel(String str) {
        this.i.setText(str);
        this.j.setVisibility(0);
        this.j.setText(com.heytap.health.health.impl.R$string.health_no_data);
        this.k.setVisibility(8);
    }

    public void setMultilineTitle(boolean z) {
        int i = z ? Integer.MAX_VALUE : 1;
        if (this.i.getMaxLines() == i) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        layoutParams.height = z ? -2 : this.r;
        this.i.setMinimumHeight(z ? this.r : 0);
        this.i.setMaxLines(i);
        this.i.setLayoutParams(layoutParams);
        setMinimumHeight(z ? this.q : 0);
        ViewGroup.LayoutParams layoutParams2 = this.o.getLayoutParams();
        layoutParams2.height = z ? -1 : this.q;
        this.o.setLayoutParams(layoutParams2);
    }

    public void setTitleColor(int i) {
        this.i.setTextColor(getContext().getColor(i));
    }

    public void setTitleIcon(int i) {
        this.i.setCompoundDrawablePadding(oth.a(getContext(), 4.0f));
        Drawable drawable = AppCompatResources.getDrawable(getContext(), i);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getMinimumHeight());
        this.i.setCompoundDrawables(drawable, null, null, null);
    }

    public HealthCommonCardView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s = null;
        b();
    }

    public HealthCommonCardView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s = null;
        b();
    }
}
