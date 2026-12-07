package com.heytap.sports.home.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes7.dex */
public class SportsHorizonRecyclerView extends COUIRecyclerView {
    public int i;
    public int j;

    public SportsHorizonRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        f2b.c("SportsHorizonRecyclerView", "onInterceptTouchEvent  action = " + motionEvent.getAction() + "; actionMasked = " + motionEvent.getActionMasked());
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.i = (int) (motionEvent.getX() + 0.5f);
            this.j = (int) (motionEvent.getY() + 0.5f);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (actionMasked == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (actionMasked == 2) {
            int x = (int) (motionEvent.getX() + 0.5f);
            int y = (int) (motionEvent.getY() + 0.5f);
            int iAbs = Math.abs(x - this.i);
            int iAbs2 = Math.abs(y - this.j);
            f2b.c("SportsHorizonRecyclerView", "ACTION_MOVE  startX = " + this.i + "; endX = " + x + "; disX = " + iAbs);
            f2b.c("SportsHorizonRecyclerView", "ACTION_MOVE  startY = " + this.j + "; endY = " + y + "; disY = " + iAbs2);
            if (iAbs > 0 && iAbs > iAbs2) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (iAbs2 > 0) {
                getParent().requestDisallowInterceptTouchEvent(canScrollVertically(this.j - y));
            }
        } else if (actionMasked == 3) {
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public SportsHorizonRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SportsHorizonRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
