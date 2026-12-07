package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit;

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
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.ufl;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumEditGridAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<ImageItem> j;
    public List<ImageItem> k = new ArrayList();
    public a l;
    public ufl m;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView i;
        public CheckBox j;
        public View k;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_photo);
            this.j = (CheckBox) view.findViewById(R$id.iv_select);
            this.k = view.findViewById(R$id.v_mask);
        }
    }

    public interface a {
        void a(int i);
    }

    public AlbumEditGridAdapter(Context context, ufl uflVar, List<ImageItem> list) {
        this.i = context;
        this.j = list;
        this.m = uflVar;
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
        this.l = aVar;
    }

    public List<ImageItem> t() {
        return this.k;
    }

    public final /* synthetic */ void u(ViewHolder viewHolder, ImageItem imageItem, int i, View view) {
        if (viewHolder.j.isChecked()) {
            viewHolder.j.setChecked(false);
            viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
            this.k.remove(imageItem);
        } else {
            viewHolder.j.setChecked(true);
            viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_background));
            this.k.add(imageItem);
        }
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public final void v(final ViewHolder viewHolder, final int i) {
        final ImageItem imageItem = this.j.get(i);
        l4a.n(this.i, imageItem.mUriPath, viewHolder.i);
        viewHolder.j.setVisibility(0);
        viewHolder.j.setClickable(false);
        viewHolder.j.setChecked(false);
        viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z00
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(viewHolder, imageItem, i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        v(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_item_select_photo, viewGroup, false));
    }
}
