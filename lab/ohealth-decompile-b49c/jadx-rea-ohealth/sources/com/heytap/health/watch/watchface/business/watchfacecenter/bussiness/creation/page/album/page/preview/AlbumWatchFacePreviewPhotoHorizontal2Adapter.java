package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.preview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.ufl;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFacePreviewPhotoHorizontal2Adapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<ImageItem> j;
    public a k;
    public ImageItem l;
    public ufl m;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView i;
        public ImageView j;
        public View k;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_select_bg);
            this.j = (ImageView) view.findViewById(R$id.iv_photo);
            this.k = view.findViewById(R$id.v_mask);
        }
    }

    public interface a {
        void a(int i);
    }

    public AlbumWatchFacePreviewPhotoHorizontal2Adapter(Context context, List<ImageItem> list, ufl uflVar) {
        this.i = context;
        this.j = list;
        this.m = uflVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, View view) {
        a aVar = this.k;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ImageItem> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void setOnItemClickListener(a aVar) {
        this.k = aVar;
    }

    public List<ImageItem> t() {
        return this.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) {
        ImageItem imageItem = this.j.get(i);
        if (imageItem == null || imageItem.mUriPath == null) {
            return;
        }
        viewHolder.i.setVisibility(imageItem.equals(this.l) ? 0 : 4);
        viewHolder.k.setVisibility(imageItem.mIsGray ? 0 : 8);
        l4a.n(this.i, imageItem.mUriPath, viewHolder.j);
        viewHolder.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s60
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
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_item_preview_horizontal_photo, viewGroup, false));
    }

    public void x(ImageItem imageItem) {
        this.l = imageItem;
    }
}
