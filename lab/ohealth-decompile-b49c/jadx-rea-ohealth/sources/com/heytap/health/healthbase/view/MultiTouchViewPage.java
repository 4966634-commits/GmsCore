package com.heytap.health.healthbase.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class MultiTouchViewPage extends ViewPager {
    public MultiTouchViewPage(@NonNull Context context) {
        super(context);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            f2b.g("MultiTouchViewPage", "onInterceptTouchEvent:" + e.toString());
            return false;
        }
    }

    public MultiTouchViewPage(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
