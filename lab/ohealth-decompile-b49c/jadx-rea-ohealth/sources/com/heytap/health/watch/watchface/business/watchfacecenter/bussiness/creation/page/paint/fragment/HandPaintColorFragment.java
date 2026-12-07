package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter.HandPaintColorAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.GridLayoutManagerNoScroll;

/* loaded from: classes2.dex */
public class HandPaintColorFragment extends BaseHandPaintFragment {
    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        o0().w();
        super.onDestroy();
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public RecyclerView.LayoutManager q0() {
        return new GridLayoutManagerNoScroll(requireContext(), m0());
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    public int s0() {
        return getResources().getDimensionPixelSize(R$dimen.watch_face_12);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment.BaseHandPaintFragment
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public HandPaintColorAdapter o0() {
        return new HandPaintColorAdapter(requireContext());
    }
}
