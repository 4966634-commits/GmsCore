package com.heytap.health.settings.me.minev2;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes11.dex */
public class DeviceListItemDirection extends RecyclerView.ItemDecoration {
    public int a;
    public int b;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        if (recyclerView.getChildPosition(view) == 0) {
            return;
        }
        if (recyclerView.getChildPosition(view) == 1) {
            rect.top = this.a;
        } else {
            rect.top = this.b;
        }
    }
}
