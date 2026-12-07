package com.heytap.health.base.view.exceptionview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$layout;
import com.heytap.health.base.R$styleable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.r17;

/* loaded from: classes8.dex */
public class DevicePageLayout extends FrameLayout {
    public View i;
    public View j;
    public View k;
    public View l;
    public TextView m;
    public ImageView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public hgd r;
    public DevicePageType s;
    public r17 t;
    public long u;
    public long v;

    public DevicePageLayout(@NonNull Context context) {
        this(context, null);
    }

    private void setExceptionPage(r17 r17Var) {
        if (r17Var == null) {
            f2b.c("DevicePageLayout", "[setExceptionPage] bean is empty, pageType is " + this.s);
            return;
        }
        this.n.setImageResource(r17Var.a());
        this.o.setText(r17Var.c());
        this.p.setText(r17Var.b());
        this.q.setVisibility(r17Var.d() ? 0 : 8);
        Object drawable = this.n.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    private void setExceptionView(DevicePageType devicePageType) {
        r17 exceptionPageBean = DevicePageType.getExceptionPageBean(devicePageType);
        r17 r17Var = this.t;
        if (r17Var != null && devicePageType == DevicePageType.CUSTOM) {
            exceptionPageBean = r17Var;
        }
        setExceptionPage(exceptionPageBean);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        addView(view, 1);
        this.j = view;
        setCurrentPageType(this.s);
        f2b.c("DevicePageLayout", "addView view " + view);
    }

    public final void b() {
        LayoutInflater.from(getContext()).inflate(R$layout.lib_base_view_exception_page, (ViewGroup) this, true);
        this.k = findViewById(R$id.cl_exception);
        this.l = findViewById(R$id.cl_load);
        this.n = (ImageView) findViewById(R$id.iv_exception_image);
        this.o = (TextView) findViewById(R$id.tv_exception_title);
        this.p = (TextView) findViewById(R$id.tv_exception_tips);
        TextView textView = (TextView) findViewById(R$id.cb_retry);
        this.q = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x06
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.d(view);
            }
        });
        this.m = (TextView) findViewById(R$id.tv_loading_tips);
    }

    public final void c(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.lib_base_DevicePageLayout, i, 0);
        this.s = DevicePageType.forNumber(typedArrayObtainStyledAttributes.getInt(R$styleable.lib_base_DevicePageLayout_lib_base_exception_type, 1));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void d(View view) {
        if (this.v > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.u) < this.v) {
                return;
            } else {
                this.u = jCurrentTimeMillis;
            }
        }
        if (this.r != null) {
            h(!r7.e3(this));
        }
    }

    public void f(hgd hgdVar, long j) {
        this.r = hgdVar;
        this.v = j;
    }

    public final void g(boolean z) {
        View view;
        if (this.i == null || (view = this.j) == null) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
        this.i.setVisibility(z ? 8 : 0);
    }

    public DevicePageType getCurrentPageType() {
        return this.s;
    }

    public final void h(boolean z) {
        this.k.setVisibility(z ? 0 : 8);
        this.l.setVisibility(z ? 8 : 0);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        f2b.c("DevicePageLayout", "onFinishInflate childCount " + childCount);
        if (childCount > 2) {
            throw new RuntimeException("child view cannot over one item.if child view is over one item,and should put into parent view container");
        }
        this.i = getChildAt(0);
        if (childCount > 1) {
            this.j = getChildAt(1);
        }
        setCurrentPageType(this.s);
    }

    public void setCurrentPageType(DevicePageType devicePageType) {
        f2b.c("DevicePageLayout", "setCurrentPageType currentPageType  = " + devicePageType);
        this.s = devicePageType;
        g(devicePageType == DevicePageType.NORMAL);
        h(this.s != DevicePageType.LOADING);
        setExceptionView(devicePageType);
    }

    public void setCustomExceptionBean(r17 r17Var) {
        this.t = r17Var;
    }

    public void setExceptionImage(int i) {
        this.n.setImageResource(i);
    }

    public void setExceptionTips(String str) {
        this.p.setText(str);
    }

    public void setExceptionTipsVisibility(int i) {
        this.p.setVisibility(i);
    }

    public void setExceptionTitle(String str) {
        this.o.setText(str);
    }

    public void setLoadingTips(String str) {
        this.m.setText(str);
    }

    public void setOnRetryListener(hgd hgdVar) {
        this.r = hgdVar;
        this.v = 0L;
    }

    public void setRetryBtnVisibility(boolean z) {
        this.q.setVisibility(z ? 0 : 8);
    }

    public DevicePageLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DevicePageLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context, attributeSet, i);
        b();
    }
}
