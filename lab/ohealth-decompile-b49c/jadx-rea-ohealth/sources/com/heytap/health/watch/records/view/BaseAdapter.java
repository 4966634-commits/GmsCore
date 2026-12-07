package com.heytap.health.watch.records.view;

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
    public final boolean p;
    public final boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public List<T> x;
    public boolean v = false;
    public boolean w = true;
    public final SparseArrayCompat<View> y = new SparseArrayCompat<>();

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
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && BaseAdapter.this.r && BaseAdapter.this.H(this.a) + 1 == BaseAdapter.this.getItemCount()) {
                BaseAdapter.this.T();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            if (BaseAdapter.this.H(this.a) + 1 != BaseAdapter.this.getItemCount()) {
                BaseAdapter.this.r = true;
                return;
            }
            if (BaseAdapter.this.m == null && BaseAdapter.this.n == null) {
                if (BaseAdapter.this.y.size() > 0 && BaseAdapter.this.v && BaseAdapter.this.x.isEmpty()) {
                    return;
                }
                if (BaseAdapter.this.q && !BaseAdapter.this.r) {
                    BaseAdapter.this.T();
                } else {
                    if (BaseAdapter.this.r) {
                        return;
                    }
                    if (BaseAdapter.this.w) {
                        BaseAdapter.this.G();
                    }
                    BaseAdapter.this.r = true;
                }
            }
        }
    }

    public interface c {
        void n(boolean z);
    }

    public BaseAdapter(Context context, List<T> list, boolean z, boolean z2) {
        this.i = context;
        this.x = list == null ? new ArrayList<>() : list;
        this.p = z;
        this.q = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Q(int i) {
        return i < L();
    }

    public void F(View view) {
        if (view == null) {
            return;
        }
        if (this.o == null) {
            this.o = new RelativeLayout(this.i);
        }
        S();
        this.o.addView(view, new RelativeLayout.LayoutParams(-1, -2));
    }

    public void G() {
        F(new View(this.i));
    }

    public final int H(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return I(((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null));
        }
        return -1;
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
        return this.x;
    }

    public final int K() {
        return (!this.p || this.x.isEmpty()) ? 0 : 1;
    }

    public int L() {
        if (this.v) {
            return this.y.size();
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
        if (i > this.x.size() || i < 0) {
            return;
        }
        this.x.addAll(i, list);
        notifyDataSetChanged();
    }

    public final boolean P(int i) {
        return this.p && i >= getItemCount() - 1;
    }

    public void R() {
        View view = this.l;
        if (view == null) {
            F(new View(this.i));
        } else {
            this.s = true;
            F(view);
        }
    }

    public void S() {
        this.o.removeAllViews();
    }

    public final void T() {
        c cVar;
        if (this.t || this.s) {
            return;
        }
        if (!this.u && this.r) {
            F(this.k);
        }
        if (this.o.getChildAt(0) != this.k || this.u || (cVar = this.j) == null) {
            return;
        }
        this.u = true;
        cVar.n(false);
    }

    public void U(List<T> list) {
        this.u = false;
        O(list, this.x.size());
    }

    public void V(int i) {
        W(N(this.i, i));
    }

    public void W(View view) {
        this.k = view;
        F(view);
    }

    public void X(List<T> list) {
        if (this.p) {
            if (this.t) {
                this.t = false;
            }
            this.u = false;
            this.m = null;
            this.n = null;
        }
        if (this.x == null) {
            this.x = new ArrayList();
        }
        this.x.clear();
        this.x.addAll(list);
        notifyDataSetChanged();
    }

    public final void Y(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager) {
        if (!this.p || this.j == null) {
            return;
        }
        recyclerView.addOnScrollListener(new b(layoutManager));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.x.isEmpty() || (this.m == null && this.n == null)) {
            return this.x.size() + K() + L();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (!this.x.isEmpty()) {
            return (this.v && Q(i)) ? this.y.keyAt(i) : P(i) ? ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE : M(i - L(), this.x.get(i - L()));
        }
        if (this.m != null) {
            return ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE;
        }
        if (this.n != null) {
            return 100005;
        }
        return (this.v && Q(i)) ? this.y.keyAt(i) : ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager));
        }
        Y(recyclerView, layoutManager);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (this.v && this.y.get(i) != null) {
            return BaseViewHolder.G(this.y.get(i));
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
            default:
                return BaseViewHolder.G(this.n);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        int layoutPosition = viewHolder.getLayoutPosition();
        if (P(layoutPosition) || Q(layoutPosition)) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }

    public void setOnLoadMoreListener(c cVar) {
        this.j = cVar;
    }
}
