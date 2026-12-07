package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.if8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumCustomItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context i;
    public List<ImageItem> j;
    public a k;
    public boolean l;

    public static class AlbumItemViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public View k;
        public RoundedImageView l;

        public AlbumItemViewHolder(View view) {
            super(view);
            this.i = view.findViewById(R$id.cl_item_root);
            this.j = (TextView) view.findViewById(R$id.tv_name);
            this.k = view.findViewById(R$id.view_selected_bg);
            this.l = (RoundedImageView) view.findViewById(R$id.iv_icon);
        }
    }

    public interface a {
        void k0(int i);
    }

    public AlbumCustomItemAdapter(Context context, List<ImageItem> list) {
        this(context, list, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(int i, View view) {
        a aVar = this.k;
        if (aVar != null) {
            aVar.k0(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ImageItem> list = this.j;
        if (list == null) {
            return 1;
        }
        return list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        AlbumItemViewHolder albumItemViewHolder = (AlbumItemViewHolder) viewHolder;
        if (i == 0) {
            albumItemViewHolder.l.setImageResource(R$drawable.watch_face_album_v2_add);
        } else {
            if8.c(this.i, this.j.get(i - 1).mUriPath, albumItemViewHolder.l);
        }
        albumItemViewHolder.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.t(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new AlbumItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(this.l ? R$layout.watch_face_photo_item_round : R$layout.watch_face_custom_item_square, viewGroup, false));
    }

    public void setOnItemClickListener(a aVar) {
        this.k = aVar;
    }

    public void u(List<ImageItem> list) {
        if (list != null) {
            List<ImageItem> list2 = this.j;
            if (list2 != null) {
                list2.clear();
            } else {
                this.j = new ArrayList();
            }
            this.j.addAll(list);
        }
    }

    public AlbumCustomItemAdapter(Context context, List<ImageItem> list, boolean z) {
        this.i = context;
        this.j = list;
        this.l = z;
    }
}
