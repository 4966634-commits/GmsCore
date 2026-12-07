package com.coui.appcompat.recyclerview;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.recyclerview.COUIBaseAdapter;
import com.coui.appcompat.recyclerview.COUIBaseViewHolder;
import com.oplus.aiunit.vision.vfd;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class COUIBaseAdapter<T, VH extends COUIBaseViewHolder<T>> extends RecyclerView.Adapter<VH> {
    public List<T> i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public void setOnItemClickListener(vfd<T> vfdVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull VH vh, final int i) {
        vh.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w92
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                COUIBaseAdapter cOUIBaseAdapter = this.i;
                int i2 = i;
                cOUIBaseAdapter.getClass();
            }
        });
        vh.G(this.i.get(i), i);
    }
}
