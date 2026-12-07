package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter.HandPaintShapeAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.GridLayoutManagerNoScroll;

/* loaded from: classes2.dex */
public class HandPaintShapeFragment extends BaseHandPaintFragment {
    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public RecyclerView.Adapter<RecyclerView.ViewHolder> o0() {
        return new HandPaintShapeAdapter(requireContext());
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public RecyclerView.LayoutManager q0() {
        return new GridLayoutManagerNoScroll(requireContext(), m0());
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public int s0() {
        return getResources().getDimensionPixelSize(R$dimen.watch_face_12);
    }
}
