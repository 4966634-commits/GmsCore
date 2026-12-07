package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceMemory2Adapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<AlbumItem> j;
    public a k;
    public int l;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public COUIRoundImageView j;
        public TextView k;
        public TextView l;
        public ImageView m;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = (COUIRoundImageView) view.findViewById(R$id.iv_album_bg);
            this.k = (TextView) view.findViewById(R$id.tv_album_title);
            this.l = (TextView) view.findViewById(R$id.tv_album_date);
            this.m = (ImageView) view.findViewById(R$id.iv_select);
        }
    }

    public interface a {
        void K(int i, AlbumItem albumItem);
    }

    public AlbumWatchFaceMemory2Adapter(Context context, List<AlbumItem> list, int i) {
        this.i = context;
        this.j = list;
        this.l = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, AlbumItem albumItem, View view) {
        a aVar = this.k;
        if (aVar != null) {
            aVar.K(i, albumItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AlbumItem> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnItemClickListener(a aVar) {
        this.k = aVar;
    }

    public void t(List<AlbumItem> list) {
        if (list == null || list.size() == 0) {
            this.j = new ArrayList();
        } else {
            this.j = list;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) {
        final AlbumItem albumItem = this.j.get(i);
        com.bumptech.glide.a.t(this.i).x(albumItem.getCoverUriPath()).I0(viewHolder.j);
        String name = albumItem.getName();
        if (!TextUtils.isEmpty(name)) {
            viewHolder.k.setText(name);
        }
        String date = albumItem.getDate();
        if (!TextUtils.isEmpty(date)) {
            viewHolder.l.setText(date);
        }
        viewHolder.m.setImageResource(this.l == i ? R$drawable.watch_face_album_ic_checkbox_on : R$drawable.watch_face_album_ic_checkbox_off);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.n50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(i, albumItem, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_item_memory_photo, viewGroup, false));
    }

    public void x(int i) {
        this.l = i;
        notifyDataSetChanged();
    }
}
