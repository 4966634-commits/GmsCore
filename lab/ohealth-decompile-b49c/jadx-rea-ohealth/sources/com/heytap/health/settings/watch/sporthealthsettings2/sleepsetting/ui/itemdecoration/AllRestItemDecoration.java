package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.itemdecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class AllRestItemDecoration extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull @NotNull Rect rect, @NonNull @NotNull View view, @NonNull @NotNull RecyclerView recyclerView, @NonNull @NotNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (childAdapterPosition == 1) {
            rect.top = oth.a(jf8.a(), 22.0f);
        } else {
            rect.top = oth.a(jf8.a(), 10.0f);
        }
        if (childAdapterPosition == adapter.getItemCount() - 1) {
            rect.bottom = oth.a(jf8.a(), 10.0f);
        }
    }
}
