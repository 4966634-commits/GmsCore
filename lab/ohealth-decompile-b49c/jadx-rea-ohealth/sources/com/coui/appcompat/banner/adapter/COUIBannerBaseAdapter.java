package com.coui.appcompat.banner.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.coui.appcompat.recyclerview.COUIBaseAdapter;
import com.coui.appcompat.recyclerview.COUIBaseViewHolder;
import com.oplus.aiunit.vision.v92;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class COUIBannerBaseAdapter<T, VH extends COUIBaseViewHolder<T>> extends COUIBaseAdapter<T, VH> {
    public int j = 1;

    public abstract View A(ViewGroup viewGroup, int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View viewZ;
        if (y()) {
            viewZ = A(viewGroup, i);
            if (viewZ.getLayoutParams() == null || viewZ.getLayoutParams().width != -1 || viewZ.getLayoutParams().height != -1) {
                throw new IllegalArgumentException("The width and height of the view must be 'MATCH_PARENT' when onCreateNormalView(parent, viewType) ");
            }
        } else {
            viewZ = z(viewGroup, i);
        }
        return (VH) u(viewZ);
    }

    public void C(int i) {
        this.j = i;
    }

    @Override // com.coui.appcompat.recyclerview.COUIBaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return y() ? w() + 2 : super.getItemCount();
    }

    @Override // com.coui.appcompat.recyclerview.COUIBaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t */
    public void onBindViewHolder(@NonNull VH vh, int i) {
        if (y()) {
            super.onBindViewHolder(vh, x(i));
        } else {
            super.onBindViewHolder(vh, i);
        }
    }

    public abstract VH u(View view);

    public int v() {
        return this.j;
    }

    public int w() {
        List<T> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public int x(int i) {
        return v92.a(y(), i, w());
    }

    public boolean y() {
        return v() == 0;
    }

    public abstract View z(ViewGroup viewGroup, int i);
}
