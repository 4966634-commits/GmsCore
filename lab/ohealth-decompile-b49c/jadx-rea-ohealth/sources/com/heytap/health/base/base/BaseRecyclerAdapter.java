package com.heytap.health.base.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class BaseRecyclerAdapter<T> extends RecyclerView.Adapter<BaseViewHolder> {
    public List<T> i;
    public int j;
    public b k;

    public class a implements View.OnClickListener {
        public final /* synthetic */ BaseViewHolder i;

        public a(BaseViewHolder baseViewHolder) {
            this.i = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BaseRecyclerAdapter.this.k != null) {
                BaseRecyclerAdapter.this.k.a(this.i.getAdapterPosition());
            }
        }
    }

    public interface b {
        void a(int i);
    }

    public BaseRecyclerAdapter(List<T> list, @LayoutRes int i) {
        this.i = list;
        this.j = i;
    }

    public T getItem(int i) {
        if (i < 0 || i >= this.i.size()) {
            return null;
        }
        return this.i.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public void setOnItemClickListener(b bVar) {
        this.k = bVar;
    }

    public abstract void t(BaseViewHolder baseViewHolder, int i);

    public List<T> u() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull BaseViewHolder baseViewHolder, int i) {
        baseViewHolder.itemView.setOnClickListener(new a(baseViewHolder));
        t(baseViewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new BaseViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(this.j, viewGroup, false));
    }

    public void x(List<T> list) {
        this.i = list;
        notifyDataSetChanged();
    }
}
