package com.heytap.health.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.v9k;

/* loaded from: classes8.dex */
public class RecyclerTopLineView extends View {
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public ViewGroup.LayoutParams n;
    public int o;
    public int p;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            RecyclerTopLineView.this.d(i2);
        }
    }

    public RecyclerTopLineView(Context context) {
        this(context, null);
    }

    private void setScrollListener(RecyclerView recyclerView) {
        recyclerView.addOnScrollListener(new a());
    }

    public void b(Context context, RecyclerView recyclerView) {
        this.n = getLayoutParams();
        this.o = oth.e(context);
        setScrollListener(recyclerView);
    }

    public void c(Context context, RecyclerView recyclerView) {
        this.n = getLayoutParams();
        this.o = oth.e(context);
        setScrollListener(recyclerView);
    }

    public final void d(int i) {
        int i2 = this.p + i;
        this.p = i2;
        int i3 = this.j;
        if (i2 > i3) {
            this.i = i3 / 2;
        } else if (i2 < i3 / 2) {
            this.i = 0;
        } else {
            this.i = i2 - (i3 / 2);
        }
        this.m = this.i;
        setAlpha(Math.abs(r5) / (this.j / 2));
        int i4 = this.p;
        int i5 = this.j;
        if (i4 < i5) {
            this.i = 0;
        } else if (i4 > this.l) {
            this.i = i5 / 2;
        } else {
            this.i = i4 - i5;
        }
        this.m = this.i;
        ViewGroup.LayoutParams layoutParams = this.n;
        layoutParams.width = (int) (this.o - ((this.k * 2) * (1.0f - (Math.abs(r5) / (this.j / 2)))));
        setLayoutParams(layoutParams);
    }

    public RecyclerTopLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerTopLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = oth.a(v9k.a(), 100.0f);
        this.k = oth.a(v9k.a(), 24.0f);
        this.l = oth.a(v9k.a(), 150.0f);
        setForceDarkAllowed(false);
        ml0.o(context);
    }
}
