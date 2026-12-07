package com.heytap.health.watch.watchface.business.album.business.select;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l4a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceSelectPhotoGridAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<ImageItem> j;
    public b k;
    public List<ImageItem> l = new ArrayList();
    public int m;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView i;
        public CheckBox j;
        public View k;
        public View l;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_photo);
            this.j = (CheckBox) view.findViewById(R$id.iv_select);
            this.k = view.findViewById(R$id.v_mask);
            this.l = view.findViewById(R$id.v_select);
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ ViewHolder i;
        public final /* synthetic */ ImageItem j;
        public final /* synthetic */ int k;

        public a(ViewHolder viewHolder, ImageItem imageItem, int i) {
            this.i = viewHolder;
            this.j = imageItem;
            this.k = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AlbumWatchFaceSelectPhotoGridAdapter.this.m != 0) {
                AlbumWatchFaceSelectPhotoGridAdapter.this.B(this.i.j, this.j, this.k);
                return;
            }
            AlbumWatchFaceSelectPhotoGridAdapter albumWatchFaceSelectPhotoGridAdapter = AlbumWatchFaceSelectPhotoGridAdapter.this;
            ViewHolder viewHolder = this.i;
            albumWatchFaceSelectPhotoGridAdapter.A(viewHolder.j, viewHolder.k, this.j, this.k);
        }
    }

    public interface b {
        void a(int i);

        void h0(int i, ImageItem imageItem, boolean z);
    }

    public AlbumWatchFaceSelectPhotoGridAdapter(Context context, List<ImageItem> list, int i) {
        this.i = context;
        this.j = list;
        this.m = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(int i, View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    public final void A(CheckBox checkBox, View view, ImageItem imageItem, int i) {
        a3a a3aVarG = a3a.g();
        if (!checkBox.isChecked() && a3aVarG.i() >= a3a.g().h()) {
            f2b.c("AlbumWatchFacePreviewPhotoGridAdapter", "[onClick] have max selectLimit =  " + a3a.g().h());
            iin.e(this.i.getResources().getQuantityString(R$plurals.watch_face_album_max_photos, 10, 10));
            view.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
            return;
        }
        boolean zIsChecked = checkBox.isChecked();
        boolean z = !zIsChecked;
        checkBox.setChecked(z);
        view.setBackgroundColor(this.i.getColor(!zIsChecked ? R$color.watch_face_album_mask_background : R$color.watch_face_album_mask_unselected_background));
        b bVar = this.k;
        if (bVar != null) {
            bVar.h0(i, imageItem, z);
        }
    }

    public final void B(CheckBox checkBox, ImageItem imageItem, int i) {
        boolean zIsChecked = checkBox.isChecked();
        boolean z = !zIsChecked;
        checkBox.setChecked(z);
        if (zIsChecked) {
            this.l.remove(imageItem);
        } else {
            this.l.add(imageItem);
        }
        b bVar = this.k;
        if (bVar != null) {
            bVar.h0(i, imageItem, z);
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

    public void setOnItemClickListener(b bVar) {
        this.k = bVar;
    }

    public void w(List<ImageItem> list) {
        if (list == null || list.size() == 0) {
            this.j = new ArrayList();
        } else {
            this.j = list;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) final int i) {
        ImageItem imageItem = this.j.get(i);
        l4a.n(this.i, imageItem.mUriPath, viewHolder.i);
        if (this.m == 0) {
            if (a3a.g().j().contains(imageItem)) {
                viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_background));
                viewHolder.j.setChecked(true);
            } else {
                viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
                viewHolder.j.setChecked(false);
            }
        }
        viewHolder.l.setOnClickListener(new a(viewHolder, imageItem, i));
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.x(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_item_select_photo, viewGroup, false));
    }
}
