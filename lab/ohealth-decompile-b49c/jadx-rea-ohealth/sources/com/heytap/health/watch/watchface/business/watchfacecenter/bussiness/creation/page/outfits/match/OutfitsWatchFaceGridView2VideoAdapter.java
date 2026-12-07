package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.match;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.l1p;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceGridView2VideoAdapter extends RecyclerView.Adapter<ViewHolder> {
    public int i;
    public Context j;
    public List<OutfitAlternativeVideoBean> k;
    public GradientDrawable l;
    public int m;
    public int n;
    public Proto.DeviceInfo o;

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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(int i, View view) {
    }

    private void w(View view, int i, int i2) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
        view.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<OutfitAlternativeVideoBean> list = this.k;
        if (list == null || list.size() == 0) {
            return 0;
        }
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void setOnVideoItemClickListener(a aVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        OutfitAlternativeVideoBean outfitAlternativeVideoBean = this.k.get(i);
        l1p.a(this.j, viewHolder.j, viewHolder.k, this.o, false);
        this.l.setCornerRadius(l1p.j(this.j, this.o, false));
        viewHolder.j.setImageBitmap(outfitAlternativeVideoBean.previewBitmap);
        viewHolder.k.setBackground(((long) this.i) == getItemId(i) ? this.l : null);
        w(viewHolder.i, i == 0 ? this.m : this.n, i == getItemCount() + (-1) ? this.m : this.n);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ovd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.t(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.j).inflate(R$layout.watch_face_item_outfits_select, viewGroup, false));
    }
}
