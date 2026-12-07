package com.heytap.health.watch.watchface.business.outfits.business.match;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.outfits.bean.OutfitsStyleBean;
import java.util.List;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceGridViewAdapter extends RecyclerView.Adapter<ViewHolder> {
    public int i = 0;
    public Context j;
    public List<OutfitsStyleBean> k;
    public a l;
    public Drawable m;
    public int n;
    public int o;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public ImageView j;
        public View k;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = (ImageView) view.findViewById(R$id.ccv_card);
            this.k = view.findViewById(R$id.fl_item);
        }
    }

    public interface a {
        void a(int i);
    }

    public OutfitsWatchFaceGridViewAdapter(Context context) {
        this.j = context;
        this.m = context.getDrawable(R$drawable.watch_face_album_small_item_select_bg);
        this.n = context.getResources().getDimensionPixelOffset(R$dimen.watch_face_outfits_select_list_margin);
        this.o = context.getResources().getDimensionPixelOffset(R$dimen.watch_face_margin_3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<OutfitsStyleBean> list = this.k;
        if (list == null || list.size() == 0) {
            return 0;
        }
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void setOnItemClickListener(a aVar) {
        this.l = aVar;
    }

    public void t(List<OutfitsStyleBean> list) {
        this.k = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) {
        viewHolder.j.setImageBitmap(this.k.get(i).getBitmap());
        viewHolder.k.setBackground(((long) this.i) == getItemId(i) ? this.m : null);
        x(viewHolder.i, i == 0 ? this.n : this.o, i == getItemCount() + (-1) ? this.n : this.o);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qvd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.j).inflate(R$layout.watch_face_item_outfits_select, viewGroup, false));
    }

    public final void x(View view, int i, int i2) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(i2);
        view.setLayoutParams(layoutParams);
    }

    public void y(int i) {
        this.i = i;
        notifyDataSetChanged();
    }
}
