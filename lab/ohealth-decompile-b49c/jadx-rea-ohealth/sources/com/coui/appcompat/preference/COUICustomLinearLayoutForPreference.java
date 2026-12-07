package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUICustomLinearLayoutForPreference extends LinearLayout {
    public View i;
    public View j;
    public View k;
    public String l;
    public int m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public int t;

    public COUICustomLinearLayoutForPreference(Context context) {
        this(context, null);
    }

    public final void a(int i, int i2) {
        COUICustomLinearLayoutForPreference cOUICustomLinearLayoutForPreference;
        int iMax;
        int iG;
        int iE;
        int iMin;
        int iMin2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), View.MeasureSpec.getMode(i));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom(), View.MeasureSpec.getMode(i2));
        if (this.i.getVisibility() != 8) {
            cOUICustomLinearLayoutForPreference = this;
            cOUICustomLinearLayoutForPreference.measureChildWithMargins(this.i, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(cOUICustomLinearLayoutForPreference.i.getMeasuredHeight(), 0);
        } else {
            cOUICustomLinearLayoutForPreference = this;
            cOUICustomLinearLayoutForPreference.measureChild(cOUICustomLinearLayoutForPreference.i, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            iMax = 0;
        }
        if (cOUICustomLinearLayoutForPreference.j.getVisibility() != 8) {
            cOUICustomLinearLayoutForPreference.measureChildWithMargins(cOUICustomLinearLayoutForPreference.j, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(cOUICustomLinearLayoutForPreference.j.getMeasuredHeight(), iMax);
        } else {
            cOUICustomLinearLayoutForPreference.measureChild(cOUICustomLinearLayoutForPreference.j, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        if (cOUICustomLinearLayoutForPreference.k.getVisibility() != 8) {
            cOUICustomLinearLayoutForPreference.measureChildWithMargins(cOUICustomLinearLayoutForPreference.k, iMakeMeasureSpec, 0, iMakeMeasureSpec2, 0);
            iMax = Math.max(cOUICustomLinearLayoutForPreference.k.getMeasuredHeight(), iMax);
        } else {
            cOUICustomLinearLayoutForPreference.measureChild(cOUICustomLinearLayoutForPreference.k, View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        }
        int paddingLeft = cOUICustomLinearLayoutForPreference.getPaddingLeft();
        int measuredWidth = cOUICustomLinearLayoutForPreference.getMeasuredWidth() - cOUICustomLinearLayoutForPreference.getPaddingRight();
        int i3 = measuredWidth - paddingLeft;
        if (cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.i) + cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.j) + cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.k) > i3) {
            if (cOUICustomLinearLayoutForPreference.o) {
                iG = cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.k);
                iE = cOUICustomLinearLayoutForPreference.e(cOUICustomLinearLayoutForPreference.k);
            } else {
                iG = cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.i);
                iE = cOUICustomLinearLayoutForPreference.e(cOUICustomLinearLayoutForPreference.i);
            }
            int i4 = iG - iE;
            int i5 = cOUICustomLinearLayoutForPreference.m;
            if (i4 >= i5) {
                i4 = i5;
            }
            if (cOUICustomLinearLayoutForPreference.o) {
                iMin2 = Math.min(cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.i), (i3 - (i4 + cOUICustomLinearLayoutForPreference.e(cOUICustomLinearLayoutForPreference.k))) - cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.j));
                iMin = measuredWidth - Math.max(measuredWidth - cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.k), (paddingLeft + iMin2) + cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.j));
            } else {
                iMin = Math.min(cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.k), (i3 - (i4 + cOUICustomLinearLayoutForPreference.e(cOUICustomLinearLayoutForPreference.i))) - cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.j));
                iMin2 = Math.min(cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.i), (i3 - iMin) - cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.j));
            }
            int iG2 = cOUICustomLinearLayoutForPreference.g(cOUICustomLinearLayoutForPreference.j);
            if (cOUICustomLinearLayoutForPreference.i.getVisibility() != 8) {
                View view = cOUICustomLinearLayoutForPreference.i;
                cOUICustomLinearLayoutForPreference.j(view, iMin2 - cOUICustomLinearLayoutForPreference.e(view));
                iMax = Math.max(cOUICustomLinearLayoutForPreference.i.getMeasuredHeight(), iMax);
            }
            if (cOUICustomLinearLayoutForPreference.j.getVisibility() != 8) {
                View view2 = cOUICustomLinearLayoutForPreference.j;
                cOUICustomLinearLayoutForPreference.j(view2, iG2 - cOUICustomLinearLayoutForPreference.e(view2));
                iMax = Math.max(cOUICustomLinearLayoutForPreference.j.getMeasuredHeight(), iMax);
            }
            if (cOUICustomLinearLayoutForPreference.k.getVisibility() != 8) {
                View view3 = cOUICustomLinearLayoutForPreference.k;
                cOUICustomLinearLayoutForPreference.j(view3, iMin - cOUICustomLinearLayoutForPreference.e(view3));
                iMax = Math.max(cOUICustomLinearLayoutForPreference.k.getMeasuredHeight(), iMax);
            }
            cOUICustomLinearLayoutForPreference.setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec(iMax + cOUICustomLinearLayoutForPreference.getPaddingTop() + cOUICustomLinearLayoutForPreference.getPaddingBottom(), View.MeasureSpec.getMode(i2)));
        }
    }

    public final int b(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    public final int c(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
        }
        return 0;
    }

    public final int d(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
        }
        return 0;
    }

    public final int e(View view) {
        if (view.getVisibility() != 8) {
            return ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    public final int f(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        }
        return 0;
    }

    public final int g(View view) {
        if (view.getVisibility() != 8) {
            return view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
        }
        return 0;
    }

    public final void h(Context context, AttributeSet attributeSet, int i) {
        setOrientation(0);
        this.p = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_noassignment);
        this.q = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_reddot_margin_end_in_right_hasassignment);
        this.r = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_title_margin_end_in_right);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICustomLinearLayoutForPreference, i, 0);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICustomLinearLayoutForPreference_couiMessageLayoutMarginEnd, 0);
        this.n = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiBStickToC, this.n);
        this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiAHavePriority, this.o);
        this.s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICustomLinearLayoutForPreference_couiMarginEndOfA, this.s);
        typedArrayObtainStyledAttributes.recycle();
        this.m = context.getResources().getDimensionPixelSize(R$dimen.assignment_in_right_low_priority_min_width);
    }

    public final boolean i() {
        return getLayoutDirection() == 1;
    }

    public final void j(View view, int i) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final boolean k() {
        boolean z;
        View view;
        View view2;
        View view3 = this.j;
        if (view3 == null || view3.getVisibility() != 0) {
            z = false;
        } else {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.j.getLayoutParams();
            View view4 = this.k;
            if (view4 == null || view4.getVisibility() != 0) {
                int marginEnd = layoutParams.getMarginEnd();
                int i = this.p;
                if (marginEnd != i) {
                    layoutParams.setMarginEnd(i);
                    this.j.setLayoutParams(layoutParams);
                    z = true;
                }
                z = false;
            } else {
                int marginEnd2 = layoutParams.getMarginEnd();
                int i2 = this.q;
                if (marginEnd2 != i2) {
                    layoutParams.setMarginEnd(i2);
                    this.j.setLayoutParams(layoutParams);
                    z = true;
                }
                z = false;
            }
        }
        if (this.s && (view = this.i) != null && view.getVisibility() == 0) {
            View view5 = this.j;
            if ((view5 == null || view5.getVisibility() != 0) && ((view2 = this.k) == null || view2.getVisibility() != 0)) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.i.getLayoutParams();
                int marginEnd3 = layoutParams2.getMarginEnd();
                int i3 = this.t;
                if (marginEnd3 != i3) {
                    layoutParams2.setMarginEnd(i3);
                    this.i.setLayoutParams(layoutParams2);
                    return true;
                }
            } else {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.i.getLayoutParams();
                int marginEnd4 = layoutParams3.getMarginEnd();
                int i4 = this.r;
                if (marginEnd4 != i4) {
                    layoutParams3.setMarginEnd(i4);
                    this.i.setLayoutParams(layoutParams3);
                    return true;
                }
            }
        }
        return z;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iG;
        int iG2;
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int measuredHeight = (getMeasuredHeight() - getPaddingBottom()) - paddingTop;
        int iF = ((measuredHeight - f(this.i)) / 2) + paddingTop;
        int iF2 = ((measuredHeight - f(this.k)) / 2) + paddingTop;
        int iF3 = paddingTop + ((measuredHeight - f(this.j)) / 2);
        if (i()) {
            int iG3 = measuredWidth - g(this.i);
            iG = this.n ? g(this.k) + paddingLeft : iG3 - g(this.j);
            iG2 = paddingLeft;
            paddingLeft = iG3;
        } else {
            iG2 = measuredWidth - g(this.k);
            iG = this.n ? iG2 - g(this.j) : g(this.i) + paddingLeft;
        }
        View view = this.i;
        view.layout(c(view) + paddingLeft, d(this.i) + iF, ((paddingLeft + c(this.i)) + g(this.i)) - e(this.i), ((iF + d(this.i)) + f(this.i)) - b(this.i));
        View view2 = this.k;
        view2.layout(c(view2) + iG2, d(this.k) + iF2, ((iG2 + c(this.k)) + g(this.k)) - e(this.k), ((iF2 + d(this.k)) + f(this.k)) - b(this.k));
        View view3 = this.j;
        view3.layout(c(view3) + iG, d(this.j) + iF3, ((iG + c(this.j)) + g(this.j)) - e(this.j), ((iF3 + d(this.j)) + f(this.j)) - b(this.j));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i = getChildAt(0);
        this.j = getChildAt(1);
        this.k = getChildAt(2);
        if (k()) {
            super.onMeasure(i, i2);
        }
        a(i, i2);
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICustomLinearLayoutForPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = "COUICustomLinearLayout";
        this.n = true;
        this.o = true;
        this.s = true;
        h(context, attributeSet, i);
    }
}
