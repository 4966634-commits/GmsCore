package com.heytap.health.settings.watch.sporthealthsettings.activity.customize;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ato;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ur5;

/* loaded from: classes11.dex */
public class CustomizeLayoutManager extends RecyclerView.LayoutManager {
    public final Boolean a;
    public int b = 0;
    public int c;

    public CustomizeLayoutManager(String str) {
        this.a = (Boolean) ur5.e(str).a(new ato());
    }

    public final void a(RecyclerView.Recycler recycler) {
        CustomizeLayoutManager customizeLayoutManager;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        Rect rect = new Rect(0, this.c, b(), this.c + c());
        int i = 0;
        int i2 = 0;
        while (i < this.getItemCount()) {
            View viewForPosition = recycler.getViewForPosition(i);
            this.measureChildWithMargins(viewForPosition, i == 0 ? this.a.booleanValue() ? 0 : (int) (((this.getWidth() - this.getPaddingStart()) - this.getPaddingEnd()) * 0.3d) : (((this.getWidth() - this.getPaddingStart()) - this.getPaddingEnd()) / 2) + oth.a(viewForPosition.getContext(), 8.0f), 0);
            int decoratedMeasuredWidth = this.getDecoratedMeasuredWidth(viewForPosition);
            int decoratedMeasuredHeight = this.getDecoratedMeasuredHeight(viewForPosition);
            this.addView(viewForPosition);
            Rect rect2 = new Rect();
            rect2.set(paddingStart, paddingTop, paddingStart + decoratedMeasuredWidth, paddingTop + decoratedMeasuredHeight);
            if (this.d(rect, rect2)) {
                int i3 = rect2.left;
                int i4 = rect2.top;
                int i5 = this.c;
                int i6 = i4 - i5;
                int i7 = rect2.right;
                int i8 = rect2.bottom - i5;
                customizeLayoutManager = this;
                customizeLayoutManager.layoutDecoratedWithMargins(viewForPosition, i3, i6, i7, i8);
            } else {
                this.removeAndRecycleView(viewForPosition, recycler);
                customizeLayoutManager = this;
            }
            i++;
            if (i != customizeLayoutManager.getItemCount()) {
                if (i % 2 == 0) {
                    paddingStart += decoratedMeasuredWidth + oth.a(viewForPosition.getContext(), 16.0f);
                } else {
                    paddingStart = customizeLayoutManager.getPaddingStart();
                    paddingTop += Math.max(decoratedMeasuredHeight, i2) + oth.a(viewForPosition.getContext(), 10.0f);
                }
                i2 = decoratedMeasuredHeight;
            }
            this = customizeLayoutManager;
        }
        CustomizeLayoutManager customizeLayoutManager2 = this;
        customizeLayoutManager2.b = Math.max(paddingTop, customizeLayoutManager2.c());
    }

    public int b() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public final int c() {
        return (getHeight() - getPaddingBottom()) - getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    public boolean d(Rect rect, Rect rect2) {
        return rect2.top < rect.bottom || rect.top < rect2.bottom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.b = 0;
        if (getItemCount() <= 0 || state.isPreLayout()) {
            return;
        }
        detachAndScrapAttachedViews(recycler);
        a(recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        detachAndScrapAttachedViews(recycler);
        int i2 = this.c;
        if (i2 + i < 0) {
            i = -i2;
        } else if (i2 + i > this.b - c()) {
            i = (this.b - c()) - this.c;
        }
        offsetChildrenVertical(-i);
        a(recycler);
        this.c += i;
        return i;
    }
}
