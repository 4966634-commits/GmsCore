package com.heytap.health.settings.me.sportpermission.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$layout;

/* loaded from: classes11.dex */
public class ImgAdapter extends RecyclerView.Adapter<InnerHolder> {
    public Integer[] i;

    public class InnerHolder extends RecyclerView.ViewHolder {
        public ImageView i;

        public InnerHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view;
        }

        public final /* synthetic */ void I(int i, View view) {
            ImgAdapter.s(ImgAdapter.this);
        }

        public final void J(final int i) {
            this.i.setImageResource(ImgAdapter.this.i[i].intValue());
            this.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s4a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.I(i, view);
                }
            });
        }
    }

    public interface a {
    }

    public static /* bridge */ /* synthetic */ a s(ImgAdapter imgAdapter) {
        imgAdapter.getClass();
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull InnerHolder innerHolder, int i) {
        innerHolder.J(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public InnerHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new InnerHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_img, viewGroup, false));
    }
}
