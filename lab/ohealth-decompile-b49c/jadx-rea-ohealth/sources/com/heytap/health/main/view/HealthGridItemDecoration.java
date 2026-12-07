package com.heytap.health.main.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.core.widget.charts.utils.UIUtil;

/* loaded from: classes10.dex */
public class HealthGridItemDecoration extends RecyclerView.ItemDecoration {
    public int a;
    public int b;
    public int c;

    public HealthGridItemDecoration(Context context, int i, int i2, int i3) {
        this.a = (int) UIUtil.dip(context, i);
        this.b = (int) UIUtil.dip(context, i2);
        this.c = (int) UIUtil.dip(context, i3);
    }

    public final boolean a(RecyclerView recyclerView, int i, int i2, int i3, int i4) {
        recyclerView.getLayoutManager();
        return i == i3 - 1 && i > 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        if (gridLayoutManager != null) {
            boolean zA = a(recyclerView, recyclerView.getChildAdapterPosition(view), gridLayoutManager.getSpanCount(), recyclerView.getAdapter().getItemCount(), ((GridLayoutManager.LayoutParams) view.getLayoutParams()).getSpanSize());
            int i = this.a;
            rect.left = i;
            rect.right = i;
            rect.bottom = this.b;
            if (zA) {
                rect.bottom = this.c;
            }
        }
    }
}
