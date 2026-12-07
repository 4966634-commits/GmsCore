package com.heytap.health.watch0.watchface.business.outfits.business.match;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$dimen;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.business.outfits.bean.OutfitsStyleBean;
import com.oplus.aiunit.vision.k1p;
import java.util.List;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceGridViewAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context j;
    public List<OutfitsStyleBean> k;
    public a l;
    public GradientDrawable m;
    public int n;
    public int o;
    public Proto.DeviceInfo q;
    public int i = 0;
    public int p = 74;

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

    public OutfitsWatchFaceGridViewAdapter(Context context) {
        this.j = context;
        Resources resources = context.getResources();
        this.n = resources.getDimensionPixelOffset(R$dimen.watch_face_outfits_select_list_margin);
        this.o = resources.getDimensionPixelOffset(R$dimen.watch_face_margin_3);
        this.m = (GradientDrawable) context.getDrawable(R$drawable.watch_face_album_item_select_bg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    private void x(View view, int i, int i2) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
        view.setLayoutParams(layoutParams);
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
        k1p.a(this.j, viewHolder.j, viewHolder.k, this.q, false);
        this.m.setCornerRadius(k1p.j(this.j, this.q, false));
        viewHolder.j.setImageBitmap(outfitsStyleBean.getBitmap());
        viewHolder.k.setBackground(((long) this.i) == getItemId(i) ? this.m : null);
        x(viewHolder.i, i == 0 ? this.n : this.o, i == getItemCount() + (-1) ? this.n : this.o);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pvd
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
        return new ViewHolder(LayoutInflater.from(this.j).inflate(R$layout.watch_face_op_item_outfits_select, viewGroup, false));
    }

    public void y(Proto.DeviceInfo deviceInfo) {
        this.q = deviceInfo;
        this.m = k1p.g(this.j, deviceInfo, false);
        this.p = this.q.getScreenRadius();
    }

    public void z(int i) {
        this.i = i;
        notifyDataSetChanged();
    }
}
