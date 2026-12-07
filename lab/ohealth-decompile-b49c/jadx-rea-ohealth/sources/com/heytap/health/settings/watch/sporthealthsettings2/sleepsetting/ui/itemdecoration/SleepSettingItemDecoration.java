package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.itemdecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class SleepSettingItemDecoration extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull @NotNull Rect rect, @NonNull @NotNull View view, @NonNull @NotNull RecyclerView recyclerView, @NonNull @NotNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int itemCount = recyclerView.getAdapter().getItemCount();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            if (adapter.getItemViewType(childAdapterPosition) == 113 || adapter.getItemViewType(childAdapterPosition) == 112) {
                rect.top = oth.a(jf8.a(), 10.0f);
            }
            if (adapter.getItemViewType(childAdapterPosition) == 13) {
                if (childAdapterPosition == 2) {
                    rect.top = oth.a(jf8.a(), 18.0f);
                } else {
                    rect.top = oth.a(jf8.a(), 24.0f);
                }
            }
            if (childAdapterPosition == 4 && adapter.getItemViewType(childAdapterPosition) == 104) {
                rect.top = oth.a(jf8.a(), 4.0f);
            }
            if (childAdapterPosition == itemCount - 1) {
                rect.bottom = oth.a(jf8.a(), 50.0f);
            }
        }
    }
}
