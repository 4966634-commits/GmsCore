package com.heytap.health.watch0.watchface.business.album.business.transmit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch0.watchface.R$color;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.oplus.aiunit.vision.m4a;
import com.oplus.aiunit.vision.vfl;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumWatchFaceTransmitPhotoGridAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context i;
    public List<ImageItem> j;
    public List<ImageItem> k;
    public a l;
    public int m;
    public vfl n;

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

    public AlbumWatchFaceTransmitPhotoGridAdapter(Context context, List<ImageItem> list, vfl vflVar) {
        this(context, list, 0);
        this.n = vflVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(int i, View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_op_item_select_photo, viewGroup, false));
    }

    public void B(int i) {
        this.m = i;
        this.k.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = this.m == 0 ? 1 : 0;
        List<ImageItem> list = this.j;
        return list == null ? i : list.size() + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public void setOnItemClickListener(a aVar) {
        this.l = aVar;
    }

    public List<ImageItem> u() {
        return this.k;
    }

    public final /* synthetic */ void w(ViewHolder viewHolder, ImageItem imageItem, int i, View view) {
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

    public final void x(ViewHolder viewHolder, final int i) {
        if (i == 0) {
            viewHolder.i.setImageResource(R$drawable.watch_face_btn_select_add_photo);
            viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_edit_bg));
        } else {
            m4a.g(this.i, this.j.get(i - 1).mUriPath, viewHolder.i, this.n);
            viewHolder.k.setBackgroundColor(this.i.getColor(R$color.watch_face_album_mask_unselected_background));
        }
        viewHolder.j.setVisibility(8);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(i, view);
            }
        });
    }

    public final void y(final ViewHolder viewHolder, final int i) {
        final ImageItem imageItem = this.j.get(i);
        m4a.g(this.i, imageItem.mUriPath, viewHolder.i, this.n);
        viewHolder.j.setVisibility(0);
        viewHolder.j.setClickable(false);
        viewHolder.j.setChecked(false);
        viewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z70
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.w(viewHolder, imageItem, i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        if (this.m == 0) {
            x(viewHolder, i);
        } else {
            y(viewHolder, i);
        }
    }

    public AlbumWatchFaceTransmitPhotoGridAdapter(Context context, List<ImageItem> list, int i) {
        this.k = new ArrayList();
        this.i = context;
        this.j = list;
        this.m = i;
    }
}
