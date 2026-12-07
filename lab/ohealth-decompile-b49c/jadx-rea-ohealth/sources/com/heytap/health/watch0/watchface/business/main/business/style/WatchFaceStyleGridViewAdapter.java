package com.heytap.health.watch0.watchface.business.main.business.style;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.oplus.aiunit.vision.hf8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k1p;
import com.oplus.aiunit.vision.rnp;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceStyleGridViewAdapter extends RecyclerView.Adapter<ViewHolder> {
    public int i = 0;
    public Context j;
    public List<OutfitsStyleBean> k;
    public a l;
    public GradientDrawable m;
    public Proto.DeviceInfo n;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public RoundedImageView j;
        public View k;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = (RoundedImageView) view.findViewById(R$id.ccv_card);
            this.k = view.findViewById(R$id.fl_item);
        }
    }

    public interface a {
        void a(int i);
    }

    public WatchFaceStyleGridViewAdapter(Context context) {
        this.j = context;
        Proto.DeviceInfo deviceInfoE = rnp.j().e();
        this.n = deviceInfoE;
        this.m = k1p.g(this.j, deviceInfoE, false);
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
        OutfitsStyleBean outfitsStyleBean = this.k.get(i);
        k1p.a(this.j, viewHolder.j, viewHolder.k, this.n, false);
        if (outfitsStyleBean.getWfCategory() == 0) {
            viewHolder.j.setImageBitmap(outfitsStyleBean.getBitmap());
        } else {
            hf8.b(jf8.a(), outfitsStyleBean.getPreUrl(), viewHolder.j);
        }
        viewHolder.k.setBackground(((long) this.i) == getItemId(i) ? this.m : null);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xzo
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
        return new ViewHolder(LayoutInflater.from(this.j).inflate(R$layout.watch_face_op_item_style_select, viewGroup, false));
    }

    public void x(int i) {
        this.i = i;
    }

    public void y(int i) {
        this.i = i;
        notifyDataSetChanged();
    }
}
