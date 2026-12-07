package com.heytap.health.statement.userset;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes11.dex */
public class ViewTopMarginSetter {
    private List<WeakReference<View>> mViews;

    private void ensureList() {
        if (this.mViews == null) {
            this.mViews = new ArrayList();
        }
    }

    public static String getPropertyName() {
        return "topMargin";
    }

    public static int getViewTopMargin(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        }
        return 0;
    }

    public static void setViewTopMargin(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i;
        view.setLayoutParams(marginLayoutParams);
    }

    public ViewTopMarginSetter addView(View view) {
        ensureList();
        this.mViews.add(new WeakReference<>(view));
        return this;
    }

    public int getTopMargin() {
        List<WeakReference<View>> list = this.mViews;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        for (WeakReference<View> weakReference : this.mViews) {
            if (weakReference != null && weakReference.get() != null) {
                return getViewTopMargin(weakReference.get());
            }
        }
        return 0;
    }

    public void setTopMargin(int i) {
        List<WeakReference<View>> list = this.mViews;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (WeakReference<View> weakReference : this.mViews) {
            if (weakReference != null && weakReference.get() != null) {
                setViewTopMargin(weakReference.get(), i);
            }
        }
    }
}
