package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.oplus.aiunit.vision.ye0;

/* loaded from: classes2.dex */
public abstract class BaseHandPaintFragment extends BaseFragment {
    public COUIRecyclerView n;
    public RecyclerView.Adapter<RecyclerView.ViewHolder> o;

    public class a extends RecyclerView.ItemDecoration {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (!(layoutManager instanceof GridLayoutManager) || childAdapterPosition / ((GridLayoutManager) layoutManager).getSpanCount() <= 0) {
                return;
            }
            rect.set(0, BaseHandPaintFragment.this.s0(), 0, 0);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.watch_face_fragment_selection;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.n = (COUIRecyclerView) g0(R$id.recycler_view);
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapterO0 = o0();
        this.o = adapterO0;
        this.n.setAdapter(adapterO0);
        this.n.setLayoutManager(q0());
        this.n.addItemDecoration(p0());
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.setMarginEnd(r0());
        layoutParams.setMarginStart(r0());
        this.n.setLayoutParams(layoutParams);
        com.heytap.health.base.resposiveui.config.a.m(requireContext()).n().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.ca1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.n0((NearUIConfig) obj);
            }
        });
    }

    public int m0() {
        return com.heytap.health.base.resposiveui.config.a.m(requireContext()).p().getValue() == NearUIConfig.Status.FOLD ? 5 : 10;
    }

    public final /* synthetic */ void n0(NearUIConfig nearUIConfig) {
        RecyclerView.LayoutManager layoutManager = this.n.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanCount(m0());
        }
        COUIRecyclerView cOUIRecyclerView = this.n;
        cOUIRecyclerView.removeItemDecoration(cOUIRecyclerView.getItemDecorationAt(0));
        this.n.addItemDecoration(p0());
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.o;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.setMarginEnd(r0());
        layoutParams.setMarginStart(r0());
        this.n.setLayoutParams(layoutParams);
    }

    public abstract RecyclerView.Adapter<RecyclerView.ViewHolder> o0();

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            ye0.e(requireView());
        } else {
            ye0.d(requireView());
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getView() != null) {
            getView().setClickable(false);
        }
    }

    public RecyclerView.ItemDecoration p0() {
        return new a();
    }

    public abstract RecyclerView.LayoutManager q0();

    public int r0() {
        return getResources().getDimensionPixelSize(R$dimen.watch_face_dimen_24);
    }

    public int s0() {
        return 0;
    }
}
