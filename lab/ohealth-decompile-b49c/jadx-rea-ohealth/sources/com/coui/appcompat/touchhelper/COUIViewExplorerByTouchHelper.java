package com.coui.appcompat.touchhelper;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import java.util.List;

/* loaded from: classes9.dex */
public class COUIViewExplorerByTouchHelper extends ExploreByTouchHelper {
    public final Rect i;
    public View j;
    public a k;

    public interface a {
        void a(int i, Rect rect);

        CharSequence b(int i);

        int c();

        void d(int i, int i2, boolean z);

        int e(float f, float f2);

        int f();

        CharSequence getClassName();

        int getCurrentPosition();
    }

    public COUIViewExplorerByTouchHelper(View view) {
        super(view);
        this.i = new Rect();
        this.k = null;
        this.j = view;
    }

    public final void a(int i, Rect rect) {
        if (i < 0 || i >= this.k.f()) {
            return;
        }
        this.k.a(i, rect);
    }

    public void b(a aVar) {
        this.k = aVar;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public int getVirtualViewAt(float f, float f2) {
        int iE = this.k.e(f, f2);
        if (iE >= 0) {
            return iE;
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public void getVisibleVirtualViews(List<Integer> list) {
        for (int i = 0; i < this.k.f(); i++) {
            list.add(Integer.valueOf(i));
        }
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (i2 != 16) {
            return false;
        }
        this.k.d(i, 16, false);
        return true;
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.setContentDescription(this.k.b(i));
    }

    @Override // androidx.customview.widget.ExploreByTouchHelper
    public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        a(i, this.i);
        accessibilityNodeInfoCompat.setContentDescription(this.k.b(i));
        accessibilityNodeInfoCompat.setBoundsInParent(this.i);
        if (this.k.getClassName() != null) {
            accessibilityNodeInfoCompat.setClassName(this.k.getClassName());
        }
        accessibilityNodeInfoCompat.addAction(16);
        if (i == this.k.getCurrentPosition()) {
            accessibilityNodeInfoCompat.setSelected(true);
        }
        if (i == this.k.c()) {
            accessibilityNodeInfoCompat.setEnabled(false);
        }
    }
}
