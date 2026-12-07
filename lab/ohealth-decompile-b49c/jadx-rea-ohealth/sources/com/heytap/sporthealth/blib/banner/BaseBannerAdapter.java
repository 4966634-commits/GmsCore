package com.heytap.sporthealth.blib.banner;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.sporthealth.blib.banner.BaseBannerAdapter.ViewHolder;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class BaseBannerAdapter<V extends ViewHolder, T> extends RecyclerView.Adapter<V> {
    public List<T> i;

    public static class ViewHolder extends RecyclerView.ViewHolder {
    }

    public interface a {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return v();
    }

    public abstract V s(@NonNull ViewGroup viewGroup, int i);

    public void setOnItemClickListener(a aVar) {
    }

    public abstract void t(V v, T t, int i);

    public int u(int i) {
        return i % this.i.size();
    }

    public final int v() {
        List<T> list = this.i;
        if (list == null || list.size() == 0) {
            return 0;
        }
        return this.i.size() == 1 ? 1 : Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull V v, int i) {
        if (this.i == null) {
            return;
        }
        int iU = u(i);
        t(v, this.i.get(iU), iU);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public V onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return (V) s(viewGroup, i);
    }
}
