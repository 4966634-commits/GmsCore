package com.heytap.health.watch0.watchface.business.main.util;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public class GirdSpacesItemDecoration extends RecyclerView.ItemDecoration {
    public a a;
    public int b;
    public int c;
    public int d;

    public static class a {
        public Drawable a;
        public int b;
        public int c;

        public a(int i, int i2, int i3) {
            this.b = i;
            this.c = i2;
            if (i3 != 0) {
                this.a = new ColorDrawable(i3);
            }
        }

        public void a(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int spanCount = gridLayoutManager.getSpanCount();
            if (gridLayoutManager.getOrientation() == 1) {
                if (gridLayoutManager.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, spanCount) == 0) {
                    rect.top = this.c;
                }
                rect.bottom = this.c;
                if (layoutParams.getSpanSize() == spanCount) {
                    int i = this.b;
                    rect.left = i;
                    rect.right = i;
                    return;
                } else {
                    float f = spanCount;
                    int i2 = this.b;
                    int spanIndex = (int) (((spanCount - layoutParams.getSpanIndex()) / f) * i2);
                    rect.left = spanIndex;
                    rect.right = (int) (((i2 * (spanCount + 1)) / f) - spanIndex);
                    return;
                }
            }
            if (gridLayoutManager.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, spanCount) == 0) {
                rect.left = this.b;
            }
            rect.right = this.b;
            if (layoutParams.getSpanSize() == spanCount) {
                int i3 = this.c;
                rect.top = i3;
                rect.bottom = i3;
            } else {
                float f2 = spanCount;
                int i4 = this.c;
                int spanIndex2 = (int) (((spanCount - layoutParams.getSpanIndex()) / f2) * i4);
                rect.top = spanIndex2;
                rect.bottom = (int) (((i4 * (spanCount + 1)) / f2) - spanIndex2);
            }
        }

        public void b(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            GridLayoutManager gridLayoutManager;
            GridLayoutManager.SpanSizeLookup spanSizeLookup;
            int i;
            int i2;
            int i3;
            int i4;
            RecyclerView recyclerView2 = recyclerView;
            GridLayoutManager gridLayoutManager2 = (GridLayoutManager) recyclerView2.getLayoutManager();
            GridLayoutManager.SpanSizeLookup spanSizeLookup2 = gridLayoutManager2.getSpanSizeLookup();
            if (this.a == null || gridLayoutManager2.getChildCount() == 0) {
                return;
            }
            int spanCount = gridLayoutManager2.getSpanCount();
            int childCount = recyclerView2.getChildCount();
            float f = 2.0f;
            int i5 = 1;
            if (gridLayoutManager2.getOrientation() != 1) {
                int i6 = 0;
                while (i6 < childCount) {
                    View childAt = recyclerView2.getChildAt(i6);
                    float rightDecorationWidth = ((gridLayoutManager2.getRightDecorationWidth(childAt) + 1) - this.b) / 2.0f;
                    float topDecorationHeight = ((((gridLayoutManager2.getTopDecorationHeight(childAt) + gridLayoutManager2.getBottomDecorationHeight(childAt)) * spanCount) / (spanCount + 1)) - this.c) / 2.0f;
                    int childAdapterPosition = recyclerView2.getChildAdapterPosition(childAt);
                    int spanSize = spanSizeLookup2.getSpanSize(childAdapterPosition);
                    int spanIndex = spanSizeLookup2.getSpanIndex(childAdapterPosition, gridLayoutManager2.getSpanCount());
                    boolean z = gridLayoutManager2.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, spanCount) == 0;
                    if (z || spanIndex != 0) {
                        gridLayoutManager = gridLayoutManager2;
                        spanSizeLookup = spanSizeLookup2;
                    } else {
                        int i7 = this.b;
                        int left = ((int) (childAt.getLeft() - rightDecorationWidth)) - i7;
                        gridLayoutManager = gridLayoutManager2;
                        spanSizeLookup = spanSizeLookup2;
                        this.a.setBounds(left, gridLayoutManager2.getRightDecorationWidth(childAt), i7 + left, recyclerView.getHeight() - gridLayoutManager2.getTopDecorationHeight(childAt));
                        this.a.draw(canvas);
                    }
                    if (spanIndex + spanSize != spanCount) {
                        int left2 = childAt.getLeft();
                        if (!z) {
                            left2 = (int) (left2 - rightDecorationWidth);
                        }
                        int bottom = (int) (childAt.getBottom() + rightDecorationWidth);
                        this.a.setBounds(left2, bottom, (int) (childAt.getRight() + topDecorationHeight), this.b + bottom);
                        this.a.draw(canvas);
                    }
                    i6++;
                    recyclerView2 = recyclerView;
                    spanSizeLookup2 = spanSizeLookup;
                    gridLayoutManager2 = gridLayoutManager;
                }
                return;
            }
            int i8 = 0;
            while (i8 < childCount) {
                View childAt2 = recyclerView2.getChildAt(i8);
                float leftDecorationWidth = (((((gridLayoutManager2.getLeftDecorationWidth(childAt2) + gridLayoutManager2.getRightDecorationWidth(childAt2)) * spanCount) / (spanCount + 1)) + 1.0f) - this.b) / f;
                float bottomDecorationHeight = ((gridLayoutManager2.getBottomDecorationHeight(childAt2) + i5) - this.c) / f;
                int childAdapterPosition2 = recyclerView2.getChildAdapterPosition(childAt2);
                int spanSize2 = spanSizeLookup2.getSpanSize(childAdapterPosition2);
                float f2 = f;
                int spanIndex2 = spanSizeLookup2.getSpanIndex(childAdapterPosition2, gridLayoutManager2.getSpanCount());
                int i9 = gridLayoutManager2.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition2, spanCount) == 0 ? i5 : 0;
                if (i9 == 0 && spanIndex2 == 0) {
                    int leftDecorationWidth2 = gridLayoutManager2.getLeftDecorationWidth(childAt2);
                    i4 = i5;
                    int width = recyclerView2.getWidth() - gridLayoutManager2.getLeftDecorationWidth(childAt2);
                    i = i8;
                    int i10 = this.c;
                    int top = ((int) (childAt2.getTop() - bottomDecorationHeight)) - i10;
                    i2 = spanIndex2;
                    i3 = i9;
                    this.a.setBounds(leftDecorationWidth2, top, width, top + i10);
                    this.a.draw(canvas);
                } else {
                    i = i8;
                    i2 = spanIndex2;
                    i3 = i9;
                    i4 = i5;
                }
                if (i2 + spanSize2 != spanCount) {
                    int right = (int) (childAt2.getRight() + leftDecorationWidth);
                    int i11 = this.b + right;
                    int top2 = childAt2.getTop();
                    if (i3 == 0) {
                        top2 = (int) (top2 - bottomDecorationHeight);
                    }
                    this.a.setBounds(right, top2, i11, (int) (childAt2.getBottom() + bottomDecorationHeight));
                    this.a.draw(canvas);
                }
                i8 = i + 1;
                f = f2;
                i5 = i4;
            }
        }
    }

    public GirdSpacesItemDecoration(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    public final a a(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            return new a(this.c, this.d, this.b);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.a == null) {
            this.a = a(recyclerView.getLayoutManager());
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(rect, view, recyclerView, state);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.a == null) {
            this.a = a(recyclerView.getLayoutManager());
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.b(canvas, recyclerView, state);
        }
        super.onDraw(canvas, recyclerView, state);
    }
}
