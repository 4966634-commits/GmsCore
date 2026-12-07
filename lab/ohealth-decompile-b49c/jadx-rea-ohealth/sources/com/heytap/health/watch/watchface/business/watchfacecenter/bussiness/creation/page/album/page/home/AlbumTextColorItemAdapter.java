package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$array;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumTextColorItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public int i;
    public Context j;
    public List<Integer> k;
    public String[] l;
    public a m;
    public boolean n = true;

    public static class AlbumItemViewHolder extends RecyclerView.ViewHolder {
        public RoundedImageView i;
        public ImageView j;

        public AlbumItemViewHolder(View view) {
            super(view);
            this.i = (RoundedImageView) view.findViewById(R$id.riv_image);
            this.j = (ImageView) view.findViewById(R$id.iv_select);
        }
    }

    public interface a {
        void a(boolean z, int i);
    }

    public AlbumTextColorItemAdapter(Context context, int i) {
        this.j = context;
        this.i = i;
        this.k = w(context);
        this.l = context.getResources().getStringArray(R$array.watch_face_album_time_text_border_colors);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(View view) {
        a aVar = this.m;
        if (aVar == null || !this.n) {
            return;
        }
        aVar.a(true, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(int i, View view) {
        a aVar = this.m;
        if (aVar == null || !this.n) {
            return;
        }
        aVar.a(false, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Integer> list = this.k;
        if (list == null) {
            return 1;
        }
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        AlbumItemViewHolder albumItemViewHolder = (AlbumItemViewHolder) viewHolder;
        if (i == getItemCount() - 1) {
            albumItemViewHolder.i.setImageDrawable(this.j.getDrawable(R$drawable.watch_face_album_text_color_more));
            albumItemViewHolder.j.setVisibility(this.k.contains(Integer.valueOf(this.i)) ? 4 : 0);
            albumItemViewHolder.i.setBorderWidth(0.0f);
            albumItemViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p40
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(view);
                }
            });
            return;
        }
        final int iIntValue = this.k.get(i).intValue();
        int color = Color.parseColor(this.l[i]);
        albumItemViewHolder.i.setImageDrawable(new ColorDrawable(iIntValue));
        albumItemViewHolder.i.setBorderColor(color);
        albumItemViewHolder.i.setBorderWidth(R$dimen.watch_face_width_1_33);
        albumItemViewHolder.j.setVisibility(iIntValue == this.i ? 0 : 4);
        albumItemViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(iIntValue, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new AlbumItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_custom_color_item, viewGroup, false));
    }

    public void setOnItemClickListener(a aVar) {
        this.m = aVar;
    }

    public final List<Integer> w(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getResources().getStringArray(R$array.watch_face_album_time_text_colors)) {
            arrayList.add(Integer.valueOf(Color.parseColor(str)));
        }
        return arrayList;
    }

    public void x(boolean z) {
        this.n = z;
    }

    public void y(int i) {
        this.i = i;
        notifyDataSetChanged();
    }
}
