package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter.HandPaintLineAdapter;

/* loaded from: classes2.dex */
public class HandPaintLineFragment extends BaseHandPaintFragment {

    public class a extends RecyclerView.ItemDecoration {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) throws Resources.NotFoundException {
            int dimensionPixelSize = HandPaintLineFragment.this.getResources().getDimensionPixelSize(R$dimen.watch_face_12);
            int dimensionPixelSize2 = HandPaintLineFragment.this.getResources().getDimensionPixelSize(R$dimen.watch_face_handpaint_select_margin_start);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (childAdapterPosition == HandPaintLineFragment.this.o.getItemCount() - 1) {
                rect.set(0, 0, dimensionPixelSize2, 0);
            } else if (childAdapterPosition == 0) {
                rect.set(dimensionPixelSize2, 0, dimensionPixelSize, 0);
            }
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public RecyclerView.Adapter<RecyclerView.ViewHolder> o0() {
        return new HandPaintLineAdapter(requireContext());
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public RecyclerView.ItemDecoration p0() {
        return new a();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public RecyclerView.LayoutManager q0() {
        return new LinearLayoutManager(requireContext(), 0, false);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public int r0() {
        return 0;
    }
}
