package com.heytap.health.watch0.watchface.business.main.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseAdapter<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context i;
    public c j;
    public View k;
    public View l;
    public View m;
    public View n;
    public RelativeLayout o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public List<T> w;
    public boolean v = false;
    public SparseArrayCompat<View> x = new SparseArrayCompat<>();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ GridLayoutManager a;

        public a(GridLayoutManager gridLayoutManager) {
            this.a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (BaseAdapter.this.P(i) || BaseAdapter.this.Q(i)) {
                return this.a.getSpanCount();
            }
            return 1;
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public final /* synthetic */ RecyclerView.LayoutManager a;

        public b(RecyclerView.LayoutManager layoutManager) {
            this.a = layoutManager;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && BaseAdapter.this.r && BaseAdapter.this.H(this.a) + 1 == BaseAdapter.this.getItemCount()) {
                BaseAdapter.this.T();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (BaseAdapter.this.H(this.a) + 1 != BaseAdapter.this.getItemCount()) {
                BaseAdapter.this.r = true;
                return;
            }
            if (BaseAdapter.this.m == null && BaseAdapter.this.n == null) {
                if (BaseAdapter.this.x.size() > 0 && BaseAdapter.this.v && BaseAdapter.this.w.isEmpty()) {
                    return;
                }
                if (BaseAdapter.this.q && !BaseAdapter.this.r) {
                    BaseAdapter.this.T();
                } else {
                    if (BaseAdapter.this.r) {
                        return;
                    }
                    BaseAdapter.this.G();
                    BaseAdapter.this.r = true;
                }
            }
        }
    }

    public interface c {
        void n(boolean z);
    }

    public BaseAdapter(Context context, List<T> list, boolean z) {
        this.i = context;
        this.w = list == null ? new ArrayList<>() : list;
        this.p = z;
    }

    private void E(View view) {
        if (view == null) {
            return;
        }
        if (this.o == null) {
            this.o = new RelativeLayout(this.i);
        }
        S();
        this.o.addView(view, new RelativeLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int H(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return I(((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null));
        }
        return -1;
    }

    private int K() {
        return (!this.p || this.w.isEmpty()) ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(int i) {
        return this.p && i >= getItemCount() - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q(int i) {
        return i < L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        c cVar;
        if (this.t || this.s) {
            return;
        }
        if (!this.u && this.r) {
            E(this.k);
        }
        if (this.o.getChildAt(0) != this.k || this.u || (cVar = this.j) == null) {
            return;
        }
        this.u = true;
        cVar.n(false);
    }

    private void a0(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager) {
        if (!this.p || this.j == null) {
            return;
        }
        recyclerView.addOnScrollListener(new b(layoutManager));
    }

    public void F() {
        this.s = false;
    }

    public void G() {
        E(new View(this.i));
    }

    public int I(int[] iArr) {
        int i = iArr[0];
        for (int i2 : iArr) {
            if (i2 > i) {
                i = i2;
            }
        }
        return i;
    }

    public List<T> J() {
        return this.w;
    }

    public int L() {
        if (this.v) {
            return this.x.size();
        }
        return 0;
    }

    public abstract int M(int i, T t);

    public View N(Context context, int i) {
        if (i <= 0) {
            return null;
        }
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }

    public void O(List<T> list, int i) {
        if (i > this.w.size() || i < 0) {
            return;
        }
        this.w.addAll(i, list);
        notifyDataSetChanged();
    }

    public void R() {
        View view = this.l;
        if (view == null) {
            E(new View(this.i));
        } else {
            this.s = true;
            E(view);
        }
    }

    public void S() {
        this.o.removeAllViews();
    }

    public void U(int i) {
        V(N(this.i, i));
    }

    public void V(View view) {
        this.l = view;
    }

    public void W(List<T> list) {
        this.u = false;
        O(list, this.w.size());
    }

    public void X(int i) {
        Y(N(this.i, i));
    }

    public void Y(View view) {
        this.k = view;
        E(view);
    }

    public void Z(List<T> list) {
        if (this.p) {
            if (this.t) {
                this.t = false;
            }
            this.u = false;
            this.m = null;
            this.n = null;
        }
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.clear();
        this.w.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.w.isEmpty() || (this.m == null && this.n == null)) {
            return this.w.size() + K() + L();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!this.w.isEmpty()) {
            return (this.v && Q(i)) ? this.x.keyAt(i) : P(i) ? ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE : M(i - L(), this.w.get(i - L()));
        }
        if (this.m != null) {
            return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE;
        }
        if (this.n != null) {
            return 100005;
        }
        return (this.v && Q(i)) ? this.x.keyAt(i) : ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager));
        }
        a0(recyclerView, layoutManager);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (this.v && this.x.get(i) != null) {
            return BaseViewHolder.G(this.x.get(i));
        }
        switch (i) {
            case SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE:
                if (this.o == null) {
                    this.o = new RelativeLayout(this.i);
                }
                return BaseViewHolder.G(this.o);
            case SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE:
                return BaseViewHolder.G(this.m);
            case SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE:
                return BaseViewHolder.G(new View(this.i));
            case 100005:
                return BaseViewHolder.G(this.n);
            default:
                return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams;
        super.onViewAttachedToWindow(viewHolder);
        int layoutPosition = viewHolder.getLayoutPosition();
        if ((P(layoutPosition) || Q(layoutPosition)) && (layoutParams = viewHolder.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    public void setOnLoadMoreListener(c cVar) {
        this.j = cVar;
    }
}
