package com.heytap.health.operation.medal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.v9k;

/* loaded from: classes10.dex */
public class MedalScrollTopLineView extends View {
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public ViewGroup.LayoutParams n;
    public int o;
    public int p;

    public class a implements View.OnScrollChangeListener {
        public a() {
        }

        @Override // android.view.View.OnScrollChangeListener
        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            MedalScrollTopLineView.this.c(i2);
        }
    }

    public MedalScrollTopLineView(Context context) {
        super(context);
        this.i = 0;
        this.j = oth.a(v9k.a(), 100.0f);
        this.k = oth.a(v9k.a(), 24.0f);
        this.l = oth.a(v9k.a(), 150.0f);
    }

    private void setScrollListener(ScrollView scrollView) {
        scrollView.setOnScrollChangeListener(new a());
    }

    public void b(Context context, ScrollView scrollView) {
        this.n = getLayoutParams();
        this.o = oth.e(context);
        setScrollListener(scrollView);
    }

    public final void c(int i) {
        this.p = i;
        int i2 = this.j;
        if (i > i2) {
            this.i = i2 / 2;
        } else if (i < i2 / 2) {
            this.i = 0;
        } else {
            this.i = i - (i2 / 2);
        }
        this.m = this.i;
        setAlpha(Math.abs(r5) / (this.j / 2));
        int i3 = this.p;
        int i4 = this.j;
        if (i3 < i4) {
            this.i = 0;
        } else if (i3 > this.l) {
            this.i = i4 / 2;
        } else {
            this.i = i3 - i4;
        }
        this.m = this.i;
        ViewGroup.LayoutParams layoutParams = this.n;
        layoutParams.width = (int) (this.o - ((this.k * 2) * (1.0f - (Math.abs(r5) / (this.j / 2)))));
        setLayoutParams(layoutParams);
    }

    public MedalScrollTopLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 0;
        this.j = oth.a(v9k.a(), 100.0f);
        this.k = oth.a(v9k.a(), 24.0f);
        this.l = oth.a(v9k.a(), 150.0f);
    }

    public MedalScrollTopLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = oth.a(v9k.a(), 100.0f);
        this.k = oth.a(v9k.a(), 24.0f);
        this.l = oth.a(v9k.a(), 150.0f);
    }
}
