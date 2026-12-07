package com.heytap.health.watch0.watchface.business.album.business.preview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.m4a;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFacePreviewPhotoGridAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<ImageItem> j;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView i;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_photo);
        }
    }

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(int i, View view) {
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
    public long getItemId(int i) {
        return i;
    }

    public void setOnItemClickListener(a aVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) {
        if (i == 0) {
            viewHolder.i.setImageResource(R$drawable.watch_face_btn_select_add_photo);
        } else {
            m4a.f(this.i, this.j.get(i - 1).mUriPath, viewHolder.i);
        }
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q60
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
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_op_item_preview_photo, viewGroup, false));
    }
}
