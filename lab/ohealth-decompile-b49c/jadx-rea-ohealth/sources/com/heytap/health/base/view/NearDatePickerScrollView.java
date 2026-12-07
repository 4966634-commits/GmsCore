package com.heytap.health.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.coui.appcompat.picker.COUIDatePicker;

/* loaded from: classes8.dex */
public class NearDatePickerScrollView extends ScrollView {
    public COUIDatePicker i;

    public NearDatePickerScrollView(Context context) {
        super(context);
        this.i = null;
    }

    public final COUIDatePicker a(View view) {
        if (view instanceof COUIDatePicker) {
            return (COUIDatePicker) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            COUIDatePicker cOUIDatePickerA = a(viewGroup.getChildAt(i));
            if (cOUIDatePickerA != null) {
                return cOUIDatePickerA;
            }
        }
        return null;
    }

    public final boolean b(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return i2 >= i4 && i2 <= view.getMeasuredHeight() + i4 && i >= i3 && i <= view.getMeasuredWidth() + i3;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.i == null) {
            this.i = a(this);
        }
        if (b(this.i, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public NearDatePickerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = null;
    }

    public NearDatePickerScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = null;
    }
}
