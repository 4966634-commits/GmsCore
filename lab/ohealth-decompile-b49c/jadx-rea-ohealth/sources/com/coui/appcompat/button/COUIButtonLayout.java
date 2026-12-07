package com.coui.appcompat.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.support.appcompat.R$styleable;
import com.support.button.R$dimen;

/* loaded from: classes9.dex */
public class COUIButtonLayout extends LinearLayout {
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public int p;

    public COUIButtonLayout(Context context) {
        super(context);
        this.k = false;
        this.l = false;
    }

    private void setPaddingHorizontal(int i) {
        if (i == 0) {
            i = getOrientation() == 0 ? this.m : this.n;
        }
        setPaddingRelative(i, getPaddingTop(), i, getPaddingBottom());
    }

    public final void a() {
        this.o = getOrientation();
        this.m = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_btn_margin);
        this.n = getResources().getDimensionPixelSize(R$dimen.coui_horizontal_single_btn_margin);
    }

    public int getMaxHeight() {
        return this.j;
    }

    public int getMaxWidth() {
        return this.i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.p;
        if (i3 <= 0 || !(mode == Integer.MIN_VALUE || mode == 1073741824)) {
            this.i = View.MeasureSpec.getSize(i);
        } else {
            int iMin = Math.min(i3, View.MeasureSpec.getSize(i));
            this.i = iMin;
            i = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        }
        this.j = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }

    public void setHorizontalLayoutPadding(int i) {
        this.m = i;
        if (getOrientation() == 0) {
            setPaddingHorizontal(this.m);
        }
    }

    public void setLimitHeight(boolean z) {
        this.k = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        super.setOrientation(i);
        if (this.o != i) {
            setPaddingHorizontal(0);
            this.o = i;
        }
    }

    public void setVerticalLayoutPadding(int i) {
        this.n = i;
        if (getOrientation() == 1) {
            setPaddingHorizontal(this.n);
        }
    }

    public COUIButtonLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = false;
        this.l = false;
        a();
        if (getContext() != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIButtonLayout);
            this.m = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_horizontalLayoutPadding, this.m);
            this.n = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_verticalLayoutPadding, this.n);
            this.p = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButtonLayout_couiLimitMaxWidth, this.p);
            typedArrayObtainStyledAttributes.recycle();
        }
        setPaddingHorizontal(0);
    }
}
