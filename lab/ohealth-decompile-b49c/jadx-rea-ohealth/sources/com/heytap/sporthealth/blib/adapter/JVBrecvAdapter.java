package com.heytap.sporthealth.blib.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.LayoutManagers.FullSpan;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.j53;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class JVBrecvAdapter<D extends JViewBean> extends RecyclerView.Adapter<JViewHolder> implements View.OnClickListener {
    public List<D> i;
    public OnViewClickListener<D> j;

    public static class FullSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {
        public GridLayoutManager a;
        public List<? extends Object> b;

        public FullSpanSizeLookup(GridLayoutManager gridLayoutManager, List<? extends Object> list) {
            this.a = gridLayoutManager;
            this.b = list;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (this.b.get(i) instanceof FullSpan) {
                return this.a.getSpanCount();
            }
            return 1;
        }
    }

    public class a extends DiffUtil.Callback {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;

        public a(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int i, int i2) {
            IRecvDataDiff iRecvDataDiff = (JViewBean) this.a.get(i);
            return iRecvDataDiff.areContentsTheSame(iRecvDataDiff, (JViewBean) this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int i, int i2) {
            IRecvDataDiff iRecvDataDiff = (JViewBean) this.a.get(i);
            return iRecvDataDiff.areItemsTheSame(iRecvDataDiff, (JViewBean) this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        @Nullable
        public Object getChangePayload(int i, int i2) {
            IRecvDataDiff iRecvDataDiff = (JViewBean) this.a.get(i);
            return iRecvDataDiff.getChangePayload(iRecvDataDiff, (JViewBean) this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return this.a.size();
        }
    }

    @Keep
    public JVBrecvAdapter(List<D> list) {
        new ArrayList();
        this.i = list;
    }

    @Keep
    public void addMoreList(@NonNull List<D> list) {
        if (j53.a(list)) {
            int size = this.i.size();
            this.i.addAll(list);
            notifyItemRangeInserted(size, list.size());
        }
    }

    @Keep
    public void changeAllData(@NonNull List<D> list) {
        iha.a("changeAllData:" + list.size());
        if (j53.a(list)) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.i);
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new a(arrayList, list), true);
            if (this.i.size() > 0) {
                this.i.clear();
            }
            this.i.addAll(list);
            diffResultCalculateDiff.dispatchUpdatesTo(this);
        }
    }

    @Keep
    public List<D> getDataList() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Keep
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.i.get(i).bindLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new FullSpanSizeLookup(gridLayoutManager, this.i));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        JViewBean jViewBean;
        if (this.j == null || (jViewBean = (JViewBean) JViewHolder.getViewTag(view)) == null) {
            return;
        }
        this.j.onItemClicked(view, jViewBean);
    }

    @Keep
    public void refreshAllData(@NonNull List<D> list) {
        changeAllData(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull JViewHolder jViewHolder, int i) {
        onBindViewHolder(jViewHolder, i, Collections.EMPTY_LIST);
    }

    public void setmOnViewClickListener(OnViewClickListener<D> onViewClickListener) {
        this.j = onViewClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull JViewHolder jViewHolder, int i, @NonNull List<Object> list) {
        D d = this.i.get(i);
        jViewHolder.setHoldVBean(d);
        d.setPosition(i);
        if (this.j != null) {
            JViewHolder.setViewTag(jViewHolder.itemView, d);
            jViewHolder.itemView.setOnClickListener(this);
        }
        d.onBindViewHolder(jViewHolder, i, list, this.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public JViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new JViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(@NonNull JViewHolder jViewHolder) {
        super.onViewAttachedToWindow(jViewHolder);
        JViewBean holdVBean = jViewHolder.getHoldVBean();
        if (holdVBean != null) {
            holdVBean.onViewAttachedToWindow(jViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(@NonNull JViewHolder jViewHolder) {
        super.onViewDetachedFromWindow(jViewHolder);
        JViewBean holdVBean = jViewHolder.getHoldVBean();
        if (holdVBean != null) {
            holdVBean.onViewDetachedFromWindow(jViewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(@NonNull JViewHolder jViewHolder) {
        super.onViewRecycled(jViewHolder);
        JViewBean holdVBean = jViewHolder.getHoldVBean();
        if (holdVBean != null) {
            holdVBean.onViewRecycled(jViewHolder);
        }
    }

    @Keep
    public JVBrecvAdapter(OnViewClickListener<D> onViewClickListener) {
        this.i = new ArrayList();
        this.j = onViewClickListener;
    }

    @Keep
    public JVBrecvAdapter(List<D> list, OnViewClickListener<D> onViewClickListener) {
        new ArrayList();
        this.i = list;
        this.j = onViewClickListener;
    }
}
